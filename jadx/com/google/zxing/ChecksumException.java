package com.google.zxing;

/* JADX INFO: loaded from: classes5.dex */
public final class ChecksumException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ChecksumException f90440c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f90440c = checksumException;
        checksumException.setStackTrace(ReaderException.f90444b);
    }

    private ChecksumException() {
    }

    public static ChecksumException a() {
        return ReaderException.f90443a ? new ChecksumException() : f90440c;
    }

    public static ChecksumException b(Throwable th) {
        return ReaderException.f90443a ? new ChecksumException(th) : f90440c;
    }

    private ChecksumException(Throwable th) {
        super(th);
    }
}