package androidx.compose.material;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0080\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u0014\u0010\"\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0012R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0012R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0012R\u0014\u0010(\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0012R\u0014\u0010*\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0012R\u0014\u0010,\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0012¨\u0006-"}, d2 = {"Landroidx/compose/material/qq;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "icon", "text", "secondaryText", "overlineText", "trailing", "e", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "b", "F", "MinHeight", "c", "MinHeightWithIcon", "d", "IconMinPaddedWidth", "IconLeftPadding", "f", "IconVerticalPadding", "g", "ContentLeftPadding", "h", "ContentRightPadding", "i", "OverlineBaselineOffset", "j", "OverlineToPrimaryBaselineOffset", "k", "PrimaryBaselineOffsetNoIcon", "l", "PrimaryBaselineOffsetWithIcon", "m", "PrimaryToSecondaryBaselineOffsetNoIcon", "n", "PrimaryToSecondaryBaselineOffsetWithIcon", "o", "TrailingRightPadding", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/TwoLine\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,444:1\n99#2:445\n96#2,9:446\n106#2:526\n79#3,6:455\n86#3,3:470\n89#3,2:479\n79#3,6:492\n86#3,3:507\n89#3,2:516\n93#3:521\n93#3:525\n79#3,6:536\n86#3,3:551\n89#3,2:560\n93#3:565\n347#4,9:461\n356#4:481\n347#4,9:498\n356#4,3:518\n357#4,2:523\n347#4,9:542\n356#4,3:562\n4206#5,6:473\n4206#5,6:510\n4206#5,6:554\n49#6:482\n70#7:483\n68#7,8:484\n77#7:522\n70#7:527\n68#7,8:528\n77#7:566\n113#8:567\n113#8:568\n113#8:569\n113#8:570\n113#8:571\n113#8:572\n113#8:573\n113#8:574\n113#8:575\n113#8:576\n113#8:577\n113#8:578\n113#8:579\n113#8:580\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/TwoLine\n*L\n217#1:445\n217#1:446,9\n217#1:526\n217#1:455,6\n217#1:470,3\n217#1:479,2\n222#1:492,6\n222#1:507,3\n222#1:516,2\n222#1:521\n217#1:525\n274#1:536,6\n274#1:551,3\n274#1:560,2\n274#1:565\n217#1:461,9\n217#1:481\n222#1:498,9\n222#1:518,3\n217#1:523,2\n274#1:542,9\n274#1:562,3\n217#1:473,6\n222#1:510,6\n274#1:554,6\n224#1:482\n222#1:483\n222#1:484,8\n222#1:522\n274#1:527\n274#1:528,8\n274#1:566\n186#1:567\n187#1:568\n190#1:569\n191#1:570\n192#1:571\n195#1:572\n196#1:573\n197#1:574\n198#1:575\n199#1:576\n200#1:577\n201#1:578\n202#1:579\n205#1:580\n*E\n"})
final class qq {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18931h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f18933j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f18936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f18937n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f18938o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final qq f18924a = new qq();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18925b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18926c = 72;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18927d = 40;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f18932i = 24;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f18934k = 28;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f18935l = 32;

    static {
        float f10 = 16;
        f18928e = f10;
        f18929f = f10;
        f18930g = f10;
        f18931h = f10;
        float f11 = 20;
        f18933j = f11;
        f18936m = f11;
        f18937n = f11;
        f18938o = f10;
    }

    private qq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9003, key = 979717374, startOffset = 8922)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(979717374, i10, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:242)");
            }
            function2.invoke(h0Var, 0);
            function22.invoke(h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9711, key = -1888627961, startOffset = 9627)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit g(Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1888627961, i10, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:261)");
            }
            function2.invoke(h0Var, 0);
            Intrinsics.m(function22);
            function22.invoke(h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10395, key = -1476831345, startOffset = 10019)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit h(float f10, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1476831345, i10, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:273)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.g0.O, f10, 0.0f, 2, null), 0.0f, 0.0f, f18938o, 0.0f, 11, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(qq qqVar, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        qqVar.e(g0Var, function2, function22, function23, function24, function25, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10425, key = 598947838, startOffset = 7550)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public final void e(@qd.m androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.ui.g0 g0Var4;
        final float f10;
        boolean z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(598947838);
        int i13 = i11 & 1;
        if (i13 != 0) {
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
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function22) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.t0(function25) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.M(this) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(598947838, i12, -1, "androidx.compose.material.TwoLine.ListItem (ListItem.kt:214)");
            }
            float f11 = function2 == null ? f18925b : f18926c;
            androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.layout.u9.k(g0Var5, f11, 0.0f, 2, null);
            t.e eVarW = androidx.compose.foundation.layout.t.f10416a.w();
            e.a aVar = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar.w(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarK);
            float f12 = f11;
            g.a aVar2 = androidx.compose.ui.node.g.S;
            androidx.compose.ui.g0 g0Var6 = g0Var5;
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
            Function2 function2A = n.a(aVar2, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.f9.q(h9Var, aVar3, 1.0f, false, 2, null), f18930g, 0.0f, f18931h, 0.0f, 10, null);
            if (function2 != null) {
                h0VarA0.N(1807018686);
                float f13 = f18928e;
                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(aVar3, f13 + f18927d, f12, 0.0f, 0.0f, 12, null);
                f10 = f12;
                float f14 = f18929f;
                androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(g0VarA, f13, f14, 0.0f, f14, 4, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW2);
                g0Var4 = g0VarW;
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 3) & 14, function2, h0VarA0);
            } else {
                g0Var4 = g0VarW;
                f10 = f12;
                h0VarA0.N(1807574144);
                h0VarA0.J();
            }
            if (function24 != null) {
                h0VarA0.N(1807622349);
                z10 = true;
                nc.n(CollectionsKt.Q(androidx.compose.ui.unit.i.d(f18932i), androidx.compose.ui.unit.i.d(f18933j)), g0Var4, androidx.compose.runtime.internal.a0.e(979717374, true, new Function2() { // from class: androidx.compose.material.mq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return qq.f(function24, function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, 390, 0);
                h0VarA0.J();
            } else {
                androidx.compose.ui.g0 g0Var7 = g0Var4;
                z10 = true;
                h0VarA0.N(1807914338);
                nc.n(CollectionsKt.Q(androidx.compose.ui.unit.i.d(function2 != null ? f18935l : f18934k), androidx.compose.ui.unit.i.d(function2 != null ? f18937n : f18936m)), g0Var7, androidx.compose.runtime.internal.a0.e(-1888627961, true, new Function2() { // from class: androidx.compose.material.nq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return qq.g(function22, function23, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, androidx.media3.exoplayer.i5.R0, 0);
                h0VarA0.J();
            }
            if (function25 != null) {
                h0VarA0.N(1808643799);
                nc.o(function2 != null ? f18935l : f18934k, null, androidx.compose.runtime.internal.a0.e(-1476831345, z10, new Function2() { // from class: androidx.compose.material.oq
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return qq.h(f10, function25, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, androidx.media3.exoplayer.i5.R0, 2);
                h0VarA0.J();
            } else {
                h0VarA0.N(1809267488);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var3 = g0Var6;
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return qq.i(this.f18709a, g0Var3, function2, function22, function23, function24, function25, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}