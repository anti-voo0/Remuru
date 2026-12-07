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

/* JADX INFO: compiled from: BottomNavigation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a]\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aU\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0091\u0001\u0010\u001f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015¢\u0006\u0002\b\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aO\u0010'\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132&\u0010\u000e\u001a\"\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0003¢\u0006\u0004\b'\u0010(\u001aA\u0010*\u001a\u00020\u000b2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0002\b\f2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015¢\u0006\u0002\b\f2\b\b\u0001\u0010)\u001a\u00020#H\u0003¢\u0006\u0004\b*\u0010+\u001a#\u00102\u001a\u000201*\u00020,2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103\u001a5\u00105\u001a\u000201*\u00020,2\u0006\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\b\b\u0001\u0010)\u001a\u00020#H\u0002¢\u0006\u0004\b5\u00106\"\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020#078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010=\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<\"\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010<\"\u0014\u0010D\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E²\u0006\f\u0010&\u001a\u00020#8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/unit/i;", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "m", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "l", "(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "selectedContentColor", "unselectedContentColor", "n", "(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;III)V", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", "name", "animationProgress", "t", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "iconPositionAnimationProgress", "o", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/t2;", "iconPlaceable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "C", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;", "labelPlaceable", "E", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/animation/core/a4;", "a", "Landroidx/compose/animation/core/a4;", "BottomNavigationAnimationSpec", "b", "F", "BottomNavigationHeight", "c", "BottomNavigationItemHorizontalPadding", "d", "CombinedItemTextBaseline", "e", "Landroidx/compose/foundation/layout/qa;", "ZeroInsets", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,445:1\n75#2:446\n70#3:447\n68#3,8:448\n77#3:486\n70#3:523\n67#3,9:524\n77#3:563\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:456\n86#4,3:471\n89#4,2:480\n93#4:485\n79#4:493\n77#4,8:494\n86#4,3:511\n89#4,2:520\n79#4,6:533\n86#4,3:548\n89#4,2:557\n93#4:562\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n79#4,6:617\n86#4,3:632\n89#4,2:641\n93#4:646\n347#5,9:462\n356#5,3:482\n347#5,9:502\n356#5:522\n347#5,9:539\n356#5,3:559\n347#5,9:580\n356#5,3:600\n357#5,2:605\n347#5,9:623\n356#5,3:643\n4206#6,6:474\n4206#6,6:514\n4206#6,6:551\n4206#6,6:592\n4206#6,6:635\n1047#7,6:487\n99#8:608\n97#8,8:609\n106#8:647\n85#9:648\n113#10:649\n113#10:650\n113#10:651\n113#10:652\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n*L\n207#1:446\n222#1:447\n222#1:448,8\n222#1:486\n314#1:523\n314#1:524,9\n314#1:563\n316#1:564\n316#1:565,9\n316#1:604\n222#1:456,6\n222#1:471,3\n222#1:480,2\n222#1:485\n313#1:493\n313#1:494,8\n313#1:511,3\n313#1:520,2\n314#1:533,6\n314#1:548,3\n314#1:557,2\n314#1:562\n316#1:574,6\n316#1:589,3\n316#1:598,2\n316#1:603\n313#1:607\n114#1:617,6\n114#1:632,3\n114#1:641,2\n114#1:646\n222#1:462,9\n222#1:482,3\n313#1:502,9\n313#1:522\n314#1:539,9\n314#1:559,3\n316#1:580,9\n316#1:600,3\n313#1:605,2\n114#1:623,9\n114#1:643,3\n222#1:474,6\n313#1:514,6\n314#1:551,6\n316#1:592,6\n114#1:635,6\n324#1:487,6\n114#1:608\n114#1:609,8\n114#1:647\n282#1:648\n433#1:649\n436#1:650\n442#1:651\n444#1:652\n*E\n"})
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f18810a = new androidx.compose.animation.core.a4<>(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18811b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.qa f18814e;

    /* JADX INFO: compiled from: BottomNavigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n563#2,2:446\n34#2,6:448\n565#2:454\n563#2,2:455\n34#2,6:457\n565#2:463\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n*L\n325#1:446,2\n325#1:448,6\n325#1:454\n330#1:455,2\n330#1:457,6\n330#1:463\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f18815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f18816b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f10) {
            this.f18815a = function2;
            this.f18816b = f10;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.t2 t2VarZ0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "icon")) {
                    androidx.compose.ui.layout.t2 t2VarZ02 = e1Var.Z0(j10);
                    if (this.f18815a != null) {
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
                    if (this.f18815a == null) {
                        return q3.C(h1Var, t2VarZ02, j10);
                    }
                    Intrinsics.m(t2Var);
                    return q3.E(h1Var, t2Var, t2VarZ02, j10, this.f18816b);
                }
            }
            throw s2.a("Collection contains no element matching the predicate.");
        }
    }

    static {
        float f10 = 12;
        f18812c = f10;
        f18813d = f10;
        float f11 = 0;
        f18814e = androidx.compose.foundation.layout.ya.d(f11, f11, f11, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 C(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, long j10) {
        int iH = androidx.compose.ui.unit.d.h(j10, h1Var.f8(f18811b));
        final int iA = p3.a(t2Var, iH, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2Var.w1(), iH, null, new Function1() { // from class: androidx.compose.material.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.D(t2Var, iA, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, i10, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 E(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10) {
        int iF8 = h1Var.f8(f18813d) - t2Var.L(androidx.compose.ui.layout.b.a());
        int iT1 = t2Var.t1() + t2Var2.t1() + iF8;
        int iH = androidx.compose.ui.unit.d.h(j10, Math.max(iT1, h1Var.f8(f18811b)));
        int i10 = (iH - iT1) / 2;
        if (i10 < 0) {
            i10 = 0;
        }
        final int i11 = i10;
        int iA = p3.a(t2Var2, iH, 2);
        final int iT12 = t2Var2.t1() + i11 + iF8;
        int iMax = Math.max(t2Var.w1(), t2Var2.w1());
        final int iA2 = o3.a(t2Var, iMax, 2);
        final int iA3 = o3.a(t2Var2, iMax, 2);
        final int iL0 = MathKt.L0((1 - f10) * (iA - i11));
        return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iH, null, new Function1() { // from class: androidx.compose.material.j3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q3.F(f10, t2Var, iA2, iT12, iL0, t2Var2, iA3, i11, (t2.a) obj);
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

    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 7025, key = 783675913, startOffset = 6641)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jH;
        long jD;
        float f11;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        int i13;
        long j14;
        float fA;
        long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(783675913);
        int i14 = i11 & 1;
        if (i14 != 0) {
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
                jH = j10;
                int i15 = h0VarA0.U(jH) ? 32 : 16;
                i12 |= i15;
            } else {
                jH = j10;
            }
            i12 |= i15;
        } else {
            jH = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            jD = j11;
            i12 |= ((i11 & 4) == 0 && h0VarA0.U(jD)) ? 256 : 128;
        } else {
            jD = j11;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i12 |= h0VarA0.t0(function3) ? 16384 : 8192;
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
                j12 = jH;
                j13 = jD;
                f12 = f11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        jD = c6.d(jH, h0VarA0, (i12 >> 3) & 14);
                        i12 &= -897;
                    }
                    if (i16 != 0) {
                        g0Var4 = g0Var5;
                        i13 = 6;
                        j14 = jD;
                        fA = c3.f16462a.a();
                    } else {
                        g0Var4 = g0Var5;
                        i13 = 6;
                        j14 = jD;
                        fA = f11;
                    }
                    j15 = jH;
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    fA = f11;
                    i13 = 6;
                    j15 = jH;
                    j14 = jD;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(783675913, i12, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:161)");
                }
                int i17 = i12 << 3;
                h0Var2 = h0VarA0;
                m(f18814e, g0Var4, j15, j14, fA, function3, h0Var2, i13 | (i17 & org.objectweb.asm.w.Y1) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & org.objectweb.asm.w.f117652d), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j12 = j15;
                j13 = j14;
                f12 = fA;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.i3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return q3.x(g0Var3, j12, j13, f12, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        f11 = f10;
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0161  */
    @androidx.compose.runtime.internal.k0(endOffset = 5243, key = -636542119, startOffset = 4457)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long jH;
        long jD;
        int i13;
        float f11;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        float fA;
        long j14;
        long j15;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-636542119);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(qaVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jH = j10;
                    int i15 = h0VarA0.U(jH) ? 256 : 128;
                    i12 |= i15;
                } else {
                    jH = j10;
                }
                i12 |= i15;
            } else {
                jH = j10;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    jD = j11;
                    int i16 = h0VarA0.U(jD) ? 2048 : 1024;
                    i12 |= i16;
                } else {
                    jD = j11;
                }
                i12 |= i16;
            } else {
                jD = j11;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    f11 = f10;
                    i12 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i14 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i11 & 4) != 0) {
                            jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            jD = c6.d(jH, h0VarA0, (i12 >> 6) & 14);
                            i12 &= -7169;
                        }
                        if (i13 != 0) {
                            fA = c3.f16462a.a();
                            j14 = jH;
                            j15 = jD;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-636542119, i12, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:106)");
                        }
                        h0Var2 = h0VarA0;
                        il.j(g0Var4, null, j14, j15, null, fA, androidx.compose.runtime.internal.a0.e(807373717, true, new Function2() { // from class: androidx.compose.material.d3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return q3.y(qaVar, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0Var2, ((i12 >> 3) & 14) | 1572864 | (i12 & 896) | (i12 & 7168) | ((i12 << 3) & org.objectweb.asm.w.f117652d), 18);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j12 = j14;
                        j13 = j15;
                        f12 = fA;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                    }
                    j15 = jD;
                    fA = f11;
                    g0Var4 = g0Var2;
                    j14 = jH;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0Var2 = h0VarA0;
                    il.j(g0Var4, null, j14, j15, null, fA, androidx.compose.runtime.internal.a0.e(807373717, true, new Function2() { // from class: androidx.compose.material.d3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return q3.y(qaVar, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0Var2, ((i12 >> 3) & 14) | 1572864 | (i12 & 896) | (i12 & 7168) | ((i12 << 3) & org.objectweb.asm.w.f117652d), 18);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    g0Var3 = g0Var4;
                    j12 = j14;
                    j13 = j15;
                    f12 = fA;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j12 = jH;
                    j13 = jD;
                    f12 = f11;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.e3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return q3.z(qaVar, g0Var3, j12, j13, f12, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            f11 = f10;
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        f11 = f10;
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0112  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v6, types: [kotlin.jvm.functions.Function2] */
    @androidx.compose.runtime.internal.k0(endOffset = 10783, key = -1744464261, startOffset = 8953)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final androidx.compose.foundation.layout.f9 f9Var, final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z12, @qd.m androidx.compose.foundation.interaction.j jVar, long j10, long j11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) throws Throwable {
        int i13;
        boolean z13;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final boolean z15;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z16;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final boolean z17;
        androidx.compose.foundation.interaction.j jVar3;
        long jM;
        long j14;
        Throwable th;
        long jW;
        int i22;
        androidx.compose.ui.g0 g0Var5;
        final ?? r02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1744464261);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(f9Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            z13 = z10;
            i13 |= h0VarA0.P(z13) ? 32 : 16;
        } else {
            z13 = z10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            function02 = function0;
            i13 |= h0VarA0.t0(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i10 & 3072) == 0) {
            i13 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        int i23 = i12 & 8;
        if (i23 != 0) {
            i13 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    z14 = z11;
                    i13 |= h0VarA0.P(z14) ? 131072 : 65536;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                }
                i17 = i12 & 128;
                if (i17 != 0) {
                    i13 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if ((i10 & 805306368) == 0) {
                    if ((i12 & 256) == 0) {
                        i18 = i17;
                        int i24 = h0VarA0.U(j10) ? 536870912 : 268435456;
                        i13 |= i24;
                    } else {
                        i18 = i17;
                    }
                    i13 |= i24;
                } else {
                    i18 = i17;
                }
                if ((i11 & 6) == 0) {
                    i19 = i18;
                    i20 = i11 | (((i12 & 512) == 0 && h0VarA0.U(j11)) ? 4 : 2);
                } else {
                    i19 = i18;
                    i20 = i11;
                }
                i21 = i20;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i23 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if (i14 != 0) {
                            z14 = true;
                        }
                        function24 = i15 != 0 ? null : function22;
                        z17 = i16 != 0 ? true : z12;
                        jVar3 = i19 != 0 ? null : jVar;
                        if ((i12 & 256) != 0) {
                            jM = ((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M();
                            i13 &= -1879048193;
                        } else {
                            jM = j10;
                        }
                        if ((i12 & 512) != 0) {
                            th = null;
                            long j15 = jM;
                            jW = androidx.compose.ui.graphics.h2.w(j15, a7.f16251a.d(h0VarA0, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            j14 = j15;
                            i22 = i21 & (-15);
                        } else {
                            j14 = jM;
                            th = null;
                            jW = j11;
                            i22 = i21;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i12 & 256) != 0) {
                            i13 &= -1879048193;
                        }
                        if ((i12 & 512) != 0) {
                            function24 = function22;
                            jVar3 = jVar;
                            j14 = j10;
                            jW = j11;
                            i22 = i21 & (-15);
                        } else {
                            function24 = function22;
                            jVar3 = jVar;
                            j14 = j10;
                            jW = j11;
                            i22 = i21;
                        }
                        g0Var4 = g0Var2;
                        th = null;
                        z17 = z12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1744464261, i13, i22, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                    }
                    if (function24 == null) {
                        h0VarA0.N(-229974730);
                        h0VarA0.J();
                        g0Var5 = g0Var4;
                        r02 = th;
                    } else {
                        h0VarA0.N(-229974729);
                        g0Var5 = g0Var4;
                        androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(2120789583, true, new Function2() { // from class: androidx.compose.material.l3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return q3.q(function24, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54);
                        h0VarA0.J();
                        r02 = gVarE;
                    }
                    androidx.compose.foundation.e4 e4VarH = jh.h(false, 0.0f, j14, 2, null);
                    androidx.compose.ui.semantics.n.f35988b.getClass();
                    androidx.compose.ui.g0 g0Var6 = g0Var5;
                    androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(f9Var, androidx.compose.foundation.selection.e.b(g0Var6, z13, jVar3, e4VarH, z14, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function02), 1.0f, false, 2, null);
                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
                    int i25 = i22;
                    g.a aVar = androidx.compose.ui.node.g.S;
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
                    t(j14, jW, z10, androidx.compose.runtime.internal.a0.e(2011119551, true, new Function3() { // from class: androidx.compose.material.m3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object r(Object obj, Object obj2, Object obj3) {
                            return q3.r(z17, function2, r02, ((Float) obj).floatValue(), (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                        }
                    }, h0VarA0, 54), h0VarA0, ((i13 >> 27) & 14) | 3072 | ((i25 << 3) & org.objectweb.asm.w.Y1) | ((i13 << 3) & 896));
                    h0Var2 = h0VarA0;
                    h0Var2.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var6;
                    function23 = function24;
                    z15 = z17;
                    jVar2 = jVar3;
                    z16 = z14;
                    j13 = jW;
                    j12 = j14;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    function23 = function22;
                    z15 = z12;
                    jVar2 = jVar;
                    g0Var3 = g0Var2;
                    z16 = z14;
                    j12 = j10;
                    j13 = j11;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.n3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return q3.s(f9Var, z10, function0, function2, g0Var3, z16, function23, z15, jVar2, j12, j13, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= n.c.f61245m;
            z14 = z11;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            i17 = i12 & 128;
            if (i17 != 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            i21 = i20;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        z14 = z11;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        i17 = i12 & 128;
        if (i17 != 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        i21 = i20;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14552, key = -1481587758, startOffset = 13068)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void o(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1481587758);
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
                androidx.compose.runtime.j0.Q(-1481587758, i11, -1, "androidx.compose.material.BottomNavigationItemBaselineLayout (BottomNavigation.kt:311)");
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
                h0VarA0.N(1977704767);
                androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.draw.a.a(androidx.compose.ui.layout.n0.b(aVar, "label"), f10), f18812c, 0.0f, 2, null);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarU);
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
                h0VarA0.N(1977958471);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q3.p(function2, function22, f10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 9692, key = 2120789583, startOffset = 9524)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2120789583, i10, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:212)");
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
    @androidx.compose.runtime.internal.k0(endOffset = 10775, key = 2011119551, startOffset = 10470)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(boolean z10, Function2 function2, Function2 function22, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= h0Var.R(f10) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2011119551, i10, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:236)");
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
    public static final Unit s(androidx.compose.foundation.layout.f9 f9Var, boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, boolean z12, androidx.compose.foundation.interaction.j jVar, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) throws Throwable {
        n(f9Var, z10, function0, function2, g0Var, z11, function22, z12, jVar, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12594, key = 616920545, startOffset = 11988)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final void t(final long j10, final long j11, final boolean z10, final Function3<? super Float, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(616920545);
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
                androidx.compose.runtime.j0.Q(616920545, i11, -1, "androidx.compose.material.BottomNavigationTransition (BottomNavigation.kt:279)");
            }
            final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, f18810a, 0.0f, null, null, h0VarA0, 48, 28);
            long jQ = androidx.compose.ui.graphics.j2.q(j11, j10, u(d9VarF));
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.h2.w(jQ, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(jQ)))}, androidx.compose.runtime.internal.a0.e(343660833, true, new Function2() { // from class: androidx.compose.material.g3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q3.v(function3, d9VarF, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.h3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q3.w(j10, j11, z10, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float u(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12592, key = 343660833, startOffset = 12550)
    @androidx.compose.runtime.q
    public static final Unit v(Function3 function3, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(343660833, i10, -1, "androidx.compose.material.BottomNavigationTransition.<anonymous> (BottomNavigation.kt:292)");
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
    public static final Unit x(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(g0Var, j10, j11, f10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5241, key = 807373717, startOffset = 4927)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit y(androidx.compose.foundation.layout.qa qaVar, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(807373717, i10, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:113)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), qaVar), 0.0f, f18811b, 1, null));
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.s(), androidx.compose.ui.e.f31990a.w(), h0Var, 6);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
            Function2 function2A = n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            function3.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(qaVar, g0Var, j10, j11, f10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}