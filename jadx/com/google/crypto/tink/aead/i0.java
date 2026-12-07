package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f85284d;

    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f85285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f85286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f85288d;

        public i0 a() throws GeneralSecurityException {
            Integer num = this.f85285a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f85288d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f85286b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f85287c != null) {
                return new i0(num.intValue(), this.f85286b.intValue(), this.f85287c.intValue(), this.f85288d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        @y5.a
        public b b(int ivSizeBytes) throws GeneralSecurityException {
            if (ivSizeBytes <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(ivSizeBytes)));
            }
            this.f85286b = Integer.valueOf(ivSizeBytes);
            return this;
        }

        @y5.a
        public b c(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes != 16 && keySizeBytes != 24 && keySizeBytes != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(keySizeBytes)));
            }
            this.f85285a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b d(int tagSizeBytes) throws GeneralSecurityException {
            if (tagSizeBytes < 12 || tagSizeBytes > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be between 12 and 16 bytes", Integer.valueOf(tagSizeBytes)));
            }
            this.f85287c = Integer.valueOf(tagSizeBytes);
            return this;
        }

        @y5.a
        public b e(c variant) {
            this.f85288d = variant;
            return this;
        }

        private b() {
            this.f85285a = null;
            this.f85286b = null;
            this.f85287c = null;
            this.f85288d = c.f85291d;
        }
    }

    /* JADX INFO: compiled from: AesGcmParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85289b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85290c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85291d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85292a;

        private c(String name) {
            this.f85292a = name;
        }

        public String toString() {
            return this.f85292a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85284d != c.f85291d;
    }

    public int c() {
        return this.f85282b;
    }

    public int d() {
        return this.f85281a;
    }

    public int e() {
        return this.f85283c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) o10;
        return i0Var.f85281a == this.f85281a && i0Var.f85282b == this.f85282b && i0Var.f85283c == this.f85283c && i0Var.f85284d == this.f85284d;
    }

    public c f() {
        return this.f85284d;
    }

    public int hashCode() {
        return Objects.hash(i0.class, Integer.valueOf(this.f85281a), Integer.valueOf(this.f85282b), Integer.valueOf(this.f85283c), this.f85284d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AesGcm Parameters (variant: ");
        sb2.append(this.f85284d);
        sb2.append(", ");
        sb2.append(this.f85282b);
        sb2.append("-byte IV, ");
        sb2.append(this.f85283c);
        sb2.append("-byte tag, and ");
        return android.support.v4.media.b.a(sb2, this.f85281a, "-byte key)");
    }

    private i0(int keySizeBytes, int ivSizeBytes, int tagSizeBytes, c variant) {
        this.f85281a = keySizeBytes;
        this.f85282b = ivSizeBytes;
        this.f85283c = tagSizeBytes;
        this.f85284d = variant;
    }
}