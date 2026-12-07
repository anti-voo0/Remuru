package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: HmacPrfParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f86567c = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f86569b;

    /* JADX INFO: compiled from: HmacPrfParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f86570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private c f86571b;

        public t a() throws GeneralSecurityException {
            Integer num = this.f86570a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f86571b != null) {
                return new t(num.intValue(), this.f86571b);
            }
            throw new GeneralSecurityException("hash type is not set");
        }

        @y5.a
        public b b(c hashType) {
            this.f86571b = hashType;
            return this;
        }

        @y5.a
        public b c(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit or larger are supported", Integer.valueOf(keySizeBytes * 8)));
            }
            this.f86570a = Integer.valueOf(keySizeBytes);
            return this;
        }

        private b() {
            this.f86570a = null;
            this.f86571b = null;
        }
    }

    /* JADX INFO: compiled from: HmacPrfParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f86572b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f86573c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f86574d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f86575e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f86576f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86577a;

        private c(String name) {
            this.f86577a = name;
        }

        public String toString() {
            return this.f86577a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return false;
    }

    public c c() {
        return this.f86569b;
    }

    public int d() {
        return this.f86568a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof t)) {
            return false;
        }
        t tVar = (t) o10;
        return tVar.f86568a == this.f86568a && tVar.f86569b == this.f86569b;
    }

    public int hashCode() {
        return Objects.hash(t.class, Integer.valueOf(this.f86568a), this.f86569b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HMAC PRF Parameters (hashType: ");
        sb2.append(this.f86569b);
        sb2.append(" and ");
        return android.support.v4.media.b.a(sb2, this.f86568a, "-byte key)");
    }

    private t(int keySizeBytes, c hashType) {
        this.f86568a = keySizeBytes;
        this.f86569b = hashType;
    }
}