package com.google.android.datatransport.cct.internal;

import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.u;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes3.dex */
final class k extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f77382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f77383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f77384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t> f77385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f77386g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f77387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f77388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f77389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f77390d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f77391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<t> f77392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private x f77393g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u a() {
            String strA = this.f77387a == null ? " requestTimeMs" : "";
            if (this.f77388b == null) {
                strA = androidx.camera.core.k.a(strA, " requestUptimeMs");
            }
            if (strA.isEmpty()) {
                return new k(this.f77387a.longValue(), this.f77388b.longValue(), this.f77389c, this.f77390d, this.f77391e, this.f77392f, this.f77393g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u.a b(@q0 o oVar) {
            this.f77389c = oVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u.a c(@q0 List<t> list) {
            this.f77392f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        u.a d(@q0 Integer num) {
            this.f77390d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        u.a e(@q0 String str) {
            this.f77391e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u.a f(@q0 x xVar) {
            this.f77393g = xVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u.a g(long j10) {
            this.f77387a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.u.a
        public u.a h(long j10) {
            this.f77388b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.u
    @q0
    public o b() {
        return this.f77382c;
    }

    @Override // com.google.android.datatransport.cct.internal.u
    @q0
    @a.InterfaceC1212a(name = "logEvent")
    public List<t> c() {
        return this.f77385f;
    }

    @Override // com.google.android.datatransport.cct.internal.u
    @q0
    public Integer d() {
        return this.f77383d;
    }

    @Override // com.google.android.datatransport.cct.internal.u
    @q0
    public String e() {
        return this.f77384e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f77380a != uVar.g() || this.f77381b != uVar.h()) {
            return false;
        }
        o oVar = this.f77382c;
        if (oVar == null) {
            if (uVar.b() != null) {
                return false;
            }
        } else if (!oVar.equals(uVar.b())) {
            return false;
        }
        Integer num = this.f77383d;
        if (num == null) {
            if (uVar.d() != null) {
                return false;
            }
        } else if (!num.equals(uVar.d())) {
            return false;
        }
        String str = this.f77384e;
        if (str == null) {
            if (uVar.e() != null) {
                return false;
            }
        } else if (!str.equals(uVar.e())) {
            return false;
        }
        List<t> list = this.f77385f;
        if (list == null) {
            if (uVar.c() != null) {
                return false;
            }
        } else if (!list.equals(uVar.c())) {
            return false;
        }
        x xVar = this.f77386g;
        return xVar == null ? uVar.f() == null : xVar.equals(uVar.f());
    }

    @Override // com.google.android.datatransport.cct.internal.u
    @q0
    public x f() {
        return this.f77386g;
    }

    @Override // com.google.android.datatransport.cct.internal.u
    public long g() {
        return this.f77380a;
    }

    @Override // com.google.android.datatransport.cct.internal.u
    public long h() {
        return this.f77381b;
    }

    public int hashCode() {
        long j10 = this.f77380a;
        long j11 = this.f77381b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        o oVar = this.f77382c;
        int iHashCode = (i10 ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        Integer num = this.f77383d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f77384e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<t> list = this.f77385f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        x xVar = this.f77386g;
        return iHashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f77380a + ", requestUptimeMs=" + this.f77381b + ", clientInfo=" + this.f77382c + ", logSource=" + this.f77383d + ", logSourceName=" + this.f77384e + ", logEvents=" + this.f77385f + ", qosTier=" + this.f77386g + "}";
    }

    private k(long j10, long j11, @q0 o oVar, @q0 Integer num, @q0 String str, @q0 List<t> list, @q0 x xVar) {
        this.f77380a = j10;
        this.f77381b = j11;
        this.f77382c = oVar;
        this.f77383d = num;
        this.f77384e = str;
        this.f77385f = list;
        this.f77386g = xVar;
    }
}