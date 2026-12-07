package com.google.crypto.tink.hybrid;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: HpkeParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f85797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f85798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f85799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f85800d;

    /* JADX INFO: compiled from: HpkeParameters.java */
    @y5.j
    public static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f85801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f85802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f85803e;

        static {
            f85801c = new b("AES_128_GCM", 1);
            f85802d = new b("AES_256_GCM", 2);
            f85803e = new b("CHACHA20_POLY1305", 3);
        }

        private b(String name, int value) {
            super(name, value);
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public int a() {
            return this.f85805b;
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: HpkeParameters.java */
    @y5.j
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f85804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f85805b;

        public int a() {
            return this.f85805b;
        }

        public String toString() {
            return String.format("%s(0x%04x)", this.f85804a, Integer.valueOf(this.f85805b));
        }

        private c(String name, int value) {
            this.f85804a = name;
            this.f85805b = value;
        }
    }

    /* JADX INFO: compiled from: HpkeParameters.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f85806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f85807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f85808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g f85809d;

        public l a() throws GeneralSecurityException {
            f fVar = this.f85806a;
            if (fVar == null) {
                throw new GeneralSecurityException("HPKE KEM parameter is not set");
            }
            e eVar = this.f85807b;
            if (eVar == null) {
                throw new GeneralSecurityException("HPKE KDF parameter is not set");
            }
            b bVar = this.f85808c;
            if (bVar == null) {
                throw new GeneralSecurityException("HPKE AEAD parameter is not set");
            }
            g gVar = this.f85809d;
            if (gVar != null) {
                return new l(fVar, eVar, bVar, gVar);
            }
            throw new GeneralSecurityException("HPKE variant is not set");
        }

        @y5.a
        public d b(b aead) {
            this.f85808c = aead;
            return this;
        }

        @y5.a
        public d c(e kdf) {
            this.f85807b = kdf;
            return this;
        }

        @y5.a
        public d d(f kem) {
            this.f85806a = kem;
            return this;
        }

        @y5.a
        public d e(g variant) {
            this.f85809d = variant;
            return this;
        }

        private d() {
            this.f85806a = null;
            this.f85807b = null;
            this.f85808c = null;
            this.f85809d = g.f85819d;
        }
    }

    /* JADX INFO: compiled from: HpkeParameters.java */
    @y5.j
    public static final class e extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f85810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f85811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f85812e;

        static {
            f85810c = new e("HKDF_SHA256", 1);
            f85811d = new e("HKDF_SHA384", 2);
            f85812e = new e("HKDF_SHA512", 3);
        }

        private e(String name, int value) {
            super(name, value);
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public int a() {
            return this.f85805b;
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: HpkeParameters.java */
    @y5.j
    public static final class f extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f85813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f85814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f85815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final f f85816f;

        static {
            f85813c = new f("DHKEM_P256_HKDF_SHA256", 16);
            f85814d = new f("DHKEM_P384_HKDF_SHA384", 17);
            f85815e = new f("DHKEM_P521_HKDF_SHA512", 18);
            f85816f = new f("DHKEM_X25519_HKDF_SHA256", 32);
        }

        private f(String name, int value) {
            super(name, value);
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public int a() {
            return this.f85805b;
        }

        @Override // com.google.crypto.tink.hybrid.l.c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: HpkeParameters.java */
    @y5.j
    public static final class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f85817b = new g("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f85818c = new g("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final g f85819d = new g("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85820a;

        private g(String name) {
            this.f85820a = name;
        }

        public String toString() {
            return this.f85820a;
        }
    }

    public static d b() {
        return new d();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85800d != g.f85819d;
    }

    public b c() {
        return this.f85799c;
    }

    public e d() {
        return this.f85798b;
    }

    public f e() {
        return this.f85797a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof l)) {
            return false;
        }
        l lVar = (l) o10;
        return this.f85797a == lVar.f85797a && this.f85798b == lVar.f85798b && this.f85799c == lVar.f85799c && this.f85800d == lVar.f85800d;
    }

    public g f() {
        return this.f85800d;
    }

    public int hashCode() {
        return Objects.hash(l.class, this.f85797a, this.f85798b, this.f85799c, this.f85800d);
    }

    private l(f kem, e kdf, b aead, g variant) {
        this.f85797a = kem;
        this.f85798b = kdf;
        this.f85799c = aead;
        this.f85800d = variant;
    }
}