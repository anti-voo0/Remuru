package androidx.compose.foundation;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Overscroll.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010)\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/foundation/c7;", "Landroidx/compose/foundation/f5;", "", "attachNode", "eventHandlingEnabled", "innerOverscrollEffect", "<init>", "(ZZLandroidx/compose/foundation/f5;)V", "Lo0/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "Lkotlin/Function1;", "performScroll", "C", "(JILkotlin/jvm/functions/Function1;)J", "Landroidx/compose/ui/unit/d0;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "", "D", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "b", "c", "Landroidx/compose/foundation/f5;", "Landroidx/compose/ui/node/j;", "d", "Landroidx/compose/ui/node/j;", "z", "()Landroidx/compose/ui/node/j;", "node", "A", "()Z", "isInProgress", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c7 implements f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final f5 f7853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.j f7854d;

    /* JADX INFO: compiled from: Overscroll.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/c7$a", "Landroidx/compose/ui/g0$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends g0.d {
        a() {
        }
    }

    public c7(boolean z10, boolean z11, @qd.l f5 f5Var) {
        this.f7851a = z10;
        this.f7852b = z11;
        this.f7853c = f5Var;
        this.f7854d = z10 ? f5Var.z() : new a();
    }

    @Override // androidx.compose.foundation.f5
    public boolean A() {
        return this.f7853c.A();
    }

    @Override // androidx.compose.foundation.f5
    public long C(long j10, int i10, @qd.l Function1<? super o0.g, o0.g> function1) {
        return this.f7852b ? this.f7853c.C(j10, i10, function1) : function1.invoke(o0.g.d(j10)).B();
    }

    @Override // androidx.compose.foundation.f5
    @qd.m
    public Object D(long j10, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super androidx.compose.ui.unit.d0>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        if (this.f7852b) {
            Object objD = this.f7853c.D(j10, function2, continuation);
            return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
        }
        Object objInvoke = function2.invoke(androidx.compose.ui.unit.d0.b(j10), continuation);
        return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7)) {
            return false;
        }
        c7 c7Var = (c7) obj;
        return this.f7851a == c7Var.f7851a && this.f7852b == c7Var.f7852b && Intrinsics.g(this.f7853c, c7Var.f7853c);
    }

    public int hashCode() {
        return this.f7853c.hashCode() + androidx.compose.animation.y2.a(this.f7852b, Boolean.hashCode(this.f7851a) * 31, 31);
    }

    @Override // androidx.compose.foundation.f5
    @qd.l
    public androidx.compose.ui.node.j z() {
        return this.f7854d;
    }
}