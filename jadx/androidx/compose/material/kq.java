package androidx.compose.material;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J~\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u0014\u0010\"\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0012R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0012R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0012¨\u0006'"}, d2 = {"Landroidx/compose/material/kq;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "icon", "text", "secondaryText", "overlineText", "trailing", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "b", "F", "MinHeight", "IconMinPaddedWidth", "d", "IconLeftPadding", "e", "IconThreeLineVerticalPadding", "f", "ContentLeftPadding", "g", "ContentRightPadding", "h", "ThreeLineBaselineFirstOffset", "i", "ThreeLineBaselineSecondOffset", "j", "ThreeLineBaselineThirdOffset", "k", "ThreeLineTrailingTopPadding", "l", "TrailingRightPadding", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,444:1\n99#2:445\n96#2,9:446\n106#2:527\n79#3,6:455\n86#3,3:470\n89#3,2:479\n79#3,6:492\n86#3,3:507\n89#3,2:516\n93#3:521\n93#3:526\n347#4,9:461\n356#4:481\n347#4,9:498\n356#4,3:518\n357#4,2:524\n4206#5,6:473\n4206#5,6:510\n49#6:482\n52#6:523\n70#7:483\n68#7,8:484\n77#7:522\n113#8:528\n113#8:529\n113#8:530\n113#8:531\n113#8:532\n113#8:533\n113#8:534\n113#8:535\n113#8:536\n113#8:537\n113#8:538\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ThreeLine\n*L\n316#1:445\n316#1:446,9\n316#1:527\n316#1:455,6\n316#1:470,3\n316#1:479,2\n319#1:492,6\n319#1:507,3\n319#1:516,2\n319#1:521\n316#1:526\n316#1:461,9\n316#1:481\n319#1:498,9\n319#1:518,3\n316#1:524,2\n316#1:473,6\n319#1:510,6\n318#1:482\n345#1:523\n319#1:483\n319#1:484,8\n319#1:522\n289#1:528\n292#1:529\n293#1:530\n294#1:531\n297#1:532\n298#1:533\n299#1:534\n300#1:535\n301#1:536\n302#1:537\n305#1:538\n*E\n"})
final class kq {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f17977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f17978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f17979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f17980g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f17982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f17983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f17984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f17985l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final kq f17974a = new kq();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f17975b = 88;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17976c = 40;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f17981h = 28;

    static {
        float f10 = 16;
        f17977d = f10;
        f17978e = f10;
        f17979f = f10;
        f17980g = f10;
        float f11 = 20;
        f17982i = f11;
        f17983j = f11;
        f17984k = f10;
        f17985l = f10;
    }

    private kq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12514, key = -595668326, startOffset = 12387)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit d(Function2 function2, Function2 function22, Function2 function23, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-595668326, i10, -1, "androidx.compose.material.ThreeLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:338)");
            }
            if (function2 != null) {
                h0Var.N(-1206609496);
                function2.invoke(h0Var, 0);
            } else {
                h0Var.N(1249824744);
            }
            h0Var.J();
            function22.invoke(h0Var, 0);
            function23.invoke(h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(kq kqVar, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        kqVar.c(g0Var, function2, function22, function23, function24, function25, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12851, key = 1651890924, startOffset = 11126)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public final void c(@qd.m androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1651890924);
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
        int i14 = i12;
        if (h0VarA0.r((599187 & i14) != 599186, i14 & 1)) {
            g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1651890924, i14, -1, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:314)");
            }
            androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.layout.u9.k(g0Var3, f17975b, 0.0f, 2, null);
            t.e eVarW = androidx.compose.foundation.layout.t.f10416a.w();
            e.a aVar = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar.w(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarK);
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
            Function2 function2A = n.a(aVar2, h0VarA0, f1VarE, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            if (function2 != null) {
                h0VarA0.N(2022185866);
                float f10 = f17977d;
                float f11 = f10 + f17976c;
                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(androidx.compose.ui.g0.O, f11, f11, 0.0f, 0.0f, 12, null);
                float f12 = f17978e;
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0VarA, f10, f12, 0.0f, f12, 4, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.o(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 3) & 14, function2, h0VarA0);
            } else {
                h0VarA0.N(2022716338);
                h0VarA0.J();
            }
            float f13 = f17981h;
            List listQ = CollectionsKt.Q(androidx.compose.ui.unit.i.d(f13), androidx.compose.ui.unit.i.d(f17982i), androidx.compose.ui.unit.i.d(f17983j));
            g0.a aVar3 = androidx.compose.ui.g0.O;
            nc.g(listQ, androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.f9.q(h9Var, aVar3, 1.0f, false, 2, null), f17979f, 0.0f, f17980g, 0.0f, 10, null), androidx.compose.runtime.internal.a0.e(-595668326, true, new Function2() { // from class: androidx.compose.material.iq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kq.d(function24, function22, function23, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 390, 0);
            h0VarA0 = h0VarA0;
            if (function25 != null) {
                h0VarA0.N(2023227156);
                float f14 = f17984k;
                nc.l(f13 - f14, androidx.compose.foundation.layout.d8.w(aVar3, 0.0f, f14, f17985l, 0.0f, 9, null), function25, h0VarA0, ((i14 >> 9) & 896) | 54, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(2023502002);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.jq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return kq.e(this.f17884a, g0Var3, function2, function22, function23, function24, function25, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}