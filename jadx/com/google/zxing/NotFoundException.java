package com.google.zxing;

/* JADX INFO: loaded from: classes5.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NotFoundException f90442c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f90442c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f90444b);
    }

    private NotFoundException() {
    }

    public static NotFoundException a() {
        return f90442c;
    }
}