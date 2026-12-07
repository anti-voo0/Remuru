package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: classes5.dex */
final class s extends g0.f.d.a.b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<g0.f.d.a.b.e.AbstractC0951b> f89129c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends g0.f.d.a.b.e.AbstractC0950a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f89131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<g0.f.d.a.b.e.AbstractC0951b> f89132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f89133d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0950a
        public g0.f.d.a.b.e a() {
            String str;
            List<g0.f.d.a.b.e.AbstractC0951b> list;
            if (this.f89133d == 1 && (str = this.f89130a) != null && (list = this.f89132c) != null) {
                return new s(str, this.f89131b, list);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89130a == null) {
                sb2.append(" name");
            }
            if ((1 & this.f89133d) == 0) {
                sb2.append(" importance");
            }
            if (this.f89132c == null) {
                sb2.append(" frames");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0950a
        public g0.f.d.a.b.e.AbstractC0950a b(List<g0.f.d.a.b.e.AbstractC0951b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f89132c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0950a
        public g0.f.d.a.b.e.AbstractC0950a c(int i10) {
            this.f89131b = i10;
            this.f89133d = (byte) (this.f89133d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0950a
        public g0.f.d.a.b.e.AbstractC0950a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89130a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e
    @o0
    public List<g0.f.d.a.b.e.AbstractC0951b> b() {
        return this.f89129c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e
    public int c() {
        return this.f89128b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e
    @o0
    public String d() {
        return this.f89127a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b.e)) {
            return false;
        }
        g0.f.d.a.b.e eVar = (g0.f.d.a.b.e) obj;
        return this.f89127a.equals(eVar.d()) && this.f89128b == eVar.c() && this.f89129c.equals(eVar.b());
    }

    public int hashCode() {
        return ((((this.f89127a.hashCode() ^ 1000003) * 1000003) ^ this.f89128b) * 1000003) ^ this.f89129c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Thread{name=");
        sb2.append(this.f89127a);
        sb2.append(", importance=");
        sb2.append(this.f89128b);
        sb2.append(", frames=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f89129c, "}");
    }

    private s(String str, int i10, List<g0.f.d.a.b.e.AbstractC0951b> list) {
        this.f89127a = str;
        this.f89128b = i10;
        this.f89129c = list;
    }
}