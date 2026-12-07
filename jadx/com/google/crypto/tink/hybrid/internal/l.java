package com.google.crypto.tink.hybrid.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeAead.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public interface l {
    byte[] a(byte[] key, byte[] nonce, byte[] plaintext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException;

    default byte[] b(byte[] key, byte[] nonce, byte[] ciphertext, byte[] associatedData) throws GeneralSecurityException {
        return g(key, nonce, ciphertext, 0, associatedData);
    }

    default byte[] c(byte[] key, byte[] nonce, byte[] plaintext, byte[] associatedData) throws GeneralSecurityException {
        return a(key, nonce, plaintext, 0, associatedData);
    }

    int d();

    int e();

    byte[] f() throws GeneralSecurityException;

    byte[] g(byte[] key, byte[] nonce, byte[] ciphertext, int ciphertextOffset, byte[] associatedData) throws GeneralSecurityException;
}