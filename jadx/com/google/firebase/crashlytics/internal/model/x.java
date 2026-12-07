package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
/* JADX INFO: loaded from: classes5.dex */
final class x extends g0.f.d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0.f.d.e.b f89170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f89173d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
    static final class b extends g0.f.d.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g0.f.d.e.b f89174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f89177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f89178e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.a
        public g0.f.d.e a() {
            g0.f.d.e.b bVar;
            String str;
            String str2;
            if (this.f89178e == 1 && (bVar = this.f89174a) != null && (str = this.f89175b) != null && (str2 = this.f89176c) != null) {
                return new x(bVar, str, str2, this.f89177d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89174a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f89175b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f89176c == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f89178e) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.a
        public g0.f.d.e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f89175b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.a
        public g0.f.d.e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f89176c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.a
        public g0.f.d.e.a d(g0.f.d.e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f89174a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e.a
        public g0.f.d.e.a e(long j10) {
            this.f89177d = j10;
            this.f89178e = (byte) (this.f89178e | 1);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e
    @o0
    public String b() {
        return this.f89171b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e
    @o0
    public String c() {
        return this.f89172c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e
    @o0
    public g0.f.d.e.b d() {
        return this.f89170a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.e
    @o0
    public long e() {
        return this.f89173d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.e)) {
            return false;
        }
        g0.f.d.e eVar = (g0.f.d.e) obj;
        return this.f89170a.equals(eVar.d()) && this.f89171b.equals(eVar.b()) && this.f89172c.equals(eVar.c()) && this.f89173d == eVar.e();
    }

    public int hashCode() {
        int iHashCode = (((((this.f89170a.hashCode() ^ 1000003) * 1000003) ^ this.f89171b.hashCode()) * 1000003) ^ this.f89172c.hashCode()) * 1000003;
        long j10 = this.f89173d;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f89170a);
        sb2.append(", parameterKey=");
        sb2.append(this.f89171b);
        sb2.append(", parameterValue=");
        sb2.append(this.f89172c);
        sb2.append(", templateVersion=");
        return android.support.v4.media.session.b.a(sb2, this.f89173d, "}");
    }

    private x(g0.f.d.e.b bVar, String str, String str2, long j10) {
        this.f89170a = bVar;
        this.f89171b = str;
        this.f89172c = str2;
        this.f89173d = j10;
    }
}