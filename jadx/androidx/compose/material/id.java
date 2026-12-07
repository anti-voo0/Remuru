package androidx.compose.material;

import androidx.compose.animation.core.n3;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a[\u0010\u0010\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001ae\u0010\u001a\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\"\u001a\u0010(\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#\"\u001a\u0010-\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010'\"\u0014\u0010/\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#\"\u0014\u00101\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010#\"\u0014\u00103\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010#\"\u0014\u00107\u001a\u0002048\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00108\u001a\u0002048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u00106¨\u0006<²\u0006\f\u0010:\u001a\u0002098\nX\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u0002098\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/animation/core/y1;", "", "expandedStates", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/graphics/s5;", "transformOriginState", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "i", "(Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "onClick", "enabled", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/layout/f9;", "q", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/t;", "parentBounds", "menuBounds", "v", "(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)J", "Landroidx/compose/ui/unit/i;", "a", "F", "MenuElevation", "b", "x", "()F", "MenuVerticalMargin", "c", "DropdownMenuItemHorizontalPadding", "d", "w", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "g", "DropdownMenuItemDefaultMinHeight", "", "h", "I", "InTransitionDuration", "OutTransitionDuration", "", "scale", "alpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,387:1\n1925#2:388\n1923#2:389\n1832#2,7:390\n1925#2:397\n1923#2:398\n1832#2,7:399\n1047#3,6:406\n99#4:412\n96#4,9:413\n106#4:452\n79#5,6:422\n86#5,3:437\n89#5,2:446\n93#5:451\n79#5,6:465\n86#5,3:480\n89#5,2:489\n93#5:494\n347#6,9:428\n356#6,3:448\n347#6,9:471\n356#6,3:491\n4206#7,6:440\n4206#7,6:483\n85#8:453\n85#8:454\n87#9:455\n84#9,9:456\n94#9:495\n113#10:496\n113#10:497\n113#10:498\n113#10:499\n113#10:500\n113#10:501\n113#10:502\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/MenuKt\n*L\n161#1:388\n161#1:389\n161#1:390,7\n182#1:397\n182#1:398\n182#1:399,7\n203#1:406,6\n232#1:412\n232#1:413,9\n232#1:452\n232#1:422,6\n232#1:437,3\n232#1:446,2\n232#1:451\n211#1:465,6\n211#1:480,3\n211#1:489,2\n211#1:494\n232#1:428,9\n232#1:448,3\n211#1:471,9\n211#1:491,3\n232#1:440,6\n211#1:483,6\n161#1:453\n182#1:454\n211#1:455\n211#1:456,9\n211#1:495\n270#1:496\n271#1:497\n272#1:498\n273#1:499\n274#1:500\n275#1:501\n276#1:502\n*E\n"})
public final class id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f17597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f17598b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f17600d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f17603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f17604h = 120;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f17605i = 75;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17599c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f17601e = org.objectweb.asm.w.Y1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f17602f = 280;

    static {
        float f10 = 8;
        f17597a = f10;
        float f11 = 48;
        f17598b = f11;
        f17600d = f10;
        f17603g = f11;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    @androidx.compose.runtime.internal.k0(endOffset = 9310, key = 1077393800, startOffset = 7145)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final androidx.compose.animation.core.y1<Boolean> y1Var, @qd.l final androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> e5Var, @qd.l final androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1077393800);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(y1Var) : h0VarA0.t0(y1Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(e5Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(m6Var) ? 256 : 128;
        }
        int i13 = i11 & 8;
        if (i13 == 0) {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i12 |= h0VarA0.t0(function3) ? 16384 : 8192;
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                if (i13 != 0) {
                    g0Var2 = androidx.compose.ui.g0.O;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1077393800, i12, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:155)");
                }
                androidx.compose.animation.core.n3 n3VarD = androidx.compose.animation.core.y3.D(y1Var, "DropDownMenu", h0VarA0, androidx.compose.animation.core.y1.f7022e | 48 | (i12 & 14), 0);
                dd ddVar = new dd();
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
                androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
                boolean zBooleanValue = ((Boolean) n3VarD.p()).booleanValue();
                h0VarA0.N(-1833869404);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:171)");
                }
                float f10 = zBooleanValue ? 1.0f : 0.8f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf = Float.valueOf(f10);
                boolean zBooleanValue2 = ((Boolean) n3VarD.y()).booleanValue();
                h0VarA0.N(-1833869404);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:171)");
                }
                float f11 = zBooleanValue2 ? 1.0f : 0.8f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                final androidx.compose.ui.g0 g0Var4 = g0Var2;
                final androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarD, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.z0) ddVar.r(n3VarD.w(), h0VarA0, 0), b4VarP, "FloatAnimation", h0VarA0, 0);
                ed edVar = new ed();
                androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                boolean zBooleanValue3 = ((Boolean) n3VarD.p()).booleanValue();
                h0VarA0.N(-1578341192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:192)");
                }
                float f12 = zBooleanValue3 ? 1.0f : 0.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf2 = Float.valueOf(f12);
                boolean zBooleanValue4 = ((Boolean) n3VarD.y()).booleanValue();
                h0VarA0.N(-1578341192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:192)");
                }
                float f13 = zBooleanValue4 ? 1.0f : 0.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                final androidx.compose.runtime.d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarD, fValueOf2, Float.valueOf(f13), (androidx.compose.animation.core.z0) edVar.r(n3VarD.w(), h0VarA0, 0), b4VarP2, "FloatAnimation", h0VarA0, 0);
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zM = h0VarA0.M(d9VarB) | h0VarA0.M(d9VarB2) | ((i12 & org.objectweb.asm.w.Y1) == 32);
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material.fd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return id.n(e5Var, d9VarB, d9VarB2, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                b5.a(androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0), null, 0L, 0L, null, f17597a, androidx.compose.runtime.internal.a0.e(-707086267, true, new Function2() { // from class: androidx.compose.material.gd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return id.o(g0Var4, m6Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, 1769472, 30);
                h0VarA0 = h0VarA0;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return id.p(y1Var, e5Var, m6Var, g0Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        g0Var2 = g0Var;
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7969, key = 445475263, startOffset = 7584)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final androidx.compose.animation.core.z0 j(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(445475263);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(445475263, i10, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:162)");
        }
        androidx.compose.animation.core.a4 a4VarT = bVar.f(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.o.t(120, 0, androidx.compose.animation.core.v0.f(), 2, null) : androidx.compose.animation.core.o.t(1, 74, null, 4, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4VarT;
    }

    private static final float k(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8558, key = 701003475, startOffset = 8244)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final androidx.compose.animation.core.z0 l(n3.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(701003475);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(701003475, i10, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:183)");
        }
        androidx.compose.animation.core.a4 a4VarT = bVar.f(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.o.t(30, 0, null, 6, null) : androidx.compose.animation.core.o.t(75, 0, null, 6, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return a4VarT;
    }

    private static final float m(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.A(k(d9Var));
        j3Var.D(((Number) d9Var.getValue()).floatValue());
        j3Var.setAlpha(m(d9Var2));
        j3Var.D2(((androidx.compose.ui.graphics.s5) e5Var.getValue()).o());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9308, key = -707086267, startOffset = 9031)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-707086267, i10, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:210)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.b6.m(androidx.compose.foundation.layout.x6.d(androidx.compose.foundation.layout.d8.u(g0Var, 0.0f, f17600d, 1, null), androidx.compose.foundation.layout.z6.Max), m6Var, false, null, false, 14, null);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.animation.core.y1 y1Var, androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        i(y1Var, e5Var, m6Var, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    @androidx.compose.runtime.internal.k0(endOffset = 10754, key = -674391690, startOffset = 9333)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        int i14;
        androidx.compose.foundation.layout.g8 g8Var2;
        int i15;
        final boolean z11;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.layout.g8 g8VarA;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-674391690);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i12 |= h0VarA0.P(z10) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        g8Var2 = g8Var;
                        i12 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            i12 |= h0VarA0.M(jVar) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            final boolean z12 = i13 != 0 ? true : z10;
                            g8VarA = i14 != 0 ? zc.f20088a.a() : g8Var2;
                            androidx.compose.foundation.interaction.j jVar3 = i15 != 0 ? null : jVar;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-674391690, i12, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:229)");
                            }
                            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.A(androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.a2.o(g0Var4, jVar3, jh.h(true, 0.0f, 0L, 6, null), z12, null, null, function0, 24, null), 0.0f, 1, null), f17601e, f17603g, f17602f, 0.0f, 8, null), g8VarA);
                            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0VarA0, 48);
                            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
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
                            Function2 function2A = n.a(aVar, h0VarA0, f1VarE, h0VarA0, z0VarU);
                            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                o.a(iJ, h0VarA0, iJ, function2A);
                            }
                            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                            final androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
                            hq.l(sc.f19294a.c(h0VarA0, 6).n(), androidx.compose.runtime.internal.a0.e(-77738101, true, new Function2() { // from class: androidx.compose.material.ad
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return id.r(z12, function3, h9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, 48);
                            h0VarA0.y();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            jVar2 = jVar3;
                            z11 = z12;
                        } else {
                            h0VarA0.E();
                            z11 = z10;
                            jVar2 = jVar;
                            g0Var3 = g0Var2;
                            g8VarA = g8Var2;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.bd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return id.t(function0, g0Var3, z11, g8VarA, jVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    if ((196608 & i10) == 0) {
                    }
                    if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                g8Var2 = g8Var;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            g8Var2 = g8Var;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        g8Var2 = g8Var;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10746, key = -77738101, startOffset = 10554)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(boolean z10, final Function3 function3, final androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        float fB;
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-77738101, i10, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:252)");
            }
            if (z10) {
                h0Var.N(-1691869137);
                fB = a7.f16251a.c(h0Var, 6);
            } else {
                h0Var.N(-1691868397);
                fB = a7.f16251a.b(h0Var, 6);
            }
            h0Var.J();
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(fB)), androidx.compose.runtime.internal.a0.e(-308149173, true, new Function2() { // from class: androidx.compose.material.cd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return id.s(function3, f9Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10736, key = -308149173, startOffset = 10723)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit s(Function3 function3, androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-308149173, i10, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:253)");
            }
            function3.r(f9Var, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(function0, g0Var, z10, g8Var, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long v(@qd.l androidx.compose.ui.unit.t tVar, @qd.l androidx.compose.ui.unit.t tVar2) {
        float fMin;
        float fMin2 = 1.0f;
        if (tVar2.t() < tVar.x()) {
            if (tVar2.x() <= tVar.t()) {
                fMin = 1.0f;
            } else if (tVar2.G() == 0) {
                fMin = 0.0f;
            } else {
                fMin = (((Math.min(tVar.x(), tVar2.x()) + Math.max(tVar.t(), tVar2.t())) / 2) - tVar2.t()) / tVar2.G();
            }
        }
        if (tVar2.B() < tVar.j()) {
            if (tVar2.j() > tVar.B()) {
                if (tVar2.r() == 0) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = (((Math.min(tVar.j(), tVar2.j()) + Math.max(tVar.B(), tVar2.B())) / 2) - tVar2.B()) / tVar2.r();
                }
            }
        }
        return androidx.compose.ui.graphics.t5.a(fMin, fMin2);
    }

    public static final float w() {
        return f17600d;
    }

    public static final float x() {
        return f17598b;
    }
}