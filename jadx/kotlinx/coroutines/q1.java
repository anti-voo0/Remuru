package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\fR\u0014\u0010*\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\nR\u0011\u0010+\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\fR\u0011\u0010-\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b,\u0010\fR\u0011\u0010/\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010\f¨\u00060"}, d2 = {"Lkotlinx/coroutines/q1;", "Lkotlinx/coroutines/m0;", "<init>", "()V", "", "unconfined", "", "W0", "(Z)J", "F1", "()J", "I1", "()Z", "J1", "Lkotlinx/coroutines/g1;", "task", "", "b1", "(Lkotlinx/coroutines/g1;)V", "m1", "(Z)V", "U0", "", "parallelism", "", "name", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "shutdown", "c", "J", "useCount", "d", "Z", "shared", "Lkotlin/collections/ArrayDeque;", "e", "Lkotlin/collections/ArrayDeque;", "unconfinedQueue", "u1", "isEmpty", "h1", "nextTime", "isActive", "y1", "isUnconfinedLoopActive", "B1", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
public abstract class q1 extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f110561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f110562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private ArrayDeque<g1<?>> f110563e;

    public static /* synthetic */ void V0(q1 q1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        q1Var.U0(z10);
    }

    private final long W0(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void r1(q1 q1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        q1Var.m1(z10);
    }

    public final boolean B1() {
        ArrayDeque<g1<?>> arrayDeque = this.f110563e;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    public long F1() {
        return !I1() ? Long.MAX_VALUE : 0L;
    }

    public final boolean I1() {
        g1 g1Var;
        ArrayDeque<g1<?>> arrayDeque = this.f110563e;
        if (arrayDeque == null || (g1Var = (g1) arrayDeque.F()) == null) {
            return false;
        }
        g1Var.run();
        return true;
    }

    public boolean J1() {
        return false;
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public final m0 M0(int i10, @qd.m String str) {
        kotlinx.coroutines.internal.y.a(i10);
        return kotlinx.coroutines.internal.y.b(this, str);
    }

    public final void U0(boolean z10) {
        long jW0 = this.f110561c - W0(z10);
        this.f110561c = jW0;
        if (jW0 <= 0 && this.f110562d) {
            shutdown();
        }
    }

    public final void b1(@qd.l g1<?> g1Var) {
        ArrayDeque<g1<?>> arrayDeque = this.f110563e;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
            this.f110563e = arrayDeque;
        }
        arrayDeque.addLast(g1Var);
    }

    protected long h1() {
        ArrayDeque<g1<?>> arrayDeque = this.f110563e;
        return (arrayDeque == null || arrayDeque.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final boolean isActive() {
        return this.f110561c > 0;
    }

    public final void m1(boolean z10) {
        this.f110561c += W0(z10);
        if (z10) {
            return;
        }
        this.f110562d = true;
    }

    public void shutdown() {
    }

    protected boolean u1() {
        return B1();
    }

    public final boolean y1() {
        return this.f110561c >= 4294967296L;
    }
}