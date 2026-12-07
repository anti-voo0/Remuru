package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* JADX INFO: loaded from: classes5.dex */
final class v extends g0.f.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f89155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f89157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f89159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f89160f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    static final class b extends g0.f.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f89161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f89162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f89163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f89165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f89166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f89167g;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c a() {
            if (this.f89167g == 31) {
                return new v(this.f89161a, this.f89162b, this.f89163c, this.f89164d, this.f89165e, this.f89166f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f89167g & 1) == 0) {
                sb2.append(" batteryVelocity");
            }
            if ((this.f89167g & 2) == 0) {
                sb2.append(" proximityOn");
            }
            if ((this.f89167g & 4) == 0) {
                sb2.append(" orientation");
            }
            if ((this.f89167g & 8) == 0) {
                sb2.append(" ramUsed");
            }
            if ((this.f89167g & com.google.common.base.c.f81827r) == 0) {
                sb2.append(" diskUsed");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a b(Double d10) {
            this.f89161a = d10;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a c(int i10) {
            this.f89162b = i10;
            this.f89167g = (byte) (this.f89167g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a d(long j10) {
            this.f89166f = j10;
            this.f89167g = (byte) (this.f89167g | com.google.common.base.c.f81827r);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a e(int i10) {
            this.f89164d = i10;
            this.f89167g = (byte) (this.f89167g | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a f(boolean z10) {
            this.f89163c = z10;
            this.f89167g = (byte) (this.f89167g | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c.a
        public g0.f.d.c.a g(long j10) {
            this.f89165e = j10;
            this.f89167g = (byte) (this.f89167g | 8);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    @q0
    public Double b() {
        return this.f89155a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    public int c() {
        return this.f89156b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    public long d() {
        return this.f89160f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    public int e() {
        return this.f89158d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.c)) {
            return false;
        }
        g0.f.d.c cVar = (g0.f.d.c) obj;
        Double d10 = this.f89155a;
        if (d10 == null) {
            if (cVar.b() != null) {
                return false;
            }
        } else if (!d10.equals(cVar.b())) {
            return false;
        }
        return this.f89156b == cVar.c() && this.f89157c == cVar.g() && this.f89158d == cVar.e() && this.f89159e == cVar.f() && this.f89160f == cVar.d();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    public long f() {
        return this.f89159e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.c
    public boolean g() {
        return this.f89157c;
    }

    public int hashCode() {
        Double d10 = this.f89155a;
        int iHashCode = ((((((((d10 == null ? 0 : d10.hashCode()) ^ 1000003) * 1000003) ^ this.f89156b) * 1000003) ^ (this.f89157c ? 1231 : 1237)) * 1000003) ^ this.f89158d) * 1000003;
        long j10 = this.f89159e;
        long j11 = this.f89160f;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f89155a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f89156b);
        sb2.append(", proximityOn=");
        sb2.append(this.f89157c);
        sb2.append(", orientation=");
        sb2.append(this.f89158d);
        sb2.append(", ramUsed=");
        sb2.append(this.f89159e);
        sb2.append(", diskUsed=");
        return android.support.v4.media.session.b.a(sb2, this.f89160f, "}");
    }

    private v(@q0 Double d10, int i10, boolean z10, int i11, long j10, long j11) {
        this.f89155a = d10;
        this.f89156b = i10;
        this.f89157c = z10;
        this.f89158d = i11;
        this.f89159e = j10;
        this.f89160f = j11;
    }
}