package com.google.common.util.concurrent;

/* JADX INFO: compiled from: ExecutionError.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
public class p0 extends Error {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f85052a = 0;

    @Deprecated
    protected p0() {
    }

    @Deprecated
    protected p0(@tb.a String message) {
        super(message);
    }

    public p0(@tb.a String message, @tb.a Error cause) {
        super(message, cause);
    }

    public p0(@tb.a Error cause) {
        super(cause);
    }
}