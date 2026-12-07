package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f88913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f88914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f88915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f88916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f88917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f88918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g0.f f88919k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g0.e f88920l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g0.a f88921m;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    static final class C0938b extends g0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f88922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f88925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f88926e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f88927f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f88928g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f88929h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f88930i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g0.f f88931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private g0.e f88932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private g0.a f88933l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f88934m;

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0 a() {
            if (this.f88934m == 1 && this.f88922a != null && this.f88923b != null && this.f88925d != null && this.f88929h != null && this.f88930i != null) {
                return new b(this.f88922a, this.f88923b, this.f88924c, this.f88925d, this.f88926e, this.f88927f, this.f88928g, this.f88929h, this.f88930i, this.f88931j, this.f88932k, this.f88933l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f88922a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f88923b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f88934m) == 0) {
                sb2.append(" platform");
            }
            if (this.f88925d == null) {
                sb2.append(" installationUuid");
            }
            if (this.f88929h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f88930i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c b(g0.a aVar) {
            this.f88933l = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c c(@q0 String str) {
            this.f88928g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f88929h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f88930i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c f(@q0 String str) {
            this.f88927f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c g(@q0 String str) {
            this.f88926e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f88923b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f88925d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c j(g0.e eVar) {
            this.f88932k = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c k(int i10) {
            this.f88924c = i10;
            this.f88934m = (byte) (this.f88934m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f88922a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.c
        public g0.c m(g0.f fVar) {
            this.f88931j = fVar;
            return this;
        }

        C0938b() {
        }

        private C0938b(g0 g0Var) {
            this.f88922a = g0Var.m();
            this.f88923b = g0Var.i();
            this.f88924c = g0Var.l();
            this.f88925d = g0Var.j();
            this.f88926e = g0Var.h();
            this.f88927f = g0Var.g();
            this.f88928g = g0Var.d();
            this.f88929h = g0Var.e();
            this.f88930i = g0Var.f();
            this.f88931j = g0Var.n();
            this.f88932k = g0Var.k();
            this.f88933l = g0Var.c();
            this.f88934m = (byte) 1;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public g0.a c() {
        return this.f88921m;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public String d() {
        return this.f88916h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @o0
    public String e() {
        return this.f88917i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (!this.f88910b.equals(g0Var.m()) || !this.f88911c.equals(g0Var.i()) || this.f88912d != g0Var.l() || !this.f88913e.equals(g0Var.j())) {
            return false;
        }
        String str = this.f88914f;
        if (str == null) {
            if (g0Var.h() != null) {
                return false;
            }
        } else if (!str.equals(g0Var.h())) {
            return false;
        }
        String str2 = this.f88915g;
        if (str2 == null) {
            if (g0Var.g() != null) {
                return false;
            }
        } else if (!str2.equals(g0Var.g())) {
            return false;
        }
        String str3 = this.f88916h;
        if (str3 == null) {
            if (g0Var.d() != null) {
                return false;
            }
        } else if (!str3.equals(g0Var.d())) {
            return false;
        }
        if (!this.f88917i.equals(g0Var.e()) || !this.f88918j.equals(g0Var.f())) {
            return false;
        }
        g0.f fVar = this.f88919k;
        if (fVar == null) {
            if (g0Var.n() != null) {
                return false;
            }
        } else if (!fVar.equals(g0Var.n())) {
            return false;
        }
        g0.e eVar = this.f88920l;
        if (eVar == null) {
            if (g0Var.k() != null) {
                return false;
            }
        } else if (!eVar.equals(g0Var.k())) {
            return false;
        }
        g0.a aVar = this.f88921m;
        return aVar == null ? g0Var.c() == null : aVar.equals(g0Var.c());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @o0
    public String f() {
        return this.f88918j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public String g() {
        return this.f88915g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public String h() {
        return this.f88914f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f88910b.hashCode() ^ 1000003) * 1000003) ^ this.f88911c.hashCode()) * 1000003) ^ this.f88912d) * 1000003) ^ this.f88913e.hashCode()) * 1000003;
        String str = this.f88914f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f88915g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f88916h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f88917i.hashCode()) * 1000003) ^ this.f88918j.hashCode()) * 1000003;
        g0.f fVar = this.f88919k;
        int iHashCode5 = (iHashCode4 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        g0.e eVar = this.f88920l;
        int iHashCode6 = (iHashCode5 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        g0.a aVar = this.f88921m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @o0
    public String i() {
        return this.f88911c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @o0
    public String j() {
        return this.f88913e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public g0.e k() {
        return this.f88920l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    public int l() {
        return this.f88912d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @o0
    public String m() {
        return this.f88910b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    @q0
    public g0.f n() {
        return this.f88919k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0
    protected g0.c p() {
        return new C0938b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f88910b + ", gmpAppId=" + this.f88911c + ", platform=" + this.f88912d + ", installationUuid=" + this.f88913e + ", firebaseInstallationId=" + this.f88914f + ", firebaseAuthenticationToken=" + this.f88915g + ", appQualitySessionId=" + this.f88916h + ", buildVersion=" + this.f88917i + ", displayVersion=" + this.f88918j + ", session=" + this.f88919k + ", ndkPayload=" + this.f88920l + ", appExitInfo=" + this.f88921m + "}";
    }

    private b(String str, String str2, int i10, String str3, @q0 String str4, @q0 String str5, @q0 String str6, String str7, String str8, @q0 g0.f fVar, @q0 g0.e eVar, @q0 g0.a aVar) {
        this.f88910b = str;
        this.f88911c = str2;
        this.f88912d = i10;
        this.f88913e = str3;
        this.f88914f = str4;
        this.f88915g = str5;
        this.f88916h = str6;
        this.f88917i = str7;
        this.f88918j = str8;
        this.f88919k = fVar;
        this.f88920l = eVar;
        this.f88921m = aVar;
    }
}