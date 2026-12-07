package com.google.crypto.tink.mac;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: HmacParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f86467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f86468d;

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.h
        private Integer f86469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.h
        private Integer f86470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f86471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f86472d;

        private static void f(int tagSizeBytes, c hashType) throws GeneralSecurityException {
            if (tagSizeBytes < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(tagSizeBytes)));
            }
            if (hashType == c.f86473b) {
                if (tagSizeBytes > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(tagSizeBytes)));
                }
                return;
            }
            if (hashType == c.f86474c) {
                if (tagSizeBytes > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(tagSizeBytes)));
                }
                return;
            }
            if (hashType == c.f86475d) {
                if (tagSizeBytes > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(tagSizeBytes)));
                }
            } else if (hashType == c.f86476e) {
                if (tagSizeBytes > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(tagSizeBytes)));
                }
            } else {
                if (hashType != c.f86477f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (tagSizeBytes > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(tagSizeBytes)));
                }
            }
        }

        public u a() throws GeneralSecurityException {
            Integer num = this.f86469a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f86470b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f86471c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f86472d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f86469a));
            }
            f(this.f86470b.intValue(), this.f86471c);
            return new u(this.f86469a.intValue(), this.f86470b.intValue(), this.f86472d, this.f86471c);
        }

        @y5.a
        public b b(c hashType) {
            this.f86471c = hashType;
            return this;
        }

        @y5.a
        public b c(int keySizeBytes) throws GeneralSecurityException {
            this.f86469a = Integer.valueOf(keySizeBytes);
            return this;
        }

        @y5.a
        public b d(int tagSizeBytes) throws GeneralSecurityException {
            this.f86470b = Integer.valueOf(tagSizeBytes);
            return this;
        }

        @y5.a
        public b e(d variant) {
            this.f86472d = variant;
            return this;
        }

        private b() {
            this.f86469a = null;
            this.f86470b = null;
            this.f86471c = null;
            this.f86472d = d.f86482e;
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f86473b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f86474c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f86475d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f86476e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f86477f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86478a;

        private c(String name) {
            this.f86478a = name;
        }

        public String toString() {
            return this.f86478a;
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f86479b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f86480c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f86481d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f86482e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86483a;

        private d(String name) {
            this.f86483a = name;
        }

        public String toString() {
            return this.f86483a;
        }
    }

    private u(int keySizeBytes, int tagSizeBytes, d variant, c hashType) {
        this.f86465a = keySizeBytes;
        this.f86466b = tagSizeBytes;
        this.f86467c = variant;
        this.f86468d = hashType;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86467c != d.f86482e;
    }

    public int c() {
        return this.f86466b;
    }

    public c d() {
        return this.f86468d;
    }

    public int e() {
        return this.f86465a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof u)) {
            return false;
        }
        u uVar = (u) o10;
        return uVar.f86465a == this.f86465a && uVar.f() == f() && uVar.f86467c == this.f86467c && uVar.f86468d == this.f86468d;
    }

    public int f() {
        d dVar = this.f86467c;
        if (dVar == d.f86482e) {
            return this.f86466b;
        }
        if (dVar == d.f86479b) {
            return this.f86466b + 5;
        }
        if (dVar == d.f86480c) {
            return this.f86466b + 5;
        }
        if (dVar == d.f86481d) {
            return this.f86466b + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public d g() {
        return this.f86467c;
    }

    public int hashCode() {
        return Objects.hash(u.class, Integer.valueOf(this.f86465a), Integer.valueOf(this.f86466b), this.f86467c, this.f86468d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HMAC Parameters (variant: ");
        sb2.append(this.f86467c);
        sb2.append(", hashType: ");
        sb2.append(this.f86468d);
        sb2.append(", ");
        sb2.append(this.f86466b);
        sb2.append("-byte tags, and ");
        return android.support.v4.media.b.a(sb2, this.f86465a, "-byte key)");
    }
}