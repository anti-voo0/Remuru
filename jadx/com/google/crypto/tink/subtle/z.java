package com.google.crypto.tink.subtle;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: IndCpaCipher.java */
/* JADX INFO: loaded from: classes5.dex */
public interface z {
    byte[] a(final byte[] plaintext) throws GeneralSecurityException;

    byte[] b(final byte[] ciphertext) throws GeneralSecurityException;
}