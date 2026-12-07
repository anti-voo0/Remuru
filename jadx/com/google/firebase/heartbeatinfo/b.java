package com.google.firebase.heartbeatinfo;

/* JADX INFO: compiled from: AutoValue_SdkHeartBeatResult.java */
/* JADX INFO: loaded from: classes5.dex */
final class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f89406b;

    b(String str, long j10) {
        if (str == null) {
            throw new NullPointerException("Null sdkName");
        }
        this.f89405a = str;
        this.f89406b = j10;
    }

    @Override // com.google.firebase.heartbeatinfo.n
    public long c() {
        return this.f89406b;
    }

    @Override // com.google.firebase.heartbeatinfo.n
    public String d() {
        return this.f89405a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f89405a.equals(nVar.d()) && this.f89406b == nVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f89405a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f89406b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SdkHeartBeatResult{sdkName=");
        sb2.append(this.f89405a);
        sb2.append(", millis=");
        return android.support.v4.media.session.b.a(sb2, this.f89406b, "}");
    }
}