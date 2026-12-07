package androidx.compose.material;

import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a\u007f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aw\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008d\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00142\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016¢\u0006\u0002\b\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!\u001aO\u0010(\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142&\u0010\u000f\u001a\"\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0003¢\u0006\u0004\b(\u0010)\u001aA\u0010+\u001a\u00020\u000b2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\f2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016¢\u0006\u0002\b\f2\b\b\u0001\u0010*\u001a\u00020$H\u0003¢\u0006\u0004\b+\u0010,\u001a#\u00103\u001a\u000202*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104\u001a5\u00106\u001a\u000202*\u00020-2\u0006\u00105\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\b\b\u0001\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b6\u00107\"\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020$088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\"\u0014\u0010>\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=\"\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=\"\u0014\u0010B\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010=\"\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=\"\u0014\u0010F\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010=\"\u0014\u0010H\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=\"\u0014\u0010K\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L²\u0006\f\u0010'\u001a\u00020$8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/unit/i;", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "header", "content", "m", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "l", "(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "selectedContentColor", "unselectedContentColor", "n", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", "name", "animationProgress", "t", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "iconPositionAnimationProgress", "o", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/t2;", "iconPlaceable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "C", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;", "labelPlaceable", "E", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/animation/core/a4;", "a", "Landroidx/compose/animation/core/a4;", "NavigationRailAnimationSpec", "b", "F", "NavigationRailItemSize", "c", "NavigationRailItemCompactSize", "d", "NavigationRailPadding", "e", "HeaderPadding", "f", "ItemLabelBaselineBottomOffset", "g", "ItemIconTopOffset", "h", "Landroidx/compose/foundation/layout/qa;", "ZeroInsets", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,447:1\n75#2:448\n70#3:449\n68#3,8:450\n77#3:488\n70#3:525\n67#3,9:526\n77#3:565\n70#3:566\n67#3,9:567\n77#3:606\n79#4,6:458\n86#4,3:473\n89#4,2:482\n93#4:487\n79#4:495\n77#4,8:496\n86#4,3:513\n89#4,2:522\n79#4,6:535\n86#4,3:550\n89#4,2:559\n93#4:564\n79#4,6:576\n86#4,3:591\n89#4,2:600\n93#4:605\n93#4:609\n79#4,6:620\n86#4,3:635\n89#4,2:644\n93#4:649\n347#5,9:464\n356#5,3:484\n347#5,9:504\n356#5:524\n347#5,9:541\n356#5,3:561\n347#5,9:582\n356#5,3:602\n357#5,2:607\n347#5,9:626\n356#5,3:646\n4206#6,6:476\n4206#6,6:516\n4206#6,6:553\n4206#6,6:594\n4206#6,6:638\n1047#7,6:489\n87#8:610\n84#8,9:611\n94#8:650\n85#9:651\n113#10:652\n113#10:653\n113#10:654\n113#10:655\n113#10:656\n113#10:657\n113#10:658\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n*L\n211#1:448\n228#1:449\n228#1:450,8\n228#1:488\n320#1:525\n320#1:526,9\n320#1:565\n322#1:566\n322#1:567,9\n322#1:606\n228#1:458,6\n228#1:473,3\n228#1:482,2\n228#1:487\n319#1:495\n319#1:496,8\n319#1:513,3\n319#1:522,2\n320#1:535,6\n320#1:550,3\n320#1:559,2\n320#1:564\n322#1:576,6\n322#1:591,3\n322#1:600,2\n322#1:605\n319#1:609\n116#1:620,6\n116#1:635,3\n116#1:644,2\n116#1:649\n228#1:464,9\n228#1:484,3\n319#1:504,9\n319#1:524\n320#1:541,9\n320#1:561,3\n322#1:582,9\n322#1:602,3\n319#1:607,2\n116#1:626,9\n116#1:646,3\n228#1:476,6\n319#1:516,6\n320#1:553,6\n322#1:594,6\n116#1:638,6\n324#1:489,6\n116#1:610\n116#1:611,9\n116#1:650\n288#1:651\n424#1:652\n427#1:653\n430#1:654\n436#1:655\n439#1:656\n444#1:657\n446#1:658\n*E\n"})
public final class af {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f16285e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f16281a = new androidx.compose.animation.core.a4<>(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16282b = 72;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16283c = 56;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16286f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16287g = 14;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.qa f16288h = androidx.compose.foundation.layout.ya.e(0, 0.0f, 0.0f, 0.0f, 14, null);

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt$NavigationRailItemBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,447:1\n563#2,2:448\n34#2,6:450\n565#2:456\n563#2,2:457\n34#2,6:459\n565#2:465\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt$NavigationRailItemBaselineLayout$2$1\n*L\n325#1:448,2\n325#1:450,6\n325#1:456\n330#1:457,2\n330#1:459,6\n330#1:465\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f16289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f16290b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f10) {
            this.f16289a = function2;
            this.f16290b = f10;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "icon")) {
                    androidx.compose.ui.layout.t2 t2VarZ02 = e1Var.Z0(j10);
                    if (this.f16289a != null) {
                        int size2 = list.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "label")) {
                                t2VarZ0 = e1Var2.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
                            }
                        }
                        throw s2.a("Collection contains no element matching the predicate.");
                    }
                    t2VarZ0 = null;
                    androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
                    if (this.f16289a == null) {
                        return af.C(h1Var, t2VarZ02, j10);
                    }
                    Intrinsics.m(t2Var);
                    return af.E(h1Var, t2Var, t2VarZ02, j10, this.f16290b);
                }
            }
            throw s2.a("Collection contains no element matching the predicate.");
        }
    }

    static {
        float f10 = 8;
        f16284d = f10;
        f16285e = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 C(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, long j10) {
        final int iMax = Math.max(0, (androidx.compose.ui.unit.c.p(j10) - t2Var.w1()) / 2);
        final int iMax2 = Math.max(0, (androidx.compose.ui.unit.c.o(j10) - t2Var.t1()) / 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.material.ze
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return af.D(t2Var, iMax, iMax2, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, t2.a aVar) {
        t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 E(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10) {
        final int iO = (androidx.compose.ui.unit.c.o(j10) - t2Var.L(androidx.compose.ui.layout.b.b())) - h1Var.f8(f16286f);
        final int iA = o3.a(t2Var, androidx.compose.ui.unit.c.p(j10), 2);
        final int iF8 = h1Var.f8(f16287g);
        int iA2 = p3.a(t2Var2, androidx.compose.ui.unit.c.o(j10), 2);
        final int iA3 = o3.a(t2Var2, androidx.compose.ui.unit.c.p(j10), 2);
        final int iL0 = MathKt.L0((1 - f10) * (iA2 - iF8));
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.material.se
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return af.F(f10, t2Var, iA, iO, iL0, t2Var2, iA3, iF8, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(float f10, androidx.compose.ui.layout.t2 t2Var, int i10, int i11, int i12, androidx.compose.ui.layout.t2 t2Var2, int i13, int i14, t2.a aVar) {
        t2.a aVar2;
        if (f10 == 0.0f) {
            aVar2 = aVar;
        } else {
            t2.a.e0(aVar, t2Var, i10, i11 + i12, 0.0f, 4, null);
            aVar2 = aVar;
        }
        t2.a.e0(aVar2, t2Var2, i13, i14 + i12, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    @androidx.compose.runtime.internal.k0(endOffset = 7741, key = -2116369751, startOffset = 7301)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jN;
        long j12;
        float fA;
        int i13;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j13;
        final long j14;
        final float f11;
        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.runtime.o7 o7VarC0;
        float f12;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        int i14;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        long j16;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2116369751);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jN = j10;
                int i17 = h0VarA0.U(jN) ? 32 : 16;
                i12 |= i17;
            } else {
                jN = j10;
            }
            i12 |= i17;
        } else {
            jN = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                j12 = j11;
                int i18 = h0VarA0.U(j12) ? 256 : 128;
                i12 |= i18;
            } else {
                j12 = j11;
            }
            i12 |= i18;
        } else {
            j12 = j11;
        }
        int i19 = i11 & 8;
        if (i19 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                fA = f10;
                i12 |= h0VarA0.R(fA) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    function33 = function3;
                    i12 |= h0VarA0.t0(function33) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.t0(function32) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                            jN = sc.f19294a.a(h0VarA0, 6).n();
                        }
                        if ((i11 & 4) != 0) {
                            long jD = c6.d(jN, h0VarA0, (i12 >> 3) & 14);
                            i12 &= -897;
                            j12 = jD;
                        }
                        if (i19 != 0) {
                            fA = oe.f18412a.a();
                        }
                        if (i13 != 0) {
                            function35 = null;
                            j15 = jN;
                            f12 = fA;
                            i14 = 6;
                            g0Var4 = g0Var5;
                        } else {
                            f12 = fA;
                            function35 = function33;
                            i14 = 6;
                            g0Var4 = g0Var5;
                            j15 = jN;
                        }
                        j16 = j12;
                        i15 = -2116369751;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        f12 = fA;
                        function35 = function33;
                        i14 = 6;
                        i15 = -2116369751;
                        g0Var4 = g0Var2;
                        j15 = jN;
                        j16 = j12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:172)");
                    }
                    int i20 = i12 << 3;
                    h0Var2 = h0VarA0;
                    m(f16288h, g0Var4, j15, j16, f12, function35, function32, h0Var2, i14 | (i20 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (i20 & 3670016), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    j13 = j15;
                    j14 = j16;
                    f11 = f12;
                    function34 = function35;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j13 = jN;
                    j14 = j12;
                    f11 = fA;
                    function34 = function33;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.we
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return af.x(g0Var3, j13, j14, f11, function34, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            function33 = function3;
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        fA = f10;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        function33 = function3;
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    @androidx.compose.runtime.internal.k0(endOffset = 5592, key = -171916405, startOffset = 4628)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        long jN;
        long jD;
        int i13;
        float f11;
        int i14;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j12;
        final long j13;
        final float f12;
        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.runtime.o7 o7VarC0;
        float f13;
        long j14;
        int i15;
        long j15;
        androidx.compose.ui.g0 g0Var3;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-171916405);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(qaVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jN = j10;
                    int i18 = h0VarA0.U(jN) ? 256 : 128;
                    i12 |= i18;
                } else {
                    jN = j10;
                }
                i12 |= i18;
            } else {
                jN = j10;
            }
            if ((i10 & 3072) != 0) {
                jD = j11;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(jD)) ? 2048 : 1024;
            } else {
                jD = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    f11 = f10;
                    i12 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        function33 = function3;
                        i12 |= h0VarA0.t0(function33) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function32) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        j12 = jN;
                        j13 = jD;
                        f12 = f11;
                        function34 = function33;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if ((i11 & 4) != 0) {
                                jN = sc.f19294a.a(h0VarA0, 6).n();
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                jD = c6.d(jN, h0VarA0, (i12 >> 6) & 14);
                                i12 &= -7169;
                            }
                            float fA = i13 != 0 ? oe.f18412a.a() : f11;
                            if (i14 != 0) {
                                function34 = null;
                                f13 = fA;
                                j14 = jN;
                            } else {
                                f13 = fA;
                                j14 = jN;
                                function34 = function33;
                            }
                            i15 = 1572864;
                            j15 = jD;
                            g0Var3 = g0Var4;
                            i16 = -171916405;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            f13 = f11;
                            function34 = function33;
                            i15 = 1572864;
                            i16 = -171916405;
                            j14 = jN;
                            j15 = jD;
                            g0Var3 = g0Var;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i16, i12, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                        }
                        h0Var2 = h0VarA0;
                        il.j(g0Var3, null, j14, j15, null, f13, androidx.compose.runtime.internal.a0.e(366031815, true, new Function2() { // from class: androidx.compose.material.xe
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return af.y(qaVar, function34, function32, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0Var2, ((i12 >> 3) & 14) | i15 | (i12 & 896) | (i12 & 7168) | ((i12 << 3) & org.objectweb.asm.w.f117652d), 18);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        j12 = j14;
                        j13 = j15;
                        f12 = f13;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ye
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return af.z(qaVar, g0Var2, j12, j13, f12, function34, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                function33 = function3;
                if ((i10 & 1572864) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f11 = f10;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            function33 = function3;
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        f11 = f10;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        function33 = function3;
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0115  */
    @androidx.compose.runtime.internal.k0(endOffset = 11282, key = 83562179, startOffset = 9161)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z12, @qd.m androidx.compose.foundation.interaction.j jVar, long j10, long j11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        final boolean z14;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.interaction.j jVar3;
        long j14;
        int i20;
        long jW;
        Throwable th;
        final androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(83562179);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        int i21 = i11 & 8;
        if (i21 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        function23 = function22;
                        i12 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else {
                        if ((1572864 & i10) == 0) {
                            z14 = z12;
                            i12 |= h0VarA0.P(z14) ? 1048576 : 524288;
                        }
                        i16 = i11 & 128;
                        if (i16 == 0) {
                            if ((i10 & 12582912) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                            }
                            if ((i10 & 100663296) != 0) {
                                i18 = i12 | (((i11 & 256) == 0 && h0VarA0.U(j10)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                            } else {
                                i18 = i12;
                            }
                            if ((i10 & 805306368) != 0) {
                                i18 |= ((i11 & 512) == 0 && h0VarA0.U(j11)) ? 536870912 : 268435456;
                            }
                            i19 = i18;
                            if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                jVar2 = jVar;
                                z15 = z13;
                                function24 = function23;
                                j12 = j10;
                                j13 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i21 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        z13 = true;
                                    }
                                    if (i14 != 0) {
                                        function23 = null;
                                    }
                                    if (i15 != 0) {
                                        z14 = true;
                                    }
                                    jVar3 = i17 != 0 ? null : jVar;
                                    if ((i11 & 256) != 0) {
                                        j14 = sc.f19294a.a(h0VarA0, 6).j();
                                        i20 = i19 & (-234881025);
                                    } else {
                                        j14 = j10;
                                        i20 = i19;
                                    }
                                    if ((i11 & 512) != 0) {
                                        jW = androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M(), a7.f16251a.d(h0VarA0, 6), 0.0f, 0.0f, 0.0f, 14, null);
                                        i20 &= -1879048193;
                                    } else {
                                        jW = j11;
                                    }
                                } else {
                                    h0VarA0.E();
                                    int i22 = (i11 & 256) != 0 ? i19 & (-234881025) : i19;
                                    if ((i11 & 512) != 0) {
                                        i22 &= -1879048193;
                                    }
                                    j14 = j10;
                                    jW = j11;
                                    i20 = i22;
                                    jVar3 = jVar;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(83562179, i20, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:211)");
                                }
                                if (function23 == null) {
                                    h0VarA0.N(-1679616946);
                                    h0VarA0.J();
                                    th = null;
                                    gVarE = null;
                                } else {
                                    h0VarA0.N(-1679616945);
                                    th = null;
                                    gVarE = androidx.compose.runtime.internal.a0.e(-674640273, true, new Function2() { // from class: androidx.compose.material.te
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return af.q(function23, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    }, h0VarA0, 54);
                                    h0VarA0.J();
                                }
                                float f10 = function23 == null ? f16283c : f16282b;
                                androidx.compose.foundation.e4 e4VarH = jh.h(false, 0.0f, j14, 2, null);
                                androidx.compose.ui.semantics.n.f35988b.getClass();
                                androidx.compose.foundation.interaction.j jVar4 = jVar3;
                                boolean z16 = z13;
                                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.selection.e.b(g0Var2, z10, jVar4, e4VarH, z16, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function0), f10);
                                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW);
                                g.a aVar = androidx.compose.ui.node.g.S;
                                int i23 = i20;
                                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                                if (h0VarA0.b0() == null) {
                                    androidx.compose.runtime.a0.r();
                                    throw th;
                                }
                                h0VarA0.A();
                                if (h0VarA0.Y()) {
                                    h0VarA0.z0(function0B);
                                } else {
                                    h0VarA0.v();
                                }
                                Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                    o.a(iJ, h0VarA0, iJ, function2A);
                                }
                                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                                int i24 = i23 >> 24;
                                t(j14, jW, z10, androidx.compose.runtime.internal.a0.e(317431928, true, new Function3() { // from class: androidx.compose.material.ue
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object r(Object obj, Object obj2, Object obj3) {
                                        return af.r(z14, function2, gVarE, ((Float) obj).floatValue(), (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, (i24 & org.objectweb.asm.w.Y1) | (i24 & 14) | 3072 | ((i23 << 6) & 896));
                                h0Var2 = h0VarA0;
                                h0Var2.y();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                jVar2 = jVar4;
                                function24 = function23;
                                z15 = z16;
                                j12 = j14;
                                j13 = jW;
                            }
                            final androidx.compose.ui.g0 g0Var3 = g0Var2;
                            final boolean z17 = z14;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ve
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return af.s(z10, function0, function2, g0Var3, z15, function24, z17, jVar2, j12, j13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i17 = i16;
                        if ((i10 & 100663296) != 0) {
                        }
                        if ((i10 & 805306368) != 0) {
                        }
                        i19 = i18;
                        if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                        }
                        final androidx.compose.ui.g0 g0Var32 = g0Var2;
                        final boolean z172 = z14;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z14 = z12;
                    i16 = i11 & 128;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if ((i10 & 100663296) != 0) {
                    }
                    if ((i10 & 805306368) != 0) {
                    }
                    i19 = i18;
                    if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var322 = g0Var2;
                    final boolean z1722 = z14;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function23 = function22;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                z14 = z12;
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i16;
                if ((i10 & 100663296) != 0) {
                }
                if ((i10 & 805306368) != 0) {
                }
                i19 = i18;
                if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var3222 = g0Var2;
                final boolean z17222 = z14;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z11;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            function23 = function22;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            z14 = z12;
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i16;
            if ((i10 & 100663296) != 0) {
            }
            if ((i10 & 805306368) != 0) {
            }
            i19 = i18;
            if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var32222 = g0Var2;
            final boolean z172222 = z14;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z13 = z11;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        function23 = function22;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        z14 = z12;
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i16;
        if ((i10 & 100663296) != 0) {
        }
        if ((i10 & 805306368) != 0) {
        }
        i19 = i18;
        if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var322222 = g0Var2;
        final boolean z1722222 = z14;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14848, key = -1276874318, startOffset = 13526)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void o(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1276874318);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.R(f10) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1276874318, i11, -1, "androidx.compose.material.NavigationRailItemBaselineLayout (NavigationRail.kt:317)");
            }
            boolean z10 = ((i11 & org.objectweb.asm.w.Y1) == 32) | ((i11 & 896) == 256);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(function22, f10);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B2);
            } else {
                h0VarA0.v();
            }
            Function2 function2A2 = n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            function2.invoke(h0VarA0, Integer.valueOf(i11 & 14));
            h0VarA0.y();
            if (function22 != null) {
                h0VarA0.N(-1177221249);
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.draw.a.a(androidx.compose.ui.layout.n0.b(aVar, "label"), f10);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarA);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A3 = n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 3) & 14, function22, h0VarA0);
            } else {
                h0VarA0.N(-1177121305);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.qe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return af.p(function2, function22, f10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function2 function2, Function2 function22, float f10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        o(function2, function22, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9897, key = -674640273, startOffset = androidx.media3.common.z.Q3)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-674640273, i10, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
            }
            androidx.compose.ui.text.v4 v4VarF = sc.f19294a.c(h0Var, 6).f();
            androidx.compose.ui.text.style.l.f37047b.getClass();
            hq.l(androidx.compose.ui.text.v4.m(v4VarF, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.l.f37050e, 0, 0L, null, null, null, 0, 0, null, 16744447, null), function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11274, key = 317431928, startOffset = 10971)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(boolean z10, Function2 function2, Function2 function22, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.R(f10) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(317431928, i10, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:242)");
            }
            if (z10) {
                f10 = 1.0f;
            }
            o(function2, function22, f10, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, boolean z12, androidx.compose.foundation.interaction.j jVar, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        n(z10, function0, function2, g0Var, z11, function22, z12, jVar, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13054, key = 140356545, startOffset = 12452)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final void t(final long j10, final long j11, final boolean z10, final Function3<? super Float, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(140356545);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.U(j11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(140356545, i11, -1, "androidx.compose.material.NavigationRailTransition (NavigationRail.kt:285)");
            }
            final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, f16281a, 0.0f, null, null, h0VarA0, 48, 28);
            long jQ = androidx.compose.ui.graphics.j2.q(j11, j10, u(d9VarF));
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.w(jQ, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(jQ)))}, androidx.compose.runtime.internal.a0.e(1330097921, true, new Function2() { // from class: androidx.compose.material.pe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return af.v(function3, d9VarF, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.re
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return af.w(j10, j11, z10, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float u(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 13052, key = 1330097921, startOffset = 13010)
    @androidx.compose.runtime.q
    public static final Unit v(Function3 function3, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1330097921, i10, -1, "androidx.compose.material.NavigationRailTransition.<anonymous> (NavigationRail.kt:298)");
            }
            function3.r(Float.valueOf(u(d9Var)), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(long j10, long j11, boolean z10, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        t(j10, j11, z10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(g0Var, j10, j11, f10, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5590, key = 366031815, startOffset = 5148)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit y(androidx.compose.foundation.layout.qa qaVar, Function3 function3, Function3 function32, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(366031815, i10, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.d(aVar, 0.0f, 1, null), qaVar), 0.0f, f16284d, 1, null));
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.m(), h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            if (function3 != null) {
                h0Var.N(-1703415150);
                function3.r(u0Var, h0Var, 6);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.i(aVar, f16285e), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-1703323855);
                h0Var.J();
            }
            if (androidx.compose.foundation.contextmenu.e0.a(6, function32, u0Var, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(qaVar, g0Var, j10, j11, f10, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}