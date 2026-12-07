package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.r;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes3.dex */
final class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f77474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f77475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.f<?> f77476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.k<?, byte[]> f77477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.e f77478e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f77479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f77480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.datatransport.f<?> f77481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.datatransport.k<?, byte[]> f77482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.datatransport.e f77483e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.r.a
        public r a() {
            String strA = this.f77479a == null ? " transportContext" : "";
            if (this.f77480b == null) {
                strA = androidx.camera.core.k.a(strA, " transportName");
            }
            if (this.f77481c == null) {
                strA = androidx.camera.core.k.a(strA, " event");
            }
            if (this.f77482d == null) {
                strA = androidx.camera.core.k.a(strA, " transformer");
            }
            if (this.f77483e == null) {
                strA = androidx.camera.core.k.a(strA, " encoding");
            }
            if (strA.isEmpty()) {
                return new d(this.f77479a, this.f77480b, this.f77481c, this.f77482d, this.f77483e);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.runtime.r.a
        r.a b(com.google.android.datatransport.e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f77483e = eVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.r.a
        r.a c(com.google.android.datatransport.f<?> fVar) {
            if (fVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f77481c = fVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.r.a
        r.a e(com.google.android.datatransport.k<?, byte[]> kVar) {
            if (kVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f77482d = kVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.r.a
        public r.a f(s sVar) {
            if (sVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f77479a = sVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.r.a
        public r.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f77480b = str;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.r
    public com.google.android.datatransport.e b() {
        return this.f77478e;
    }

    @Override // com.google.android.datatransport.runtime.r
    com.google.android.datatransport.f<?> c() {
        return this.f77476c;
    }

    @Override // com.google.android.datatransport.runtime.r
    com.google.android.datatransport.k<?, byte[]> e() {
        return this.f77477d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f77474a.equals(rVar.f()) && this.f77475b.equals(rVar.g()) && this.f77476c.equals(rVar.c()) && this.f77477d.equals(rVar.e()) && this.f77478e.equals(rVar.b());
    }

    @Override // com.google.android.datatransport.runtime.r
    public s f() {
        return this.f77474a;
    }

    @Override // com.google.android.datatransport.runtime.r
    public String g() {
        return this.f77475b;
    }

    public int hashCode() {
        return ((((((((this.f77474a.hashCode() ^ 1000003) * 1000003) ^ this.f77475b.hashCode()) * 1000003) ^ this.f77476c.hashCode()) * 1000003) ^ this.f77477d.hashCode()) * 1000003) ^ this.f77478e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f77474a + ", transportName=" + this.f77475b + ", event=" + this.f77476c + ", transformer=" + this.f77477d + ", encoding=" + this.f77478e + "}";
    }

    private d(s sVar, String str, com.google.android.datatransport.f<?> fVar, com.google.android.datatransport.k<?, byte[]> kVar, com.google.android.datatransport.e eVar) {
        this.f77474a = sVar;
        this.f77475b = str;
        this.f77476c = fVar;
        this.f77477d = kVar;
        this.f77478e = eVar;
    }
}