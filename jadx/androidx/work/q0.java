package androidx.work;

import androidx.work.p0;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PeriodicWorkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a,\u0010\u0007\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a$\u0010\n\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a<\u0010\u000e\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a,\u0010\u0010\u001a\u00020\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/c0;", "W", "", "repeatInterval", "Ljava/util/concurrent/TimeUnit;", "repeatIntervalTimeUnit", "Landroidx/work/p0$a;", "a", "(JLjava/util/concurrent/TimeUnit;)Landroidx/work/p0$a;", "Ljava/time/Duration;", "c", "(Ljava/time/Duration;)Landroidx/work/p0$a;", "flexTimeInterval", "flexTimeIntervalUnit", "b", "(JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)Landroidx/work/p0$a;", "d", "(Ljava/time/Duration;Ljava/time/Duration;)Landroidx/work/p0$a;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class q0 {
    public static final <W extends c0> p0.a a(long j10, TimeUnit repeatIntervalTimeUnit) {
        Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        Intrinsics.P();
        throw null;
    }

    public static final <W extends c0> p0.a b(long j10, TimeUnit repeatIntervalTimeUnit, long j11, TimeUnit flexTimeIntervalUnit) {
        Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        Intrinsics.p(flexTimeIntervalUnit, "flexTimeIntervalUnit");
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.x0(26)
    public static final <W extends c0> p0.a c(Duration repeatInterval) {
        Intrinsics.p(repeatInterval, "repeatInterval");
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.x0(26)
    public static final <W extends c0> p0.a d(Duration repeatInterval, Duration flexTimeInterval) {
        Intrinsics.p(repeatInterval, "repeatInterval");
        Intrinsics.p(flexTimeInterval, "flexTimeInterval");
        Intrinsics.P();
        throw null;
    }
}