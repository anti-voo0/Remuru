package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: classes5.dex */
final class r extends g0.f.d.a.b.AbstractC0948d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f89122c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends g0.f.d.a.b.AbstractC0948d.AbstractC0949a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f89125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f89126d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d.AbstractC0949a
        public g0.f.d.a.b.AbstractC0948d a() {
            String str;
            String str2;
            if (this.f89126d == 1 && (str = this.f89123a) != null && (str2 = this.f89124b) != null) {
                return new r(str, str2, this.f89125c);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89123a == null) {
                sb2.append(" name");
            }
            if (this.f89124b == null) {
                sb2.append(" code");
            }
            if ((1 & this.f89126d) == 0) {
                sb2.append(" address");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d.AbstractC0949a
        public g0.f.d.a.b.AbstractC0948d.AbstractC0949a b(long j10) {
            this.f89125c = j10;
            this.f89126d = (byte) (this.f89126d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d.AbstractC0949a
        public g0.f.d.a.b.AbstractC0948d.AbstractC0949a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f89124b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d.AbstractC0949a
        public g0.f.d.a.b.AbstractC0948d.AbstractC0949a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89123a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d
    @o0
    public long b() {
        return this.f89122c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d
    @o0
    public String c() {
        return this.f89121b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0948d
    @o0
    public String d() {
        return this.f89120a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b.AbstractC0948d)) {
            return false;
        }
        g0.f.d.a.b.AbstractC0948d abstractC0948d = (g0.f.d.a.b.AbstractC0948d) obj;
        return this.f89120a.equals(abstractC0948d.d()) && this.f89121b.equals(abstractC0948d.c()) && this.f89122c == abstractC0948d.b();
    }

    public int hashCode() {
        int iHashCode = (((this.f89120a.hashCode() ^ 1000003) * 1000003) ^ this.f89121b.hashCode()) * 1000003;
        long j10 = this.f89122c;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f89120a);
        sb2.append(", code=");
        sb2.append(this.f89121b);
        sb2.append(", address=");
        return android.support.v4.media.session.b.a(sb2, this.f89122c, "}");
    }

    private r(String str, String str2, long j10) {
        this.f89120a = str;
        this.f89121b = str2;
        this.f89122c = j10;
    }
}