package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: HkdfPrfParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f86545d = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f86547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final x5.a f86548c;

    /* JADX INFO: compiled from: HkdfPrfParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f86549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private c f86550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private x5.a f86551c;

        public m a() throws GeneralSecurityException {
            Integer num = this.f86549a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f86550b != null) {
                return new m(num.intValue(), this.f86550b, this.f86551c);
            }
            throw new GeneralSecurityException("hash type is not set");
        }

        @y5.a
        public b b(c hashType) {
            this.f86550b = hashType;
            return this;
        }

        @y5.a
        public b c(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit or larger are supported", Integer.valueOf(keySizeBytes * 8)));
            }
            this.f86549a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b d(x5.a salt) {
            if (salt.c() == 0) {
                this.f86551c = null;
                return this;
            }
            this.f86551c = salt;
            return this;
        }

        private b() {
            this.f86549a = null;
            this.f86550b = null;
            this.f86551c = null;
        }
    }

    /* JADX INFO: compiled from: HkdfPrfParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f86552b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f86553c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f86554d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f86555e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f86556f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86557a;

        private c(String name) {
            this.f86557a = name;
        }

        public String toString() {
            return this.f86557a;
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
        return this.f86547b;
    }

    public int d() {
        return this.f86546a;
    }

    @tb.h
    public x5.a e() {
        return this.f86548c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof m)) {
            return false;
        }
        m mVar = (m) o10;
        return mVar.f86546a == this.f86546a && mVar.f86547b == this.f86547b && Objects.equals(mVar.f86548c, this.f86548c);
    }

    public int hashCode() {
        return Objects.hash(m.class, Integer.valueOf(this.f86546a), this.f86547b, this.f86548c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HKDF PRF Parameters (hashType: ");
        sb2.append(this.f86547b);
        sb2.append(", salt: ");
        sb2.append(this.f86548c);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f86546a, "-byte key)");
    }

    private m(int keySizeBytes, c hashType, x5.a salt) {
        this.f86546a = keySizeBytes;
        this.f86547b = hashType;
        this.f86548c = salt;
    }
}