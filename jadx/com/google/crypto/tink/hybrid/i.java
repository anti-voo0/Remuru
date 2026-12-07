package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.aead.r2;
import com.google.crypto.tink.daead.h;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.o1;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: EciesParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<o1> f85669g = (Set) TinkBugException.a(new h());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f85670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f85671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private final e f85672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f85673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o1 f85674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.h
    private final x5.a f85675f;

    /* JADX INFO: compiled from: EciesParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f85676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f85677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f85678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o1 f85679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f f85680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.h
        private x5.a f85681f;

        public i a() throws GeneralSecurityException {
            c cVar = this.f85676a;
            if (cVar == null) {
                throw new GeneralSecurityException("Elliptic curve type is not set");
            }
            if (this.f85677b == null) {
                throw new GeneralSecurityException("Hash type is not set");
            }
            if (this.f85679d == null) {
                throw new GeneralSecurityException("DEM parameters are not set");
            }
            if (this.f85680e == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            c cVar2 = c.f85685e;
            if (cVar != cVar2 && this.f85678c == null) {
                throw new GeneralSecurityException("Point format is not set");
            }
            if (cVar != cVar2 || this.f85678c == null) {
                return new i(this.f85676a, this.f85677b, this.f85678c, this.f85679d, this.f85680e, this.f85681f);
            }
            throw new GeneralSecurityException("For Curve25519 point format must not be set");
        }

        @y5.a
        public b b(c curveType) {
            this.f85676a = curveType;
            return this;
        }

        @y5.a
        public b c(o1 demParameters) throws GeneralSecurityException {
            if (i.f85669g.contains(demParameters)) {
                this.f85679d = demParameters;
                return this;
            }
            throw new GeneralSecurityException("Invalid DEM parameters " + demParameters + "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported.");
        }

        @y5.a
        public b d(d hashType) {
            this.f85677b = hashType;
            return this;
        }

        @y5.a
        public b e(e pointFormat) {
            this.f85678c = pointFormat;
            return this;
        }

        @y5.a
        public b f(x5.a salt) {
            if (salt.c() == 0) {
                this.f85681f = null;
                return this;
            }
            this.f85681f = salt;
            return this;
        }

        @y5.a
        public b g(f variant) {
            this.f85680e = variant;
            return this;
        }

        private b() {
            this.f85676a = null;
            this.f85677b = null;
            this.f85678c = null;
            this.f85679d = null;
            this.f85680e = f.f85699d;
            this.f85681f = null;
        }
    }

    /* JADX INFO: compiled from: EciesParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f85682b = new c("NIST_P256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f85683c = new c("NIST_P384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f85684d = new c("NIST_P521");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f85685e = new c("X25519");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85686a;

        private c(String name) {
            this.f85686a = name;
        }

        public String toString() {
            return this.f85686a;
        }
    }

    /* JADX INFO: compiled from: EciesParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f85687b = new d("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f85688c = new d("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f85689d = new d("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f85690e = new d("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f85691f = new d("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85692a;

        private d(String name) {
            this.f85692a = name;
        }

        public String toString() {
            return this.f85692a;
        }
    }

    /* JADX INFO: compiled from: EciesParameters.java */
    @y5.j
    public static final class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f85693b = new e("COMPRESSED");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f85694c = new e("UNCOMPRESSED");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f85695d = new e("LEGACY_UNCOMPRESSED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85696a;

        private e(String name) {
            this.f85696a = name;
        }

        public String toString() {
            return this.f85696a;
        }
    }

    /* JADX INFO: compiled from: EciesParameters.java */
    @y5.j
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f85697b = new f("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f85698c = new f("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f85699d = new f("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85700a;

        private f(String name) {
            this.f85700a = name;
        }

        public String toString() {
            return this.f85700a;
        }
    }

    private i(c curveType, d hashType, @tb.h e pointFormat, o1 demParameters, f variant, x5.a salt) {
        this.f85670a = curveType;
        this.f85671b = hashType;
        this.f85672c = pointFormat;
        this.f85674e = demParameters;
        this.f85673d = variant;
        this.f85675f = salt;
    }

    public static b d() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<o1> k() throws GeneralSecurityException {
        HashSet hashSet = new HashSet();
        i0.b bVarB = com.google.crypto.tink.aead.i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        i0.c cVar = i0.c.f85291d;
        bVarB.e(cVar);
        hashSet.add(bVarB.a());
        i0.b bVarB2 = com.google.crypto.tink.aead.i0.b();
        bVarB2.b(12);
        bVarB2.c(32);
        bVarB2.d(16);
        bVarB2.e(cVar);
        hashSet.add(bVarB2.a());
        r.b bVarB3 = com.google.crypto.tink.aead.r.b();
        bVarB3.b(16);
        bVarB3.d(32);
        bVarB3.f(16);
        bVarB3.e(16);
        r.c cVar2 = r.c.f85494d;
        bVarB3.c(cVar2);
        r.d dVar = r.d.f85500d;
        bVarB3.g(dVar);
        hashSet.add(bVarB3.a());
        r.b bVarB4 = com.google.crypto.tink.aead.r.b();
        bVarB4.b(32);
        bVarB4.d(32);
        bVarB4.f(32);
        bVarB4.e(16);
        bVarB4.c(cVar2);
        bVarB4.g(dVar);
        hashSet.add(bVarB4.a());
        hashSet.add(r2.b());
        h.b bVarB5 = com.google.crypto.tink.daead.h.b();
        bVarB5.b(64);
        bVarB5.c(h.c.f85596d);
        hashSet.add(bVarB5.a());
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f85673d != f.f85699d;
    }

    public c e() {
        return this.f85670a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof i)) {
            return false;
        }
        i iVar = (i) o10;
        return Objects.equals(iVar.f85670a, this.f85670a) && Objects.equals(iVar.f85671b, this.f85671b) && Objects.equals(iVar.f85672c, this.f85672c) && Objects.equals(iVar.f85674e, this.f85674e) && Objects.equals(iVar.f85673d, this.f85673d) && Objects.equals(iVar.f85675f, this.f85675f);
    }

    public o1 f() {
        return this.f85674e;
    }

    public d g() {
        return this.f85671b;
    }

    @tb.h
    public e h() {
        return this.f85672c;
    }

    public int hashCode() {
        return Objects.hash(i.class, this.f85670a, this.f85671b, this.f85672c, this.f85674e, this.f85673d, this.f85675f);
    }

    @tb.h
    public x5.a i() {
        return this.f85675f;
    }

    public f j() {
        return this.f85673d;
    }

    public String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.f85670a, this.f85671b, this.f85672c, this.f85674e, this.f85673d, this.f85675f);
    }
}