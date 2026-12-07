package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: Aead.java */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException;

    byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException;
}