package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.q1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u0011*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ#\u0010\u001f\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ#\u0010 \u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/unit/v;", "lookaheadSize", "", "T8", "(J)Z", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "lookaheadCoordinates", "ub", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/h;", "b3", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/c;", "Landroidx/compose/ui/layout/a0;", "", "height", "q8", "(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I", "width", "F4", "a4", "e4", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApproachLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachLayoutModifierNode.kt\nandroidx/compose/ui/layout/ApproachLayoutModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public interface f extends androidx.compose.ui.node.g0 {

    /* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "intrinsicMeasurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class a implements q1.a {
        a() {
        }

        @Override // androidx.compose.ui.node.q1.a
        public final g1 a(h hVar, e1 e1Var, long j10) {
            return f.this.b3(hVar, e1Var, j10);
        }
    }

    /* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "intrinsicMeasurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class b implements q1.a {
        b() {
        }

        @Override // androidx.compose.ui.node.q1.a
        public final g1 a(h hVar, e1 e1Var, long j10) {
            return f.this.b3(hVar, e1Var, j10);
        }
    }

    /* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t2 f34103b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(t2 t2Var) {
            super(1);
            this.f34103b = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.P(aVar, this.f34103b, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "intrinsicMeasurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class d implements q1.a {
        d() {
        }

        @Override // androidx.compose.ui.node.q1.a
        public final g1 a(h hVar, e1 e1Var, long j10) {
            return f.this.b3(hVar, e1Var, j10);
        }
    }

    /* JADX INFO: compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "intrinsicMeasurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    static final class e implements q1.a {
        e() {
        }

        @Override // androidx.compose.ui.node.q1.a
        public final g1 a(h hVar, e1 e1Var, long j10) {
            return f.this.b3(hVar, e1Var, j10);
        }
    }

    default int F4(@qd.l androidx.compose.ui.layout.c cVar, @qd.l a0 a0Var, int i10) {
        androidx.compose.ui.node.m1 m1VarAb = z().Ab();
        Intrinsics.m(m1VarAb);
        androidx.compose.ui.node.v0 v0VarG6 = m1VarAb.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.y2() ? androidx.compose.ui.node.q1.f34778a.e(new d(), cVar, a0Var, i10) : a0Var.K0(i10);
    }

    boolean T8(long j10);

    default int a4(@qd.l androidx.compose.ui.layout.c cVar, @qd.l a0 a0Var, int i10) {
        androidx.compose.ui.node.m1 m1VarAb = z().Ab();
        Intrinsics.m(m1VarAb);
        androidx.compose.ui.node.v0 v0VarG6 = m1VarAb.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.y2() ? androidx.compose.ui.node.q1.f34778a.c(new b(), cVar, a0Var, i10) : a0Var.Y0(i10);
    }

    @qd.l
    g1 b3(@qd.l h hVar, @qd.l e1 e1Var, long j10);

    default int e4(@qd.l androidx.compose.ui.layout.c cVar, @qd.l a0 a0Var, int i10) {
        androidx.compose.ui.node.m1 m1VarAb = z().Ab();
        Intrinsics.m(m1VarAb);
        androidx.compose.ui.node.v0 v0VarG6 = m1VarAb.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.y2() ? androidx.compose.ui.node.q1.f34778a.a(new a(), cVar, a0Var, i10) : a0Var.r0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    default g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        t2 t2VarZ0 = e1Var.Z0(j10);
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new c(t2VarZ0), 4, null);
    }

    default int q8(@qd.l androidx.compose.ui.layout.c cVar, @qd.l a0 a0Var, int i10) {
        androidx.compose.ui.node.m1 m1VarAb = z().Ab();
        Intrinsics.m(m1VarAb);
        androidx.compose.ui.node.v0 v0VarG6 = m1VarAb.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.y2() ? androidx.compose.ui.node.q1.f34778a.g(new e(), cVar, a0Var, i10) : a0Var.U0(i10);
    }

    default boolean ub(@qd.l t2.a aVar, @qd.l j0 j0Var) {
        return false;
    }
}