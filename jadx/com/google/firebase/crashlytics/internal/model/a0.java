package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: classes5.dex */
final class a0 extends g0.f.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f88901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f88904d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends g0.f.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f88905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f88906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f88907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f88908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f88909e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.e.a
        public g0.f.e a() {
            String str;
            String str2;
            if (this.f88909e == 3 && (str = this.f88906b) != null && (str2 = this.f88907c) != null) {
                return new a0(this.f88905a, str, str2, this.f88908d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f88909e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f88906b == null) {
                sb2.append(" version");
            }
            if (this.f88907c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f88909e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.e.a
        public g0.f.e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f88907c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.e.a
        public g0.f.e.a c(boolean z10) {
            this.f88908d = z10;
            this.f88909e = (byte) (this.f88909e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.e.a
        public g0.f.e.a d(int i10) {
            this.f88905a = i10;
            this.f88909e = (byte) (this.f88909e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.e.a
        public g0.f.e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f88906b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.e
    @o0
    public String b() {
        return this.f88903c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.e
    public int c() {
        return this.f88901a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.e
    @o0
    public String d() {
        return this.f88902b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.e
    public boolean e() {
        return this.f88904d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.e)) {
            return false;
        }
        g0.f.e eVar = (g0.f.e) obj;
        return this.f88901a == eVar.c() && this.f88902b.equals(eVar.d()) && this.f88903c.equals(eVar.b()) && this.f88904d == eVar.e();
    }

    public int hashCode() {
        return ((((((this.f88901a ^ 1000003) * 1000003) ^ this.f88902b.hashCode()) * 1000003) ^ this.f88903c.hashCode()) * 1000003) ^ (this.f88904d ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f88901a);
        sb2.append(", version=");
        sb2.append(this.f88902b);
        sb2.append(", buildVersion=");
        sb2.append(this.f88903c);
        sb2.append(", jailbroken=");
        return androidx.appcompat.app.h.a(sb2, this.f88904d, "}");
    }

    private a0(int i10, String str, String str2, boolean z10) {
        this.f88901a = i10;
        this.f88902b = str;
        this.f88903c = str2;
        this.f88904d = z10;
    }
}