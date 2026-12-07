package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.subtle.e;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import y5.j;

/* JADX INFO: compiled from: AesGcmFactory.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85526a;

    public b(int keySizeInBytes) throws GeneralSecurityException {
        c(keySizeInBytes);
        this.f85526a = keySizeInBytes;
    }

    @y5.a
    private static int c(int sizeInBytes) throws InvalidAlgorithmParameterException {
        if (sizeInBytes == 16 || sizeInBytes == 32) {
            return sizeInBytes;
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid AES key size, expected 16 or 32, but got %d", Integer.valueOf(sizeInBytes)));
    }

    @Override // com.google.crypto.tink.aead.subtle.a
    public com.google.crypto.tink.b a(final byte[] symmetricKey) throws GeneralSecurityException {
        if (symmetricKey.length == this.f85526a) {
            return new e(symmetricKey);
        }
        throw new GeneralSecurityException(String.format("Symmetric key has incorrect length; expected %s, but got %s", Integer.valueOf(this.f85526a), Integer.valueOf(symmetricKey.length)));
    }

    @Override // com.google.crypto.tink.aead.subtle.a
    public int b() {
        return this.f85526a;
    }
}