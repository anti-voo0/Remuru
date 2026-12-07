package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.s f77677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.k f77678c;

    b(long j10, com.google.android.datatransport.runtime.s sVar, com.google.android.datatransport.runtime.k kVar) {
        this.f77676a = j10;
        if (sVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f77677b = sVar;
        if (kVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f77678c = kVar;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.k
    public com.google.android.datatransport.runtime.k b() {
        return this.f77678c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.k
    public long c() {
        return this.f77676a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.k
    public com.google.android.datatransport.runtime.s d() {
        return this.f77677b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f77676a == kVar.c() && this.f77677b.equals(kVar.d()) && this.f77678c.equals(kVar.b());
    }

    public int hashCode() {
        long j10 = this.f77676a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f77677b.hashCode()) * 1000003) ^ this.f77678c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f77676a + ", transportContext=" + this.f77677b + ", event=" + this.f77678c + "}";
    }
}