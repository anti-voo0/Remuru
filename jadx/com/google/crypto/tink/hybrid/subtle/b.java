package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.s0;
import com.google.crypto.tink.subtle.e;
import com.google.crypto.tink.subtle.y;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateKey;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: RsaKemHybridDecrypt.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RSAPrivateKey f85828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f85830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.crypto.tink.aead.subtle.a f85831d;

    public b(final RSAPrivateKey recipientPrivateKey, String hkdfHmacAlgo, final byte[] hkdfSalt, com.google.crypto.tink.aead.subtle.a aeadFactory) throws GeneralSecurityException {
        a.e(recipientPrivateKey.getModulus());
        this.f85828a = recipientPrivateKey;
        this.f85830c = hkdfSalt;
        this.f85829b = hkdfHmacAlgo;
        this.f85831d = aeadFactory;
    }

    @Override // com.google.crypto.tink.s0
    public byte[] b(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
        int iA = a.a(this.f85828a.getModulus());
        if (ciphertext.length < iA) {
            throw new GeneralSecurityException(String.format("Ciphertext must be of at least size %d bytes, but got %d", Integer.valueOf(iA), Integer.valueOf(ciphertext.length)));
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ciphertext);
        byte[] bArr = new byte[iA];
        byteBufferWrap.get(bArr);
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(2, this.f85828a);
        com.google.crypto.tink.b bVarA = this.f85831d.a(y.b(this.f85829b, cipher.doFinal(bArr), this.f85830c, contextInfo, this.f85831d.b()));
        byte[] bArr2 = new byte[byteBufferWrap.remaining()];
        byteBufferWrap.get(bArr2);
        return ((e) bVarA).b(bArr2, a.f85826a);
    }
}