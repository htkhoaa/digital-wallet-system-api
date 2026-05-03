package com.miuky.digital_wallet.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    INTERNAL_SERVER_ERROR(1000, "An unexpected server error occurred.", HttpStatus.INTERNAL_SERVER_ERROR),
    DATABASE_ERROR(1001, "A data layer error occurred.", HttpStatus.INTERNAL_SERVER_ERROR),
    SEND_EMAIL_ERROR(1002, "Failed to send email. Please try again later.", HttpStatus.SERVICE_UNAVAILABLE),
    INVALID_QUERY_FIELD(1003, "The requested attribute field is invalid.", HttpStatus.BAD_REQUEST),
    FORBIDDEN(1004, "You do not have permission to access this resource.", HttpStatus.FORBIDDEN),
    USER_UNAUTHORIZED(2000, "Authentication required to access this resource.", HttpStatus.UNAUTHORIZED),
    INVALID_CREDENTIALS(2001, "Invalid email or password.", HttpStatus.UNAUTHORIZED),
    INVALID_TOKEN(2002, "Token is invalid or has expired.", HttpStatus.UNAUTHORIZED),
    USER_NOT_FOUND(2003, "User could not be found.", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_EXISTED(2004, "Email is already registered.", HttpStatus.CONFLICT),
    PHONE_ALREADY_EXISTED(2005, "Phone number is already registered.", HttpStatus.CONFLICT),
    OTP_NOT_FOUND(2006, "OTP record not found.", HttpStatus.NOT_FOUND),
    INVALID_OTP(2007, "The provided OTP is incorrect.", HttpStatus.BAD_REQUEST),
    OTP_EXPIRED(2008, "The OTP has expired.", HttpStatus.BAD_REQUEST),
    TRANSACTION_NOT_FOUND(3000, "Transaction record not found.", HttpStatus.NOT_FOUND),
    INSUFFICIENT_BALANCE(3001, "Insufficient funds to complete the transaction.", HttpStatus.BAD_REQUEST),
    TRANSACTION_ALREADY_PROCESSED(3002, "This transaction has already been processed.", HttpStatus.CONFLICT),
    DATA_CONFLICT(3003, "Data inconsistency detected during transaction.", HttpStatus.CONFLICT),
    PRODUCT_NOT_FOUND(4000, "Product could not be found.", HttpStatus.NOT_FOUND);

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }
}
