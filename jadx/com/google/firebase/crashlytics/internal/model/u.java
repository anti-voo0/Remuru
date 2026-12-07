package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
/* JADX INFO: loaded from: classes5.dex */
final class u extends g0.f.d.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f89149d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.java */
    static final class b extends g0.f.d.a.c.AbstractC0953a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f89151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f89153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f89154e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c.AbstractC0953a
        public g0.f.d.a.c a() {
            String str;
            if (this.f89154e == 7 && (str = this.f89150a) != null) {
                return new u(str, this.f89151b, this.f89152c, this.f89153d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f89150a == null) {
                sb2.append(" processName");
            }
            if ((this.f89154e & 1) == 0) {
                sb2.append(" pid");
            }
            if ((this.f89154e & 2) == 0) {
                sb2.append(" importance");
            }
            if ((this.f89154e & 4) == 0) {
                sb2.append(" defaultProcess");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c.AbstractC0953a
        public g0.f.d.a.c.AbstractC0953a b(boolean z10) {
            this.f89153d = z10;
            this.f89154e = (byte) (this.f89154e | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c.AbstractC0953a
        public g0.f.d.a.c.AbstractC0953a c(int i10) {
            this.f89152c = i10;
            this.f89154e = (byte) (this.f89154e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c.AbstractC0953a
        public g0.f.d.a.c.AbstractC0953a d(int i10) {
            this.f89151b = i10;
            this.f89154e = (byte) (this.f89154e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c.AbstractC0953a
        public g0.f.d.a.c.AbstractC0953a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f89150a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c
    public int b() {
        return this.f89148c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c
    public int c() {
        return this.f89147b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c
    @o0
    public String d() {
        return this.f89146a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.c
    public boolean e() {
        return this.f89149d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.c)) {
            return false;
        }
        g0.f.d.a.c cVar = (g0.f.d.a.c) obj;
        return this.f89146a.equals(cVar.d()) && this.f89147b == cVar.c() && this.f89148c == cVar.b() && this.f89149d == cVar.e();
    }

    public int hashCode() {
        return ((((((this.f89146a.hashCode() ^ 1000003) * 1000003) ^ this.f89147b) * 1000003) ^ this.f89148c) * 1000003) ^ (this.f89149d ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f89146a);
        sb2.append(", pid=");
        sb2.append(this.f89147b);
        sb2.append(", importance=");
        sb2.append(this.f89148c);
        sb2.append(", defaultProcess=");
        return androidx.appcompat.app.h.a(sb2, this.f89149d, "}");
    }

    private u(String str, int i10, int i11, boolean z10) {
        this.f89146a = str;
        this.f89147b = i10;
        this.f89148c = i11;
        this.f89149d = z10;
    }
}