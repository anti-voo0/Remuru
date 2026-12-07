package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: DeterministicAead.java */
/* JADX INFO: loaded from: classes5.dex */
public interface r0 {
    byte[] a(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException;

    byte[] b(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException;
}