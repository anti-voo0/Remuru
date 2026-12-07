package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: classes5.dex */
final class q extends g0.f.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<g0.f.d.a.b.e.AbstractC0951b> f89111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0.f.d.a.b.c f89112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89113e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends g0.f.d.a.b.c.AbstractC0947a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<g0.f.d.a.b.e.AbstractC0951b> f89116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.f.d.a.b.c f89117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89119f;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c a() {
            String str;
            List<g0.f.d.a.b.e.AbstractC0951b> list;
            if (this.f89119f == 1 && (str = this.f89114a) != null && (list = this.f89116c) != null) {
                return new q(str, this.f89115b, list, this.f89117d, this.f89118e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89114a == null) {
                sb2.append(" type");
            }
            if (this.f89116c == null) {
                sb2.append(" frames");
            }
            if ((1 & this.f89119f) == 0) {
                sb2.append(" overflowCount");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c.AbstractC0947a b(g0.f.d.a.b.c cVar) {
            this.f89117d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c.AbstractC0947a c(List<g0.f.d.a.b.e.AbstractC0951b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f89116c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c.AbstractC0947a d(int i10) {
            this.f89118e = i10;
            this.f89119f = (byte) (this.f89119f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c.AbstractC0947a e(String str) {
            this.f89115b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c.AbstractC0947a
        public g0.f.d.a.b.c.AbstractC0947a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f89114a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c
    @q0
    public g0.f.d.a.b.c b() {
        return this.f89112d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c
    @o0
    public List<g0.f.d.a.b.e.AbstractC0951b> c() {
        return this.f89111c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c
    public int d() {
        return this.f89113e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c
    @q0
    public String e() {
        return this.f89110b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b.c)) {
            return false;
        }
        g0.f.d.a.b.c cVar = (g0.f.d.a.b.c) obj;
        if (!this.f89109a.equals(cVar.f())) {
            return false;
        }
        String str = this.f89110b;
        if (str == null) {
            if (cVar.e() != null) {
                return false;
            }
        } else if (!str.equals(cVar.e())) {
            return false;
        }
        if (!this.f89111c.equals(cVar.c())) {
            return false;
        }
        g0.f.d.a.b.c cVar2 = this.f89112d;
        if (cVar2 == null) {
            if (cVar.b() != null) {
                return false;
            }
        } else if (!cVar2.equals(cVar.b())) {
            return false;
        }
        return this.f89113e == cVar.d();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.c
    @o0
    public String f() {
        return this.f89109a;
    }

    public int hashCode() {
        int iHashCode = (this.f89109a.hashCode() ^ 1000003) * 1000003;
        String str = this.f89110b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f89111c.hashCode()) * 1000003;
        g0.f.d.a.b.c cVar = this.f89112d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f89113e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f89109a);
        sb2.append(", reason=");
        sb2.append(this.f89110b);
        sb2.append(", frames=");
        sb2.append(this.f89111c);
        sb2.append(", causedBy=");
        sb2.append(this.f89112d);
        sb2.append(", overflowCount=");
        return android.support.v4.media.b.a(sb2, this.f89113e, "}");
    }

    private q(String str, @q0 String str2, List<g0.f.d.a.b.e.AbstractC0951b> list, @q0 g0.f.d.a.b.c cVar, int i10) {
        this.f89109a = str;
        this.f89110b = str2;
        this.f89111c = list;
        this.f89112d = cVar;
        this.f89113e = i10;
    }
}