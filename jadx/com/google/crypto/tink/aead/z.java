package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesEaxParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f85559d;

    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f85560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f85561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f85563d;

        public z a() throws GeneralSecurityException {
            Integer num = this.f85560a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f85561b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f85563d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f85562c != null) {
                return new z(num.intValue(), this.f85561b.intValue(), this.f85562c.intValue(), this.f85563d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        @y5.a
        public b b(int ivSizeBytes) throws GeneralSecurityException {
            if (ivSizeBytes != 12 && ivSizeBytes != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(ivSizeBytes)));
            }
            this.f85561b = Integer.valueOf(ivSizeBytes);
            return this;
        }

        @y5.a
        public b c(int keySizeBytes) throws GeneralSecurityException {
            if (keySizeBytes != 16 && keySizeBytes != 24 && keySizeBytes != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(keySizeBytes)));
            }
            this.f85560a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b d(int tagSizeBytes) throws GeneralSecurityException {
            if (tagSizeBytes < 0 || tagSizeBytes > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(tagSizeBytes)));
            }
            this.f85562c = Integer.valueOf(tagSizeBytes);
            return this;
        }

        @y5.a
        public b e(c variant) {
            this.f85563d = variant;
            return this;
        }

        private b() {
            this.f85560a = null;
            this.f85561b = null;
            this.f85562c = null;
            this.f85563d = c.f85566d;
        }
    }

    /* JADX INFO: compiled from: AesEaxParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85564b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85565c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85566d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85567a;

        private c(String name) {
            this.f85567a = name;
        }

        public String toString() {
            return this.f85567a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85559d != c.f85566d;
    }

    public int c() {
        return this.f85557b;
    }

    public int d() {
        return this.f85556a;
    }

    public int e() {
        return this.f85558c;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof z)) {
            return false;
        }
        z zVar = (z) o10;
        return zVar.f85556a == this.f85556a && zVar.f85557b == this.f85557b && zVar.f85558c == this.f85558c && zVar.f85559d == this.f85559d;
    }

    public c f() {
        return this.f85559d;
    }

    public int hashCode() {
        return Objects.hash(z.class, Integer.valueOf(this.f85556a), Integer.valueOf(this.f85557b), Integer.valueOf(this.f85558c), this.f85559d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AesEax Parameters (variant: ");
        sb2.append(this.f85559d);
        sb2.append(", ");
        sb2.append(this.f85557b);
        sb2.append("-byte IV, ");
        sb2.append(this.f85558c);
        sb2.append("-byte tag, and ");
        return android.support.v4.media.b.a(sb2, this.f85556a, "-byte key)");
    }

    private z(int keySizeBytes, int ivSizeBytes, int tagSizeBytes, c variant) {
        this.f85556a = keySizeBytes;
        this.f85557b = ivSizeBytes;
        this.f85558c = tagSizeBytes;
        this.f85559d = variant;
    }
}