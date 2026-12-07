package org.java_websocket_new.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidDataException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f116599b = 3731842424390998726L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116600a;

    public InvalidDataException(int i10) {
        this.f116600a = i10;
    }

    public int a() {
        return this.f116600a;
    }

    public InvalidDataException(int i10, String str) {
        super(str);
        this.f116600a = i10;
    }

    public InvalidDataException(int i10, Throwable th) {
        super(th);
        this.f116600a = i10;
    }

    public InvalidDataException(int i10, String str, Throwable th) {
        super(str, th);
        this.f116600a = i10;
    }
}