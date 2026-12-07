package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;

/* JADX INFO: compiled from: AbstractTimeSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001a\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0080\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0010\u0010\u0006\u001a\u00020\u0005H\u0081\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0010\u0010\b\u001a\u00020\u0005H\u0081\b¢\u0006\u0004\b\b\u0010\u0007\u001a \u0010\f\u001a\u00060\tj\u0002`\n2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0081\b¢\u0006\u0004\b\f\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u0002H\u0081\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u0002H\u0081\b¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0010\u0010\u0011\u001a\u00020\u0002H\u0081\b¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0010\u0010\u0012\u001a\u00020\u0002H\u0081\b¢\u0006\u0004\b\u0012\u0010\u000f\u001a \u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005H\u0081\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0081\b¢\u0006\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/b;", "source", "", "d", "(Lkotlinx/coroutines/b;)V", "", "c", "()J", "e", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "l", "(Ljava/lang/Runnable;)Ljava/lang/Runnable;", "h", "()V", "i", "g", "k", "", "blocker", "nanos", "f", "(Ljava/lang/Object;J)V", "Ljava/lang/Thread;", "thread", "j", "(Ljava/lang/Thread;)V", "a", "Lkotlinx/coroutines/b;", "timeSource", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private static b f108953a;

    @InlineOnly
    private static final long c() {
        b bVar = f108953a;
        return bVar != null ? bVar.a() : System.currentTimeMillis();
    }

    public static final void d(@qd.m b bVar) {
        f108953a = bVar;
    }

    @InlineOnly
    private static final long e() {
        b bVar = f108953a;
        return bVar != null ? bVar.b() : System.nanoTime();
    }

    @InlineOnly
    private static final void f(Object obj, long j10) {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.c(obj, j10);
        } else {
            LockSupport.parkNanos(obj, j10);
        }
    }

    @InlineOnly
    private static final void g() {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.d();
        }
    }

    @InlineOnly
    private static final void h() {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.e();
        }
    }

    @InlineOnly
    private static final void i() {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.f();
        }
    }

    @InlineOnly
    private static final void j(Thread thread) {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.g(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }

    @InlineOnly
    private static final void k() {
        b bVar = f108953a;
        if (bVar != null) {
            bVar.h();
        }
    }

    @InlineOnly
    private static final Runnable l(Runnable runnable) {
        Runnable runnableI;
        b bVar = f108953a;
        return (bVar == null || (runnableI = bVar.i(runnable)) == null) ? runnable : runnableI;
    }
}