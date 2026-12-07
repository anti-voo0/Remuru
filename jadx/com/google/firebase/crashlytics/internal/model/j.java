package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: classes5.dex */
final class j extends g0.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0.f.a.b f89030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f89031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f89032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f89033g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    static final class b extends g0.f.a.AbstractC0941a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.f.a.b f89037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f89038e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f89039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f89040g;

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a a() {
            String str;
            String str2 = this.f89034a;
            if (str2 != null && (str = this.f89035b) != null) {
                return new j(str2, str, this.f89036c, this.f89037d, this.f89038e, this.f89039f, this.f89040g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89034a == null) {
                sb2.append(" identifier");
            }
            if (this.f89035b == null) {
                sb2.append(" version");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a b(@q0 String str) {
            this.f89039f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a c(@q0 String str) {
            this.f89040g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a d(String str) {
            this.f89036c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f89034a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a f(String str) {
            this.f89038e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a g(g0.f.a.b bVar) {
            this.f89037d = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.a.AbstractC0941a
        public g0.f.a.AbstractC0941a h(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f89035b = str;
            return this;
        }

        b() {
        }

        private b(g0.f.a aVar) {
            this.f89034a = aVar.e();
            this.f89035b = aVar.h();
            this.f89036c = aVar.d();
            this.f89037d = aVar.g();
            this.f89038e = aVar.f();
            this.f89039f = aVar.b();
            this.f89040g = aVar.c();
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @q0
    public String b() {
        return this.f89032f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @q0
    public String c() {
        return this.f89033g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @q0
    public String d() {
        return this.f89029c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @o0
    public String e() {
        return this.f89027a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.a)) {
            return false;
        }
        g0.f.a aVar = (g0.f.a) obj;
        if (!this.f89027a.equals(aVar.e()) || !this.f89028b.equals(aVar.h())) {
            return false;
        }
        String str = this.f89029c;
        if (str == null) {
            if (aVar.d() != null) {
                return false;
            }
        } else if (!str.equals(aVar.d())) {
            return false;
        }
        g0.f.a.b bVar = this.f89030d;
        if (bVar == null) {
            if (aVar.g() != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.g())) {
            return false;
        }
        String str2 = this.f89031e;
        if (str2 == null) {
            if (aVar.f() != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f())) {
            return false;
        }
        String str3 = this.f89032f;
        if (str3 == null) {
            if (aVar.b() != null) {
                return false;
            }
        } else if (!str3.equals(aVar.b())) {
            return false;
        }
        String str4 = this.f89033g;
        return str4 == null ? aVar.c() == null : str4.equals(aVar.c());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @q0
    public String f() {
        return this.f89031e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @q0
    public g0.f.a.b g() {
        return this.f89030d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    @o0
    public String h() {
        return this.f89028b;
    }

    public int hashCode() {
        int iHashCode = (((this.f89027a.hashCode() ^ 1000003) * 1000003) ^ this.f89028b.hashCode()) * 1000003;
        String str = this.f89029c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        g0.f.a.b bVar = this.f89030d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f89031e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f89032f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f89033g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.a
    protected g0.f.a.AbstractC0941a i() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f89027a);
        sb2.append(", version=");
        sb2.append(this.f89028b);
        sb2.append(", displayVersion=");
        sb2.append(this.f89029c);
        sb2.append(", organization=");
        sb2.append(this.f89030d);
        sb2.append(", installationUuid=");
        sb2.append(this.f89031e);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f89032f);
        sb2.append(", developmentPlatformVersion=");
        return android.support.v4.media.c.a(sb2, this.f89033g, "}");
    }

    private j(String str, String str2, @q0 String str3, @q0 g0.f.a.b bVar, @q0 String str4, @q0 String str5, @q0 String str6) {
        this.f89027a = str;
        this.f89028b = str2;
        this.f89029c = str3;
        this.f89030d = bVar;
        this.f89031e = str4;
        this.f89032f = str5;
        this.f89033g = str6;
    }
}