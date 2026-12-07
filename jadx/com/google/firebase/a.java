package com.google.firebase;

/* JADX INFO: compiled from: AutoValue_StartupTime.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f88081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f88082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f88083c;

    a(long j10, long j11, long j12) {
        this.f88081a = j10;
        this.f88082b = j11;
        this.f88083c = j12;
    }

    @Override // com.google.firebase.r
    public long b() {
        return this.f88082b;
    }

    @Override // com.google.firebase.r
    public long c() {
        return this.f88081a;
    }

    @Override // com.google.firebase.r
    public long d() {
        return this.f88083c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f88081a == rVar.c() && this.f88082b == rVar.b() && this.f88083c == rVar.d();
    }

    public int hashCode() {
        long j10 = this.f88081a;
        long j11 = this.f88082b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f88083c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f88081a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f88082b);
        sb2.append(", uptimeMillis=");
        return android.support.v4.media.session.b.a(sb2, this.f88083c, "}");
    }
}