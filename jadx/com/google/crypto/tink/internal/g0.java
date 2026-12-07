package com.google.crypto.tink.internal;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: OutputPrefixUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f85941a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte f85942b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f85943c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x5.a f85944d = x5.a.a(new byte[0]);

    private g0() {
    }

    public static final x5.a a(int keyId) {
        return x5.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(keyId).array());
    }

    public static final x5.a b(int keyId) {
        return x5.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(keyId).array());
    }
}