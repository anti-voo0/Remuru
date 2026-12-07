package com.google.crypto.tink.integration.android;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: AndroidKeystoreAesGcm.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f85878b = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85879c = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.b f85880a;

    public c(String keyId) throws GeneralSecurityException, IOException {
        this.f85880a = b.d(keyId);
    }

    private static void c() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        try {
            return this.f85880a.a(plaintext, associatedData);
        } catch (GeneralSecurityException | ProviderException unused) {
            c();
            return this.f85880a.a(plaintext, associatedData);
        }
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        try {
            return this.f85880a.b(ciphertext, associatedData);
        } catch (BadPaddingException e10) {
            throw e10;
        } catch (GeneralSecurityException | ProviderException unused) {
            c();
            return this.f85880a.b(ciphertext, associatedData);
        }
    }
}