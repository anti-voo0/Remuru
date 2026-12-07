package androidx.compose.animation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\r8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001f\u001a\u00020\u0014*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlin/Function0;", "", "message", "", "f", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/animation/x2;", "targetData", "Lo0/n;", "lookaheadSize", "Lo0/g;", "topLeft", "structuralOffset", "", "targetBoundsProviderChanged", "g", "(Landroidx/compose/animation/x2;JJJZ)V", "Landroidx/compose/animation/w1;", "Landroidx/compose/animation/x;", "lastTargetBoundsProvider", "Lo0/j;", "e", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/x;)Lo0/j;", "animatedBounds", "c", "(Landroidx/compose/animation/x2;Lo0/j;)J", "a", "Z", "SharedTransitionDebug", "d", "(Landroidx/compose/animation/x2;)Lo0/j;", "targetBounds", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,601:1\n103#2:602\n35#2,5:603\n104#2:608\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n324#1:602\n324#1:603,5\n324#1:608\n*E\n"})
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7203a = false;

    public static final long c(@qd.l x2 x2Var, @qd.l o0.j jVar) {
        return o0.g.w(o0.g.v(jVar.E(), x2Var.b()), x2Var.a());
    }

    @qd.l
    public static final o0.j d(@qd.l x2 x2Var) {
        return o0.k.c(o0.g.w(x2Var.b(), x2Var.d()), x2Var.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j e(w1 w1Var, x xVar) {
        if (xVar == null) {
            return null;
        }
        List<x1> listE = w1Var.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (Intrinsics.g(listE.get(i10).e(), xVar)) {
                return xVar.ga();
            }
        }
        return null;
    }

    public static final void f(@qd.l Function0<String> function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(x2 x2Var, long j10, long j11, long j12, boolean z10) {
        if (!o0.g.l(x2Var.d(), j12) || !o0.n.k(x2Var.c(), j10) || z10) {
            x2Var.g(j10);
            x2Var.h(j12);
            if (z10) {
                x2Var.f(o0.g.v(o0.g.v(j11, j12), o0.g.v(x2Var.a(), x2Var.b())));
            }
        }
        x2Var.e(o0.g.v(j11, j12));
    }
}