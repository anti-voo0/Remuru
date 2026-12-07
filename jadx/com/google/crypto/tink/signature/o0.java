package com.google.crypto.tink.signature;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: RsaSsaPkcs1Parameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f87539e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f87541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f87542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f87543d;

    /* JADX INFO: compiled from: RsaSsaPkcs1Parameters.java */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f87544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f87545f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f87546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private BigInteger f87547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private c f87548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f87549d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f87544e = bigIntegerValueOf;
            f87545f = bigIntegerValueOf.pow(256);
        }

        private void f(BigInteger publicExponent) throws InvalidAlgorithmParameterException {
            int iCompareTo = publicExponent.compareTo(o0.f87539e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (publicExponent.mod(f87544e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (publicExponent.compareTo(f87545f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public o0 a() throws GeneralSecurityException {
            Integer num = this.f87546a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f87547b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f87548c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f87549d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f87546a));
            }
            f(this.f87547b);
            return new o0(this.f87546a.intValue(), this.f87547b, this.f87549d, this.f87548c);
        }

        @y5.a
        public b b(c hashType) {
            this.f87548c = hashType;
            return this;
        }

        @y5.a
        public b c(int modulusSizeBits) {
            this.f87546a = Integer.valueOf(modulusSizeBits);
            return this;
        }

        @y5.a
        public b d(BigInteger e10) {
            this.f87547b = e10;
            return this;
        }

        @y5.a
        public b e(d variant) {
            this.f87549d = variant;
            return this;
        }

        private b() {
            this.f87546a = null;
            this.f87547b = o0.f87539e;
            this.f87548c = null;
            this.f87549d = d.f87557e;
        }
    }

    /* JADX INFO: compiled from: RsaSsaPkcs1Parameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f87550b = new c("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f87551c = new c("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f87552d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87553a;

        private c(String name) {
            this.f87553a = name;
        }

        public String toString() {
            return this.f87553a;
        }
    }

    /* JADX INFO: compiled from: RsaSsaPkcs1Parameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f87554b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f87555c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f87556d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f87557e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87558a;

        private d(String name) {
            this.f87558a = name;
        }

        public String toString() {
            return this.f87558a;
        }
    }

    private o0(int modulusSizeBits, BigInteger publicExponent, d variant, c hashType) {
        this.f87540a = modulusSizeBits;
        this.f87541b = publicExponent;
        this.f87542c = variant;
        this.f87543d = hashType;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f87542c != d.f87557e;
    }

    public c c() {
        return this.f87543d;
    }

    public int d() {
        return this.f87540a;
    }

    public BigInteger e() {
        return this.f87541b;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) o10;
        return o0Var.f87540a == this.f87540a && Objects.equals(o0Var.f87541b, this.f87541b) && o0Var.f87542c == this.f87542c && o0Var.f87543d == this.f87543d;
    }

    public d f() {
        return this.f87542c;
    }

    public int hashCode() {
        return Objects.hash(o0.class, Integer.valueOf(this.f87540a), this.f87541b, this.f87542c, this.f87543d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RSA SSA PKCS1 Parameters (variant: ");
        sb2.append(this.f87542c);
        sb2.append(", hashType: ");
        sb2.append(this.f87543d);
        sb2.append(", publicExponent: ");
        sb2.append(this.f87541b);
        sb2.append(", and ");
        return android.support.v4.media.b.a(sb2, this.f87540a, "-bit modulus)");
    }
}