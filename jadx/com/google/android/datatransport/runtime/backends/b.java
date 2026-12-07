package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.h;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.a f77432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77433b;

    b(h.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f77432a = aVar;
        this.f77433b = j10;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public long b() {
        return this.f77433b;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public h.a c() {
        return this.f77432a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f77432a.equals(hVar.c()) && this.f77433b == hVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f77432a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f77433b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f77432a);
        sb2.append(", nextRequestWaitMillis=");
        return android.support.v4.media.session.b.a(sb2, this.f77433b, "}");
    }
}