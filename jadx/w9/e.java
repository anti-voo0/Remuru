package w9;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: EventsThrottle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lw9/e;", "", "<init>", "()V", "", "threshold", "Lkotlin/Function0;", "", "event", "a", "(JLkotlin/jvm/functions/Function0;)V", "b", "J", "DEFAULT_THRESHOLD", "c", "lastEventTimeMs", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final e f119499a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f119500b = 300;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f119501c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f119502d = 8;

    private e() {
    }

    public static /* synthetic */ void b(e eVar, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 300;
        }
        eVar.a(j10, function0);
    }

    public final void a(long j10, @l Function0<Unit> event) {
        Intrinsics.p(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f119501c >= j10) {
            event.invoke();
        }
        f119501c = jCurrentTimeMillis;
    }
}