package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.f1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.h0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q1;
import androidx.compose.material3.internal.o2;
import androidx.compose.material3.jm;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.a0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.f4;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.semantics.k0;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import c0.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aC\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a;\u0010*\u001a\u00020\u0003*\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010-\u001aC\u00101\u001a\u00020\u0003*\u00020\"2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00102\"\u0014\u00105\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00107\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104\"\u0014\u00109\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104\"\u001a\u0010=\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010<\"\u001a\u0010@\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\b?\u0010<\"\u0014\u0010B\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00104\"\u0014\u0010C\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00104\"\u0014\u0010D\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u00104\"\u0014\u0010F\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u00104\"\u0014\u0010H\u001a\u00020#8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u00104¨\u0006J²\u0006\f\u0010I\u001a\u00020#8\nX\u008a\u0084\u0002"}, d2 = {"", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/pulltorefresh/s;", "state", "Landroidx/compose/ui/e;", "contentAlignment", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "indicator", "content", "n", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "enabled", "Landroidx/compose/ui/unit/i;", "threshold", "w", "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "y", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/pulltorefresh/s;", "p", "()Landroidx/compose/material3/pulltorefresh/s;", "Landroidx/compose/material3/internal/o2;", "progress", "Landroidx/compose/ui/graphics/h2;", "color", "h", "(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "alpha", "Landroidx/compose/material3/pulltorefresh/a;", "values", "Lo0/j;", "arcBounds", "strokeWidth", "t", "(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/material3/pulltorefresh/a;Lo0/j;F)V", "g", "(F)Landroidx/compose/material3/pulltorefresh/a;", "Landroidx/compose/ui/graphics/d4;", "arrow", "bounds", "s", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Lo0/j;JFLandroidx/compose/material3/pulltorefresh/a;F)V", "a", "F", "MaxProgressArc", "b", "StrokeWidth", "c", "ArcRadius", "d", "v", "()F", "SpinnerSize", "e", "u", "SpinnerContainerSize", "f", "ArrowWidth", "ArrowHeight", "MinAlpha", "i", "MaxAlpha", "j", "DragMultiplier", "targetAlpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n70#2:756\n68#2,8:757\n77#2:795\n79#3,6:765\n86#3,3:780\n89#3,2:789\n93#3:794\n347#4,9:771\n356#4,3:791\n4206#5,6:783\n1282#6,6:796\n1282#6,3:802\n1285#6,3:806\n1282#6,6:809\n1282#6,6:815\n1282#6,6:821\n1#7:805\n56#8,6:827\n65#9:833\n69#9:836\n60#10:834\n70#10:837\n53#10,3:839\n22#11:835\n30#12:838\n137#13,2:842\n249#13,14:844\n137#13,2:859\n249#13,14:861\n85#14:858\n118#15:875\n118#15:876\n113#15:877\n113#15:878\n113#15:879\n113#15:880\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n*L\n135#1:756\n135#1:757,8\n135#1:795\n135#1:765,6\n135#1:780,3\n135#1:789,2\n135#1:794\n135#1:771,9\n135#1:791,3\n135#1:783,6\n587#1:796,6\n633#1:802,3\n633#1:806,3\n635#1:809,6\n645#1:815,6\n651#1:821,6\n724#1:827,6\n727#1:833\n727#1:836\n727#1:834\n727#1:837\n727#1:839,3\n727#1:835\n727#1:838\n729#1:842,2\n729#1:844,14\n654#1:859,2\n654#1:861,14\n635#1:858\n737#1:875\n738#1:876\n739#1:877\n740#1:878\n741#1:879\n742#1:880\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f26191a = 0.8f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26192b = (float) 2.5d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f26193c = (float) 5.5d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f26194d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f26195e = 40;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f26196f = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f26197g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f26198h = 0.3f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f26199i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f26200j = 0.5f;

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<h0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f26201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f26202b;

        a(s sVar, boolean z10) {
            this.f26201a = sVar;
            this.f26202b = z10;
        }

        @androidx.compose.runtime.q
        @y(applier = "androidx.compose.ui.UiComposable")
        public final void d(h0 h0Var, androidx.compose.runtime.h0 h0Var2, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (h0Var2.M(h0Var) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if (!h0Var2.r((i11 & 19) != 18, i11 & 1)) {
                h0Var2.E();
                return;
            }
            if (j0.G()) {
                j0.Q(1028036671, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:126)");
            }
            i.f26154a.g(this.f26201a, this.f26202b, h0Var.c(g0.O, androidx.compose.ui.e.f31990a.y()), 0L, 0L, 0.0f, h0Var2, 1572864, 56);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(h0 h0Var, androidx.compose.runtime.h0 h0Var2, Integer num) {
            d(h0Var, h0Var2, num.intValue());
            return Unit.f107790a;
        }
    }

    public static v b() {
        return new v();
    }

    private static final androidx.compose.material3.pulltorefresh.a g(float f10) {
        float fMax = (Math.max(Math.min(1.0f, f10) - 0.4f, 0.0f) * 5) / 3;
        float fH = RangesKt.H(Math.abs(f10) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fH - (((float) Math.pow(fH, 2)) / 4))) * 0.5f;
        float f11 = 360;
        return new androidx.compose.material3.pulltorefresh.a(fPow, fPow * f11, ((f26191a * fMax) + fPow) * f11, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final void h(final o2 o2Var, final long j10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1353562852);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(o2Var) : h0VarA0.t0(o2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1353562852, i11, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:631)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = c1.a();
                f4.f32474b.getClass();
                ((v0) objR0).N(f4.f32476d);
                h0VarA0.h0(objR0);
            }
            final d4 d4Var = (d4) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = t8.e(new Function0() { // from class: androidx.compose.material3.pulltorefresh.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(q.l(o2Var));
                    }
                });
                h0VarA0.h0(objR02);
            }
            final d9 d9VarF = androidx.compose.animation.core.f.f(m((d9) objR02), jm.b(h1.DefaultEffects, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
            g0.a aVar2 = g0.O;
            int i12 = i11 & 14;
            boolean z10 = i12 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(o2Var));
            Object objR03 = h0VarA0.r0();
            if (z10 || objR03 == aVar.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.pulltorefresh.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return q.i(o2Var, (k0) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            g0 g0VarW = u9.w(androidx.compose.ui.semantics.y.c(aVar2, (Function1) objR03), f26194d);
            boolean zM = h0VarA0.M(d9VarF) | (i12 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(o2Var))) | ((i11 & w.Y1) == 32) | h0VarA0.t0(d4Var);
            Object objR04 = h0VarA0.r0();
            if (zM || objR04 == aVar.a()) {
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.pulltorefresh.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return q.j(o2Var, d9VarF, j10, d4Var, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(function1);
                objR04 = function1;
            }
            q1.e(g0VarW, (Function1) objR04, h0VarA0, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pulltorefresh.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q.k(o2Var, j10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(o2 o2Var, k0 k0Var) {
        if (o2Var.invoke() > 0.0f) {
            androidx.compose.ui.semantics.h0.T1(k0Var, new androidx.compose.ui.semantics.m(o2Var.invoke(), RangesKt.e(0.0f, 1.0f), 0));
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(o2 o2Var, d9 d9Var, long j10, d4 d4Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.material3.pulltorefresh.a aVarG = g(o2Var.invoke());
        float fFloatValue = ((Number) d9Var.getValue()).floatValue();
        float fB = aVarG.b();
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(fB, jD0);
            float fVa = fVar.va(f26193c);
            float f10 = f26192b;
            o0.j jVarB = o0.k.b(o0.o.b(fVar.e()), (fVar.va(f10) / 2.0f) + fVa);
            t(fVar, j10, fFloatValue, aVarG, jVarB, f10);
            s(fVar, d4Var, jVarB, j10, fFloatValue, aVarG, f10);
            f1.a(dVarJ5, jE);
            return Unit.f107790a;
        } catch (Throwable th) {
            f1.a(dVarJ5, jE);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(o2 o2Var, long j10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h(o2Var, j10, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(o2 o2Var) {
        if (o2Var.invoke() >= 1.0f) {
            return 1.0f;
        }
        return f26198h;
    }

    private static final float m(d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m g0 g0Var, @qd.m s sVar, @qd.m androidx.compose.ui.e eVar, @qd.m Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        g0 g0Var2;
        s sVarY;
        int i13;
        androidx.compose.ui.e eVarC;
        int i14;
        Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        final g0 g0Var3;
        final s sVar2;
        o7 o7VarC0;
        g0 g0Var4;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-532332839);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    sVarY = sVar;
                    int i17 = h0VarA0.M(sVarY) ? 2048 : 1024;
                    i12 |= i17;
                } else {
                    sVarY = sVar;
                }
                i12 |= i17;
            } else {
                sVarY = sVar;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    eVarC = eVar;
                    i12 |= h0VarA0.M(eVarC) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        function3E = function3;
                        i12 |= h0VarA0.t0(function3E) ? 131072 : 65536;
                    }
                    if ((i11 & 64) == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function32) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        sVar2 = sVarY;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i16 != 0 ? g0.O : g0Var2;
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                sVarY = y(h0VarA0, 0);
                            }
                            if (i13 != 0) {
                                eVarC = androidx.compose.ui.e.f31990a.C();
                            }
                            if (i14 != 0) {
                                i15 = i12;
                                function3E = a0.e(1028036671, true, new a(sVarY, z10), h0VarA0, 54);
                            } else {
                                i15 = i12;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            i15 = i12;
                            g0Var4 = g0Var2;
                        }
                        s sVar3 = sVarY;
                        h0VarA0.i0();
                        if (j0.G()) {
                            j0.Q(-532332839, i15, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)");
                        }
                        g0 g0VarX = x(g0Var4, z10, sVar3, false, 0.0f, function02, 12, null);
                        androidx.compose.ui.layout.f1 f1VarK = c0.k(eVarC, false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarX);
                        g.a aVar = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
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
                        i0 i0Var = i0.f10045a;
                        function32.r(i0Var, h0VarA0, Integer.valueOf(((i15 >> 15) & w.Y1) | 6));
                        function3E.r(i0Var, h0VarA0, Integer.valueOf(((i15 >> 12) & w.Y1) | 6));
                        h0VarA0.y();
                        if (j0.G()) {
                            j0.P();
                        }
                        g0Var3 = g0Var4;
                        sVar2 = sVar3;
                    }
                    final androidx.compose.ui.e eVar2 = eVarC;
                    final Function3<? super androidx.compose.foundation.layout.h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function3E;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pulltorefresh.o
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return q.o(z10, function0, g0Var3, sVar2, eVar2, function33, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                function3E = function3;
                if ((i11 & 64) == 0) {
                }
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                final androidx.compose.ui.e eVar22 = eVarC;
                final Function3 function332 = function3E;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            eVarC = eVar;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            function3E = function3;
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            final androidx.compose.ui.e eVar222 = eVarC;
            final Function3 function3322 = function3E;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        eVarC = eVar;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        function3E = function3;
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        final androidx.compose.ui.e eVar2222 = eVarC;
        final Function3 function33222 = function3E;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z10, Function0 function0, g0 g0Var, s sVar, androidx.compose.ui.e eVar, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(z10, function0, g0Var, sVar, eVar, function3, function32, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final s p() {
        return new v();
    }

    private static final void s(androidx.compose.ui.graphics.drawscope.f fVar, d4 d4Var, o0.j jVar, long j10, float f10, androidx.compose.material3.pulltorefresh.a aVar, float f11) {
        d4Var.reset();
        d4Var.E(0.0f, 0.0f);
        float f12 = f26196f;
        d4Var.I((fVar.va(f12) * aVar.c()) / 2, fVar.va(f26197g) * aVar.c());
        d4Var.I(fVar.va(f12) * aVar.c(), 0.0f);
        d4Var.m((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jVar.o() >> 32)) + (Math.min(jVar.x() - jVar.t(), jVar.j() - jVar.B()) / 2.0f)) - ((fVar.va(f12) * aVar.c()) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jVar.o() & 4294967295L)) - fVar.va(f11))) & 4294967295L));
        float fA = aVar.a() - fVar.va(f11);
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(fA, jD0);
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4Var, j10, f10, new androidx.compose.ui.graphics.drawscope.n(fVar.va(f11), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    private static final void t(androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, androidx.compose.material3.pulltorefresh.a aVar, o0.j jVar, float f11) {
        float fD = aVar.d();
        float fA = aVar.a() - aVar.d();
        long jE = jVar.E();
        long jZ = jVar.z();
        float fVa = fVar.va(f11);
        n5.f32807b.getClass();
        androidx.compose.ui.graphics.drawscope.f.K2(fVar, j10, fD, fA, false, jE, jZ, f10, new androidx.compose.ui.graphics.drawscope.n(fVa, 0.0f, n5.f32808c, 0, null, 26, null), null, 0, com.google.android.material.internal.g0.f79620a, null);
    }

    public static final float u() {
        return f26195e;
    }

    public static final float v() {
        return f26194d;
    }

    @qd.l
    public static final g0 w(@qd.l g0 g0Var, boolean z10, @qd.l s sVar, boolean z11, float f10, @qd.l Function0<Unit> function0) {
        return g0Var.w3(new j(z10, function0, z11, sVar, f10, null));
    }

    public static /* synthetic */ g0 x(g0 g0Var, boolean z10, s sVar, boolean z11, float f10, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i10 & 8) != 0) {
            f10 = i.f26154a.w();
        }
        return w(g0Var, z10, sVar, z12, f10, function0);
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final s y(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(318623070, i10, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:585)");
        }
        Object[] objArr = new Object[0];
        v.f26231b.getClass();
        d0 d0Var = v.f26233d;
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new p();
            h0Var.h0(objR0);
        }
        v vVar = (v) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, i5.R0);
        if (j0.G()) {
            j0.P();
        }
        return vVar;
    }

    private static final v z() {
        return new v();
    }
}