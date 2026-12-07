package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.x1;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J/\u0010\u001a\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\n\u0010\u000f\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lkotlinx/coroutines/scheduling/g;", "Lkotlinx/coroutines/x1;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lkotlinx/coroutines/scheduling/a;", "V0", "()Lkotlinx/coroutines/scheduling/a;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "w0", "", "Lkotlinx/coroutines/scheduling/TaskContext;", "tailDispatch", "W0", "(Ljava/lang/Runnable;ZZ)V", "close", "()V", "m1", "timeout", "h1", "(J)V", "b1", "d", "I", "e", "f", "J", "g", "Ljava/lang/String;", "h", "Lkotlinx/coroutines/scheduling/a;", "coroutineScheduler", "Ljava/util/concurrent/Executor;", "U0", "()Ljava/util/concurrent/Executor;", "executor", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class g extends x1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f110640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f110641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f110642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f110643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private a f110644h;

    public g() {
        this(0, 0, 0L, null, 15, null);
    }

    private final a V0() {
        return new a(this.f110640d, this.f110641e, this.f110642f, this.f110643g);
    }

    @Override // kotlinx.coroutines.x1
    @qd.l
    public Executor U0() {
        return this.f110644h;
    }

    public final void W0(@qd.l Runnable runnable, boolean z10, boolean z11) {
        this.f110644h.o(runnable, z10, z11);
    }

    public final void b1() {
        m1();
    }

    @Override // kotlinx.coroutines.x1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.f110644h.close();
    }

    public final synchronized void h1(long j10) {
        this.f110644h.Z(j10);
    }

    public final synchronized void m1() {
        this.f110644h.Z(1000L);
        this.f110644h = V0();
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        a.p(this.f110644h, runnable, false, false, 6, null);
    }

    @Override // kotlinx.coroutines.m0
    public void w0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        a.p(this.f110644h, runnable, false, true, 2, null);
    }

    public /* synthetic */ g(int i10, int i11, long j10, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? k.f110650c : i10, (i12 & 2) != 0 ? k.f110651d : i11, (i12 & 4) != 0 ? k.f110652e : j10, (i12 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public g(int i10, int i11, long j10, @qd.l String str) {
        this.f110640d = i10;
        this.f110641e = i11;
        this.f110642f = j10;
        this.f110643g = str;
        this.f110644h = V0();
    }
}