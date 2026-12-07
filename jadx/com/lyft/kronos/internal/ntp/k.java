package com.lyft.kronos.internal.ntp;

import androidx.media3.exoplayer.i5;
import com.lyft.kronos.internal.ntp.e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SntpService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cBa\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010+R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\"\u00103\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010/0/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00105R\u001c\u0010:\u001a\n 0*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u0004\u0018\u00010;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010<R\u0014\u0010?\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010>¨\u0006@"}, d2 = {"Lcom/lyft/kronos/internal/ntp/k;", "Lcom/lyft/kronos/internal/ntp/h;", "Lcom/lyft/kronos/internal/ntp/e;", "sntpClient", "Ls7/c;", "deviceClock", "Lcom/lyft/kronos/internal/ntp/f;", "responseCache", "Ls7/i;", "ntpSyncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "<init>", "(Lcom/lyft/kronos/internal/ntp/e;Ls7/c;Lcom/lyft/kronos/internal/ntp/f;Ls7/i;Ljava/util/List;JJJJ)V", "", "g", "()V", "host", "", "k", "(Ljava/lang/String;)Z", "Ls7/g;", "a", "()Ls7/g;", "c", "shutdown", "sync", "()Z", "Lcom/lyft/kronos/internal/ntp/e;", "b", "Ls7/c;", "Lcom/lyft/kronos/internal/ntp/f;", "d", "Ls7/i;", "e", "Ljava/util/List;", "f", "J", "h", "i", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/lyft/kronos/internal/ntp/k$a;", "kotlin.jvm.PlatformType", "j", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "cachedSyncTime", "Ljava/util/concurrent/ExecutorService;", "l", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/lyft/kronos/internal/ntp/e$b;", "()Lcom/lyft/kronos/internal/ntp/e$b;", "response", "()J", "cacheSyncAge", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final e f92880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final s7.c f92881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final f f92882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final s7.i f92883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final List<String> f92884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f92885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f92886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f92887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f92888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final AtomicReference<a> f92889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private final AtomicLong f92890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ExecutorService f92891l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SntpService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lyft/kronos/internal/ntp/k$a;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SYNCING", "STOPPED", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a IDLE = new a("IDLE", 0);
        public static final a SYNCING = new a("SYNCING", 1);
        public static final a STOPPED = new a("STOPPED", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{IDLE, SYNCING, STOPPED};
        }

        @l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@l e sntpClient, @l s7.c deviceClock, @l f responseCache, @m s7.i iVar, @l List<String> ntpHosts) {
        this(sntpClient, deviceClock, responseCache, iVar, ntpHosts, 0L, 0L, 0L, 0L, g4.b.f96925h, null);
        Intrinsics.p(sntpClient, "sntpClient");
        Intrinsics.p(deviceClock, "deviceClock");
        Intrinsics.p(responseCache, "responseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
    }

    public static void b(k kVar) {
        kVar.sync();
    }

    private final void g() {
        if (this.f92889j.get() == a.STOPPED) {
            throw new IllegalStateException("Service already shutdown");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread h(Runnable runnable) {
        return new Thread(runnable, "kronos-android");
    }

    private final long i() {
        return this.f92881b.f() - this.f92890k.get();
    }

    private final e.b j() {
        e.b bVar = this.f92882c.get();
        if (this.f92889j.get() != a.IDLE || bVar == null || bVar.f()) {
            return bVar;
        }
        this.f92882c.clear();
        return null;
    }

    private final boolean k(String str) {
        AtomicReference<a> atomicReference = this.f92889j;
        a aVar = a.SYNCING;
        if (atomicReference.getAndSet(aVar) == aVar) {
            return false;
        }
        long jF = this.f92881b.f();
        s7.i iVar = this.f92883d;
        if (iVar != null) {
            iVar.a(str);
        }
        try {
            e.b bVarD = this.f92880a.d(str, Long.valueOf(this.f92885f));
            if (bVarD.a() < 0) {
                throw new NTPSyncException("Invalid time " + bVarD.a() + " received from " + str);
            }
            long jF2 = this.f92881b.f() - jF;
            if (jF2 <= this.f92888i) {
                this.f92882c.a(bVarD);
                long jD = bVarD.d();
                s7.i iVar2 = this.f92883d;
                if (iVar2 != null) {
                    iVar2.c(jD, jF2);
                }
                this.f92889j.set(a.IDLE);
                this.f92890k.set(this.f92881b.f());
                return true;
            }
            throw new NTPSyncException("Ignoring response from " + str + " because the network latency (" + jF2 + " ms) is longer than the required value (" + this.f92888i + " ms");
        } catch (Throwable th) {
            try {
                s7.i iVar3 = this.f92883d;
                if (iVar3 != null) {
                    iVar3.b(str, th);
                    Unit unit = Unit.f107790a;
                }
                return false;
            } finally {
                this.f92889j.set(a.IDLE);
                this.f92890k.set(this.f92881b.f());
            }
        }
    }

    private static final void l(k kVar) {
        kVar.sync();
    }

    @Override // com.lyft.kronos.internal.ntp.h
    @m
    public s7.g a() {
        g();
        e.b bVarJ = j();
        if (bVarJ == null) {
            if (i() < this.f92886g) {
                return null;
            }
            c();
            return null;
        }
        long jE = bVarJ.e();
        if (jE >= this.f92887h && i() >= this.f92886g) {
            c();
        }
        return new s7.g(bVarJ.a(), Long.valueOf(jE));
    }

    @Override // com.lyft.kronos.internal.ntp.h
    public void c() {
        g();
        if (this.f92889j.get() != a.SYNCING) {
            this.f92891l.submit(new Runnable() { // from class: com.lyft.kronos.internal.ntp.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f92879a.sync();
                }
            });
        }
    }

    @Override // com.lyft.kronos.internal.ntp.h
    public /* bridge */ long d() {
        return super.d();
    }

    @Override // com.lyft.kronos.internal.ntp.h
    public void shutdown() {
        g();
        this.f92889j.set(a.STOPPED);
        this.f92891l.shutdown();
    }

    @Override // com.lyft.kronos.internal.ntp.h
    public boolean sync() {
        g();
        Iterator<String> it = this.f92884e.iterator();
        while (it.hasNext()) {
            if (k(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@l e sntpClient, @l s7.c deviceClock, @l f responseCache, @m s7.i iVar, @l List<String> ntpHosts, long j10) {
        this(sntpClient, deviceClock, responseCache, iVar, ntpHosts, j10, 0L, 0L, 0L, 448, null);
        Intrinsics.p(sntpClient, "sntpClient");
        Intrinsics.p(deviceClock, "deviceClock");
        Intrinsics.p(responseCache, "responseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@l e sntpClient, @l s7.c deviceClock, @l f responseCache, @m s7.i iVar, @l List<String> ntpHosts, long j10, long j11) {
        this(sntpClient, deviceClock, responseCache, iVar, ntpHosts, j10, j11, 0L, 0L, i5.R0, null);
        Intrinsics.p(sntpClient, "sntpClient");
        Intrinsics.p(deviceClock, "deviceClock");
        Intrinsics.p(responseCache, "responseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@l e sntpClient, @l s7.c deviceClock, @l f responseCache, @m s7.i iVar, @l List<String> ntpHosts, long j10, long j11, long j12) {
        this(sntpClient, deviceClock, responseCache, iVar, ntpHosts, j10, j11, j12, 0L, 256, null);
        Intrinsics.p(sntpClient, "sntpClient");
        Intrinsics.p(deviceClock, "deviceClock");
        Intrinsics.p(responseCache, "responseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
    }

    @JvmOverloads
    public k(@l e sntpClient, @l s7.c deviceClock, @l f responseCache, @m s7.i iVar, @l List<String> ntpHosts, long j10, long j11, long j12, long j13) {
        Intrinsics.p(sntpClient, "sntpClient");
        Intrinsics.p(deviceClock, "deviceClock");
        Intrinsics.p(responseCache, "responseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        this.f92880a = sntpClient;
        this.f92881b = deviceClock;
        this.f92882c = responseCache;
        this.f92883d = iVar;
        this.f92884e = ntpHosts;
        this.f92885f = j10;
        this.f92886g = j11;
        this.f92887h = j12;
        this.f92888i = j13;
        this.f92889j = new AtomicReference<>(a.IDLE);
        this.f92890k = new AtomicLong(0L);
        this.f92891l = Executors.newSingleThreadExecutor(new j());
    }

    public /* synthetic */ k(e eVar, s7.c cVar, f fVar, s7.i iVar, List list, long j10, long j11, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, cVar, fVar, iVar, list, (i10 & 32) != 0 ? s7.e.f118538a.e() : j10, (i10 & 64) != 0 ? s7.e.f118538a.c() : j11, (i10 & 128) != 0 ? s7.e.f118538a.a() : j12, (i10 & 256) != 0 ? s7.e.f118538a.b() : j13);
    }
}