package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: LifecycleController.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/lifecycle/f0;", "", "Landroidx/lifecycle/d0;", "lifecycle", "Landroidx/lifecycle/d0$b;", "minState", "Landroidx/lifecycle/s;", "dispatchQueue", "Lkotlinx/coroutines/m2;", "parentJob", "<init>", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Landroidx/lifecycle/s;Lkotlinx/coroutines/m2;)V", "", "c", "(Lkotlinx/coroutines/m2;)V", "b", "()V", "a", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0$b;", "Landroidx/lifecycle/s;", "Landroidx/lifecycle/j0;", "d", "Landroidx/lifecycle/j0;", "observer", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.l0
@SourceDebugExtension({"SMAP\nLifecycleController.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n1#1,69:1\n55#1,3:70\n55#1,3:73\n*S KotlinDebug\n*F\n+ 1 LifecycleController.jvm.kt\nandroidx/lifecycle/LifecycleController\n*L\n47#1:70,3\n34#1:73,3\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d0 f46746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d0.b f46747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final s f46748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final j0 f46749d;

    public f0(@qd.l d0 lifecycle, @qd.l d0.b minState, @qd.l s dispatchQueue, @qd.l final kotlinx.coroutines.m2 parentJob) {
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.p(minState, "minState");
        Intrinsics.p(dispatchQueue, "dispatchQueue");
        Intrinsics.p(parentJob, "parentJob");
        this.f46746a = lifecycle;
        this.f46747b = minState;
        this.f46748c = dispatchQueue;
        j0 j0Var = new j0() { // from class: androidx.lifecycle.e0
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                f0.d(this.f46730a, parentJob, o0Var, aVar);
            }
        };
        this.f46749d = j0Var;
        if (lifecycle.d() != d0.b.DESTROYED) {
            lifecycle.c(j0Var);
        } else {
            m2.a.b(parentJob, null, 1, null);
            b();
        }
    }

    private final void c(kotlinx.coroutines.m2 m2Var) {
        m2.a.b(m2Var, null, 1, null);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f0 f0Var, kotlinx.coroutines.m2 m2Var, o0 source, d0.a aVar) {
        Intrinsics.p(source, "source");
        Intrinsics.p(aVar, "<unused var>");
        if (source.getLifecycle().d() == d0.b.DESTROYED) {
            m2.a.b(m2Var, null, 1, null);
            f0Var.b();
        } else if (source.getLifecycle().d().compareTo(f0Var.f46747b) < 0) {
            f0Var.f46748c.h();
        } else {
            f0Var.f46748c.i();
        }
    }

    @androidx.annotation.l0
    public final void b() {
        this.f46746a.g(this.f46749d);
        this.f46748c.g();
    }
}