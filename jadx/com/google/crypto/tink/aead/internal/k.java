package com.google.crypto.tink.aead.internal;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesGcmJceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f85339a = 12;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f85340b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f85341c = new a();

    /* JADX INFO: compiled from: AesGcmJceUtil.java */
    class a extends ThreadLocal<Cipher> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return com.google.crypto.tink.subtle.u.f88025b.a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private k() {
    }

    public static AlgorithmParameterSpec a(final byte[] iv) {
        return b(iv, 0, iv.length);
    }

    public static AlgorithmParameterSpec b(final byte[] buf, int offset, int len) {
        Integer numC = com.google.crypto.tink.internal.w0.c();
        return (numC == null || numC.intValue() > 19) ? new GCMParameterSpec(128, buf, offset, len) : new IvParameterSpec(buf, offset, len);
    }

    public static SecretKey c(final byte[] key) throws GeneralSecurityException {
        com.google.crypto.tink.subtle.v0.a(key.length);
        return new SecretKeySpec(key, "AES");
    }

    public static Cipher d() {
        return f85341c.get();
    }
}