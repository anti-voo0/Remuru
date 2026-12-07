package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.a4;
import androidx.compose.animation.core.v0;
import androidx.compose.animation.f1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q1;
import androidx.compose.material.c6;
import androidx.compose.material.ca;
import androidx.compose.material.fa;
import androidx.compose.material.ga;
import androidx.compose.material.sc;
import androidx.compose.material.xg;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y;
import androidx.compose.runtime.z0;
import androidx.compose.ui.draw.f0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.f4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.node.g;
import androidx.compose.ui.semantics.k0;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PullRefreshIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u001c\u001a\u00020\n*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\"\u0014\u0010-\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010#\"\u0014\u0010/\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#\"\u0014\u00101\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010#\"\u0014\u00102\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#\"\u0014\u00103\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#\"\u0014\u00105\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010#\"\u0014\u00107\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010#\"\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0010088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>²\u0006\f\u0010<\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, d2 = {"", "refreshing", "Landroidx/compose/material/pullrefresh/r;", "state", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "scale", "", "o", "(ZLandroidx/compose/material/pullrefresh/r;Landroidx/compose/ui/g0;JJZLandroidx/compose/runtime/h0;II)V", "color", "i", "(Landroidx/compose/material/pullrefresh/r;JLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V", "", "progress", "Landroidx/compose/material/pullrefresh/a;", "h", "(F)Landroidx/compose/material/pullrefresh/a;", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/d4;", "arrow", "Lo0/j;", "bounds", "alpha", "values", "t", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Lo0/j;JFLandroidx/compose/material/pullrefresh/a;)V", "", "a", "I", "CrossfadeDurationMs", "b", "F", "MaxProgressArc", "Landroidx/compose/ui/unit/i;", "c", "IndicatorSize", "Landroidx/compose/foundation/shape/n;", "d", "Landroidx/compose/foundation/shape/n;", "SpinnerShape", "e", "ArcRadius", "f", "StrokeWidth", "g", "ArrowWidth", "ArrowHeight", "Elevation", "j", "MinAlpha", "k", "MaxAlpha", "Landroidx/compose/animation/core/a4;", "l", "Landroidx/compose/animation/core/a4;", "AlphaTween", "showElevation", "targetAlpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullRefreshIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshIndicator.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 11 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 16 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 17 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,228:1\n1047#2,6:229\n1047#2,3:278\n1050#2,3:282\n1047#2,6:285\n1047#2,6:291\n75#3:235\n113#4:236\n113#4:409\n118#4:410\n118#4:411\n113#4:412\n113#4:413\n113#4:414\n70#5:237\n67#5,9:238\n77#5:277\n70#5:338\n68#5,8:339\n77#5:379\n79#6,6:247\n86#6,3:262\n89#6,2:271\n93#6:276\n79#6,6:347\n86#6,3:362\n89#6,2:371\n93#6:378\n347#7,9:253\n356#7,3:273\n347#7,9:353\n356#7:373\n357#7,2:376\n4206#8,6:265\n4206#8,6:365\n1#9:281\n65#10,10:297\n56#11,6:307\n65#12:313\n69#12:316\n65#12:392\n69#12:395\n65#12:398\n69#12:401\n60#13:314\n70#13:317\n53#13,3:319\n60#13:393\n70#13:396\n60#13:399\n70#13:402\n22#14:315\n22#14:394\n22#14:397\n22#14:400\n22#14:403\n30#15:318\n137#16,2:322\n249#16,14:324\n137#16,2:381\n249#16,9:383\n259#16,4:404\n49#17:374\n68#17:375\n85#18:380\n85#18:408\n*S KotlinDebug\n*F\n+ 1 PullRefreshIndicator.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorKt\n*L\n84#1:229,6\n126#1:278,3\n126#1:282,3\n129#1:285,6\n134#1:291,6\n89#1:235\n98#1:236\n216#1:409\n218#1:410\n219#1:411\n220#1:412\n221#1:413\n222#1:414\n93#1:237\n93#1:238,9\n93#1:277\n105#1:338\n105#1:339,8\n105#1:379\n93#1:247,6\n93#1:262,3\n93#1:271,2\n93#1:276\n105#1:347,6\n105#1:362,3\n105#1:371,2\n105#1:378\n93#1:253,9\n93#1:273,3\n105#1:353,9\n105#1:373\n105#1:376,2\n93#1:265,6\n105#1:365,6\n176#1:297,10\n204#1:307,6\n207#1:313\n207#1:316\n142#1:392\n143#1:395\n144#1:398\n145#1:401\n207#1:314\n207#1:317\n207#1:319,3\n142#1:393\n143#1:396\n144#1:399\n145#1:402\n207#1:315\n142#1:394\n143#1:397\n144#1:400\n145#1:403\n207#1:318\n210#1:322,2\n210#1:324,14\n138#1:381,2\n138#1:383,9\n138#1:404,4\n106#1:374\n106#1:375\n84#1:380\n129#1:408\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f18747a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18748b = 0.8f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f18756j = 0.3f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f18757k = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18749c = 40;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.shape.n f18750d = androidx.compose.foundation.shape.o.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18751e = (float) 7.5d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18752f = (float) 2.5d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18753g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18754h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f18755i = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final a4<Float> f18758l = androidx.compose.animation.core.o.t(300, 0, v0.e(), 2, null);

    public static Unit d(k0 k0Var) {
        return Unit.f107790a;
    }

    private static final a h(float f10) {
        float fMax = (Math.max(Math.min(1.0f, f10) - 0.4f, 0.0f) * 5) / 3;
        float fAbs = Math.abs(f10) - 1.0f;
        float f11 = fAbs >= 0.0f ? fAbs : 0.0f;
        if (f11 > 2.0f) {
            f11 = 2.0f;
        }
        float fPow = (((0.4f * fMax) - 0.25f) + (f11 - (((float) Math.pow(f11, 2)) / 4))) * 0.5f;
        float f12 = 360;
        return new a(fPow, fPow * f12, ((0.8f * fMax) + fPow) * f12, Math.min(1.0f, fMax));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6605, key = -486016981, startOffset = 5203)
    @ga
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    private static final void i(final r rVar, final long j10, final g0 g0Var, h0 h0Var, final int i10) {
        int i11;
        int i12;
        h0 h0VarA0 = h0Var.a0(-486016981);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(rVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & w.H2) != 146, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-486016981, i11, -1, "androidx.compose.material.pullrefresh.CircularArrowIndicator (PullRefreshIndicator.kt:124)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = c1.a();
                f4.f32474b.getClass();
                ((androidx.compose.ui.graphics.v0) objR0).N(f4.f32476d);
                h0VarA0.h0(objR0);
            }
            final d4 d4Var = (d4) objR0;
            boolean zM = h0VarA0.M(rVar);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == aVar.a()) {
                objR02 = t8.e(new Function0() { // from class: androidx.compose.material.pullrefresh.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(j.j(rVar));
                    }
                });
                h0VarA0.h0(objR02);
            }
            final d9 d9VarF = androidx.compose.animation.core.f.f(k((d9) objR02), f18758l, 0.0f, null, null, h0VarA0, 48, 28);
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = new g();
                h0VarA0.h0(objR03);
            }
            g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR03, 1, null);
            boolean zT0 = h0VarA0.t0(rVar) | h0VarA0.M(d9VarF) | ((i11 & w.Y1) == 32) | h0VarA0.t0(d4Var);
            Object objR04 = h0VarA0.r0();
            if (zT0 || objR04 == aVar.a()) {
                i12 = 0;
                Function1 function1 = new Function1() { // from class: androidx.compose.material.pullrefresh.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return j.m(rVar, d9VarF, j10, d4Var, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(function1);
                objR04 = function1;
            } else {
                i12 = 0;
            }
            q1.e(g0VarF, (Function1) objR04, h0VarA0, i12);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pullrefresh.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j.n(rVar, j10, g0Var, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(r rVar) {
        if (rVar.k() >= 1.0f) {
            return 1.0f;
        }
        return f18756j;
    }

    private static final float k(d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    private static final Unit l(k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(r rVar, d9 d9Var, long j10, d4 d4Var, androidx.compose.ui.graphics.drawscope.f fVar) throws Throwable {
        androidx.compose.ui.graphics.drawscope.d dVar;
        long j11;
        o0.j jVar;
        float fD;
        float fA;
        long jE;
        long jZ;
        float fVa;
        a aVarH = h(rVar.k());
        float fFloatValue = ((Number) d9Var.getValue()).floatValue();
        float fB = aVarH.b();
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE2 = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(fB, jD0);
            float fVa2 = fVar.va(f18751e);
            float f10 = f18752f;
            float fVa3 = (fVar.va(f10) / 2.0f) + fVa2;
            jVar = new o0.j(Float.intBitsToFloat((int) (o0.o.b(fVar.e()) >> 32)) - fVa3, Float.intBitsToFloat((int) (o0.o.b(fVar.e()) & 4294967295L)) - fVa3, Float.intBitsToFloat((int) (o0.o.b(fVar.e()) >> 32)) + fVa3, Float.intBitsToFloat((int) (o0.o.b(fVar.e()) & 4294967295L)) + fVa3);
            fD = aVarH.d();
            fA = aVarH.a() - aVarH.d();
            try {
                jE = jVar.E();
                j11 = jE2;
                try {
                    jZ = jVar.z();
                    fVa = fVar.va(f10);
                    n5.f32807b.getClass();
                } catch (Throwable th) {
                    th = th;
                    dVar = dVarJ5;
                }
            } catch (Throwable th2) {
                th = th2;
                dVar = dVarJ5;
                j11 = jE2;
            }
        } catch (Throwable th3) {
            th = th3;
            dVar = dVarJ5;
            j11 = jE2;
        }
        try {
            androidx.compose.ui.graphics.drawscope.f.K2(fVar, j10, fD, fA, false, jE, jZ, fFloatValue, new androidx.compose.ui.graphics.drawscope.n(fVa, 0.0f, n5.f32810e, 0, null, 26, null), null, 0, com.google.android.material.internal.g0.f79620a, null);
            t(fVar, d4Var, jVar, j10, fFloatValue, aVarH);
            f1.a(dVarJ5, j11);
            return Unit.f107790a;
        } catch (Throwable th4) {
            th = th4;
            dVar = dVarJ5;
            j11 = j11;
            f1.a(dVar, j11);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(r rVar, long j10, g0 g0Var, int i10, h0 h0Var, int i11) {
        i(rVar, j10, g0Var, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    @androidx.compose.runtime.internal.k0(endOffset = 5116, key = 308716636, startOffset = 3266)
    @ga
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final boolean z10, @qd.l final r rVar, @qd.m g0 g0Var, long j10, long j11, boolean z11, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        g0 g0Var2;
        long jN;
        long j12;
        int i13;
        boolean z12;
        final g0 g0Var3;
        final long j13;
        final long j14;
        final boolean z13;
        o7 o7VarC0;
        int i14;
        final long j15;
        boolean z14;
        boolean zM;
        Object objR0;
        ca caVar;
        long j16;
        h2 h2VarN;
        h0 h0VarA0 = h0Var.a0(308716636);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(rVar) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    jN = j10;
                    int i16 = h0VarA0.U(jN) ? 2048 : 1024;
                    i12 |= i16;
                } else {
                    jN = j10;
                }
                i12 |= i16;
            } else {
                jN = j10;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    j12 = j11;
                    int i17 = h0VarA0.U(j12) ? 16384 : 8192;
                    i12 |= i17;
                } else {
                    j12 = j11;
                }
                i12 |= i17;
            } else {
                j12 = j11;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i15 != 0) {
                            g0Var2 = g0.O;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            jN = sc.f19294a.a(h0VarA0, 6).n();
                        }
                        if ((i11 & 16) != 0) {
                            long jD = c6.d(jN, h0VarA0, (i12 >> 9) & 14);
                            i12 &= -57345;
                            j12 = jD;
                        }
                        if (i13 != 0) {
                            long j17 = j12;
                            i14 = i12;
                            j15 = j17;
                            z14 = false;
                        }
                        h0VarA0.i0();
                        if (j0.G()) {
                            j0.Q(308716636, i14, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
                        }
                        int i18 = i14 & 14;
                        zM = (i18 != 4) | h0VarA0.M(rVar);
                        objR0 = h0VarA0.r0();
                        if (!zM || objR0 == h0.f30440a.a()) {
                            objR0 = t8.e(new Function0() { // from class: androidx.compose.material.pullrefresh.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(j.p(z10, rVar));
                                }
                            });
                            h0VarA0.h0(objR0);
                        }
                        d9 d9Var = (d9) objR0;
                        caVar = (ca) h0VarA0.f0(fa.h());
                        if (caVar != null) {
                            h0VarA0.N(1453038224);
                            h0VarA0.J();
                            j16 = jN;
                            h2VarN = null;
                        } else {
                            h0VarA0.N(323966865);
                            long j18 = jN;
                            long jA = caVar.a(j18, f18755i, h0VarA0, ((i14 >> 9) & 14) | 48);
                            j16 = j18;
                            h0VarA0.J();
                            h2VarN = h2.n(jA);
                        }
                        long jM = h2VarN == null ? h2VarN.M() : j16;
                        g0 g0VarC = m.c(u9.w(g0Var2, f18749c), rVar, z14);
                        float f10 = !q(d9Var) ? f18755i : 0;
                        androidx.compose.foundation.shape.n nVar = f18750d;
                        g0 g0VarC2 = androidx.compose.foundation.y.c(f0.h(g0VarC, f10, nVar, true, 0L, 0L, 24, null), jM, nVar);
                        androidx.compose.ui.layout.f1 f1VarK = c0.k(androidx.compose.ui.e.f31990a.C(), false);
                        int iJ = a0.j(h0VarA0, 0);
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC2);
                        g.a aVar = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                        if (h0VarA0.b0() != null) {
                            a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B);
                        } else {
                            h0VarA0.v();
                        }
                        Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        q9.o(h0VarA0, g0VarN, aVar.g());
                        androidx.compose.animation.g0.b(Boolean.valueOf(z10), null, androidx.compose.animation.core.o.t(100, 0, null, 6, null), null, androidx.compose.runtime.internal.a0.e(1853731063, true, new Function3() { // from class: androidx.compose.material.pullrefresh.d
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return j.r(j15, rVar, ((Boolean) obj).booleanValue(), (h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, i18 | 24960, 10);
                        h0VarA0.y();
                        if (j0.G()) {
                            j0.P();
                        }
                        long j19 = j15;
                        g0Var3 = g0Var2;
                        j14 = j19;
                        z13 = z14;
                        j13 = j16;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                    }
                    long j20 = j12;
                    i14 = i12;
                    j15 = j20;
                    z14 = z12;
                    h0VarA0.i0();
                    if (j0.G()) {
                    }
                    int i182 = i14 & 14;
                    zM = (i182 != 4) | h0VarA0.M(rVar);
                    objR0 = h0VarA0.r0();
                    if (!zM) {
                        objR0 = t8.e(new Function0() { // from class: androidx.compose.material.pullrefresh.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(j.p(z10, rVar));
                            }
                        });
                        h0VarA0.h0(objR0);
                        d9 d9Var2 = (d9) objR0;
                        caVar = (ca) h0VarA0.f0(fa.h());
                        if (caVar != null) {
                        }
                        if (h2VarN == null) {
                        }
                        g0 g0VarC3 = m.c(u9.w(g0Var2, f18749c), rVar, z14);
                        float f102 = !q(d9Var2) ? f18755i : 0;
                        androidx.compose.foundation.shape.n nVar2 = f18750d;
                        g0 g0VarC22 = androidx.compose.foundation.y.c(f0.h(g0VarC3, f102, nVar2, true, 0L, 0L, 24, null), jM, nVar2);
                        androidx.compose.ui.layout.f1 f1VarK2 = c0.k(androidx.compose.ui.e.f31990a.C(), false);
                        int iJ2 = a0.j(h0VarA0, 0);
                        z0 z0VarU2 = h0VarA0.u();
                        g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarC22);
                        g.a aVar2 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
                        if (h0VarA0.b0() != null) {
                        }
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    j13 = jN;
                    j14 = j12;
                    z13 = z12;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pullrefresh.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return j.s(z10, rVar, g0Var3, j13, j14, z13, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= n.c.f61245m;
            z12 = z11;
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        i13 = i11 & 32;
        if (i13 != 0) {
        }
        z12 = z11;
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(boolean z10, r rVar) {
        return z10 || rVar.j() > 0.5f;
    }

    private static final boolean q(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5108, key = 1853731063, startOffset = 4511)
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(long j10, r rVar, boolean z10, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.P(z10) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(1853731063, i11, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
            }
            g0.a aVar = g0.O;
            g0 g0VarF = u9.f(aVar, 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarK = c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = a0.j(h0Var, 0);
            z0 z0VarU = h0Var.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar2.g());
            float f10 = f18751e;
            float f11 = f18752f;
            float f12 = (f10 + f11) * 2;
            if (z10) {
                h0Var.N(-1916589279);
                xg.w(u9.w(aVar, f12), j10, f11, 0L, 0, h0Var, 390, 24);
                h0Var.J();
            } else {
                h0Var.N(-1916362142);
                i(rVar, j10, u9.w(aVar, f12), h0Var, i5.R0);
                h0Var.J();
            }
            h0Var.y();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(boolean z10, r rVar, g0 g0Var, long j10, long j11, boolean z11, int i10, int i11, h0 h0Var, int i12) {
        o(z10, rVar, g0Var, j10, j11, z11, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void t(androidx.compose.ui.graphics.drawscope.f fVar, d4 d4Var, o0.j jVar, long j10, float f10, a aVar) {
        d4Var.reset();
        d4Var.E(0.0f, 0.0f);
        float f11 = f18753g;
        d4Var.I(fVar.va(f11) * aVar.c(), 0.0f);
        d4Var.I((fVar.va(f11) * aVar.c()) / 2, fVar.va(f18754h) * aVar.c());
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jVar.o() >> 32)) + (Math.min(jVar.x() - jVar.t(), jVar.j() - jVar.B()) / 2.0f)) - ((fVar.va(f11) * aVar.c()) / 2.0f);
        d4Var.m((((long) Float.floatToRawIntBits((fVar.va(f18752f) / 2.0f) + Float.intBitsToFloat((int) (jVar.o() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        d4Var.close();
        float fA = aVar.a();
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(fA, jD0);
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4Var, j10, f10, null, null, 0, 56, null);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }
}