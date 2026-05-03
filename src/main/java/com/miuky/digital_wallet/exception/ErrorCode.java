package com.miuky.digital_wallet.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    /**
        10xx: Lỗi chung hệ thống (Validation, System Error)
        20xx: Lỗi liên quan đến User/Auth
        30xx: Lỗi liên quan đến Order/Payment
        40xx: Lỗi liên quan đến Product
    **/
    USER_NOT_FOUND(2001, "User not found", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_EXISTED(2002, "Email already registered", HttpStatus.CONFLICT),
    PHONE_ALREADY_EXISTED(2002, "Phone already existed", HttpStatus.CONFLICT),
    SEND_EMAIL_ERROR(1001, "Cannot send email, please try again", HttpStatus.NOT_ACCEPTABLE),
    INTERNAL_SERVER_ERROR(1005, "System error!!!", HttpStatus.INTERNAL_SERVER_ERROR),
    OTP_NOT_FOUND(2003, "OTP not found", HttpStatus.NOT_FOUND),
    INVALID_OTP(2004, "Invalid otp", HttpStatus.UNAUTHORIZED),
    OTP_EXPIRED(2005, "OTP was expired", HttpStatus.UNAUTHORIZED),
    INVALID_CREDENTIALS(2006, "INVALID_PASSWORD_OR_EMAIL", HttpStatus.UNAUTHORIZED),
    USER_UNAUTHORIZED(2007, "User unauthorized", HttpStatus.UNAUTHORIZED),
    TRANSACTION_NOT_FOUND(2008, "Transaction not found", HttpStatus.NOT_FOUND),
    INSUFFICIENT_BALANCE(3001, "Transaction declined due to insufficient funds", HttpStatus.NOT_ACCEPTABLE),
    TRANSACTION_ALREADY_PROCESSED(3002, "Transaction was already processed", HttpStatus.NOT_ACCEPTABLE),
    INVALID_TOKEN(2009, "Invalid or expired token", HttpStatus.UNAUTHORIZED),
    INVALID_QUERY_FIELD(400, "The attribute field is invalid or not found", HttpStatus.NOT_ACCEPTABLE),
    DATA_CONFLICT(409, "The information already exists or is inconsistently linked", HttpStatus.CONFLICT),
    DATABASE_ERROR(500, "An unexpected error occurred in the data layer", HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }
}
