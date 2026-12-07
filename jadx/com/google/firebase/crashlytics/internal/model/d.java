package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* JADX INFO: loaded from: classes5.dex */
final class d extends g0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f88940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f88944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f88945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f88946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f88947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<g0.a.AbstractC0939a> f88948i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    static final class b extends g0.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f88949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f88953e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f88954f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f88955g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f88956h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<g0.a.AbstractC0939a> f88957i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f88958j;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a a() {
            String str;
            if (this.f88958j == 63 && (str = this.f88950b) != null) {
                return new d(this.f88949a, str, this.f88951c, this.f88952d, this.f88953e, this.f88954f, this.f88955g, this.f88956h, this.f88957i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f88958j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f88950b == null) {
                sb2.append(" processName");
            }
            if ((this.f88958j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f88958j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f88958j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f88958j & com.google.common.base.c.f81827r) == 0) {
                sb2.append(" rss");
            }
            if ((this.f88958j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b b(@q0 List<g0.a.AbstractC0939a> list) {
            this.f88957i = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b c(int i10) {
            this.f88952d = i10;
            this.f88958j = (byte) (this.f88958j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b d(int i10) {
            this.f88949a = i10;
            this.f88958j = (byte) (this.f88958j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f88950b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b f(long j10) {
            this.f88953e = j10;
            this.f88958j = (byte) (this.f88958j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b g(int i10) {
            this.f88951c = i10;
            this.f88958j = (byte) (this.f88958j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b h(long j10) {
            this.f88954f = j10;
            this.f88958j = (byte) (this.f88958j | com.google.common.base.c.f81827r);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b i(long j10) {
            this.f88955g = j10;
            this.f88958j = (byte) (this.f88958j | 32);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.a.b
        public g0.a.b j(@q0 String str) {
            this.f88956h = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @q0
    public List<g0.a.AbstractC0939a> b() {
        return this.f88948i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public int c() {
        return this.f88943d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public int d() {
        return this.f88940a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public String e() {
        return this.f88941b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.a)) {
            return false;
        }
        g0.a aVar = (g0.a) obj;
        if (this.f88940a != aVar.d() || !this.f88941b.equals(aVar.e()) || this.f88942c != aVar.g() || this.f88943d != aVar.c() || this.f88944e != aVar.f() || this.f88945f != aVar.h() || this.f88946g != aVar.i()) {
            return false;
        }
        String str = this.f88947h;
        if (str == null) {
            if (aVar.j() != null) {
                return false;
            }
        } else if (!str.equals(aVar.j())) {
            return false;
        }
        List<g0.a.AbstractC0939a> list = this.f88948i;
        return list == null ? aVar.b() == null : list.equals(aVar.b());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public long f() {
        return this.f88944e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public int g() {
        return this.f88942c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public long h() {
        return this.f88945f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f88940a ^ 1000003) * 1000003) ^ this.f88941b.hashCode()) * 1000003) ^ this.f88942c) * 1000003) ^ this.f88943d) * 1000003;
        long j10 = this.f88944e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f88945f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f88946g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f88947h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<g0.a.AbstractC0939a> list = this.f88948i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @o0
    public long i() {
        return this.f88946g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.a
    @q0
    public String j() {
        return this.f88947h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ApplicationExitInfo{pid=");
        sb2.append(this.f88940a);
        sb2.append(", processName=");
        sb2.append(this.f88941b);
        sb2.append(", reasonCode=");
        sb2.append(this.f88942c);
        sb2.append(", importance=");
        sb2.append(this.f88943d);
        sb2.append(", pss=");
        sb2.append(this.f88944e);
        sb2.append(", rss=");
        sb2.append(this.f88945f);
        sb2.append(", timestamp=");
        sb2.append(this.f88946g);
        sb2.append(", traceFile=");
        sb2.append(this.f88947h);
        sb2.append(", buildIdMappingForArch=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f88948i, "}");
    }

    private d(int i10, String str, int i11, int i12, long j10, long j11, long j12, @q0 String str2, @q0 List<g0.a.AbstractC0939a> list) {
        this.f88940a = i10;
        this.f88941b = str;
        this.f88942c = i11;
        this.f88943d = i12;
        this.f88944e = j10;
        this.f88945f = j11;
        this.f88946g = j12;
        this.f88947h = str2;
        this.f88948i = list;
    }
}