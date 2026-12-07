package com.google.crypto.tink.hybrid.internal;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: HkdfHpkeKdf.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
final class k implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f85739a;

    k(String macAlgorithm) {
        this.f85739a = macAlgorithm;
    }

    private byte[] e(final byte[] prk, final byte[] info, int length) throws GeneralSecurityException {
        Mac macA = com.google.crypto.tink.subtle.u.f88026c.a(this.f85739a);
        if (length > macA.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr = new byte[length];
        macA.init(new SecretKeySpec(prk, this.f85739a));
        byte[] bArrDoFinal = new byte[0];
        int i10 = 1;
        int length2 = 0;
        while (true) {
            macA.update(bArrDoFinal);
            macA.update(info);
            macA.update((byte) i10);
            bArrDoFinal = macA.doFinal();
            if (bArrDoFinal.length + length2 >= length) {
                System.arraycopy(bArrDoFinal, 0, bArr, length2, length - length2);
                return bArr;
            }
            System.arraycopy(bArrDoFinal, 0, bArr, length2, bArrDoFinal.length);
            length2 += bArrDoFinal.length;
            i10++;
        }
    }

    private byte[] f(final byte[] ikm, final byte[] salt) throws GeneralSecurityException {
        Mac macA = com.google.crypto.tink.subtle.u.f88026c.a(this.f85739a);
        if (salt == null || salt.length == 0) {
            macA.init(new SecretKeySpec(new byte[macA.getMacLength()], this.f85739a));
        } else {
            macA.init(new SecretKeySpec(salt, this.f85739a));
        }
        return macA.doFinal(ikm);
    }

    @Override // com.google.crypto.tink.hybrid.internal.p
    public byte[] a(byte[] salt, byte[] ikm, String ikmLabel, byte[] suiteId) throws GeneralSecurityException {
        return f(y.g(ikmLabel, ikm, suiteId), salt);
    }

    @Override // com.google.crypto.tink.hybrid.internal.p
    public byte[] b() throws GeneralSecurityException {
        String str = this.f85739a;
        str.getClass();
        switch (str) {
            case "HmacSha256":
                return y.f85775g;
            case "HmacSha384":
                return y.f85776h;
            case "HmacSha512":
                return y.f85777i;
            default:
                throw new GeneralSecurityException("Could not determine HPKE KDF ID");
        }
    }

    @Override // com.google.crypto.tink.hybrid.internal.p
    public byte[] c(byte[] salt, byte[] ikm, String ikmLabel, byte[] info, String infoLabel, byte[] suiteId, int length) throws GeneralSecurityException {
        return e(f(y.g(ikmLabel, ikm, suiteId), salt), y.h(infoLabel, info, suiteId, length), length);
    }

    @Override // com.google.crypto.tink.hybrid.internal.p
    public byte[] d(byte[] prk, byte[] info, String infoLabel, byte[] suiteId, int length) throws GeneralSecurityException {
        return e(prk, y.h(infoLabel, info, suiteId, length), length);
    }

    int g() throws GeneralSecurityException {
        return Mac.getInstance(this.f85739a).getMacLength();
    }
}