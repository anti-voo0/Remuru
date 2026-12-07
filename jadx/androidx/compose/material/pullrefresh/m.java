package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.v0;
import androidx.compose.animation.f1;
import androidx.compose.material.ga;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.i3;
import androidx.compose.ui.graphics.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PullRefreshIndicatorTransform.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/material/pullrefresh/r;", "state", "", "scale", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;Z)Landroidx/compose/ui/g0;", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullRefreshIndicatorTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,65:1\n202#2,8:66\n249#2,14:74\n61#3:88\n70#4:89\n22#5:90\n65#6,10:91\n*S KotlinDebug\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n*L\n45#1:66,8\n45#1:74,14\n55#1:88\n55#1:89\n55#1:90\n60#1:91,10\n*E\n"})
public final class m {
    @ga
    @qd.l
    public static final g0 c(@qd.l g0 g0Var, @qd.l final r rVar, final boolean z10) {
        return i3.c(androidx.compose.ui.draw.q.d(g0Var, new k()), new Function1() { // from class: androidx.compose.material.pullrefresh.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.f(rVar, z10, (j3) obj);
            }
        });
    }

    public static /* synthetic */ g0 d(g0 g0Var, r rVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c(g0Var, rVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.ui.graphics.drawscope.c cVar) {
        g2.f32486b.getClass();
        int i10 = g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, i10);
            cVar.d6();
            f1.a(dVarJ5, jE);
            return Unit.f107790a;
        } catch (Throwable th) {
            f1.a(dVarJ5, jE);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(r rVar, boolean z10, j3 j3Var) {
        j3Var.n(rVar.j() - Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)));
        if (z10 && !rVar.l()) {
            float fA = v0.f().a(rVar.j() / rVar.m());
            if (fA < 0.0f) {
                fA = 0.0f;
            }
            if (fA > 1.0f) {
                fA = 1.0f;
            }
            j3Var.A(fA);
            j3Var.D(fA);
        }
        return Unit.f107790a;
    }
}