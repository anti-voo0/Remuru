package com.google.crypto.tink.jwt;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1Parameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends w1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f86225e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f86227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f86228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f86229d;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1Parameters.java */
    @y5.j
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f86230b = new b("RS256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f86231c = new b("RS384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f86232d = new b("RS512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86233a;

        private b(String name) {
            this.f86233a = name;
        }

        public String a() {
            return this.f86233a;
        }

        public String toString() {
            return this.f86233a;
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1Parameters.java */
    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f86234e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f86235f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional<Integer> f86236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional<BigInteger> f86237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional<d> f86238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Optional<b> f86239d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f86234e = bigIntegerValueOf;
            f86235f = bigIntegerValueOf.pow(256);
        }

        private void f(BigInteger publicExponent) throws InvalidAlgorithmParameterException {
            int iCompareTo = publicExponent.compareTo(r0.f86225e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (publicExponent.mod(f86234e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (publicExponent.compareTo(f86235f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public r0 a() throws GeneralSecurityException {
            if (!this.f86236a.isPresent()) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (!this.f86237b.isPresent()) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (!this.f86239d.isPresent()) {
                throw new GeneralSecurityException("Algorithm must be set");
            }
            if (!this.f86238c.isPresent()) {
                throw new GeneralSecurityException("KidStrategy must be set");
            }
            if (this.f86236a.get().intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid modulus size in bits %d; must be at least 2048 bits", this.f86236a.get()));
            }
            f(this.f86237b.get());
            return new r0(this.f86236a.get().intValue(), this.f86237b.get(), this.f86238c.get(), this.f86239d.get());
        }

        @y5.a
        public c b(b algorithm) {
            this.f86239d = Optional.of(algorithm);
            return this;
        }

        @y5.a
        public c c(d kidStrategy) {
            this.f86238c = Optional.of(kidStrategy);
            return this;
        }

        @y5.a
        public c d(int modulusSizeBits) {
            this.f86236a = Optional.of(Integer.valueOf(modulusSizeBits));
            return this;
        }

        @y5.a
        public c e(BigInteger e10) {
            this.f86237b = Optional.of(e10);
            return this;
        }

        private c() {
            this.f86236a = Optional.empty();
            this.f86237b = Optional.of(r0.f86225e);
            this.f86238c = Optional.empty();
            this.f86239d = Optional.empty();
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1Parameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f86240b = new d("BASE64_ENCODED_KEY_ID");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f86241c = new d("IGNORED");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f86242d = new d("CUSTOM");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86243a;

        private d(String name) {
            this.f86243a = name;
        }

        public String toString() {
            return this.f86243a;
        }
    }

    private r0(int modulusSizeBits, BigInteger publicExponent, d kidStrategy, b algorithm) {
        this.f86226a = modulusSizeBits;
        this.f86227b = publicExponent;
        this.f86228c = kidStrategy;
        this.f86229d = algorithm;
    }

    public static c c() {
        return new c();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86228c.equals(d.f86240b);
    }

    @Override // com.google.crypto.tink.jwt.w1
    public boolean b() {
        return this.f86228c.equals(d.f86242d) || this.f86228c.equals(d.f86241c);
    }

    public b d() {
        return this.f86229d;
    }

    public d e() {
        return this.f86228c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) o10;
        return r0Var.f86226a == this.f86226a && Objects.equals(r0Var.f86227b, this.f86227b) && r0Var.f86228c.equals(this.f86228c) && r0Var.f86229d.equals(this.f86229d);
    }

    public int f() {
        return this.f86226a;
    }

    public BigInteger g() {
        return this.f86227b;
    }

    public int hashCode() {
        return Objects.hash(r0.class, Integer.valueOf(this.f86226a), this.f86227b, this.f86228c, this.f86229d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("JWT RSA SSA PKCS1 Parameters (kidStrategy: ");
        sb2.append(this.f86228c);
        sb2.append(", algorithm ");
        sb2.append(this.f86229d);
        sb2.append(", publicExponent: ");
        sb2.append(this.f86227b);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f86226a, "-bit modulus)");
    }
}