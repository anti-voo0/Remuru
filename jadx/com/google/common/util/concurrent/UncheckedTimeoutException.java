package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public class UncheckedTimeoutException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f84786a = 0;

    public UncheckedTimeoutException() {
    }

    public UncheckedTimeoutException(@tb.a String message) {
        super(message);
    }

    public UncheckedTimeoutException(@tb.a Throwable cause) {
        super(cause);
    }

    public UncheckedTimeoutException(@tb.a String message, @tb.a Throwable cause) {
        super(message, cause);
    }
}