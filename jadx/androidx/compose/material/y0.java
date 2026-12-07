package androidx.compose.material;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a\u0089\u0001\u0010\u0012\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0081\u0001\u0010\u0014\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ag\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a_\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001as\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u001f\u0010 \u001ak\u0010!\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0018\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020#H\u0082\b¢\u0006\u0004\b$\u0010%\u001a \u0010(\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0080\b¢\u0006\u0004\b(\u0010)\u001a3\u0010-\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0,2\u0006\u0010*\u001a\u00020#2\u0006\u0010'\u001a\u00020#2\u0006\u0010+\u001a\u00020#H\u0000¢\u0006\u0004\b-\u0010.\u001ag\u00100\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00106\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00109\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108\"\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108\"\u0014\u0010=\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00103\"\u0014\u0010?\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00103\"\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/ui/g0;", "modifier", "navigationIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "actions", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/unit/i;", "elevation", "v", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V", "x", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "content", "w", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "u", "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/j5;", "cutoutShape", "q", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "r", "(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "K", "(F)F", "cutoutRadius", "verticalOffset", "I", "(FF)F", "controlPointX", "radius", "Lkotlin/Pair;", "J", "(FFF)Lkotlin/Pair;", "shape", "m", "(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "a", "F", "AppBarHeight", "b", "AppBarHorizontalPadding", "c", "Landroidx/compose/ui/g0;", "TitleInsetWithoutIcon", "d", "TitleIconModifier", "e", "BottomAppBarCutoutOffset", "f", "BottomAppBarRoundedEdgeRadius", "g", "Landroidx/compose/foundation/layout/qa;", "ZeroInsets", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,736:1\n584#1:739\n584#1:740\n584#1:741\n584#1:742\n584#1:743\n584#1:744\n75#2:737\n75#2:738\n99#3,6:745\n106#3:781\n99#3:782\n96#3,9:783\n106#3:822\n99#3:823\n96#3,9:824\n106#3:863\n99#3,6:864\n106#3:900\n79#4,6:751\n86#4,3:766\n89#4,2:775\n93#4:780\n79#4,6:792\n86#4,3:807\n89#4,2:816\n93#4:821\n79#4,6:833\n86#4,3:848\n89#4,2:857\n93#4:862\n79#4,6:870\n86#4,3:885\n89#4,2:894\n93#4:899\n347#5,9:757\n356#5,3:777\n347#5,9:798\n356#5,3:818\n347#5,9:839\n356#5,3:859\n347#5,9:876\n356#5,3:896\n4206#6,6:769\n4206#6,6:810\n4206#6,6:851\n4206#6,6:888\n113#7:901\n113#7:902\n113#7:903\n113#7:905\n113#7:907\n113#7:908\n113#7:909\n52#8:904\n52#8:906\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n609#1:739\n642#1:740\n643#1:741\n645#1:742\n652#1:743\n653#1:744\n338#1:737\n407#1:738\n124#1:745,6\n124#1:781\n106#1:782\n106#1:783,9\n106#1:822\n114#1:823\n114#1:824,9\n114#1:863\n709#1:864,6\n709#1:900\n124#1:751,6\n124#1:766,3\n124#1:775,2\n124#1:780\n106#1:792,6\n106#1:807,3\n106#1:816,2\n106#1:821\n114#1:833,6\n114#1:848,3\n114#1:857,2\n114#1:862\n709#1:870,6\n709#1:885,3\n709#1:894,2\n709#1:899\n124#1:757,9\n124#1:777,3\n106#1:798,9\n106#1:818,3\n114#1:839,9\n114#1:859,3\n709#1:876,9\n709#1:896,3\n124#1:769,6\n106#1:810,6\n114#1:851,6\n709#1:888,6\n722#1:901\n724#1:902\n726#1:903\n728#1:905\n731#1:907\n733#1:908\n735#1:909\n726#1:904\n728#1:906\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19885a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f19887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f19888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.qa f19891g;

    static {
        float f10 = 4;
        f19886b = f10;
        g0.a aVar = androidx.compose.ui.g0.O;
        f19887c = androidx.compose.foundation.layout.u9.B(aVar, 16 - f10);
        f19888d = androidx.compose.foundation.layout.u9.B(androidx.compose.foundation.layout.u9.d(aVar, 0.0f, 1, null), 72 - f10);
        f19889e = 8;
        f19890f = f10;
        f19891g = androidx.compose.foundation.layout.ya.e(0, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5391, key = 1206983395, startOffset = 5213)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit A(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1206983395, i10, -1, "androidx.compose.material.TopAppBar.<anonymous>.<anonymous>.<anonymous> (AppBar.kt:115)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.c(h0Var, 6))), function2, h0Var, androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5724, key = -1033635954, startOffset = 5484)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit B(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1033635954, i10, -1, "androidx.compose.material.TopAppBar.<anonymous>.<anonymous> (AppBar.kt:123)");
            }
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.u9.d(androidx.compose.ui.g0.O, 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.o(), androidx.compose.ui.e.f31990a.q(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarD);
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
    public static final Unit C(Function2 function2, androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, long j10, long j11, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        v(function2, qaVar, g0Var, function22, function3, j10, j11, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        w(qaVar, g0Var, j10, j11, f10, g8Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, long j10, long j11, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(function2, g0Var, function22, function3, j10, j11, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float I(float f10, float f11) {
        return -((float) Math.sqrt((f10 * f10) - (f11 * f11)));
    }

    @qd.l
    public static final Pair<Float, Float> J(float f10, float f11, float f12) {
        float f13 = f11 * f11;
        float f14 = f12 * f12;
        float f15 = (f10 * f10) + f13;
        float f16 = f10 * f14;
        double d10 = (f15 - f14) * f13 * f14;
        float fSqrt = (f16 - ((float) Math.sqrt(d10))) / f15;
        float fSqrt2 = (f16 + ((float) Math.sqrt(d10))) / f15;
        float fSqrt3 = (float) Math.sqrt(f14 - (fSqrt * fSqrt));
        float fSqrt4 = (float) Math.sqrt(f14 - (fSqrt2 * fSqrt2));
        Pair pair = f11 > 0.0f ? fSqrt3 > fSqrt4 ? new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt3)) : new Pair(Float.valueOf(fSqrt2), Float.valueOf(fSqrt4)) : fSqrt3 < fSqrt4 ? new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt3)) : new Pair(Float.valueOf(fSqrt2), Float.valueOf(fSqrt4));
        float fFloatValue = ((Number) pair.a()).floatValue();
        float fFloatValue2 = ((Number) pair.b()).floatValue();
        if (fFloatValue < f10) {
            fFloatValue2 = -fFloatValue2;
        }
        return new Pair<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
    }

    private static final float K(float f10) {
        return f10 * f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 32070, key = 1222317265, startOffset = 31170)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m(final long j10, final long j11, final float f10, final androidx.compose.foundation.layout.g8 g8Var, final androidx.compose.ui.graphics.j5 j5Var, final androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        float f11;
        androidx.compose.ui.graphics.j5 j5Var2;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1222317265);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.U(j11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            f11 = f10;
            i12 |= h0VarA0.R(f11) ? 256 : 128;
        } else {
            f11 = f10;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(g8Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            j5Var2 = j5Var;
            i12 |= h0VarA0.M(j5Var2) ? 16384 : 8192;
        } else {
            j5Var2 = j5Var;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.M(qaVar) ? 131072 : 65536;
        }
        int i13 = i11 & 64;
        if (i13 == 0) {
            if ((i10 & 1572864) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 1048576 : 524288;
            }
            if ((i10 & 12582912) == 0) {
                i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                h0Var2 = h0VarA0;
                h0Var2.E();
                g0Var3 = g0Var2;
            } else {
                androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1222317265, i12, -1, "androidx.compose.material.AppBar (AppBar.kt:699)");
                }
                int i14 = i12 << 6;
                h0Var2 = h0VarA0;
                androidx.compose.ui.graphics.j5 j5Var3 = j5Var2;
                il.j(g0Var4, j5Var3, j10, j11, null, f11, androidx.compose.runtime.internal.a0.e(-1628734195, true, new Function2() { // from class: androidx.compose.material.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.n(qaVar, g8Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0Var2, ((i12 >> 18) & 14) | 1572864 | ((i12 >> 9) & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | ((i12 << 9) & org.objectweb.asm.w.f117652d), 16);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.q0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y0.p(j10, j11, f10, g8Var, j5Var, qaVar, g0Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 1572864;
        g0Var2 = g0Var;
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 32068, key = -1628734195, startOffset = 31596)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(final androidx.compose.foundation.layout.qa qaVar, final androidx.compose.foundation.layout.g8 g8Var, final Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1628734195, i10, -1, "androidx.compose.material.AppBar.<anonymous> (AppBar.kt:707)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.d(h0Var, 6))), androidx.compose.runtime.internal.a0.e(597057613, true, new Function2() { // from class: androidx.compose.material.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.o(qaVar, g8Var, function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 32062, key = 597057613, startOffset = 31679)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.layout.g8 g8Var, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(597057613, i10, -1, "androidx.compose.material.AppBar.<anonymous>.<anonymous> (AppBar.kt:708)");
            }
            androidx.compose.ui.g0 g0VarI = androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), qaVar), g8Var), f19885a);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarI);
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
    public static final Unit p(long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(j10, j11, f10, g8Var, j5Var, qaVar, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f1  */
    @androidx.compose.runtime.internal.k0(endOffset = 15789, key = -1136595494, startOffset = 14939)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long jH;
        long jD;
        int i13;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i14;
        float fA;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f11;
        final androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.g8 g8VarC;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1136595494);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(qaVar) ? 4 : 2) | i10;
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
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jH = j10;
                    int i17 = h0VarA0.U(jH) ? 256 : 128;
                    i12 |= i17;
                } else {
                    jH = j10;
                }
                i12 |= i17;
            } else {
                jH = j10;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    jD = j11;
                    int i18 = h0VarA0.U(jD) ? 2048 : 1024;
                    i12 |= i18;
                } else {
                    jD = j11;
                }
                i12 |= i18;
            } else {
                jD = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    j5Var2 = j5Var;
                    i12 |= h0VarA0.M(j5Var2) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        fA = f10;
                        i12 |= h0VarA0.R(fA) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j12 = jH;
                        j13 = jD;
                        j5Var3 = j5Var2;
                        f11 = fA;
                        g8Var2 = g8Var;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i16 != 0) {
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
                                j5Var2 = null;
                            }
                            if (i14 != 0) {
                                fA = l0.f18005a.a();
                            }
                            if (i15 != 0) {
                                g8VarC = l0.f18005a.c();
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            androidx.compose.ui.graphics.j5 j5Var4 = j5Var2;
                            float f12 = fA;
                            long j14 = jH;
                            long j15 = jD;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1136595494, i12, -1, "androidx.compose.material.BottomAppBar (AppBar.kt:336)");
                            }
                            db dbVar = (db) h0VarA0.f0(zh.D());
                            androidx.compose.ui.graphics.j5 u2Var = (j5Var4 == null && dbVar != null && dbVar.d()) ? new u2(j5Var4, dbVar) : androidx.compose.ui.graphics.w4.a();
                            int i19 = i12 >> 9;
                            int i20 = ((i12 >> 6) & 126) | (i19 & 896) | (i19 & 7168);
                            int i21 = i12 << 15;
                            h0Var2 = h0VarA0;
                            m(j14, j15, f12, g8VarC, u2Var, qaVar, g0Var4, function3, h0Var2, i20 | (458752 & i21) | (i21 & 3670016) | (i12 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j5Var3 = j5Var4;
                            j12 = j14;
                            j13 = j15;
                            f11 = f12;
                            g8Var2 = g8VarC;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                        }
                        g8VarC = g8Var;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        androidx.compose.ui.graphics.j5 j5Var42 = j5Var2;
                        float f122 = fA;
                        long j142 = jH;
                        long j152 = jD;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        db dbVar2 = (db) h0VarA0.f0(zh.D());
                        if (j5Var42 == null) {
                            androidx.compose.ui.graphics.j5 u2Var2 = (j5Var42 == null && dbVar2 != null && dbVar2.d()) ? new u2(j5Var42, dbVar2) : androidx.compose.ui.graphics.w4.a();
                            int i192 = i12 >> 9;
                            int i202 = ((i12 >> 6) & 126) | (i192 & 896) | (i192 & 7168);
                            int i212 = i12 << 15;
                            h0Var2 = h0VarA0;
                            m(j142, j152, f122, g8VarC, u2Var2, qaVar, g0Var42, function3, h0Var2, i202 | (458752 & i212) | (i212 & 3670016) | (i12 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            j5Var3 = j5Var42;
                            j12 = j142;
                            j13 = j152;
                            f11 = f122;
                            g8Var2 = g8VarC;
                            g0Var3 = g0Var42;
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.u0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return y0.s(qaVar, g0Var3, j12, j13, j5Var3, f11, g8Var2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                fA = f10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            j5Var2 = j5Var;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            fA = f10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        j5Var2 = j5Var;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        fA = f10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    @androidx.compose.runtime.internal.k0(endOffset = 18965, key = -2058075642, startOffset = 18149)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        long jH;
        long jD;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i13;
        float fA;
        int i14;
        int i15;
        androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j12;
        final long j13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f11;
        final androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.foundation.layout.g8 g8VarC;
        androidx.compose.ui.graphics.j5 j5Var4;
        float f12;
        int i16;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2058075642);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jH = j10;
                int i18 = h0VarA0.U(jH) ? 32 : 16;
                i12 |= i18;
            } else {
                jH = j10;
            }
            i12 |= i18;
        } else {
            jH = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jD = j11;
                int i19 = h0VarA0.U(jD) ? 256 : 128;
                i12 |= i19;
            } else {
                jD = j11;
            }
            i12 |= i19;
        } else {
            jD = j11;
        }
        int i20 = i11 & 8;
        if (i20 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                j5Var2 = j5Var;
                i12 |= h0VarA0.M(j5Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    fA = f10;
                    i12 |= h0VarA0.R(fA) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                    i15 = 196608;
                    g8Var2 = g8Var;
                } else {
                    i15 = 196608;
                    g8Var2 = g8Var;
                    if ((i10 & n.c.f61245m) == 0) {
                        i12 |= h0VarA0.M(g8Var2) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                        if ((i11 & 2) != 0) {
                            jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            jD = c6.d(jH, h0VarA0, (i12 >> 3) & 14);
                            i12 &= -897;
                        }
                        if (i20 != 0) {
                            j5Var2 = null;
                        }
                        if (i13 != 0) {
                            fA = l0.f18005a.a();
                        }
                        if (i14 != 0) {
                            g0Var3 = g0Var4;
                            g8VarC = l0.f18005a.c();
                            j5Var4 = j5Var2;
                            f12 = fA;
                            i16 = -2058075642;
                            j14 = jH;
                            long j15 = jD;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i12, -1, "androidx.compose.material.BottomAppBar (AppBar.kt:405)");
                            }
                            db dbVar = (db) h0VarA0.f0(zh.D());
                            androidx.compose.ui.graphics.j5 u2Var = (j5Var4 == null && dbVar != null && dbVar.d()) ? new u2(j5Var4, dbVar) : androidx.compose.ui.graphics.w4.a();
                            int i21 = i12 >> 3;
                            int i22 = i12 >> 6;
                            h0Var2 = h0VarA0;
                            m(j14, j15, f12, g8VarC, u2Var, f19891g, g0Var3, function3, h0Var2, (i21 & org.objectweb.asm.w.Y1) | (i21 & 14) | i15 | (i22 & 896) | (i22 & 7168) | ((i12 << 18) & 3670016) | (29360128 & (i12 << 3)), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j5Var3 = j5Var4;
                            j12 = j14;
                            j13 = j15;
                            f11 = f12;
                            g8Var3 = g8VarC;
                            g0Var2 = g0Var3;
                        } else {
                            g0Var3 = g0Var4;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        g0Var3 = g0Var;
                    }
                    j5Var4 = j5Var2;
                    g8VarC = g8Var2;
                    i16 = -2058075642;
                    j14 = jH;
                    f12 = fA;
                    long j152 = jD;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    db dbVar2 = (db) h0VarA0.f0(zh.D());
                    if (j5Var4 == null) {
                        androidx.compose.ui.graphics.j5 u2Var2 = (j5Var4 == null && dbVar2 != null && dbVar2.d()) ? new u2(j5Var4, dbVar2) : androidx.compose.ui.graphics.w4.a();
                        int i212 = i12 >> 3;
                        int i222 = i12 >> 6;
                        h0Var2 = h0VarA0;
                        m(j14, j152, f12, g8VarC, u2Var2, f19891g, g0Var3, function3, h0Var2, (i212 & org.objectweb.asm.w.Y1) | (i212 & 14) | i15 | (i222 & 896) | (i222 & 7168) | ((i12 << 18) & 3670016) | (29360128 & (i12 << 3)), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        j5Var3 = j5Var4;
                        j12 = j14;
                        j13 = j152;
                        f11 = f12;
                        g8Var3 = g8VarC;
                        g0Var2 = g0Var3;
                    }
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var2 = g0Var;
                    j12 = jH;
                    j13 = jD;
                    j5Var3 = j5Var2;
                    f11 = fA;
                    g8Var3 = g8Var2;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.r0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return y0.t(g0Var2, j12, j13, j5Var3, f11, g8Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            fA = f10;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        j5Var2 = j5Var;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        fA = f10;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.graphics.j5 j5Var, float f10, androidx.compose.foundation.layout.g8 g8Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(qaVar, g0Var, j10, j11, j5Var, f10, g8Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.graphics.j5 j5Var, float f10, androidx.compose.foundation.layout.g8 g8Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(g0Var, j10, j11, j5Var, f10, g8Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    @androidx.compose.runtime.internal.k0(endOffset = 12358, key = -2030536439, startOffset = 11801)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jH;
        long j12;
        float fD;
        int i13;
        androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j13;
        final long j14;
        final float f11;
        final androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        float f12;
        androidx.compose.foundation.layout.g8 g8VarC;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2030536439);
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
            if ((i11 & 4) == 0) {
                j12 = j11;
                int i16 = h0VarA0.U(j12) ? 256 : 128;
                i12 |= i16;
            } else {
                j12 = j11;
            }
            i12 |= i16;
        } else {
            j12 = j11;
        }
        int i17 = i11 & 8;
        if (i17 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                fD = f10;
                i12 |= h0VarA0.R(fD) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    g8Var2 = g8Var;
                    i12 |= h0VarA0.M(g8Var2) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                            jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                        }
                        if ((i11 & 4) != 0) {
                            long jD = c6.d(jH, h0VarA0, (i12 >> 3) & 14);
                            i12 &= -897;
                            j12 = jD;
                        }
                        if (i17 != 0) {
                            fD = l0.f18005a.d();
                        }
                        if (i13 != 0) {
                            g0Var4 = g0Var5;
                            j15 = j12;
                            f12 = fD;
                            g8VarC = l0.f18005a.c();
                            j16 = jH;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-2030536439, i12, -1, "androidx.compose.material.TopAppBar (AppBar.kt:269)");
                            }
                            int i18 = i12 >> 3;
                            h0Var2 = h0VarA0;
                            m(j16, j15, f12, g8VarC, androidx.compose.ui.graphics.w4.a(), f19891g, g0Var4, function3, h0Var2, (i18 & 7168) | (i18 & 14) | 221184 | (i18 & org.objectweb.asm.w.Y1) | (i18 & 896) | ((i12 << 18) & 3670016) | ((i12 << 6) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j13 = j16;
                            j14 = j15;
                            f11 = f12;
                            g8Var3 = g8VarC;
                            g0Var3 = g0Var4;
                        } else {
                            g0Var4 = g0Var5;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        g0Var4 = g0Var2;
                    }
                    f12 = fD;
                    j16 = jH;
                    g8VarC = g8Var2;
                    j15 = j12;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    int i182 = i12 >> 3;
                    h0Var2 = h0VarA0;
                    m(j16, j15, f12, g8VarC, androidx.compose.ui.graphics.w4.a(), f19891g, g0Var4, function3, h0Var2, (i182 & 7168) | (i182 & 14) | 221184 | (i182 & org.objectweb.asm.w.Y1) | (i182 & 896) | ((i12 << 18) & 3670016) | ((i12 << 6) & 29360128), 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    j13 = j16;
                    j14 = j15;
                    f11 = f12;
                    g8Var3 = g8VarC;
                    g0Var3 = g0Var4;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j13 = jH;
                    j14 = j12;
                    f11 = fD;
                    g8Var3 = g8Var2;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.x0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return y0.y(g0Var3, j13, j14, f11, g8Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 24576;
            g8Var2 = g8Var;
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        fD = f10;
        i13 = i11 & 16;
        if (i13 != 0) {
        }
        g8Var2 = g8Var;
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f0  */
    @androidx.compose.runtime.internal.k0(endOffset = 5732, key = 138090236, startOffset = 4073)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i14;
        final Function3 function3D;
        long jH;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3 function32;
        final long j12;
        final float f11;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        long jD;
        androidx.compose.ui.g0 g0Var4;
        long j13;
        float fD;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(138090236);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            qaVar2 = qaVar;
            i12 |= h0VarA0.M(qaVar2) ? 32 : 16;
        } else {
            qaVar2 = qaVar;
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    function23 = function22;
                    i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        function3D = function3;
                        i12 |= h0VarA0.t0(function3D) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            jH = j10;
                            int i19 = h0VarA0.U(jH) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            jH = j10;
                        }
                        i12 |= i19;
                    } else {
                        jH = j10;
                    }
                    if ((1572864 & i10) == 0) {
                        i12 |= ((i11 & 64) == 0 && h0VarA0.U(j11)) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                    }
                    i16 = i12;
                    if (h0VarA0.r((4793491 & i12) == 4793490, i16 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        function24 = function23;
                        function32 = function3D;
                        j12 = j11;
                        f11 = f10;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function23 = null;
                            }
                            if (i14 != 0) {
                                function3D = f6.f17058a.d();
                            }
                            if ((i11 & 32) != 0) {
                                jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                                i17 = i16 & (-458753);
                            } else {
                                i17 = i16;
                            }
                            if ((i11 & 64) != 0) {
                                jD = c6.d(jH, h0VarA0, (i17 >> 15) & 14);
                                i17 &= -3670017;
                            } else {
                                jD = j11;
                            }
                            if (i15 != 0) {
                                g0Var4 = g0Var2;
                                j13 = jD;
                                fD = l0.f18005a.d();
                            } else {
                                g0Var4 = g0Var2;
                                j13 = jD;
                                fD = f10;
                            }
                        } else {
                            h0VarA0.E();
                            i17 = (i11 & 32) != 0 ? i16 & (-458753) : i16;
                            if ((i11 & 64) != 0) {
                                i17 &= -3670017;
                            }
                            j13 = j11;
                            fD = f10;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(138090236, i17, -1, "androidx.compose.material.TopAppBar (AppBar.kt:92)");
                        }
                        int i20 = i17 >> 15;
                        int i21 = i17 << 12;
                        h0Var2 = h0VarA0;
                        m(jH, j13, fD, l0.f18005a.c(), androidx.compose.ui.graphics.w4.a(), qaVar2, g0Var4, androidx.compose.runtime.internal.a0.e(-2019867954, true, new Function3() { // from class: androidx.compose.material.n0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return y0.z(function23, function2, function3D, (androidx.compose.foundation.layout.f9) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0VarA0, 54), h0Var2, (i20 & 896) | (i20 & 14) | 12610560 | (i20 & org.objectweb.asm.w.Y1) | (458752 & i21) | (i21 & 3670016), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        function24 = function23;
                        function32 = function3D;
                        j12 = j13;
                        f11 = fD;
                        g0Var3 = g0Var4;
                    }
                    final long j14 = jH;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.o0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return y0.C(function2, qaVar, g0Var3, function24, function32, j14, j12, f11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                function3D = function3;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                i16 = i12;
                if (h0VarA0.r((4793491 & i12) == 4793490, i16 & 1)) {
                }
                final long j142 = jH;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function23 = function22;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            function3D = function3;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            i16 = i12;
            if (h0VarA0.r((4793491 & i12) == 4793490, i16 & 1)) {
            }
            final long j1422 = jH;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function23 = function22;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        function3D = function3;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        i16 = i12;
        if (h0VarA0.r((4793491 & i12) == 4793490, i16 & 1)) {
        }
        final long j14222 = jH;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    @androidx.compose.runtime.internal.k0(endOffset = 10258, key = 684777089, startOffset = 9667)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(@qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long jH;
        long jD;
        int i13;
        float fD;
        int i14;
        androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f11;
        final androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.g8 g8VarC;
        androidx.compose.ui.g0 g0Var4;
        long j14;
        float f12;
        long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(684777089);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(qaVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jH = j10;
                    int i16 = h0VarA0.U(jH) ? 256 : 128;
                    i12 |= i16;
                } else {
                    jH = j10;
                }
                i12 |= i16;
            } else {
                jH = j10;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    jD = j11;
                    int i17 = h0VarA0.U(jD) ? 2048 : 1024;
                    i12 |= i17;
                } else {
                    jD = j11;
                }
                i12 |= i17;
            } else {
                jD = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    fD = f10;
                    i12 |= h0VarA0.R(fD) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        g8Var2 = g8Var;
                        i12 |= h0VarA0.M(g8Var2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j12 = jH;
                        j13 = jD;
                        f11 = fD;
                        g8Var3 = g8Var2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i15 != 0) {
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
                                fD = l0.f18005a.d();
                            }
                            if (i14 != 0) {
                                g8VarC = l0.f18005a.c();
                                g0Var4 = g0Var2;
                                j14 = jD;
                                f12 = fD;
                                j15 = jH;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(684777089, i12, -1, "androidx.compose.material.TopAppBar (AppBar.kt:221)");
                            }
                            int i18 = i12 >> 6;
                            int i19 = i12 << 15;
                            h0Var2 = h0VarA0;
                            m(j15, j14, f12, g8VarC, androidx.compose.ui.graphics.w4.a(), qaVar, g0Var4, function3, h0Var2, (i18 & 7168) | (i18 & 14) | 24576 | (i18 & org.objectweb.asm.w.Y1) | (i18 & 896) | (458752 & i19) | (i19 & 3670016) | ((i12 << 3) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j12 = j15;
                            j13 = j14;
                            f11 = f12;
                            g8Var3 = g8VarC;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                        }
                        g0Var4 = g0Var2;
                        f12 = fD;
                        g8VarC = g8Var2;
                        j15 = jH;
                        j14 = jD;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i182 = i12 >> 6;
                        int i192 = i12 << 15;
                        h0Var2 = h0VarA0;
                        m(j15, j14, f12, g8VarC, androidx.compose.ui.graphics.w4.a(), qaVar, g0Var4, function3, h0Var2, (i182 & 7168) | (i182 & 14) | 24576 | (i182 & org.objectweb.asm.w.Y1) | (i182 & 896) | (458752 & i192) | (i192 & 3670016) | ((i12 << 3) & 29360128), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        j12 = j15;
                        j13 = j14;
                        f11 = f12;
                        g8Var3 = g8VarC;
                        g0Var3 = g0Var4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.v0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return y0.D(qaVar, g0Var3, j12, j13, f11, g8Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                g8Var2 = g8Var;
                if ((1572864 & i10) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            fD = f10;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            g8Var2 = g8Var;
            if ((1572864 & i10) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        fD = f10;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        g8Var2 = g8Var;
        if ((1572864 & i10) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    @androidx.compose.runtime.internal.k0(endOffset = 7906, key = -350082398, startOffset = 7349)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i14;
        Function3 function3C;
        long jH;
        long jD;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final float f11;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3 function32;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        float fD;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-350082398);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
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
                    function23 = function22;
                    i12 |= h0VarA0.t0(function23) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        function3C = function3;
                        i12 |= h0VarA0.t0(function3C) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        jH = j10;
                        i12 |= ((i11 & 16) == 0 && h0VarA0.U(jH)) ? 16384 : 8192;
                    } else {
                        jH = j10;
                    }
                    if ((196608 & i10) != 0) {
                        jD = j11;
                        i12 |= ((i11 & 32) == 0 && h0VarA0.U(jD)) ? 131072 : 65536;
                    } else {
                        jD = j11;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                    }
                    i16 = i12;
                    if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        f11 = f10;
                        g0Var3 = g0Var2;
                        function24 = function23;
                        function32 = function3C;
                        j12 = jH;
                        j13 = jD;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function23 = null;
                            }
                            if (i14 != 0) {
                                function3C = f6.f17058a.c();
                            }
                            if ((i11 & 16) != 0) {
                                jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                                i17 = i16 & (-57345);
                            } else {
                                i17 = i16;
                            }
                            if ((i11 & 32) != 0) {
                                jD = c6.d(jH, h0VarA0, (i17 >> 12) & 14);
                                i17 &= -458753;
                            }
                            if (i15 != 0) {
                                fD = l0.f18005a.d();
                            }
                            long j14 = jH;
                            long j15 = jD;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25 = function23;
                            Function3 function33 = function3C;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-350082398, i17, -1, "androidx.compose.material.TopAppBar (AppBar.kt:168)");
                            }
                            int i19 = (i17 & 14) | 48;
                            int i20 = i17 << 3;
                            h0Var2 = h0VarA0;
                            v(function2, f19891g, g0Var4, function25, function33, j14, j15, fD, h0Var2, i19 | (i20 & 896) | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (i20 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            function24 = function25;
                            function32 = function33;
                            j12 = j14;
                            j13 = j15;
                            f11 = fD;
                        } else {
                            h0VarA0.E();
                            i17 = (i11 & 16) != 0 ? i16 & (-57345) : i16;
                            if ((i11 & 32) != 0) {
                                i17 &= -458753;
                            }
                        }
                        fD = f10;
                        long j142 = jH;
                        long j152 = jD;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function252 = function23;
                        Function3 function332 = function3C;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i192 = (i17 & 14) | 48;
                        int i202 = i17 << 3;
                        h0Var2 = h0VarA0;
                        v(function2, f19891g, g0Var42, function252, function332, j142, j152, fD, h0Var2, i192 | (i202 & 896) | (i202 & 7168) | (57344 & i202) | (458752 & i202) | (3670016 & i202) | (i202 & 29360128), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var42;
                        function24 = function252;
                        function32 = function332;
                        j12 = j142;
                        j13 = j152;
                        f11 = fD;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.m0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return y0.E(function2, g0Var3, function24, function32, j12, j13, f11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                function3C = function3;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function23 = function22;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            function3C = function3;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function23 = function22;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        function3C = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        u(g0Var, j10, j11, f10, g8Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5730, key = -2019867954, startOffset = 4667)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit z(Function2 function2, final Function2 function22, final Function3 function3, androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.M(f9Var) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2019867954, i11, -1, "androidx.compose.material.TopAppBar.<anonymous> (AppBar.kt:102)");
            }
            if (function2 == null) {
                h0Var.N(-1394361313);
                androidx.compose.foundation.layout.x9.a(f19887c, h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-1394295686);
                androidx.compose.ui.g0 g0Var = f19888d;
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0Var, 48);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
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
                androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.c(h0Var, 6))), function2, h0Var, androidx.compose.runtime.h6.f30453i);
                h0Var.y();
                h0Var.J();
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(f9Var, androidx.compose.foundation.layout.u9.d(androidx.compose.ui.g0.O, 0.0f, 1, null), 1.0f, false, 2, null);
            androidx.compose.ui.layout.f1 f1VarE2 = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0Var, 48);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = n.a(aVar2, h0Var, f1VarE2, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar2.g());
            hq.l(sc.f19294a.c(h0Var, 6).l(), androidx.compose.runtime.internal.a0.e(1206983395, true, new Function2() { // from class: androidx.compose.material.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.A(function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            h0Var.y();
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.d(h0Var, 6))), androidx.compose.runtime.internal.a0.e(-1033635954, true, new Function2() { // from class: androidx.compose.material.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.B(function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
}