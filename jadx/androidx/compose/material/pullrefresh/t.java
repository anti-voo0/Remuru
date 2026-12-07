package androidx.compose.material.pullrefresh;

import androidx.compose.material.ga;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: PullRefreshState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"", "refreshing", "Lkotlin/Function0;", "", "onRefresh", "Landroidx/compose/ui/unit/i;", "refreshThreshold", "refreshingOffset", "Landroidx/compose/material/pullrefresh/r;", "b", "(ZLkotlin/jvm/functions/Function0;FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/pullrefresh/r;", "", "a", "F", "DragMultiplier", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullRefreshState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,241:1\n113#2:242\n1#3:243\n615#4:244\n612#4,6:245\n1047#5,3:251\n1050#5,3:255\n1047#5,6:259\n1047#5,6:265\n613#6:254\n75#7:258\n*S KotlinDebug\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshStateKt\n*L\n63#1:242\n65#1:244\n65#1:245,6\n65#1:251,3\n65#1:255,3\n76#1:259,6\n78#1:265,6\n65#1:254\n70#1:258\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f18790a = 0.5f;

    @k0(endOffset = 3214, key = -174977512, startOffset = 2296)
    @qd.l
    @ga
    @androidx.compose.runtime.q
    public static final r b(final boolean z10, @qd.l Function0<Unit> function0, float f10, float f11, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            f10 = b.f18722a.a();
        }
        if ((i11 & 8) != 0) {
            f11 = b.f18722a.b();
        }
        if (j0.G()) {
            j0.Q(-174977512, i10, -1, "androidx.compose.material.pullrefresh.rememberPullRefreshState (PullRefreshState.kt:61)");
        }
        if (androidx.compose.ui.unit.i.f(f10, 0) <= 0) {
            throw new IllegalArgumentException("The refresh trigger must be greater than zero!");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = y1.o(EmptyCoroutineContext.f108033a, h0Var);
            h0Var.h0(objR0);
        }
        r0 r0Var = (r0) objR0;
        d9 d9VarW = t8.w(function0, h0Var, (i10 >> 3) & 14);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(o1.m());
        floatRef.f108333a = eVar.va(f10);
        floatRef2.f108333a = eVar.va(f11);
        boolean zM = h0Var.M(r0Var);
        Object objR02 = h0Var.r0();
        if (zM || objR02 == aVar.a()) {
            objR02 = new r(r0Var, d9VarW, floatRef2.f108333a, floatRef.f108333a);
            h0Var.h0(objR02);
        }
        final r rVar = (r) objR02;
        boolean zT0 = h0Var.t0(rVar) | ((((i10 & 14) ^ 6) > 4 && h0Var.P(z10)) || (i10 & 6) == 4) | h0Var.R(floatRef.f108333a) | h0Var.R(floatRef2.f108333a);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            objR03 = new Function0() { // from class: androidx.compose.material.pullrefresh.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t.c(rVar, z10, floatRef, floatRef2);
                }
            };
            h0Var.h0(objR03);
        }
        y1.m((Function0) objR03, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(r rVar, boolean z10, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
        rVar.u(z10);
        rVar.w(floatRef.f108333a);
        rVar.v(floatRef2.f108333a);
        return Unit.f107790a;
    }
}