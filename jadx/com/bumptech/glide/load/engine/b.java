package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: CallbackException.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f75110a = -7530898992688511851L;

    b(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}