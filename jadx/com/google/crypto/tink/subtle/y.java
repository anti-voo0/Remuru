package com.google.crypto.tink.subtle;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Hkdf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {
    private y() {
    }

    public static byte[] a(final byte[] ephemeralPublicKeyBytes, final byte[] sharedSecret, String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes) throws GeneralSecurityException {
        return b(hmacAlgo, h.d(ephemeralPublicKeyBytes, sharedSecret), hkdfSalt, hkdfInfo, keySizeInBytes);
    }

    public static byte[] b(String macAlgorithm, final byte[] ikm, final byte[] salt, final byte[] info, int size) throws GeneralSecurityException {
        Mac macA = u.f88026c.a(macAlgorithm);
        if (size > macA.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (salt == null || salt.length == 0) {
            macA.init(new SecretKeySpec(new byte[macA.getMacLength()], macAlgorithm));
        } else {
            macA.init(new SecretKeySpec(salt, macAlgorithm));
        }
        byte[] bArr = new byte[size];
        macA.init(new SecretKeySpec(macA.doFinal(ikm), macAlgorithm));
        byte[] bArrDoFinal = new byte[0];
        int i10 = 1;
        int length = 0;
        while (true) {
            macA.update(bArrDoFinal);
            macA.update(info);
            macA.update((byte) i10);
            bArrDoFinal = macA.doFinal();
            if (bArrDoFinal.length + length >= size) {
                System.arraycopy(bArrDoFinal, 0, bArr, length, size - length);
                return bArr;
            }
            System.arraycopy(bArrDoFinal, 0, bArr, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i10++;
        }
    }
}