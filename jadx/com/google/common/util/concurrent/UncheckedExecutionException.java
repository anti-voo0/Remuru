package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public class UncheckedExecutionException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f84785a = 0;

    @Deprecated
    protected UncheckedExecutionException() {
    }

    @Deprecated
    protected UncheckedExecutionException(@tb.a String message) {
        super(message);
    }

    public UncheckedExecutionException(@tb.a String message, @tb.a Throwable cause) {
        super(message, cause);
    }

    public UncheckedExecutionException(@tb.a Throwable cause) {
        super(cause);
    }
}