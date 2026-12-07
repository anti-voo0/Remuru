package com.google.crypto.tink.streamingaead;

import androidx.camera.camera2.internal.o3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCtrHmacStreamingParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public class h extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f87663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f87664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f87665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f87666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f87667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f87668f;

    /* JADX INFO: compiled from: AesCtrHmacStreamingParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f87669a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f87670b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private c f87671c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private c f87672d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.h
        private Integer f87673e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.h
        private Integer f87674f = null;

        public h a() throws GeneralSecurityException {
            if (this.f87669a == null) {
                throw new GeneralSecurityException("keySizeBytes needs to be set");
            }
            Integer num = this.f87670b;
            if (num == null) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be set");
            }
            if (this.f87671c == null) {
                throw new GeneralSecurityException("hkdfHashType needs to be set");
            }
            if (this.f87672d == null) {
                throw new GeneralSecurityException("hmacHashType needs to be set");
            }
            if (this.f87673e == null) {
                throw new GeneralSecurityException("hmacTagSizeBytes needs to be set");
            }
            if (this.f87674f == null) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
            }
            if (num.intValue() != 16 && this.f87670b.intValue() != 32) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be 16 or 32, not " + this.f87670b);
            }
            if (this.f87669a.intValue() < this.f87670b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedKeySizeBytes, i.e., " + this.f87670b);
            }
            if (this.f87674f.intValue() <= this.f87673e.intValue() + this.f87670b.intValue() + 8) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., " + (this.f87673e.intValue() + this.f87670b.intValue() + 9));
            }
            c cVar = this.f87672d;
            int i10 = cVar != c.f87676c ? cVar == c.f87675b ? 20 : 0 : 32;
            if (cVar == c.f87677d) {
                i10 = 64;
            }
            if (this.f87673e.intValue() >= 10 && this.f87673e.intValue() <= i10) {
                return new h(this.f87669a, this.f87670b, this.f87671c, this.f87672d, this.f87673e, this.f87674f);
            }
            StringBuilder sbA = o3.a("hmacTagSize must be in range [10, ", i10, "], but is ");
            sbA.append(this.f87673e);
            throw new GeneralSecurityException(sbA.toString());
        }

        @y5.a
        public b b(int ciphertextSegmentSizeBytes) {
            this.f87674f = Integer.valueOf(ciphertextSegmentSizeBytes);
            return this;
        }

        @y5.a
        public b c(int derivedKeySizeBytes) {
            this.f87670b = Integer.valueOf(derivedKeySizeBytes);
            return this;
        }

        @y5.a
        public b d(c hkdfHashType) {
            this.f87671c = hkdfHashType;
            return this;
        }

        @y5.a
        public b e(c hmacHashType) {
            this.f87672d = hmacHashType;
            return this;
        }

        @y5.a
        public b f(Integer hmacTagSizeBytes) {
            this.f87673e = hmacTagSizeBytes;
            return this;
        }

        @y5.a
        public b g(int keySizeBytes) {
            this.f87669a = Integer.valueOf(keySizeBytes);
            return this;
        }
    }

    /* JADX INFO: compiled from: AesCtrHmacStreamingParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f87675b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f87676c = new c("SHA256");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f87677d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87678a;

        private c(String name) {
            this.f87678a = name;
        }

        public String toString() {
            return this.f87678a;
        }
    }

    private h(Integer keySizeBytes, Integer derivedKeySizeBytes, c hkdfHashType, c hmacHashType, Integer hmacTagSizeBytes, Integer ciphertextSegmentSizeBytes) {
        this.f87663a = keySizeBytes;
        this.f87664b = derivedKeySizeBytes;
        this.f87665c = hkdfHashType;
        this.f87666d = hmacHashType;
        this.f87667e = hmacTagSizeBytes;
        this.f87668f = ciphertextSegmentSizeBytes;
    }

    public static b b() {
        return new b();
    }

    public int c() {
        return this.f87668f.intValue();
    }

    public int d() {
        return this.f87664b.intValue();
    }

    public c e() {
        return this.f87665c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof h)) {
            return false;
        }
        h hVar = (h) o10;
        return hVar.h() == h() && hVar.d() == d() && hVar.e() == e() && hVar.f() == f() && hVar.g() == g() && hVar.c() == c();
    }

    public c f() {
        return this.f87666d;
    }

    public int g() {
        return this.f87667e.intValue();
    }

    public int h() {
        return this.f87663a.intValue();
    }

    public int hashCode() {
        return Objects.hash(h.class, this.f87663a, this.f87664b, this.f87665c, this.f87666d, this.f87667e, this.f87668f);
    }

    public String toString() {
        return "AesCtrHmacStreaming Parameters (IKM size: " + this.f87663a + ", " + this.f87664b + "-byte AES key, " + this.f87665c + " for HKDF, " + this.f87665c + " for HMAC, " + this.f87667e + "-byte tags, " + this.f87668f + "-byte ciphertexts)";
    }
}