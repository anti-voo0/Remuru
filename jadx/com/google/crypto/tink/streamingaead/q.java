package com.google.crypto.tink.streamingaead;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmHkdfStreamingParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public class q extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f87710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f87711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f87712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f87713d;

    /* JADX INFO: compiled from: AesGcmHkdfStreamingParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f87714a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f87715b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private c f87716c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private Integer f87717d = null;

        public q a() throws GeneralSecurityException {
            if (this.f87714a == null) {
                throw new GeneralSecurityException("keySizeBytes needs to be set");
            }
            Integer num = this.f87715b;
            if (num == null) {
                throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be set");
            }
            if (this.f87716c == null) {
                throw new GeneralSecurityException("hkdfHashType needs to be set");
            }
            if (this.f87717d == null) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
            }
            if (num.intValue() != 16 && this.f87715b.intValue() != 32) {
                throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be 16 or 32, not " + this.f87715b);
            }
            if (this.f87714a.intValue() < this.f87715b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedAesGcmKeySizeBytes, i.e., " + this.f87715b);
            }
            if (this.f87717d.intValue() > this.f87715b.intValue() + 24) {
                return new q(this.f87714a, this.f87715b, this.f87716c, this.f87717d);
            }
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedAesGcmKeySizeBytes + 25, i.e., " + (this.f87715b.intValue() + 25));
        }

        @y5.a
        public b b(int ciphertextSegmentSizeBytes) {
            this.f87717d = Integer.valueOf(ciphertextSegmentSizeBytes);
            return this;
        }

        @y5.a
        public b c(int derivedAesGcmKeySizeBytes) {
            this.f87715b = Integer.valueOf(derivedAesGcmKeySizeBytes);
            return this;
        }

        @y5.a
        public b d(c hkdfHashType) {
            this.f87716c = hkdfHashType;
            return this;
        }

        @y5.a
        public b e(int keySizeBytes) {
            this.f87714a = Integer.valueOf(keySizeBytes);
            return this;
        }
    }

    /* JADX INFO: compiled from: AesGcmHkdfStreamingParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f87718b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f87719c = new c("SHA256");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f87720d = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87721a;

        private c(String name) {
            this.f87721a = name;
        }

        public String toString() {
            return this.f87721a;
        }
    }

    private q(Integer keySizeBytes, Integer derivedAesGcmKeySizeBytes, c hkdfHashType, Integer ciphertextSegmentSizeBytes) {
        this.f87710a = keySizeBytes;
        this.f87711b = derivedAesGcmKeySizeBytes;
        this.f87712c = hkdfHashType;
        this.f87713d = ciphertextSegmentSizeBytes;
    }

    public static b b() {
        return new b();
    }

    public int c() {
        return this.f87713d.intValue();
    }

    public int d() {
        return this.f87711b.intValue();
    }

    public c e() {
        return this.f87712c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof q)) {
            return false;
        }
        q qVar = (q) o10;
        return qVar.f() == f() && qVar.d() == d() && qVar.e() == e() && qVar.c() == c();
    }

    public int f() {
        return this.f87710a.intValue();
    }

    public int hashCode() {
        return Objects.hash(q.class, this.f87710a, this.f87711b, this.f87712c, this.f87713d);
    }

    public String toString() {
        return "AesGcmHkdfStreaming Parameters (IKM size: " + this.f87710a + ", " + this.f87711b + "-byte AES GCM key, " + this.f87712c + " for HKDF " + this.f87713d + "-byte ciphertexts)";
    }
}