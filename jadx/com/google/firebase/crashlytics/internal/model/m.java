package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.g0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: classes5.dex */
final class m extends g0.f.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f89062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0.f.d.a f89064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0.f.d.c f89065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g0.f.d.AbstractC0954d f89066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g0.f.d.AbstractC0955f f89067f;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends g0.f.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f89068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f89069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g0.f.d.a f89070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g0.f.d.c f89071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g0.f.d.AbstractC0954d f89072e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g0.f.d.AbstractC0955f f89073f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f89074g;

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d a() {
            String str;
            g0.f.d.a aVar;
            g0.f.d.c cVar;
            if (this.f89074g == 1 && (str = this.f89069b) != null && (aVar = this.f89070c) != null && (cVar = this.f89071d) != null) {
                return new m(this.f89068a, str, aVar, cVar, this.f89072e, this.f89073f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f89074g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f89069b == null) {
                sb2.append(" type");
            }
            if (this.f89070c == null) {
                sb2.append(" app");
            }
            if (this.f89071d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException(c.a("Missing required properties:", sb2));
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b b(g0.f.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f89070c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b c(g0.f.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f89071d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b d(g0.f.d.AbstractC0954d abstractC0954d) {
            this.f89072e = abstractC0954d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b e(g0.f.d.AbstractC0955f abstractC0955f) {
            this.f89073f = abstractC0955f;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b f(long j10) {
            this.f89068a = j10;
            this.f89074g = (byte) (this.f89074g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.g0.f.d.b
        public g0.f.d.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f89069b = str;
            return this;
        }

        b() {
        }

        private b(g0.f.d dVar) {
            this.f89068a = dVar.f();
            this.f89069b = dVar.g();
            this.f89070c = dVar.b();
            this.f89071d = dVar.c();
            this.f89072e = dVar.d();
            this.f89073f = dVar.e();
            this.f89074g = (byte) 1;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    @o0
    public g0.f.d.a b() {
        return this.f89064c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    @o0
    public g0.f.d.c c() {
        return this.f89065d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    @q0
    public g0.f.d.AbstractC0954d d() {
        return this.f89066e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    @q0
    public g0.f.d.AbstractC0955f e() {
        return this.f89067f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.f.d)) {
            return false;
        }
        g0.f.d dVar = (g0.f.d) obj;
        if (this.f89062a != dVar.f() || !this.f89063b.equals(dVar.g()) || !this.f89064c.equals(dVar.b()) || !this.f89065d.equals(dVar.c())) {
            return false;
        }
        g0.f.d.AbstractC0954d abstractC0954d = this.f89066e;
        if (abstractC0954d == null) {
            if (dVar.d() != null) {
                return false;
            }
        } else if (!abstractC0954d.equals(dVar.d())) {
            return false;
        }
        g0.f.d.AbstractC0955f abstractC0955f = this.f89067f;
        return abstractC0955f == null ? dVar.e() == null : abstractC0955f.equals(dVar.e());
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    public long f() {
        return this.f89062a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    @o0
    public String g() {
        return this.f89063b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.g0.f.d
    public g0.f.d.b h() {
        return new b(this);
    }

    public int hashCode() {
        long j10 = this.f89062a;
        int iHashCode = (((((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f89063b.hashCode()) * 1000003) ^ this.f89064c.hashCode()) * 1000003) ^ this.f89065d.hashCode()) * 1000003;
        g0.f.d.AbstractC0954d abstractC0954d = this.f89066e;
        int iHashCode2 = (iHashCode ^ (abstractC0954d == null ? 0 : abstractC0954d.hashCode())) * 1000003;
        g0.f.d.AbstractC0955f abstractC0955f = this.f89067f;
        return iHashCode2 ^ (abstractC0955f != null ? abstractC0955f.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f89062a + ", type=" + this.f89063b + ", app=" + this.f89064c + ", device=" + this.f89065d + ", log=" + this.f89066e + ", rollouts=" + this.f89067f + "}";
    }

    private m(long j10, String str, g0.f.d.a aVar, g0.f.d.c cVar, @q0 g0.f.d.AbstractC0954d abstractC0954d, @q0 g0.f.d.AbstractC0955f abstractC0955f) {
        this.f89062a = j10;
        this.f89063b = str;
        this.f89064c = aVar;
        this.f89065d = cVar;
        this.f89066e = abstractC0954d;
        this.f89067f = abstractC0955f;
    }
}