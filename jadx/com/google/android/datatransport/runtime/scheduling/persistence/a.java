package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.e;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f77666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f77667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f77668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f77669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f77670k;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f77671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f77672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f77673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f77674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f77675e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e a() {
            String strA = this.f77671a == null ? " maxStorageSizeInBytes" : "";
            if (this.f77672b == null) {
                strA = androidx.camera.core.k.a(strA, " loadBatchSize");
            }
            if (this.f77673c == null) {
                strA = androidx.camera.core.k.a(strA, " criticalSectionEnterTimeoutMs");
            }
            if (this.f77674d == null) {
                strA = androidx.camera.core.k.a(strA, " eventCleanUpAge");
            }
            if (this.f77675e == null) {
                strA = androidx.camera.core.k.a(strA, " maxBlobByteSizePerRow");
            }
            if (strA.isEmpty()) {
                return new a(this.f77671a.longValue(), this.f77672b.intValue(), this.f77673c.intValue(), this.f77674d.longValue(), this.f77675e.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e.a b(int i10) {
            this.f77673c = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e.a c(long j10) {
            this.f77674d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e.a d(int i10) {
            this.f77672b = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e.a e(int i10) {
            this.f77675e = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.e.a
        e.a f(long j10) {
            this.f77671a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.e
    int b() {
        return this.f77668i;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.e
    long c() {
        return this.f77669j;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.e
    int d() {
        return this.f77667h;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.e
    int e() {
        return this.f77670k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f77666g == eVar.f() && this.f77667h == eVar.d() && this.f77668i == eVar.b() && this.f77669j == eVar.c() && this.f77670k == eVar.e();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.e
    long f() {
        return this.f77666g;
    }

    public int hashCode() {
        long j10 = this.f77666g;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f77667h) * 1000003) ^ this.f77668i) * 1000003;
        long j11 = this.f77669j;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f77670k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f77666g);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f77667h);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f77668i);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f77669j);
        sb2.append(", maxBlobByteSizePerRow=");
        return android.support.v4.media.b.a(sb2, this.f77670k, "}");
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f77666g = j10;
        this.f77667h = i10;
        this.f77668i = i11;
        this.f77669j = j11;
        this.f77670k = i12;
    }
}