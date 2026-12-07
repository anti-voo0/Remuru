package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;
import m6.a;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: classes5.dex */
final class p extends g0.f.d.a.b.AbstractC0944a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f89101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f89103d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends g0.f.d.a.b.AbstractC0944a.AbstractC0945a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f89104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f89105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f89107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte f89108e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a.AbstractC0945a
        public g0.f.d.a.b.AbstractC0944a a() {
            String str;
            if (this.f89108e == 3 && (str = this.f89106c) != null) {
                return new p(this.f89104a, this.f89105b, str, this.f89107d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f89108e & 1) == 0) {
                sb2.append(" baseAddress");
            }
            if ((this.f89108e & 2) == 0) {
                sb2.append(" size");
            }
            if (this.f89106c == null) {
                sb2.append(" name");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a.AbstractC0945a
        public g0.f.d.a.b.AbstractC0944a.AbstractC0945a b(long j10) {
            this.f89104a = j10;
            this.f89108e = (byte) (this.f89108e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a.AbstractC0945a
        public g0.f.d.a.b.AbstractC0944a.AbstractC0945a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89106c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a.AbstractC0945a
        public g0.f.d.a.b.AbstractC0944a.AbstractC0945a d(long j10) {
            this.f89105b = j10;
            this.f89108e = (byte) (this.f89108e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a.AbstractC0945a
        public g0.f.d.a.b.AbstractC0944a.AbstractC0945a e(@q0 String str) {
            this.f89107d = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a
    @o0
    public long b() {
        return this.f89100a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a
    @o0
    public String c() {
        return this.f89102c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a
    public long d() {
        return this.f89101b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.a.b.AbstractC0944a
    @q0
    @a.b
    public String e() {
        return this.f89103d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d.a.b.AbstractC0944a)) {
            return false;
        }
        g0.f.d.a.b.AbstractC0944a abstractC0944a = (g0.f.d.a.b.AbstractC0944a) obj;
        if (this.f89100a != abstractC0944a.b() || this.f89101b != abstractC0944a.d() || !this.f89102c.equals(abstractC0944a.c())) {
            return false;
        }
        String str = this.f89103d;
        return str == null ? abstractC0944a.e() == null : str.equals(abstractC0944a.e());
    }

    public int hashCode() {
        long j10 = this.f89100a;
        long j11 = this.f89101b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f89102c.hashCode()) * 1000003;
        String str = this.f89103d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f89100a);
        sb2.append(", size=");
        sb2.append(this.f89101b);
        sb2.append(", name=");
        sb2.append(this.f89102c);
        sb2.append(", uuid=");
        return android.support.v4.media.c.a(sb2, this.f89103d, "}");
    }

    private p(long j10, long j11, String str, @q0 String str2) {
        this.f89100a = j10;
        this.f89101b = j11;
        this.f89102c = str;
        this.f89103d = str2;
    }
}