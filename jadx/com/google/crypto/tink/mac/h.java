package com.google.crypto.tink.mac;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCmacParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f86390c;

    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f86391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f86392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f86393c;

        public h a() throws GeneralSecurityException {
            Integer num = this.f86391a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f86392b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f86393c != null) {
                return new h(num.intValue(), this.f86392b.intValue(), this.f86393c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        @y5.a
        public b b(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes != 16 && keySizeBytes != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(keySizeBytes * 8)));
            }
            this.f86391a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b c(int tagSizeBytes) throws GeneralSecurityException {
            if (tagSizeBytes < 10 || 16 < tagSizeBytes) {
                throw new GeneralSecurityException(android.support.v4.media.a.a("Invalid tag size for AesCmacParameters: ", tagSizeBytes));
            }
            this.f86392b = Integer.valueOf(tagSizeBytes);
            return this;
        }

        @y5.a
        public b d(c variant) {
            this.f86393c = variant;
            return this;
        }

        private b() {
            this.f86391a = null;
            this.f86392b = null;
            this.f86393c = c.f86397e;
        }
    }

    /* JADX INFO: compiled from: AesCmacParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f86394b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f86395c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f86396d = new c("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f86397e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86398a;

        private c(String name) {
            this.f86398a = name;
        }

        public String toString() {
            return this.f86398a;
        }
    }

    private h(int keySizeBytes, int tagSizeBytes, c variant) {
        this.f86388a = keySizeBytes;
        this.f86389b = tagSizeBytes;
        this.f86390c = variant;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86390c != c.f86397e;
    }

    public int c() {
        return this.f86389b;
    }

    public int d() {
        return this.f86388a;
    }

    public int e() {
        c cVar = this.f86390c;
        if (cVar == c.f86397e) {
            return this.f86389b;
        }
        if (cVar == c.f86394b) {
            return this.f86389b + 5;
        }
        if (cVar == c.f86395c) {
            return this.f86389b + 5;
        }
        if (cVar == c.f86396d) {
            return this.f86389b + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof h)) {
            return false;
        }
        h hVar = (h) o10;
        return hVar.f86388a == this.f86388a && hVar.e() == e() && hVar.f86390c == this.f86390c;
    }

    public c f() {
        return this.f86390c;
    }

    public int hashCode() {
        return Objects.hash(h.class, Integer.valueOf(this.f86388a), Integer.valueOf(this.f86389b), this.f86390c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb2.append(this.f86390c);
        sb2.append(", ");
        sb2.append(this.f86389b);
        sb2.append("-byte tags, and ");
        return android.support.v4.media.b.a(sb2, this.f86388a, "-byte key)");
    }
}