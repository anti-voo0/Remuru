package com.google.firebase.remoteconfig.interop.rollouts;

import androidx.annotation.o0;
import com.google.firebase.remoteconfig.interop.rollouts.d;

/* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f90119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f90120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f90122k;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.interop.rollouts.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_RolloutAssignment.java */
    static final class C0969b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f90123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f90124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f90125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f90126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f90127e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f90128f;

        C0969b() {
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d a() {
            if (this.f90128f == 1 && this.f90123a != null && this.f90124b != null && this.f90125c != null && this.f90126d != null) {
                return new b(this.f90123a, this.f90124b, this.f90125c, this.f90126d, this.f90127e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f90123a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f90124b == null) {
                sb2.append(" variantId");
            }
            if (this.f90125c == null) {
                sb2.append(" parameterKey");
            }
            if (this.f90126d == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f90128f) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(com.google.firebase.crashlytics.internal.model.c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f90125c = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f90126d = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f90123a = str;
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d.a e(long j10) {
            this.f90127e = j10;
            this.f90128f = (byte) (this.f90128f | 1);
            return this;
        }

        @Override // com.google.firebase.remoteconfig.interop.rollouts.d.a
        public d.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f90124b = str;
            return this;
        }
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.d
    @o0
    public String d() {
        return this.f90120i;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.d
    @o0
    public String e() {
        return this.f90121j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f90118g.equals(dVar.f()) && this.f90119h.equals(dVar.h()) && this.f90120i.equals(dVar.d()) && this.f90121j.equals(dVar.e()) && this.f90122k == dVar.g();
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.d
    @o0
    public String f() {
        return this.f90118g;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.d
    public long g() {
        return this.f90122k;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.d
    @o0
    public String h() {
        return this.f90119h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f90118g.hashCode() ^ 1000003) * 1000003) ^ this.f90119h.hashCode()) * 1000003) ^ this.f90120i.hashCode()) * 1000003) ^ this.f90121j.hashCode()) * 1000003;
        long j10 = this.f90122k;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f90118g);
        sb2.append(", variantId=");
        sb2.append(this.f90119h);
        sb2.append(", parameterKey=");
        sb2.append(this.f90120i);
        sb2.append(", parameterValue=");
        sb2.append(this.f90121j);
        sb2.append(", templateVersion=");
        return android.support.v4.media.session.b.a(sb2, this.f90122k, "}");
    }

    private b(String str, String str2, String str3, String str4, long j10) {
        this.f90118g = str;
        this.f90119h = str2;
        this.f90120i = str3;
        this.f90121j = str4;
        this.f90122k = j10;
    }
}