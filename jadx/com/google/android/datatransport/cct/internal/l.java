package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes3.dex */
final class l extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77394b;

    l(long j10) {
        this.f77394b = j10;
    }

    @Override // com.google.android.datatransport.cct.internal.v
    public long c() {
        return this.f77394b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f77394b == ((v) obj).c();
    }

    public int hashCode() {
        long j10 = this.f77394b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return android.support.v4.media.session.b.a(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f77394b, "}");
    }
}