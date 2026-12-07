package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StyleModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0004R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/style/q;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "<init>", "()V", "Landroidx/compose/foundation/style/h;", "hc", "()Landroidx/compose/foundation/style/h;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "Pb", "Landroidx/compose/foundation/style/z;", "p", "Landroidx/compose/foundation/style/z;", "ic", "()Landroidx/compose/foundation/style/z;", "kc", "(Landroidx/compose/foundation/style/z;)V", "outerNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleInnerNode\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,994:1\n27#2:995\n27#2:996\n27#2:997\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleInnerNode\n*L\n901#1:995\n902#1:996\n910#1:997\n*E\n"})
public final class q extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f13008q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private z f13009p;

    private final h hc() {
        z zVar = this.f13009p;
        Intrinsics.m(zVar);
        return z.ad(zVar, 1, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jc(t2 t2Var, float f10, float f11, t2.a aVar) {
        t2.a.P(aVar, t2Var, Math.round(f10), Math.round(f11), 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() throws Throwable {
        r2 r2VarA = s2.a(this, "StyleOuterNode");
        Intrinsics.n(r2VarA, "null cannot be cast to non-null type androidx.compose.foundation.style.StyleOuterNode");
        z zVar = (z) r2VarA;
        zVar.jd(this);
        this.f13009p = zVar;
        zVar.dd(true);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        h hVarHc = hc();
        final float fT0 = hVarHc.t0() + hVarHc.H0();
        float fT02 = hVarHc.t0() + hVarHc.F0();
        final float fT03 = hVarHc.t0() + hVarHc.L0();
        float fT04 = hVarHc.t0() + hVarHc.E0();
        int iRound = Math.round(fT02 + fT0);
        int iRound2 = Math.round(fT04 + fT03);
        final t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(j10, -iRound, -iRound2));
        return h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, t2VarZ0.w1() + iRound), androidx.compose.ui.unit.d.h(j10, t2VarZ0.t1() + iRound2), null, new Function1() { // from class: androidx.compose.foundation.style.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q.jc(t2VarZ0, fT0, fT03, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.m
    public final z ic() {
        return this.f13009p;
    }

    public final void kc(@qd.m z zVar) {
        this.f13009p = zVar;
    }
}