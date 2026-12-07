package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.t;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes3.dex */
final class j extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f77363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f77364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f77365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f77366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f77367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f77368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f77369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f77370i;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f77371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f77372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f77373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f77374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f77375e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f77376f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Long f77377g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private w f77378h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private q f77379i;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t a() {
            String strA = this.f77371a == null ? " eventTimeMs" : "";
            if (this.f77374d == null) {
                strA = androidx.camera.core.k.a(strA, " eventUptimeMs");
            }
            if (this.f77377g == null) {
                strA = androidx.camera.core.k.a(strA, " timezoneOffsetSeconds");
            }
            if (strA.isEmpty()) {
                return new j(this.f77371a.longValue(), this.f77372b, this.f77373c, this.f77374d.longValue(), this.f77375e, this.f77376f, this.f77377g.longValue(), this.f77378h, this.f77379i);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a b(@q0 p pVar) {
            this.f77373c = pVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a c(@q0 Integer num) {
            this.f77372b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a d(long j10) {
            this.f77371a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a e(long j10) {
            this.f77374d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a f(@q0 q qVar) {
            this.f77379i = qVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a g(@q0 w wVar) {
            this.f77378h = wVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        t.a h(@q0 byte[] bArr) {
            this.f77375e = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        t.a i(@q0 String str) {
            this.f77376f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.t.a
        public t.a j(long j10) {
            this.f77377g = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public p b() {
        return this.f77364c;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public Integer c() {
        return this.f77363b;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    public long d() {
        return this.f77362a;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    public long e() {
        return this.f77365d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f77362a != tVar.d()) {
            return false;
        }
        Integer num = this.f77363b;
        if (num == null) {
            if (tVar.c() != null) {
                return false;
            }
        } else if (!num.equals(tVar.c())) {
            return false;
        }
        p pVar = this.f77364c;
        if (pVar == null) {
            if (tVar.b() != null) {
                return false;
            }
        } else if (!pVar.equals(tVar.b())) {
            return false;
        }
        if (this.f77365d != tVar.e()) {
            return false;
        }
        if (!Arrays.equals(this.f77366e, tVar instanceof j ? ((j) tVar).f77366e : tVar.h())) {
            return false;
        }
        String str = this.f77367f;
        if (str == null) {
            if (tVar.i() != null) {
                return false;
            }
        } else if (!str.equals(tVar.i())) {
            return false;
        }
        if (this.f77368g != tVar.j()) {
            return false;
        }
        w wVar = this.f77369h;
        if (wVar == null) {
            if (tVar.g() != null) {
                return false;
            }
        } else if (!wVar.equals(tVar.g())) {
            return false;
        }
        q qVar = this.f77370i;
        return qVar == null ? tVar.f() == null : qVar.equals(tVar.f());
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public q f() {
        return this.f77370i;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public w g() {
        return this.f77369h;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public byte[] h() {
        return this.f77366e;
    }

    public int hashCode() {
        long j10 = this.f77362a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f77363b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        p pVar = this.f77364c;
        int iHashCode2 = pVar == null ? 0 : pVar.hashCode();
        long j11 = this.f77365d;
        int iHashCode3 = (((((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f77366e)) * 1000003;
        String str = this.f77367f;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        long j12 = this.f77368g;
        int i11 = (((iHashCode3 ^ iHashCode4) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        w wVar = this.f77369h;
        int iHashCode5 = (i11 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        q qVar = this.f77370i;
        return iHashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // com.google.android.datatransport.cct.internal.t
    @q0
    public String i() {
        return this.f77367f;
    }

    @Override // com.google.android.datatransport.cct.internal.t
    public long j() {
        return this.f77368g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f77362a + ", eventCode=" + this.f77363b + ", complianceData=" + this.f77364c + ", eventUptimeMs=" + this.f77365d + ", sourceExtension=" + Arrays.toString(this.f77366e) + ", sourceExtensionJsonProto3=" + this.f77367f + ", timezoneOffsetSeconds=" + this.f77368g + ", networkConnectionInfo=" + this.f77369h + ", experimentIds=" + this.f77370i + "}";
    }

    private j(long j10, @q0 Integer num, @q0 p pVar, long j11, @q0 byte[] bArr, @q0 String str, long j12, @q0 w wVar, @q0 q qVar) {
        this.f77362a = j10;
        this.f77363b = num;
        this.f77364c = pVar;
        this.f77365d = j11;
        this.f77366e = bArr;
        this.f77367f = str;
        this.f77368g = j12;
        this.f77369h = wVar;
        this.f77370i = qVar;
    }
}