package com.google.crypto.tink.aead;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f85479g = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f85480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f85484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f85485f;

    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f85486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f85487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private Integer f85488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.h
        private Integer f85489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f85490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f85491f;

        private static void h(int tagSizeBytes, c hashType) throws GeneralSecurityException {
            if (hashType == c.f85492b) {
                if (tagSizeBytes > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(tagSizeBytes)));
                }
                return;
            }
            if (hashType == c.f85493c) {
                if (tagSizeBytes > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(tagSizeBytes)));
                }
                return;
            }
            if (hashType == c.f85494d) {
                if (tagSizeBytes > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(tagSizeBytes)));
                }
            } else if (hashType == c.f85495e) {
                if (tagSizeBytes > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(tagSizeBytes)));
                }
            } else {
                if (hashType != c.f85496f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                }
                if (tagSizeBytes > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(tagSizeBytes)));
                }
            }
        }

        public r a() throws GeneralSecurityException {
            if (this.f85486a == null) {
                throw new GeneralSecurityException("AES key size is not set");
            }
            if (this.f85487b == null) {
                throw new GeneralSecurityException("HMAC key size is not set");
            }
            if (this.f85488c == null) {
                throw new GeneralSecurityException("iv size is not set");
            }
            Integer num = this.f85489d;
            if (num == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f85490e == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f85491f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            h(num.intValue(), this.f85490e);
            return new r(this.f85486a.intValue(), this.f85487b.intValue(), this.f85488c.intValue(), this.f85489d.intValue(), this.f85491f, this.f85490e);
        }

        @y5.a
        public b b(int aesKeySizeBytes) throws GeneralSecurityException {
            if (aesKeySizeBytes != 16 && aesKeySizeBytes != 24 && aesKeySizeBytes != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(aesKeySizeBytes)));
            }
            this.f85486a = Integer.valueOf(aesKeySizeBytes);
            return this;
        }

        @y5.a
        public b c(c hashType) {
            this.f85490e = hashType;
            return this;
        }

        @y5.a
        public b d(int hmacKeySizeBytes) throws GeneralSecurityException {
            if (hmacKeySizeBytes < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(hmacKeySizeBytes)));
            }
            this.f85487b = Integer.valueOf(hmacKeySizeBytes);
            return this;
        }

        @y5.a
        public b e(int ivSizeBytes) throws GeneralSecurityException {
            if (ivSizeBytes < 12 || ivSizeBytes > 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(ivSizeBytes)));
            }
            this.f85488c = Integer.valueOf(ivSizeBytes);
            return this;
        }

        @y5.a
        public b f(int tagSizeBytes) throws GeneralSecurityException {
            if (tagSizeBytes < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(tagSizeBytes)));
            }
            this.f85489d = Integer.valueOf(tagSizeBytes);
            return this;
        }

        @y5.a
        public b g(d variant) {
            this.f85491f = variant;
            return this;
        }

        private b() {
            this.f85486a = null;
            this.f85487b = null;
            this.f85488c = null;
            this.f85489d = null;
            this.f85490e = null;
            this.f85491f = d.f85500d;
        }
    }

    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85492b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85493c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85494d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f85495e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f85496f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85497a;

        private c(String name) {
            this.f85497a = name;
        }

        public String toString() {
            return this.f85497a;
        }
    }

    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f85498b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f85499c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f85500d = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85501a;

        private d(String name) {
            this.f85501a = name;
        }

        public String toString() {
            return this.f85501a;
        }
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85484e != d.f85500d;
    }

    public int c() {
        return this.f85480a;
    }

    public int d() {
        d dVar = this.f85484e;
        if (dVar == d.f85500d) {
            return this.f85483d + this.f85482c;
        }
        if (dVar == d.f85498b || dVar == d.f85499c) {
            return this.f85483d + this.f85482c + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public c e() {
        return this.f85485f;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof r)) {
            return false;
        }
        r rVar = (r) o10;
        return rVar.f85480a == this.f85480a && rVar.f85481b == this.f85481b && rVar.f85482c == this.f85482c && rVar.f85483d == this.f85483d && rVar.f85484e == this.f85484e && rVar.f85485f == this.f85485f;
    }

    public int f() {
        return this.f85481b;
    }

    public int g() {
        return this.f85482c;
    }

    public int h() {
        return this.f85483d;
    }

    public int hashCode() {
        return Objects.hash(r.class, Integer.valueOf(this.f85480a), Integer.valueOf(this.f85481b), Integer.valueOf(this.f85482c), Integer.valueOf(this.f85483d), this.f85484e, this.f85485f);
    }

    public d i() {
        return this.f85484e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb2.append(this.f85484e);
        sb2.append(", hashType: ");
        sb2.append(this.f85485f);
        sb2.append(", ");
        sb2.append(this.f85482c);
        sb2.append("-byte IV, and ");
        sb2.append(this.f85483d);
        sb2.append("-byte tags, and ");
        sb2.append(this.f85480a);
        sb2.append("-byte AES key, and ");
        return android.support.v4.media.b.a(sb2, this.f85481b, "-byte HMAC key)");
    }

    private r(int aesKeySizeBytes, int hmacKeySizeBytes, int ivSizeBytes, int tagSizeBytes, d variant, c hashType) {
        this.f85480a = aesKeySizeBytes;
        this.f85481b = hmacKeySizeBytes;
        this.f85482c = ivSizeBytes;
        this.f85483d = tagSizeBytes;
        this.f85484e = variant;
        this.f85485f = hashType;
    }
}