package s7;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AndroidClockFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ls7/a;", "", "<init>", "()V", "Ls7/c;", "a", "()Ls7/c;", "Landroid/content/Context;", "context", "Ls7/i;", "syncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "Ls7/f;", "h", "(Landroid/content/Context;Ls7/i;Ljava/util/List;JJJJ)Ls7/f;", "kronos-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f118533a = new a();

    private a() {
    }

    @JvmStatic
    @l
    public static final c a() {
        return new t7.a();
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f b(@l Context context) {
        Intrinsics.p(context, "context");
        return i(context, null, null, 0L, 0L, 0L, 0L, 126, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f c(@l Context context, @m i iVar) {
        Intrinsics.p(context, "context");
        return i(context, iVar, null, 0L, 0L, 0L, 0L, 124, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f d(@l Context context, @m i iVar, @l List<String> ntpHosts) {
        Intrinsics.p(context, "context");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return i(context, iVar, ntpHosts, 0L, 0L, 0L, 0L, 120, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f e(@l Context context, @m i iVar, @l List<String> ntpHosts, long j10) {
        Intrinsics.p(context, "context");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return i(context, iVar, ntpHosts, j10, 0L, 0L, 0L, 112, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f f(@l Context context, @m i iVar, @l List<String> ntpHosts, long j10, long j11) {
        Intrinsics.p(context, "context");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return i(context, iVar, ntpHosts, j10, j11, 0L, 0L, 96, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f g(@l Context context, @m i iVar, @l List<String> ntpHosts, long j10, long j11, long j12) {
        Intrinsics.p(context, "context");
        Intrinsics.p(ntpHosts, "ntpHosts");
        return i(context, iVar, ntpHosts, j10, j11, j12, 0L, 64, null);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final f h(@l Context context, @m i iVar, @l List<String> ntpHosts, long j10, long j11, long j12, long j13) {
        Intrinsics.p(context, "context");
        Intrinsics.p(ntpHosts, "ntpHosts");
        t7.a aVar = new t7.a();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.lyft.kronos.shared_preferences", 0);
        Intrinsics.o(sharedPreferences, "getSharedPreferences(...)");
        return d.g(aVar, new t7.d(sharedPreferences), iVar, ntpHosts, j10, j11, j12, j13);
    }

    public static /* synthetic */ f i(Context context, i iVar, List list, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = null;
        }
        if ((i10 & 4) != 0) {
            list = e.f118538a.d();
        }
        if ((i10 & 8) != 0) {
            j10 = e.f118538a.e();
        }
        if ((i10 & 16) != 0) {
            j11 = e.f118538a.c();
        }
        if ((i10 & 32) != 0) {
            j12 = e.f118538a.a();
        }
        if ((i10 & 64) != 0) {
            j13 = e.f118538a.b();
        }
        long j14 = j13;
        long j15 = j12;
        long j16 = j11;
        return h(context, iVar, list, j10, j16, j15, j14);
    }
}