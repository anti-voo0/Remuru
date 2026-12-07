package androidx.compose.animation.core;

import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R+\u0010\u0016\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/core/y1;", "S", "Landroidx/compose/animation/core/z3;", "initialState", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/n3;", "transition", "", "g", "(Landroidx/compose/animation/core/n3;)V", "h", "()V", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "a", "()Ljava/lang/Object;", "d", "currentState", "b", "j", "targetState", "", "i", "()Z", "isIdle", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/MutableTransitionState\n*L\n168#1:2189\n168#1:2190,2\n180#1:2192\n180#1:2193,2\n*E\n"})
public final class y1<S> extends z3<S> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7022e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f7023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f7024d;

    public y1(S s10) {
        super(null);
        this.f7023c = y8.g(s10, null, 2, null);
        this.f7024d = y8.g(s10, null, 2, null);
    }

    @Override // androidx.compose.animation.core.z3
    public S a() {
        return (S) this.f7023c.getValue();
    }

    @Override // androidx.compose.animation.core.z3
    public S b() {
        return (S) this.f7024d.getValue();
    }

    @Override // androidx.compose.animation.core.z3
    public void d(S s10) {
        this.f7023c.setValue(s10);
    }

    @Override // androidx.compose.animation.core.z3
    public void g(@qd.l n3<S> n3Var) {
    }

    @Override // androidx.compose.animation.core.z3
    public void h() {
    }

    public final boolean i() {
        return Intrinsics.g(this.f7023c.getValue(), this.f7024d.getValue()) && !c();
    }

    @Override // androidx.compose.animation.core.z3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void f(S s10) {
        this.f7024d.setValue(s10);
    }
}