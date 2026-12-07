package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.a1;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.x1;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0005j\u0002`\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlinx/coroutines/scheduling/c;", "Lkotlinx/coroutines/x1;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "command", "", "execute", "(Ljava/lang/Runnable;)V", "", "parallelism", "", "name", "Lkotlinx/coroutines/m0;", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/Runnable;", "block", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "w0", "close", "toString", "()Ljava/lang/String;", "e", "Lkotlinx/coroutines/m0;", "default", "U0", "()Ljava/util/concurrent/Executor;", "executor", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c extends x1 implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final c f110636d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final m0 f110637e;

    static {
        l lVar = l.f110656c;
        int iA = a1.a();
        f110637e = m0.N0(lVar, a1.g("kotlinx.coroutines.io.parallelism", 64 < iA ? iA : 64, 0, 0, 12, null), null, 2, null);
    }

    private c() {
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public m0 M0(int i10, @qd.m String str) {
        return l.f110656c.M0(i10, str);
    }

    @Override // kotlinx.coroutines.x1
    @qd.l
    public Executor U0() {
        return this;
    }

    @Override // kotlinx.coroutines.x1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(@qd.l Runnable runnable) {
        q0(EmptyCoroutineContext.f108033a, runnable);
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        f110637e.q0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.m0
    @h2
    public void w0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        f110637e.w0(coroutineContext, runnable);
    }
}