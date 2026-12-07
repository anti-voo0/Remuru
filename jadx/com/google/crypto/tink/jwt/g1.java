package com.google.crypto.tink.jwt;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPssParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends w1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f86110e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f86112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f86113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f86114d;

    /* JADX INFO: compiled from: JwtRsaSsaPssParameters.java */
    @y5.j
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f86115b = new b("PS256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f86116c = new b("PS384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f86117d = new b("PS512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86118a;

        private b(String name) {
            this.f86118a = name;
        }

        public String a() {
            return this.f86118a;
        }

        public String toString() {
            return this.f86118a;
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPssParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f86119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f86120f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional<Integer> f86121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional<BigInteger> f86122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional<d> f86123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Optional<b> f86124d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f86119e = bigIntegerValueOf;
            f86120f = bigIntegerValueOf.pow(256);
        }

        private void f(BigInteger publicExponent) throws InvalidAlgorithmParameterException {
            int iCompareTo = publicExponent.compareTo(g1.f86110e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (publicExponent.mod(f86119e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (publicExponent.compareTo(f86120f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public g1 a() throws GeneralSecurityException {
            if (!this.f86121a.isPresent()) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (!this.f86122b.isPresent()) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (!this.f86124d.isPresent()) {
                throw new GeneralSecurityException("Algorithm must be set");
            }
            if (!this.f86123c.isPresent()) {
                throw new GeneralSecurityException("KidStrategy must be set");
            }
            if (this.f86121a.get().intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid modulus size in bits %d; must be at least 2048 bits", this.f86121a.get()));
            }
            f(this.f86122b.get());
            return new g1(this.f86121a.get().intValue(), this.f86122b.get(), this.f86123c.get(), this.f86124d.get());
        }

        @y5.a
        public c b(b algorithm) {
            this.f86124d = Optional.of(algorithm);
            return this;
        }

        @y5.a
        public c c(d kidStrategy) {
            this.f86123c = Optional.of(kidStrategy);
            return this;
        }

        @y5.a
        public c d(int modulusSizeBits) {
            this.f86121a = Optional.of(Integer.valueOf(modulusSizeBits));
            return this;
        }

        @y5.a
        public c e(BigInteger e10) {
            this.f86122b = Optional.of(e10);
            return this;
        }

        private c() {
            this.f86121a = Optional.empty();
            this.f86122b = Optional.of(g1.f86110e);
            this.f86123c = Optional.empty();
            this.f86124d = Optional.empty();
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPssParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f86125b = new d("BASE64_ENCODED_KEY_ID");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f86126c = new d("IGNORED");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f86127d = new d("CUSTOM");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86128a;

        private d(String name) {
            this.f86128a = name;
        }

        public String toString() {
            return this.f86128a;
        }
    }

    private g1(int modulusSizeBits, BigInteger publicExponent, d kidStrategy, b algorithm) {
        this.f86111a = modulusSizeBits;
        this.f86112b = publicExponent;
        this.f86113c = kidStrategy;
        this.f86114d = algorithm;
    }

    public static c c() {
        return new c();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86113c.equals(d.f86125b);
    }

    @Override // com.google.crypto.tink.jwt.w1
    public boolean b() {
        return this.f86113c.equals(d.f86127d) || this.f86113c.equals(d.f86126c);
    }

    public b d() {
        return this.f86114d;
    }

    public d e() {
        return this.f86113c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) o10;
        return g1Var.f86111a == this.f86111a && Objects.equals(g1Var.f86112b, this.f86112b) && g1Var.f86113c.equals(this.f86113c) && g1Var.f86114d.equals(this.f86114d);
    }

    public int f() {
        return this.f86111a;
    }

    public BigInteger g() {
        return this.f86112b;
    }

    public int hashCode() {
        return Objects.hash(g1.class, Integer.valueOf(this.f86111a), this.f86112b, this.f86113c, this.f86114d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("JWT RSA SSA PSS Parameters (kidStrategy: ");
        sb2.append(this.f86113c);
        sb2.append(", algorithm ");
        sb2.append(this.f86114d);
        sb2.append(", publicExponent: ");
        sb2.append(this.f86112b);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f86111a, "-bit modulus)");
    }
}