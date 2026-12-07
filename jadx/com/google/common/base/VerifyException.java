package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public class VerifyException extends RuntimeException {
    public VerifyException() {
    }

    public VerifyException(@tb.a String message) {
        super(message);
    }

    public VerifyException(@tb.a Throwable cause) {
        super(cause);
    }

    public VerifyException(@tb.a String message, @tb.a Throwable cause) {
        super(message, cause);
    }
}