package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* JADX INFO: loaded from: classes5.dex */
final class l extends g0.f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f89046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f89047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f89048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f89049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f89050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f89051i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    static final class b extends g0.f.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f89052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f89055d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f89056e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f89057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f89058g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f89059h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f89060i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte f89061j;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c a() {
            String str;
            String str2;
            String str3;
            if (this.f89061j == 63 && (str = this.f89053b) != null && (str2 = this.f89059h) != null && (str3 = this.f89060i) != null) {
                return new l(this.f89052a, str, this.f89054c, this.f89055d, this.f89056e, this.f89057f, this.f89058g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f89061j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f89053b == null) {
                sb2.append(" model");
            }
            if ((this.f89061j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f89061j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f89061j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f89061j & com.google.common.base.c.f81827r) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f89061j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.f89059h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f89060i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a b(int i10) {
            this.f89052a = i10;
            this.f89061j = (byte) (this.f89061j | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a c(int i10) {
            this.f89054c = i10;
            this.f89061j = (byte) (this.f89061j | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a d(long j10) {
            this.f89056e = j10;
            this.f89061j = (byte) (this.f89061j | 8);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f89059h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f89053b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f89060i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a h(long j10) {
            this.f89055d = j10;
            this.f89061j = (byte) (this.f89061j | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a i(boolean z10) {
            this.f89057f = z10;
            this.f89061j = (byte) (this.f89061j | com.google.common.base.c.f81827r);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.c.a
        public g0.f.c.a j(int i10) {
            this.f89058g = i10;
            this.f89061j = (byte) (this.f89061j | 32);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    @o0
    public int b() {
        return this.f89043a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    public int c() {
        return this.f89045c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    public long d() {
        return this.f89047e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    @o0
    public String e() {
        return this.f89050h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.c)) {
            return false;
        }
        g0.f.c cVar = (g0.f.c) obj;
        return this.f89043a == cVar.b() && this.f89044b.equals(cVar.f()) && this.f89045c == cVar.c() && this.f89046d == cVar.h() && this.f89047e == cVar.d() && this.f89048f == cVar.j() && this.f89049g == cVar.i() && this.f89050h.equals(cVar.e()) && this.f89051i.equals(cVar.g());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    @o0
    public String f() {
        return this.f89044b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    @o0
    public String g() {
        return this.f89051i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    public long h() {
        return this.f89046d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f89043a ^ 1000003) * 1000003) ^ this.f89044b.hashCode()) * 1000003) ^ this.f89045c) * 1000003;
        long j10 = this.f89046d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f89047e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f89048f ? 1231 : 1237)) * 1000003) ^ this.f89049g) * 1000003) ^ this.f89050h.hashCode()) * 1000003) ^ this.f89051i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    public int i() {
        return this.f89049g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.c
    public boolean j() {
        return this.f89048f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f89043a);
        sb2.append(", model=");
        sb2.append(this.f89044b);
        sb2.append(", cores=");
        sb2.append(this.f89045c);
        sb2.append(", ram=");
        sb2.append(this.f89046d);
        sb2.append(", diskSpace=");
        sb2.append(this.f89047e);
        sb2.append(", simulator=");
        sb2.append(this.f89048f);
        sb2.append(", state=");
        sb2.append(this.f89049g);
        sb2.append(", manufacturer=");
        sb2.append(this.f89050h);
        sb2.append(", modelClass=");
        return android.support.v4.media.c.a(sb2, this.f89051i, "}");
    }

    private l(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f89043a = i10;
        this.f89044b = str;
        this.f89045c = i11;
        this.f89046d = j10;
        this.f89047e = j11;
        this.f89048f = z10;
        this.f89049g = i12;
        this.f89050h = str2;
        this.f89051i = str3;
    }
}