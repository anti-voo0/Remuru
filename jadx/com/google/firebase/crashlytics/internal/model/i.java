package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: classes5.dex */
final class i extends g0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f89005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f89006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f89007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g0.f.a f89008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g0.f.AbstractC0956f f89009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g0.f.e f89010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g0.f.c f89011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<g0.f.d> f89012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f89013l;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    static final class b extends g0.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f89017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f89018e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f89019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private g0.f.a f89020g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private g0.f.AbstractC0956f f89021h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private g0.f.e f89022i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private g0.f.c f89023j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<g0.f.d> f89024k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f89025l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private byte f89026m;

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f a() {
            String str;
            String str2;
            g0.f.a aVar;
            if (this.f89026m == 7 && (str = this.f89014a) != null && (str2 = this.f89015b) != null && (aVar = this.f89020g) != null) {
                return new i(str, str2, this.f89016c, this.f89017d, this.f89018e, this.f89019f, aVar, this.f89021h, this.f89022i, this.f89023j, this.f89024k, this.f89025l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89014a == null) {
                sb2.append(" generator");
            }
            if (this.f89015b == null) {
                sb2.append(" identifier");
            }
            if ((this.f89026m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f89026m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f89020g == null) {
                sb2.append(" app");
            }
            if ((this.f89026m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b b(g0.f.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f89020g = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b c(@q0 String str) {
            this.f89016c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b d(boolean z10) {
            this.f89019f = z10;
            this.f89026m = (byte) (this.f89026m | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b e(g0.f.c cVar) {
            this.f89023j = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b f(Long l10) {
            this.f89018e = l10;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b g(List<g0.f.d> list) {
            this.f89024k = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f89014a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b i(int i10) {
            this.f89025l = i10;
            this.f89026m = (byte) (this.f89026m | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f89015b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b l(g0.f.e eVar) {
            this.f89022i = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b m(long j10) {
            this.f89017d = j10;
            this.f89026m = (byte) (this.f89026m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.b
        public g0.f.b n(g0.f.AbstractC0956f abstractC0956f) {
            this.f89021h = abstractC0956f;
            return this;
        }

        b() {
        }

        private b(g0.f fVar) {
            this.f89014a = fVar.g();
            this.f89015b = fVar.i();
            this.f89016c = fVar.c();
            this.f89017d = fVar.l();
            this.f89018e = fVar.e();
            this.f89019f = fVar.n();
            this.f89020g = fVar.b();
            this.f89021h = fVar.m();
            this.f89022i = fVar.k();
            this.f89023j = fVar.d();
            this.f89024k = fVar.f();
            this.f89025l = fVar.h();
            this.f89026m = (byte) 7;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @o0
    public g0.f.a b() {
        return this.f89008g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public String c() {
        return this.f89004c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public g0.f.c d() {
        return this.f89011j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public Long e() {
        return this.f89006e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f)) {
            return false;
        }
        g0.f fVar = (g0.f) obj;
        if (!this.f89002a.equals(fVar.g()) || !this.f89003b.equals(fVar.i())) {
            return false;
        }
        String str = this.f89004c;
        if (str == null) {
            if (fVar.c() != null) {
                return false;
            }
        } else if (!str.equals(fVar.c())) {
            return false;
        }
        if (this.f89005d != fVar.l()) {
            return false;
        }
        Long l10 = this.f89006e;
        if (l10 == null) {
            if (fVar.e() != null) {
                return false;
            }
        } else if (!l10.equals(fVar.e())) {
            return false;
        }
        if (this.f89007f != fVar.n() || !this.f89008g.equals(fVar.b())) {
            return false;
        }
        g0.f.AbstractC0956f abstractC0956f = this.f89009h;
        if (abstractC0956f == null) {
            if (fVar.m() != null) {
                return false;
            }
        } else if (!abstractC0956f.equals(fVar.m())) {
            return false;
        }
        g0.f.e eVar = this.f89010i;
        if (eVar == null) {
            if (fVar.k() != null) {
                return false;
            }
        } else if (!eVar.equals(fVar.k())) {
            return false;
        }
        g0.f.c cVar = this.f89011j;
        if (cVar == null) {
            if (fVar.d() != null) {
                return false;
            }
        } else if (!cVar.equals(fVar.d())) {
            return false;
        }
        List<g0.f.d> list = this.f89012k;
        if (list == null) {
            if (fVar.f() != null) {
                return false;
            }
        } else if (!list.equals(fVar.f())) {
            return false;
        }
        return this.f89013l == fVar.h();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public List<g0.f.d> f() {
        return this.f89012k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @o0
    public String g() {
        return this.f89002a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    public int h() {
        return this.f89013l;
    }

    public int hashCode() {
        int iHashCode = (((this.f89002a.hashCode() ^ 1000003) * 1000003) ^ this.f89003b.hashCode()) * 1000003;
        String str = this.f89004c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f89005d;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Long l10 = this.f89006e;
        int iHashCode3 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f89007f ? 1231 : 1237)) * 1000003) ^ this.f89008g.hashCode()) * 1000003;
        g0.f.AbstractC0956f abstractC0956f = this.f89009h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0956f == null ? 0 : abstractC0956f.hashCode())) * 1000003;
        g0.f.e eVar = this.f89010i;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        g0.f.c cVar = this.f89011j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List<g0.f.d> list = this.f89012k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f89013l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @o0
    @a.b
    public String i() {
        return this.f89003b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public g0.f.e k() {
        return this.f89010i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    public long l() {
        return this.f89005d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    @q0
    public g0.f.AbstractC0956f m() {
        return this.f89009h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    public boolean n() {
        return this.f89007f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f
    public g0.f.b o() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f89002a);
        sb2.append(", identifier=");
        sb2.append(this.f89003b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f89004c);
        sb2.append(", startedAt=");
        sb2.append(this.f89005d);
        sb2.append(", endedAt=");
        sb2.append(this.f89006e);
        sb2.append(", crashed=");
        sb2.append(this.f89007f);
        sb2.append(", app=");
        sb2.append(this.f89008g);
        sb2.append(", user=");
        sb2.append(this.f89009h);
        sb2.append(", os=");
        sb2.append(this.f89010i);
        sb2.append(", device=");
        sb2.append(this.f89011j);
        sb2.append(", events=");
        sb2.append(this.f89012k);
        sb2.append(", generatorType=");
        return android.support.v4.media.b.a(sb2, this.f89013l, "}");
    }

    private i(String str, String str2, @q0 String str3, long j10, @q0 Long l10, boolean z10, g0.f.a aVar, @q0 g0.f.AbstractC0956f abstractC0956f, @q0 g0.f.e eVar, @q0 g0.f.c cVar, @q0 List<g0.f.d> list, int i10) {
        this.f89002a = str;
        this.f89003b = str2;
        this.f89004c = str3;
        this.f89005d = j10;
        this.f89006e = l10;
        this.f89007f = z10;
        this.f89008g = aVar;
        this.f89009h = abstractC0956f;
        this.f89010i = eVar;
        this.f89011j = cVar;
        this.f89012k = list;
        this.f89013l = i10;
    }
}