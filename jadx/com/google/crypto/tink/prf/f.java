package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCmacPrfParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86500a;

    private f(int keySizeBytes) {
        this.f86500a = keySizeBytes;
    }

    public static f b(int keySizeBytes) throws GeneralSecurityException {
        if (keySizeBytes == 16 || keySizeBytes == 32) {
            return new f(keySizeBytes);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(keySizeBytes * 8)));
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return false;
    }

    public int c() {
        return this.f86500a;
    }

    public boolean equals(Object o10) {
        return (o10 instanceof f) && ((f) o10).f86500a == this.f86500a;
    }

    public int hashCode() {
        return Objects.hash(f.class, Integer.valueOf(this.f86500a));
    }

    public String toString() {
        return android.support.v4.media.b.a(new StringBuilder("AesCmac PRF Parameters ("), this.f86500a, "-byte key)");
    }
}