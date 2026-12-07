package com.google.firebase.installations.local;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.k;
import com.google.firebase.installations.local.c;
import com.google.firebase.installations.local.d;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f89477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f89478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f89479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f89480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f89481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f89482h;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f89484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f89486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f89487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f89488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f89489g;

        @Override // com.google.firebase.installations.local.d.a
        public d a() {
            String strA = this.f89484b == null ? " registrationStatus" : "";
            if (this.f89487e == null) {
                strA = k.a(strA, " expiresInSecs");
            }
            if (this.f89488f == null) {
                strA = k.a(strA, " tokenCreationEpochInSecs");
            }
            if (strA.isEmpty()) {
                return new a(this.f89483a, this.f89484b, this.f89485c, this.f89486d, this.f89487e.longValue(), this.f89488f.longValue(), this.f89489g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a b(@q0 String str) {
            this.f89485c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a c(long j10) {
            this.f89487e = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a d(String str) {
            this.f89483a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a e(@q0 String str) {
            this.f89489g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a f(@q0 String str) {
            this.f89486d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f89484b = aVar;
            return this;
        }

        @Override // com.google.firebase.installations.local.d.a
        public d.a h(long j10) {
            this.f89488f = Long.valueOf(j10);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f89483a = dVar.d();
            this.f89484b = dVar.g();
            this.f89485c = dVar.b();
            this.f89486d = dVar.f();
            this.f89487e = Long.valueOf(dVar.c());
            this.f89488f = Long.valueOf(dVar.h());
            this.f89489g = dVar.e();
        }
    }

    @Override // com.google.firebase.installations.local.d
    @q0
    public String b() {
        return this.f89478d;
    }

    @Override // com.google.firebase.installations.local.d
    public long c() {
        return this.f89480f;
    }

    @Override // com.google.firebase.installations.local.d
    @q0
    public String d() {
        return this.f89476b;
    }

    @Override // com.google.firebase.installations.local.d
    @q0
    public String e() {
        return this.f89482h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f89476b;
        if (str == null) {
            if (dVar.d() != null) {
                return false;
            }
        } else if (!str.equals(dVar.d())) {
            return false;
        }
        if (!this.f89477c.equals(dVar.g())) {
            return false;
        }
        String str2 = this.f89478d;
        if (str2 == null) {
            if (dVar.b() != null) {
                return false;
            }
        } else if (!str2.equals(dVar.b())) {
            return false;
        }
        String str3 = this.f89479e;
        if (str3 == null) {
            if (dVar.f() != null) {
                return false;
            }
        } else if (!str3.equals(dVar.f())) {
            return false;
        }
        if (this.f89480f != dVar.c() || this.f89481g != dVar.h()) {
            return false;
        }
        String str4 = this.f89482h;
        return str4 == null ? dVar.e() == null : str4.equals(dVar.e());
    }

    @Override // com.google.firebase.installations.local.d
    @q0
    public String f() {
        return this.f89479e;
    }

    @Override // com.google.firebase.installations.local.d
    @o0
    public c.a g() {
        return this.f89477c;
    }

    @Override // com.google.firebase.installations.local.d
    public long h() {
        return this.f89481g;
    }

    public int hashCode() {
        String str = this.f89476b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f89477c.hashCode()) * 1000003;
        String str2 = this.f89478d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f89479e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f89480f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f89481g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f89482h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f89476b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f89477c);
        sb2.append(", authToken=");
        sb2.append(this.f89478d);
        sb2.append(", refreshToken=");
        sb2.append(this.f89479e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f89480f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f89481g);
        sb2.append(", fisError=");
        return android.support.v4.media.c.a(sb2, this.f89482h, "}");
    }

    private a(@q0 String str, c.a aVar, @q0 String str2, @q0 String str3, long j10, long j11, @q0 String str4) {
        this.f89476b = str;
        this.f89477c = aVar;
        this.f89478d = str2;
        this.f89479e = str3;
        this.f89480f = j10;
        this.f89481g = j11;
        this.f89482h = str4;
    }
}