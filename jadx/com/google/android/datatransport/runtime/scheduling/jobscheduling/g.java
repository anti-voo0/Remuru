package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import androidx.annotation.x0;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import r5.c;

/* JADX INFO: compiled from: SchedulerConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f77605a = 86400000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f77606b = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f77607c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f77608d = 10000;

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.datatransport.runtime.time.a f77609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<com.google.android.datatransport.h, b> f77610b = new HashMap();

        public a a(com.google.android.datatransport.h hVar, b bVar) {
            this.f77610b.put(hVar, bVar);
            return this;
        }

        public g b() {
            if (this.f77609a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f77610b.keySet().size() < com.google.android.datatransport.h.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<com.google.android.datatransport.h, b> map = this.f77610b;
            this.f77610b = new HashMap();
            return new com.google.android.datatransport.runtime.scheduling.jobscheduling.c(this.f77609a, map);
        }

        public a c(com.google.android.datatransport.runtime.time.a aVar) {
            this.f77609a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    @r5.c
    public static abstract class b {

        /* JADX INFO: compiled from: SchedulerConfig.java */
        @c.a
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j10);

            public abstract a c(Set<c> set);

            public abstract a d(long j10);
        }

        public static a a() {
            d.b bVar = new d.b();
            bVar.c(Collections.EMPTY_SET);
            return bVar;
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i10, long j10) {
        return (long) (Math.pow(3.0d, i10 - 1) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) r7))));
    }

    public static a b() {
        return new a();
    }

    static g d(com.google.android.datatransport.runtime.time.a aVar, Map<com.google.android.datatransport.h, b> map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.c(aVar, map);
    }

    public static g f(com.google.android.datatransport.runtime.time.a aVar) {
        a aVar2 = new a();
        com.google.android.datatransport.h hVar = com.google.android.datatransport.h.DEFAULT;
        b.a aVarA = b.a();
        aVarA.b(30000L);
        aVarA.d(f77605a);
        aVar2.a(hVar, aVarA.a());
        com.google.android.datatransport.h hVar2 = com.google.android.datatransport.h.HIGHEST;
        b.a aVarA2 = b.a();
        aVarA2.b(1000L);
        aVarA2.d(f77605a);
        aVar2.a(hVar2, aVarA2.a());
        com.google.android.datatransport.h hVar3 = com.google.android.datatransport.h.VERY_LOW;
        b.a aVarA3 = b.a();
        aVarA3.b(f77605a);
        aVarA3.d(f77605a);
        aVarA3.c(j(c.DEVICE_IDLE));
        aVar2.a(hVar3, aVarA3.a());
        aVar2.c(aVar);
        return aVar2.b();
    }

    private static <T> Set<T> j(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    @x0(api = 21)
    private void k(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    @x0(api = 21)
    public JobInfo.Builder c(JobInfo.Builder builder, com.google.android.datatransport.h hVar, long j10, int i10) {
        builder.setMinimumLatency(h(hVar, j10, i10));
        k(builder, i().get(hVar).c());
        return builder;
    }

    abstract com.google.android.datatransport.runtime.time.a e();

    public Set<c> g(com.google.android.datatransport.h hVar) {
        return i().get(hVar).c();
    }

    public long h(com.google.android.datatransport.h hVar, long j10, int i10) {
        long jA = j10 - e().a();
        b bVar = i().get(hVar);
        return Math.min(Math.max(a(i10, bVar.b()), jA), bVar.d());
    }

    abstract Map<com.google.android.datatransport.h, b> i();
}