package androidx.lifecycle;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: DispatchQueue.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/s;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "", "f", "(Ljava/lang/Runnable;)V", "h", "i", "g", "e", "", "b", "()Z", "Lkotlin/coroutines/CoroutineContext;", "context", "c", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "a", "Z", "paused", "finished", "isDraining", "Ljava/util/Queue;", "d", "Ljava/util/Queue;", "queue", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchQueue.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchQueue.jvm.kt\nandroidx/lifecycle/DispatchQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46917c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f46915a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Queue<Runnable> f46918d = new ArrayDeque();

    public static void a(s sVar, Runnable runnable) {
        sVar.f(runnable);
    }

    private static final void d(s sVar, Runnable runnable) {
        sVar.f(runnable);
    }

    @androidx.annotation.l0
    private final void f(Runnable runnable) {
        if (!this.f46918d.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        e();
    }

    @androidx.annotation.l0
    public final boolean b() {
        return this.f46916b || !this.f46915a;
    }

    @androidx.annotation.d
    public final void c(@qd.l CoroutineContext context, @qd.l final Runnable runnable) {
        Intrinsics.p(context, "context");
        Intrinsics.p(runnable, "runnable");
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        if (w2VarU0.H0(context) || b()) {
            w2VarU0.q0(context, new Runnable() { // from class: androidx.lifecycle.r
                @Override // java.lang.Runnable
                public final void run() {
                    s.a(this.f46912a, runnable);
                }
            });
        } else {
            f(runnable);
        }
    }

    @androidx.annotation.l0
    public final void e() {
        if (this.f46917c) {
            return;
        }
        try {
            this.f46917c = true;
            while (!this.f46918d.isEmpty() && b()) {
                Runnable runnablePoll = this.f46918d.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            }
        } finally {
            this.f46917c = false;
        }
    }

    @androidx.annotation.l0
    public final void g() {
        this.f46916b = true;
        e();
    }

    @androidx.annotation.l0
    public final void h() {
        this.f46915a = true;
    }

    @androidx.annotation.l0
    public final void i() {
        if (this.f46915a) {
            if (this.f46916b) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.f46915a = false;
            e();
        }
    }
}