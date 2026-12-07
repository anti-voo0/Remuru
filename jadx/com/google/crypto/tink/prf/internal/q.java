package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.prf.z;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: PrfAesCmacConscrypt.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
@y5.j
public final class q implements z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.b f86530c = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Key f86531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f86532b;

    private q(byte[] keyBytes, Provider conscrypt) throws GeneralSecurityException {
        if (!f86530c.a()) {
            throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
        }
        this.f86531a = new SecretKeySpec(keyBytes, "AES");
        this.f86532b = conscrypt;
    }

    public static z b(com.google.crypto.tink.prf.a key) throws GeneralSecurityException {
        Provider providerB = com.google.crypto.tink.internal.c.b();
        if (providerB == null) {
            throw new GeneralSecurityException("Conscrypt not available");
        }
        Mac.getInstance("AESCMAC", providerB);
        return new q(key.f().e(u0.a()), providerB);
    }

    @Override // com.google.crypto.tink.prf.z
    public byte[] a(byte[] data, int outputLength) throws GeneralSecurityException {
        if (outputLength > 16) {
            throw new InvalidAlgorithmParameterException("outputLength must not be larger than 16");
        }
        Mac mac = Mac.getInstance("AESCMAC", this.f86532b);
        mac.init(this.f86531a);
        byte[] bArrDoFinal = mac.doFinal(data);
        return outputLength == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, outputLength);
    }
}