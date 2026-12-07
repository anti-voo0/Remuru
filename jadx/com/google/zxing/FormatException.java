package com.google.zxing;

/* JADX INFO: loaded from: classes5.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FormatException f90441c;

    static {
        FormatException formatException = new FormatException();
        f90441c = formatException;
        formatException.setStackTrace(ReaderException.f90444b);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f90443a ? new FormatException() : f90441c;
    }

    public static FormatException b(Throwable th) {
        return ReaderException.f90443a ? new FormatException(th) : f90441c;
    }

    private FormatException(Throwable th) {
        super(th);
    }
}