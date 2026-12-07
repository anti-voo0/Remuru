package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.g;
import java.util.Set;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* JADX INFO: loaded from: classes3.dex */
final class d extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<g.c> f77591c;

    /* JADX INFO: compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    static final class b extends g.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f77592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f77593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<g.c> f77594c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b a() {
            String strA = this.f77592a == null ? " delta" : "";
            if (this.f77593b == null) {
                strA = androidx.camera.core.k.a(strA, " maxAllowedDelay");
            }
            if (this.f77594c == null) {
                strA = androidx.camera.core.k.a(strA, " flags");
            }
            if (strA.isEmpty()) {
                return new d(this.f77592a.longValue(), this.f77593b.longValue(), this.f77594c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a b(long j10) {
            this.f77592a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a c(Set<g.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f77594c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a d(long j10) {
            this.f77593b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long b() {
        return this.f77589a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    Set<g.c> c() {
        return this.f77591c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long d() {
        return this.f77590b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g.b)) {
            return false;
        }
        g.b bVar = (g.b) obj;
        return this.f77589a == bVar.b() && this.f77590b == bVar.d() && this.f77591c.equals(bVar.c());
    }

    public int hashCode() {
        long j10 = this.f77589a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f77590b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f77591c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f77589a + ", maxAllowedDelay=" + this.f77590b + ", flags=" + this.f77591c + "}";
    }

    private d(long j10, long j11, Set<g.c> set) {
        this.f77589a = j10;
        this.f77590b = j11;
        this.f77591c = set;
    }
}