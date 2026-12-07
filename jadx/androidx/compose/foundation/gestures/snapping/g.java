package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.pager.g1;
import androidx.compose.foundation.pager.l0;
import androidx.compose.foundation.pager.m0;
import androidx.compose.foundation.pager.o1;
import androidx.compose.ui.unit.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagerSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001e\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "pagerState", "Landroidx/compose/foundation/pager/g1;", "pagerSnapDistance", "Lkotlin/Function3;", "", "calculateFinalSnappingBound", "Landroidx/compose/foundation/gestures/snapping/n;", "a", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/snapping/n;", "velocity", "", "f", "(Landroidx/compose/foundation/pager/o1;F)Z", "e", "(Landroidx/compose/foundation/pager/o1;)F", "Lkotlin/Function0;", "", "generateMsg", "", "d", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "c", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n222#1,4:313\n222#1,4:318\n222#1,4:322\n222#1,4:326\n222#1,4:330\n65#2:307\n69#2:310\n60#3:308\n70#3:311\n23#4:309\n23#4:312\n1#5:317\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n*L\n250#1:313,4\n272#1:318,4\n282#1:322,4\n288#1:326,4\n292#1:330,4\n216#1:307\n218#1:310\n216#1:308\n218#1:311\n216#1:309\n218#1:312\n*E\n"})
public final class g {

    /* JADX INFO: compiled from: PagerSnapLayoutInfoProvider.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/gestures/snapping/g$a", "Landroidx/compose/foundation/gestures/snapping/n;", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "", "velocity", "Lkotlin/Pair;", "e", "(Landroidx/compose/foundation/gestures/snapping/o;F)Lkotlin/Pair;", "", "d", "(F)Z", "a", "(F)F", "decayOffset", "b", "(FF)F", "Landroidx/compose/foundation/pager/l0;", "c", "()Landroidx/compose/foundation/pager/l0;", "layoutInfo", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,306:1\n51#2,4:307\n222#3,4:311\n222#3,4:315\n222#3,4:319\n222#3,4:323\n222#3,4:327\n222#3,4:331\n222#3,4:335\n222#3,4:340\n222#3,4:344\n1#4:339\n35#5,5:348\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n53#1:307,4\n61#1:311,4\n71#1:315,4\n87#1:319,4\n96#1:323,4\n102#1:327,4\n116#1:331,4\n122#1:335,4\n135#1:340,4\n142#1:344,4\n146#1:348,5\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f9063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<Float, Float, Float, Float> f9064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g1 f9065c;

        /* JADX WARN: Multi-variable type inference failed */
        a(o1 o1Var, Function3<? super Float, ? super Float, ? super Float, Float> function3, g1 g1Var) {
            this.f9063a = o1Var;
            this.f9064b = function3;
            this.f9065c = g1Var;
        }

        private final Pair<Float, Float> e(o oVar, float f10) {
            float f11;
            List<androidx.compose.foundation.pager.p> listX = this.f9063a.U().X();
            o1 o1Var = this.f9063a;
            int size = listX.size();
            int i10 = 0;
            float f12 = Float.NEGATIVE_INFINITY;
            float f13 = Float.POSITIVE_INFINITY;
            while (true) {
                f11 = 0.0f;
                if (i10 >= size) {
                    break;
                }
                androidx.compose.foundation.pager.p pVar = listX.get(i10);
                float fA = p.a(m0.b(this.f9063a.U()), this.f9063a.U().g(), this.f9063a.U().c(), this.f9063a.U().U(), pVar.b(), pVar.getIndex(), oVar, o1Var.d0());
                if (fA <= 0.0f && fA > f12) {
                    f12 = fA;
                }
                if (fA >= 0.0f && fA < f13) {
                    f13 = fA;
                }
                i10++;
            }
            if (f12 == Float.NEGATIVE_INFINITY) {
                f12 = f13;
            }
            if (f13 == Float.POSITIVE_INFINITY) {
                f13 = f12;
            }
            if (!this.f9063a.g()) {
                if (g.f(this.f9063a, f10)) {
                    f12 = 0.0f;
                    f13 = 0.0f;
                } else {
                    f13 = 0.0f;
                }
            }
            if (this.f9063a.l()) {
                f11 = f12;
            } else if (!g.f(this.f9063a, f10)) {
                f13 = 0.0f;
            }
            return new Pair<>(Float.valueOf(f11), Float.valueOf(f13));
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            Pair<Float, Float> pairE = e(this.f9063a.U().V(), f10);
            float fFloatValue = pairE.a().floatValue();
            float fFloatValue2 = pairE.b().floatValue();
            float fFloatValue3 = this.f9064b.r(Float.valueOf(f10), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue();
            if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
                androidx.compose.foundation.internal.g.i("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
            }
            if (d(fFloatValue3)) {
                return fFloatValue3;
            }
            return 0.0f;
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float b(float f10, float f11) {
            int iG0 = this.f9063a.g0() + this.f9063a.e0();
            if (iG0 == 0) {
                return 0.0f;
            }
            int iO = f10 < 0.0f ? this.f9063a.O() + 1 : this.f9063a.O();
            int iAbs = Math.abs((RangesKt.I(this.f9065c.a(iO, RangesKt.I(((int) (f11 / iG0)) + iO, 0, this.f9063a.d0()), f10, this.f9063a.e0(), this.f9063a.g0()), 0, this.f9063a.d0()) - iO) * iG0) - iG0;
            int i10 = iAbs >= 0 ? iAbs : 0;
            return i10 == 0 ? i10 : i10 * Math.signum(f10);
        }

        public final l0 c() {
            return this.f9063a.U();
        }

        public final boolean d(float f10) {
            return (f10 == Float.POSITIVE_INFINITY || f10 == Float.NEGATIVE_INFINITY) ? false : true;
        }
    }

    @qd.l
    public static final n a(@qd.l o1 o1Var, @qd.l g1 g1Var, @qd.l Function3<? super Float, ? super Float, ? super Float, Float> function3) {
        return new a(o1Var, function3, g1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float c(@qd.l o1 o1Var, @qd.l x xVar, float f10, float f11, float f12, float f13) {
        boolean zF = f(o1Var, f11);
        if (o1Var.U().a() != u3.Vertical && xVar != x.Ltr) {
            zF = !zF;
        }
        int iU = o1Var.U().U();
        float fE = iU == 0 ? 0.0f : e(o1Var) / iU;
        float f14 = fE - ((int) fE);
        int iC = f.c(o1Var.N(), f11);
        d.f9054b.getClass();
        if (iC == d.a()) {
            return (Math.abs(f14) <= f10 ? Math.abs(fE) < Math.abs(o1Var.j0()) ? Math.abs(f12) >= Math.abs(f13) : !zF : zF) ? f13 : f12;
        }
        if (iC != d.b()) {
            if (iC != d.c()) {
                return 0.0f;
            }
        }
    }

    private static final void d(Function0<String> function0) {
    }

    private static final float e(o1 o1Var) {
        return o1Var.U().a() == u3.Horizontal ? Float.intBitsToFloat((int) (o1Var.t0() >> 32)) : Float.intBitsToFloat((int) (o1Var.t0() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(o1 o1Var, float f10) {
        boolean zJ = o1Var.U().j();
        boolean z10 = (o1Var.v0() ? -f10 : e(o1Var)) > 0.0f;
        return (z10 && zJ) || !(z10 || zJ);
    }
}