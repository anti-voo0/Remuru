package s7;

import androidx.media3.extractor.ts.c0;
import com.lyft.kronos.internal.ntp.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ClockFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ls7/d;", "", "<init>", "()V", "Ls7/c;", "localClock", "Ls7/j;", "syncResponseCache", "Ls7/i;", "syncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "Ls7/f;", "g", "(Ls7/c;Ls7/j;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final d f118537a = new d();

    private d() {
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f a(@l c localClock, @l j syncResponseCache) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        return h(localClock, syncResponseCache, null, null, 0L, 0L, 0L, 0L, 252, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f b(@l c localClock, @l j syncResponseCache, @m i iVar) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        return h(localClock, syncResponseCache, iVar, null, 0L, 0L, 0L, 0L, 248, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f c(@l c localClock, @l j syncResponseCache, @m i iVar, @l List<String> ntpHosts) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return h(localClock, syncResponseCache, iVar, ntpHosts, 0L, 0L, 0L, 0L, c0.A, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f d(@l c localClock, @l j syncResponseCache, @m i iVar, @l List<String> ntpHosts, long j10) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return h(localClock, syncResponseCache, iVar, ntpHosts, j10, 0L, 0L, 0L, 224, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f e(@l c localClock, @l j syncResponseCache, @m i iVar, @l List<String> ntpHosts, long j10, long j11) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return h(localClock, syncResponseCache, iVar, ntpHosts, j10, j11, 0L, 0L, 192, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f f(@l c localClock, @l j syncResponseCache, @m i iVar, @l List<String> ntpHosts, long j10, long j11, long j12) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return h(localClock, syncResponseCache, iVar, ntpHosts, j10, j11, j12, 0L, 128, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f g(@l c localClock, @l j syncResponseCache, @m i iVar, @l List<String> ntpHosts, long j10, long j11, long j12, long j13) {
        Intrinsics.p(localClock, "localClock");
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(ntpHosts, "ntpHosts");
        if (localClock instanceof f) {
            throw new IllegalArgumentException("Local clock should implement Clock instead of KronosClock");
        }
        return new t7.c(new k(new com.lyft.kronos.internal.ntp.e(localClock, new com.lyft.kronos.internal.ntp.d(), new com.lyft.kronos.internal.ntp.b()), localClock, new com.lyft.kronos.internal.ntp.g(syncResponseCache, localClock), iVar, ntpHosts, j10, j11, j12, j13), localClock);
    }

    public static /* synthetic */ f h(c cVar, j jVar, i iVar, List list, long j10, long j11, long j12, long j13, int i10, Object obj) {
        return g(cVar, jVar, (i10 & 4) != 0 ? null : iVar, (i10 & 8) != 0 ? e.f118538a.d() : list, (i10 & 16) != 0 ? e.f118538a.e() : j10, (i10 & 32) != 0 ? e.f118538a.c() : j11, (i10 & 64) != 0 ? e.f118538a.a() : j12, (i10 & 128) != 0 ? e.f118538a.b() : j13);
    }
}