package com.google.crypto.tink.signature;

import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;

/* JADX INFO: compiled from: EcdsaParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f87288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f87289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f87290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f87291d;

    /* JADX INFO: compiled from: EcdsaParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f87292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f87293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f87294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f87295d;

        public a a() throws GeneralSecurityException {
            e eVar = this.f87292a;
            if (eVar == null) {
                throw new GeneralSecurityException("signature encoding is not set");
            }
            c cVar = this.f87293b;
            if (cVar == null) {
                throw new GeneralSecurityException("EC curve type is not set");
            }
            d dVar = this.f87294c;
            if (dVar == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            f fVar = this.f87295d;
            if (fVar == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (cVar == c.f87296c && dVar != d.f87301b) {
                throw new GeneralSecurityException("NIST_P256 requires SHA256");
            }
            if (cVar == c.f87297d && dVar != d.f87302c && dVar != d.f87303d) {
                throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
            }
            if (cVar != c.f87298e || dVar == d.f87303d) {
                return new a(eVar, cVar, dVar, fVar);
            }
            throw new GeneralSecurityException("NIST_P521 requires SHA512");
        }

        @y5.a
        public b b(c curveType) {
            this.f87293b = curveType;
            return this;
        }

        @y5.a
        public b c(d hashType) {
            this.f87294c = hashType;
            return this;
        }

        @y5.a
        public b d(e signatureEncoding) {
            this.f87292a = signatureEncoding;
            return this;
        }

        @y5.a
        public b e(f variant) {
            this.f87295d = variant;
            return this;
        }

        private b() {
            this.f87292a = null;
            this.f87293b = null;
            this.f87294c = null;
            this.f87295d = f.f87311e;
        }
    }

    /* JADX INFO: compiled from: EcdsaParameters.java */
    @y5.j
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f87296c = new c("NIST_P256", com.google.crypto.tink.internal.g.f85930a);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f87297d = new c("NIST_P384", com.google.crypto.tink.internal.g.f85931b);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f87298e = new c("NIST_P521", com.google.crypto.tink.internal.g.f85932c);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ECParameterSpec f87300b;

        private c(String name, ECParameterSpec spec) {
            this.f87299a = name;
            this.f87300b = spec;
        }

        public static c a(ECParameterSpec spec) throws GeneralSecurityException {
            c cVar = f87296c;
            if (com.google.crypto.tink.internal.g.j(spec, cVar.f87300b)) {
                return cVar;
            }
            c cVar2 = f87297d;
            if (com.google.crypto.tink.internal.g.j(spec, cVar2.f87300b)) {
                return cVar2;
            }
            c cVar3 = f87298e;
            if (com.google.crypto.tink.internal.g.j(spec, cVar3.f87300b)) {
                return cVar3;
            }
            throw new GeneralSecurityException("unknown ECParameterSpec");
        }

        public ECParameterSpec b() {
            return this.f87300b;
        }

        public String toString() {
            return this.f87299a;
        }
    }

    /* JADX INFO: compiled from: EcdsaParameters.java */
    @y5.j
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f87301b = new d("SHA256");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f87302c = new d("SHA384");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f87303d = new d("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87304a;

        private d(String name) {
            this.f87304a = name;
        }

        public String toString() {
            return this.f87304a;
        }
    }

    /* JADX INFO: compiled from: EcdsaParameters.java */
    @y5.j
    public static final class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f87305b = new e("IEEE_P1363");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f87306c = new e("DER");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87307a;

        private e(String name) {
            this.f87307a = name;
        }

        public String toString() {
            return this.f87307a;
        }
    }

    /* JADX INFO: compiled from: EcdsaParameters.java */
    @y5.j
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f87308b = new f("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f87309c = new f("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f f87310d = new f("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final f f87311e = new f("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f87312a;

        private f(String name) {
            this.f87312a = name;
        }

        public String toString() {
            return this.f87312a;
        }
    }

    private a(e signatureEncoding, c curveType, d hashType, f variant) {
        this.f87288a = signatureEncoding;
        this.f87289b = curveType;
        this.f87290c = hashType;
        this.f87291d = variant;
    }

    public static b b() {
        return new b();
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f87291d != f.f87311e;
    }

    public c c() {
        return this.f87289b;
    }

    public d d() {
        return this.f87290c;
    }

    public e e() {
        return this.f87288a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof a)) {
            return false;
        }
        a aVar = (a) o10;
        return aVar.f87288a == this.f87288a && aVar.f87289b == this.f87289b && aVar.f87290c == this.f87290c && aVar.f87291d == this.f87291d;
    }

    public f f() {
        return this.f87291d;
    }

    public int hashCode() {
        return Objects.hash(a.class, this.f87288a, this.f87289b, this.f87290c, this.f87291d);
    }

    public String toString() {
        return "ECDSA Parameters (variant: " + this.f87291d + ", hashType: " + this.f87290c + ", encoding: " + this.f87288a + ", curve: " + this.f87289b + ")";
    }
}