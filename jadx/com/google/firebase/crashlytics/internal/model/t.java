package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: classes5.dex */
final class t extends g0.f.d.a.b.e.AbstractC0951b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f89138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f89139e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f89140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f89143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f89145f;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b a() {
            String str;
            if (this.f89145f == 7 && (str = this.f89141b) != null) {
                return new t(this.f89140a, str, this.f89142c, this.f89143d, this.f89144e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f89145f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f89141b == null) {
                sb2.append(" symbol");
            }
            if ((this.f89145f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f89145f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a b(String str) {
            this.f89142c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a c(int i10) {
            this.f89144e = i10;
            this.f89145f = (byte) (this.f89145f | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a d(long j10) {
            this.f89143d = j10;
            this.f89145f = (byte) (this.f89145f | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a e(long j10) {
            this.f89140a = j10;
            this.f89145f = (byte) (this.f89145f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a
        public g0.f.d.a.b.e.AbstractC0951b.AbstractC0952a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f89141b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b
    @q0
    public String b() {
        return this.f89137c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b
    public int c() {
        return this.f89139e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b
    public long d() {
        return this.f89138d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b
    public long e() {
        return this.f89135a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b.e.AbstractC0951b)) {
            return false;
        }
        g0.f.d.a.b.e.AbstractC0951b abstractC0951b = (g0.f.d.a.b.e.AbstractC0951b) obj;
        if (this.f89135a != abstractC0951b.e() || !this.f89136b.equals(abstractC0951b.f())) {
            return false;
        }
        String str = this.f89137c;
        if (str == null) {
            if (abstractC0951b.b() != null) {
                return false;
            }
        } else if (!str.equals(abstractC0951b.b())) {
            return false;
        }
        return this.f89138d == abstractC0951b.d() && this.f89139e == abstractC0951b.c();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.e.AbstractC0951b
    @o0
    public String f() {
        return this.f89136b;
    }

    public int hashCode() {
        long j10 = this.f89135a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f89136b.hashCode()) * 1000003;
        String str = this.f89137c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f89138d;
        return ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f89139e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f89135a);
        sb2.append(", symbol=");
        sb2.append(this.f89136b);
        sb2.append(", file=");
        sb2.append(this.f89137c);
        sb2.append(", offset=");
        sb2.append(this.f89138d);
        sb2.append(", importance=");
        return android.support.v4.media.b.a(sb2, this.f89139e, "}");
    }

    private t(long j10, String str, @q0 String str2, long j11, int i10) {
        this.f89135a = j10;
        this.f89136b = str;
        this.f89137c = str2;
        this.f89138d = j11;
        this.f89139e = i10;
    }
}