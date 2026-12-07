package com.google.crypto.tink.signature;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: RsaSsaPssParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends l1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f87591g = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f87593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f87594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f87595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f87596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87597f;

    /* JADX INFO: compiled from: RsaSsaPssParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final BigInteger f87598g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final BigInteger f87599h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f87600i = 2048;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f87601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private BigInteger f87602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private c f87603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private c f87604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.h
        private Integer f87605e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f87606f;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f87598g = bigIntegerValueOf;
            f87599h = bigIntegerValueOf.pow(256);
        }

        private void h(BigInteger publicExponent) throws InvalidAlgorithmParameterException {
            int iCompareTo = publicExponent.compareTo(y0.f87591g);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (publicExponent.mod(f87598g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (publicExponent.compareTo(f87599h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public y0 a() throws GeneralSecurityException {
            Integer num = this.f87601a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f87602b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f87603c == null) {
                throw new GeneralSecurityException("signature hash type is not set");
            }
            if (this.f87604d == null) {
                throw new GeneralSecurityException("mgf1 hash type is not set");
            }
            if (this.f87606f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (this.f87605e == null) {
                throw new GeneralSecurityException("salt length is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f87601a, 2048));
            }
            if (this.f87603c != this.f87604d) {
                throw new GeneralSecurityException("MGF1 hash is different from signature hash");
            }
            h(this.f87602b);
            return new y0(this.f87601a.intValue(), this.f87602b, this.f87606f, this.f87603c, this.f87604d, this.f87605e.intValue());
        }

        @y5.a
        public b b(c mgf1HashType) {
            this.f87604d = mgf1HashType;
            return this;
        }

        @y5.a
        public b c(int modulusSizeBits) {
            this.f87601a = Integer.valueOf(modulusSizeBits);
            return this;
        }

        @y5.a
        public b d(BigInteger e10) {
            this.f87602b = e10;
            return this;
        }

        @y5.a
        public b e(int saltLengthBytes) throws GeneralSecurityException {
            if (saltLengthBytes < 0) {
                throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(saltLengthBytes)));
            }
            this.f87605e = Integer.valueOf(saltLengthBytes);
            return this;
        }

        @y5.a
        public b f(c sigHashType) {
            this.f87603c = sigHashType;
            return this;
        }

        @y5.a
        public b g(d variant) {
            this.f87606f = variant;
            return this;
        }

        private b() {
            this.f87601a = null;
            this.f87602b = y0.f87591g;
            this.f87603c = null;
            this.f87604d = null;
            this.f87605e = null;
            this.f87606f = d.f87614e;
        }
    }

    /* JADX INFO: compiled from: RsaSsaPssParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f87607b = new c("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f87608c = new c("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f87609d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87610a;

        private c(String name) {
            this.f87610a = name;
        }

        public String toString() {
            return this.f87610a;
        }
    }

    /* JADX INFO: compiled from: RsaSsaPssParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f87611b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f87612c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f87613d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f87614e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87615a;

        private d(String name) {
            this.f87615a = name;
        }

        public String toString() {
            return this.f87615a;
        }
    }

    private y0(int modulusSizeBits, BigInteger publicExponent, d variant, c sigHashType, c mgf1HashType, int saltLengthBytes) {
        this.f87592a = modulusSizeBits;
        this.f87593b = publicExponent;
        this.f87594c = variant;
        this.f87595d = sigHashType;
        this.f87596e = mgf1HashType;
        this.f87597f = saltLengthBytes;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f87594c != d.f87614e;
    }

    public c c() {
        return this.f87596e;
    }

    public int d() {
        return this.f87592a;
    }

    public BigInteger e() {
        return this.f87593b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) o10;
        return y0Var.f87592a == this.f87592a && Objects.equals(y0Var.f87593b, this.f87593b) && Objects.equals(y0Var.f87594c, this.f87594c) && Objects.equals(y0Var.f87595d, this.f87595d) && Objects.equals(y0Var.f87596e, this.f87596e) && y0Var.f87597f == this.f87597f;
    }

    public int f() {
        return this.f87597f;
    }

    public c g() {
        return this.f87595d;
    }

    public d h() {
        return this.f87594c;
    }

    public int hashCode() {
        return Objects.hash(y0.class, Integer.valueOf(this.f87592a), this.f87593b, this.f87594c, this.f87595d, this.f87596e, Integer.valueOf(this.f87597f));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RSA SSA PSS Parameters (variant: ");
        sb2.append(this.f87594c);
        sb2.append(", signature hashType: ");
        sb2.append(this.f87595d);
        sb2.append(", mgf1 hashType: ");
        sb2.append(this.f87596e);
        sb2.append(", saltLengthBytes: ");
        sb2.append(this.f87597f);
        sb2.append(", publicExponent: ");
        sb2.append(this.f87593b);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f87592a, "-bit modulus)");
    }
}