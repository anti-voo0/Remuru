package androidx.compose.animation;

import androidx.compose.animation.g2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001b\u0010\u0010R\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/animation/c;", "Landroidx/compose/animation/i1;", "Landroidx/compose/animation/x2;", "targetData", "Lo0/j;", "currentBounds", "<init>", "(Landroidx/compose/animation/x2;Lo0/j;)V", "Landroidx/compose/animation/x;", "previousTargetBoundsProvider", "Landroidx/compose/animation/g2$a;", "g", "(Landroidx/compose/animation/x;)Landroidx/compose/animation/g2$a;", "bounds", "", "i", "(Lo0/j;)V", "h", "()Landroidx/compose/animation/g2$a;", "c", "Landroidx/compose/animation/x2;", "e", "()Landroidx/compose/animation/x2;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "()Lo0/j;", "l", "", "Z", "j", "()Z", "k", "(Z)V", "alternativeTargetConfigured", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchRemovedDuringTransition\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n33#3,4:605\n33#3,4:609\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchRemovedDuringTransition\n*L\n517#1:602\n517#1:603,2\n525#1:605,4\n537#1:609,4\n*E\n"})
public final class c extends i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6345f = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x2 f6346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f6347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6348e;

    public c(@qd.l x2 x2Var, @qd.l o0.j jVar) {
        super(null);
        this.f6346c = x2Var;
        this.f6347d = y8.g(jVar, null, 2, null);
    }

    private void l(o0.j jVar) {
        this.f6347d.setValue(jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.i1, androidx.compose.animation.g2.a
    @qd.l
    public o0.j c() {
        return (o0.j) this.f6347d.getValue();
    }

    @Override // androidx.compose.animation.i1, androidx.compose.animation.g2.a
    @qd.l
    public x2 e() {
        return this.f6346c;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a g(@qd.m x xVar) {
        return new b(xVar, this.f6346c, c());
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a h() {
        return this;
    }

    @Override // androidx.compose.animation.g2.a
    public void i(@qd.l o0.j jVar) {
        l(jVar);
    }

    public final boolean j() {
        return this.f6348e;
    }

    public final void k(boolean z10) {
        this.f6348e = z10;
    }
}