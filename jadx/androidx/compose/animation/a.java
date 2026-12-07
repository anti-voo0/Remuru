package androidx.compose.animation;

import androidx.compose.animation.g2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001d\u0010(\"\u0004\b)\u0010\u001c¨\u0006*"}, d2 = {"Landroidx/compose/animation/a;", "Landroidx/compose/animation/i1;", "Landroidx/compose/animation/x2;", "targetData", "Landroidx/compose/animation/x;", "targetBoundsProvider", "Lo0/j;", "currentBounds", "<init>", "(Landroidx/compose/animation/x2;Landroidx/compose/animation/x;Lo0/j;)V", "previousTargetBoundsProvider", "Landroidx/compose/animation/g2$a;", "g", "(Landroidx/compose/animation/x;)Landroidx/compose/animation/g2$a;", "Landroidx/compose/animation/w1;", "sharedElement", "Lo0/n;", "lookaheadSize", "Lo0/g;", "topLeft", "structuralOffset", "a", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/x;JJJ)Landroidx/compose/animation/g2$a;", "h", "()Landroidx/compose/animation/g2$a;", "bounds", "", "i", "(Lo0/j;)V", "c", "Landroidx/compose/animation/x2;", "e", "()Landroidx/compose/animation/x2;", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "j", "()Landroidx/compose/animation/x;", "l", "(Landroidx/compose/animation/x;)V", "()Lo0/j;", "k", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchConfigured\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n85#2:605\n117#2,2:606\n33#3,4:608\n33#3,4:613\n1#4:612\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/ActiveMatchConfigured\n*L\n449#1:602\n449#1:603,2\n453#1:605\n453#1:606,2\n480#1:608,4\n505#1:613,4\n*E\n"})
public final class a extends i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6300f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x2 f6301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f6302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f6303e;

    public a(@qd.l x2 x2Var, @qd.l x xVar, @qd.l o0.j jVar) {
        super(null);
        this.f6301c = x2Var;
        this.f6302d = y8.g(xVar, null, 2, null);
        this.f6303e = y8.g(jVar, null, 2, null);
    }

    private void k(o0.j jVar) {
        this.f6303e.setValue(jVar);
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a a(@qd.l w1 w1Var, @qd.l x xVar, long j10, long j11, long j12) {
        h2.g(this.f6301c, j10, j11, j12, !Intrinsics.g(j(), xVar));
        l(xVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.i1, androidx.compose.animation.g2.a
    @qd.l
    public o0.j c() {
        return (o0.j) this.f6303e.getValue();
    }

    @Override // androidx.compose.animation.i1, androidx.compose.animation.g2.a
    @qd.l
    public x2 e() {
        return this.f6301c;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a g(@qd.m x xVar) {
        return this;
    }

    @Override // androidx.compose.animation.g2.a
    @qd.l
    public g2.a h() {
        o0.j jVarF2 = j().F2(o0.k.c(o0.g.w(this.f6301c.a(), this.f6301c.d()), this.f6301c.c()));
        if (jVarF2 == null) {
            return j1.f7263b;
        }
        x2 x2Var = new x2(jVarF2.z(), this.f6301c.b(), o0.g.v(jVarF2.E(), this.f6301c.a()), null);
        x2Var.e(this.f6301c.a());
        return new c(x2Var, c());
    }

    @Override // androidx.compose.animation.g2.a
    public void i(@qd.l o0.j jVar) {
        k(jVar);
    }

    @qd.l
    public final x j() {
        return (x) this.f6302d.getValue();
    }

    public final void l(@qd.l x xVar) {
        this.f6302d.setValue(xVar);
    }
}