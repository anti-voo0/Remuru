package com.google.firebase.installations;

import androidx.annotation.o0;
import com.google.firebase.installations.o;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f89428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f89429c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f89431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f89432c;

        b() {
        }

        @Override // com.google.firebase.installations.o.a
        public o a() {
            String strA = this.f89430a == null ? " token" : "";
            if (this.f89431b == null) {
                strA = androidx.camera.core.k.a(strA, " tokenExpirationTimestamp");
            }
            if (this.f89432c == null) {
                strA = androidx.camera.core.k.a(strA, " tokenCreationTimestamp");
            }
            if (strA.isEmpty()) {
                return new a(this.f89430a, this.f89431b.longValue(), this.f89432c.longValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.firebase.installations.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f89430a = str;
            return this;
        }

        @Override // com.google.firebase.installations.o.a
        public o.a c(long j10) {
            this.f89432c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.o.a
        public o.a d(long j10) {
            this.f89431b = Long.valueOf(j10);
            return this;
        }

        private b(o oVar) {
            this.f89430a = oVar.b();
            this.f89431b = Long.valueOf(oVar.d());
            this.f89432c = Long.valueOf(oVar.c());
        }
    }

    @Override // com.google.firebase.installations.o
    @o0
    public String b() {
        return this.f89427a;
    }

    @Override // com.google.firebase.installations.o
    @o0
    public long c() {
        return this.f89429c;
    }

    @Override // com.google.firebase.installations.o
    @o0
    public long d() {
        return this.f89428b;
    }

    @Override // com.google.firebase.installations.o
    public o.a e() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f89427a.equals(oVar.b()) && this.f89428b == oVar.d() && this.f89429c == oVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f89427a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f89428b;
        long j11 = this.f89429c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f89427a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f89428b);
        sb2.append(", tokenCreationTimestamp=");
        return android.support.v4.media.session.b.a(sb2, this.f89429c, "}");
    }

    private a(String str, long j10, long j11) {
        this.f89427a = str;
        this.f89428b = j10;
        this.f89429c = j11;
    }
}