package kotlinx.coroutines.scheduling;

import androidx.media3.exoplayer.audio.z1;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.a1;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n*\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010\"\u0016\u0010\u001c\u001a\u00020\u00198\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001f\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u0018\u0010!\u001a\u00060\u0000j\u0002`\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010\u001e\"\u001d\u0010#\u001a\u00060\u0000j\u0002`\u0001*\u00020\n8À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\"*\f\b\u0000\u0010$\"\u00020\u00002\u00020\u0000¨\u0006%"}, d2 = {"", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "", "d", "(Z)Ljava/lang/String;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "submissionTime", "Lkotlinx/coroutines/scheduling/i;", "b", "(Ljava/lang/Runnable;JZ)Lkotlinx/coroutines/scheduling/i;", "a", "Ljava/lang/String;", "DEFAULT_SCHEDULER_NAME", "J", "WORK_STEALING_TIME_RESOLUTION_NS", "", "c", "I", "CORE_POOL_SIZE", "MAX_POOL_SIZE", "e", "IDLE_WORKER_KEEP_ALIVE_NS", "Lkotlinx/coroutines/scheduling/h;", "f", "Lkotlinx/coroutines/scheduling/h;", "schedulerTimeSource", "g", "Z", "NonBlockingContext", "h", "BlockingContext", "(Lkotlinx/coroutines/scheduling/i;)Z", "isBlocking", "TaskContext", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final String f110648a = a1.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public static final long f110649b = a1.h("kotlinx.coroutines.scheduler.resolution.ns", z1.f51198z, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public static final int f110650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public static final int f110651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public static final long f110652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static h f110653f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f110654g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f110655h = true;

    static {
        int iA = a1.a();
        f110650c = a1.g("kotlinx.coroutines.scheduler.core.pool.size", iA < 2 ? 2 : iA, 1, 0, 8, null);
        f110651d = a1.g("kotlinx.coroutines.scheduler.max.pool.size", a.f110615v, 0, a.f110615v, 4, null);
        f110652e = TimeUnit.SECONDS.toNanos(a1.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
        f110653f = f.f110639a;
    }

    @qd.l
    public static final i b(@qd.l Runnable runnable, long j10, boolean z10) {
        return new j(runnable, j10, z10);
    }

    public static final boolean c(@qd.l i iVar) {
        return iVar.f110646b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(boolean z10) {
        return z10 ? "Blocking" : "Non-blocking";
    }
}