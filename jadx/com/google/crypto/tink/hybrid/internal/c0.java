package com.google.crypto.tink.hybrid.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: X25519.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public interface c0 {

    /* JADX INFO: compiled from: X25519.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f85716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f85717b;

        public a(byte[] privateKey, byte[] publicKey) {
            this.f85716a = privateKey;
            this.f85717b = publicKey;
        }
    }

    a a() throws GeneralSecurityException;

    byte[] b(byte[] privateValue, byte[] peersPublicValue) throws GeneralSecurityException;
}