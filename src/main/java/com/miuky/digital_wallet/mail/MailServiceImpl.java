package com.miuky.digital_wallet.mail;

import brevo.ApiClient;
import brevo.ApiException;
import brevoApi.TransactionalEmailsApi;
import brevoModel.SendSmtpEmail;
import brevoModel.SendSmtpEmailSender;
import brevoModel.SendSmtpEmailTo;
import com.miuky.digital_wallet.domain.enums.OtpType;
import com.miuky.digital_wallet.exception.AppException;
import com.miuky.digital_wallet.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.math.BigDecimal;
import java.util.Collections;

@Service
@Slf4j
public class MailServiceImpl implements IMailService {
    @Value("${apiKey}")
    private String apiKey;
    private final TemplateEngine templateEngine;

    public MailServiceImpl(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    @Override
    public void sendVerifyOtp(String username, String email, String otp) {
        sendOtp(username, email, null, null, otp, OtpType.REGISTER);
    }

    @Override
    public void sendResetOtp(String username, String email, String otp) {
        sendOtp(username, email, null, null, otp, OtpType.RESET);
    }

    @Override
    public void sendTransferOtp(String username, String email, String phone, BigDecimal amount, String otp) {
        sendOtp(username, email, phone, amount, otp, OtpType.TRANSFER);
    }

    @Override
    public void sendWithdrawOtp(String username, String email, BigDecimal amount, String otp) {
        sendOtp(username, email, null, amount, otp, OtpType.WITHDRAW);
    }

    private void sendOtp(String username, String email, String phone, BigDecimal amount, String otp, OtpType otpType) {
        Context context = new Context();
        context.setVariable("username", username);
        context.setVariable("email", email);
        context.setVariable("otp", otp);
        if (phone != null) context.setVariable("phone", phone);
        if (amount != null) context.setVariable("amount", String.valueOf(amount));

        String msg = templateEngine.process(otpType.getTemplate(), context);
        ApiClient apiClient = new ApiClient();
        apiClient.setApiKey(apiKey);

        TransactionalEmailsApi api = new TransactionalEmailsApi(apiClient);
        SendSmtpEmail sendSmtpEmail = new SendSmtpEmail();
        sendSmtpEmail.setSender(new SendSmtpEmailSender().name(username).email("huynhtuankhoa1007@gmail.com"));
        sendSmtpEmail.setTo(Collections.singletonList(new SendSmtpEmailTo().name(username).email(email)));
        sendSmtpEmail.setSubject(otpType.getSubject());
        sendSmtpEmail.setHtmlContent(msg);

        try {
            api.sendTransacEmail(sendSmtpEmail);
        } catch (ApiException ex) {
            log.error("Brevo API Error: {} - {}", ex.getCode(), ex.getResponseBody());
            throw new AppException(ErrorCode.SEND_EMAIL_ERROR);
        } catch (Exception ex) {
            log.error("Unexpected Email Error: ", ex);
            throw new AppException(ErrorCode.INTERNAL_SERVER_ERROR);
        }
    }
}
