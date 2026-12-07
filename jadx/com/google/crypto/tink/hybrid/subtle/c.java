package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.subtle.e;
import com.google.crypto.tink.subtle.y;
import com.google.crypto.tink.t0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPublicKey;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: RsaKemHybridEncrypt.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPublicKey f85832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f85834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.crypto.tink.aead.subtle.a f85835d;

    public c(final RSAPublicKey recipientPublicKey, String hkdfHmacAlgo, final byte[] hkdfSalt, com.google.crypto.tink.aead.subtle.a aeadFactory) throws GeneralSecurityException {
        a.e(recipientPublicKey.getModulus());
        this.f85832a = recipientPublicKey;
        this.f85833b = hkdfHmacAlgo;
        this.f85834c = hkdfSalt;
        this.f85835d = aeadFactory;
    }

    @Override // com.google.crypto.tink.t0
    public byte[] a(final byte[] plaintext, final byte[] contextInfo) throws GeneralSecurityException {
        byte[] bArrD = a.d(this.f85832a.getModulus());
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(1, this.f85832a);
        byte[] bArrDoFinal = cipher.doFinal(bArrD);
        byte[] bArrA = ((e) this.f85835d.a(y.b(this.f85833b, bArrD, this.f85834c, contextInfo, this.f85835d.b()))).a(plaintext, a.f85826a);
        return ByteBuffer.allocate(bArrDoFinal.length + bArrA.length).put(bArrDoFinal).put(bArrA).array();
    }
}