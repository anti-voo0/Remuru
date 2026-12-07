package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: classes5.dex */
final class n extends g0.f.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0.f.d.a.b f89075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<g0.d> f89076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<g0.d> f89077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f89078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g0.f.d.a.c f89079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<g0.f.d.a.c> f89080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f89081g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends g0.f.d.a.AbstractC0943a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g0.f.d.a.b f89082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<g0.d> f89083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<g0.d> f89084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f89085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g0.f.d.a.c f89086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<g0.f.d.a.c> f89087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89088g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private byte f89089h;

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a a() {
            g0.f.d.a.b bVar;
            if (this.f89089h == 1 && (bVar = this.f89082a) != null) {
                return new n(bVar, this.f89083b, this.f89084c, this.f89085d, this.f89086e, this.f89087f, this.f89088g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89082a == null) {
                sb2.append(" execution");
            }
            if ((1 & this.f89089h) == 0) {
                sb2.append(" uiOrientation");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a b(@q0 List<g0.f.d.a.c> list) {
            this.f89087f = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a c(@q0 Boolean bool) {
            this.f89085d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a d(@q0 g0.f.d.a.c cVar) {
            this.f89086e = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a e(List<g0.d> list) {
            this.f89083b = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a f(g0.f.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f89082a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a g(List<g0.d> list) {
            this.f89084c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.AbstractC0943a
        public g0.f.d.a.AbstractC0943a h(int i10) {
            this.f89088g = i10;
            this.f89089h = (byte) (this.f89089h | 1);
            return this;
        }

        b() {
        }

        private b(g0.f.d.a aVar) {
            this.f89082a = aVar.f();
            this.f89083b = aVar.e();
            this.f89084c = aVar.g();
            this.f89085d = aVar.c();
            this.f89086e = aVar.d();
            this.f89087f = aVar.b();
            this.f89088g = aVar.h();
            this.f89089h = (byte) 1;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @q0
    public List<g0.f.d.a.c> b() {
        return this.f89080f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @q0
    public Boolean c() {
        return this.f89078d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @q0
    public g0.f.d.a.c d() {
        return this.f89079e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @q0
    public List<g0.d> e() {
        return this.f89076b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a)) {
            return false;
        }
        g0.f.d.a aVar = (g0.f.d.a) obj;
        if (!this.f89075a.equals(aVar.f())) {
            return false;
        }
        List<g0.d> list = this.f89076b;
        if (list == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!list.equals(aVar.e())) {
            return false;
        }
        List<g0.d> list2 = this.f89077c;
        if (list2 == null) {
            if (aVar.g() != null) {
                return false;
            }
        } else if (!list2.equals(aVar.g())) {
            return false;
        }
        Boolean bool = this.f89078d;
        if (bool == null) {
            if (aVar.c() != null) {
                return false;
            }
        } else if (!bool.equals(aVar.c())) {
            return false;
        }
        g0.f.d.a.c cVar = this.f89079e;
        if (cVar == null) {
            if (aVar.d() != null) {
                return false;
            }
        } else if (!cVar.equals(aVar.d())) {
            return false;
        }
        List<g0.f.d.a.c> list3 = this.f89080f;
        if (list3 == null) {
            if (aVar.b() != null) {
                return false;
            }
        } else if (!list3.equals(aVar.b())) {
            return false;
        }
        return this.f89081g == aVar.h();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @o0
    public g0.f.d.a.b f() {
        return this.f89075a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    @q0
    public List<g0.d> g() {
        return this.f89077c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    public int h() {
        return this.f89081g;
    }

    public int hashCode() {
        int iHashCode = (this.f89075a.hashCode() ^ 1000003) * 1000003;
        List<g0.d> list = this.f89076b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<g0.d> list2 = this.f89077c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f89078d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        g0.f.d.a.c cVar = this.f89079e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<g0.f.d.a.c> list3 = this.f89080f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f89081g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a
    public g0.f.d.a.AbstractC0943a i() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f89075a);
        sb2.append(", customAttributes=");
        sb2.append(this.f89076b);
        sb2.append(", internalKeys=");
        sb2.append(this.f89077c);
        sb2.append(", background=");
        sb2.append(this.f89078d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f89079e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f89080f);
        sb2.append(", uiOrientation=");
        return android.support.v4.media.b.a(sb2, this.f89081g, "}");
    }

    private n(g0.f.d.a.b bVar, @q0 List<g0.d> list, @q0 List<g0.d> list2, @q0 Boolean bool, @q0 g0.f.d.a.c cVar, @q0 List<g0.f.d.a.c> list3, int i10) {
        this.f89075a = bVar;
        this.f89076b = list;
        this.f89077c = list2;
        this.f89078d = bool;
        this.f89079e = cVar;
        this.f89080f = list3;
        this.f89081g = i10;
    }
}