package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: classes5.dex */
final class o extends g0.f.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g0.f.d.a.b.e> f89090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0.f.d.a.b.c f89091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0.a f89092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0.f.d.a.b.AbstractC0948d f89093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<g0.f.d.a.b.AbstractC0944a> f89094e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends g0.f.d.a.b.AbstractC0946b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<g0.f.d.a.b.e> f89095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g0.f.d.a.b.c f89096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g0.a f89097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.f.d.a.b.AbstractC0948d f89098d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<g0.f.d.a.b.AbstractC0944a> f89099e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b a() {
            List<g0.f.d.a.b.AbstractC0944a> list;
            g0.f.d.a.b.AbstractC0948d abstractC0948d = this.f89098d;
            if (abstractC0948d != null && (list = this.f89099e) != null) {
                return new o(this.f89095a, this.f89096b, this.f89097c, abstractC0948d, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89098d == null) {
                sb2.append(" signal");
            }
            if (this.f89099e == null) {
                sb2.append(" binaries");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b.AbstractC0946b b(g0.a aVar) {
            this.f89097c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b.AbstractC0946b c(List<g0.f.d.a.b.AbstractC0944a> list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f89099e = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b.AbstractC0946b d(g0.f.d.a.b.c cVar) {
            this.f89096b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b.AbstractC0946b e(g0.f.d.a.b.AbstractC0948d abstractC0948d) {
            if (abstractC0948d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f89098d = abstractC0948d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0946b
        public g0.f.d.a.b.AbstractC0946b f(List<g0.f.d.a.b.e> list) {
            this.f89095a = list;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b
    @q0
    public g0.a b() {
        return this.f89092c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b
    @o0
    public List<g0.f.d.a.b.AbstractC0944a> c() {
        return this.f89094e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b
    @q0
    public g0.f.d.a.b.c d() {
        return this.f89091b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b
    @o0
    public g0.f.d.a.b.AbstractC0948d e() {
        return this.f89093d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b)) {
            return false;
        }
        g0.f.d.a.b bVar = (g0.f.d.a.b) obj;
        List<g0.f.d.a.b.e> list = this.f89090a;
        if (list == null) {
            if (bVar.f() != null) {
                return false;
            }
        } else if (!list.equals(bVar.f())) {
            return false;
        }
        g0.f.d.a.b.c cVar = this.f89091b;
        if (cVar == null) {
            if (bVar.d() != null) {
                return false;
            }
        } else if (!cVar.equals(bVar.d())) {
            return false;
        }
        g0.a aVar = this.f89092c;
        if (aVar == null) {
            if (bVar.b() != null) {
                return false;
            }
        } else if (!aVar.equals(bVar.b())) {
            return false;
        }
        return this.f89093d.equals(bVar.e()) && this.f89094e.equals(bVar.c());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b
    @q0
    public List<g0.f.d.a.b.e> f() {
        return this.f89090a;
    }

    public int hashCode() {
        List<g0.f.d.a.b.e> list = this.f89090a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        g0.f.d.a.b.c cVar = this.f89091b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        g0.a aVar = this.f89092c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f89093d.hashCode()) * 1000003) ^ this.f89094e.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Execution{threads=");
        sb2.append(this.f89090a);
        sb2.append(", exception=");
        sb2.append(this.f89091b);
        sb2.append(", appExitInfo=");
        sb2.append(this.f89092c);
        sb2.append(", signal=");
        sb2.append(this.f89093d);
        sb2.append(", binaries=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f89094e, "}");
    }

    private o(@q0 List<g0.f.d.a.b.e> list, @q0 g0.f.d.a.b.c cVar, @q0 g0.a aVar, g0.f.d.a.b.AbstractC0948d abstractC0948d, List<g0.f.d.a.b.AbstractC0944a> list2) {
        this.f89090a = list;
        this.f89091b = cVar;
        this.f89092c = aVar;
        this.f89093d = abstractC0948d;
        this.f89094e = list2;
    }
}