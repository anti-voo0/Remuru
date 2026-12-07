package androidx.compose.material;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000f¨\u0006\u001f"}, d2 = {"Landroidx/compose/material/df;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "icon", "text", "trailing", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "F", "MinHeight", "c", "MinHeightWithIcon", "d", "IconMinPaddedWidth", "e", "IconLeftPadding", "f", "IconVerticalPadding", "g", "ContentLeftPadding", "h", "ContentRightPadding", "i", "TrailingRightPadding", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/OneLine\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,444:1\n99#2:445\n96#2,9:446\n106#2:607\n79#3,6:455\n86#3,3:470\n89#3,2:479\n79#3,6:492\n86#3,3:507\n89#3,2:516\n93#3:521\n79#3,6:532\n86#3,3:547\n89#3,2:556\n93#3:561\n79#3,6:573\n86#3,3:588\n89#3,2:597\n93#3:602\n93#3:606\n347#4,9:461\n356#4:481\n347#4,9:498\n356#4,3:518\n347#4,9:538\n356#4,3:558\n347#4,9:579\n356#4,3:599\n357#4,2:604\n4206#5,6:473\n4206#5,6:510\n4206#5,6:550\n4206#5,6:591\n49#6:482\n70#7:483\n68#7,8:484\n77#7:522\n70#7:523\n68#7,8:524\n77#7:562\n70#7:563\n67#7,9:564\n77#7:603\n113#8:608\n113#8:609\n113#8:610\n113#8:611\n113#8:612\n113#8:613\n113#8:614\n113#8:615\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/OneLine\n*L\n150#1:445\n150#1:446,9\n150#1:607\n150#1:455,6\n150#1:470,3\n150#1:479,2\n152#1:492,6\n152#1:507,3\n152#1:516,2\n152#1:521\n165#1:532,6\n165#1:547,3\n165#1:556,2\n165#1:561\n174#1:573,6\n174#1:588,3\n174#1:597,2\n174#1:602\n150#1:606\n150#1:461,9\n150#1:481\n152#1:498,9\n152#1:518,3\n165#1:538,9\n165#1:558,3\n174#1:579,9\n174#1:599,3\n150#1:604,2\n150#1:473,6\n152#1:510,6\n165#1:550,6\n174#1:591,6\n154#1:482\n152#1:483\n152#1:484,8\n152#1:522\n165#1:523\n165#1:524,8\n165#1:562\n174#1:563\n174#1:564,9\n174#1:603\n127#1:608\n128#1:609\n131#1:610\n132#1:611\n133#1:612\n136#1:613\n137#1:614\n140#1:615\n*E\n"})
final class df {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f16686e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f16688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f16689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f16690i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final df f16682a = new df();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16683b = 48;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16684c = 56;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16685d = 40;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f16687f = 8;

    static {
        float f10 = 16;
        f16686e = f10;
        f16688g = f10;
        f16689h = f10;
        f16690i = f10;
    }

    private df() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(df dfVar, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function2 function23, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        dfVar.b(g0Var, function2, function22, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6693, key = 413592998, startOffset = 5262)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public final void b(@qd.m androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        df dfVar;
        Throwable th;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(413592998);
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
            dfVar = this;
            i12 |= h0VarA0.M(dfVar) ? 16384 : 8192;
        } else {
            dfVar = this;
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            if (i13 != 0) {
                g0Var2 = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(413592998, i12, -1, "androidx.compose.material.OneLine.ListItem (ListItem.kt:147)");
            }
            androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.layout.u9.k(g0Var2, function2 == null ? f16683b : f16684c, 0.0f, 2, null);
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
                h0VarA0.N(-999770394);
                androidx.compose.ui.g0 g0VarN2 = h9Var.n(androidx.compose.ui.g0.O, aVar.q());
                float f10 = f16686e;
                androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.u9.D(g0VarN2, f10 + f16685d, 0.0f, 2, null);
                float f11 = f16687f;
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0VarD, f10, f11, 0.0f, f11, 4, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.o(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarW);
                th = null;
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
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 3) & 14, function2, h0VarA0);
            } else {
                th = null;
                h0VarA0.N(-999261064);
                h0VarA0.J();
            }
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(h9Var.n(androidx.compose.foundation.layout.f9.q(h9Var, aVar3, 1.0f, false, 2, null), aVar.q()), f16688g, 0.0f, f16689h, 0.0f, 10, null);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar.o(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarW2);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw th;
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
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar2.g());
            function22.invoke(h0VarA0, Integer.valueOf((i12 >> 6) & 14));
            h0VarA0.y();
            if (function23 != null) {
                h0VarA0.N(-998918452);
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.d8.w(h9Var.n(aVar3, aVar.q()), 0.0f, 0.0f, f16690i, 0.0f, 11, null);
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw th;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B4);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A4 = n.a(aVar2, h0VarA0, f1VarK3, h0VarA0, z0VarU4);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                    o.a(iJ4, h0VarA0, iJ4, function2A4);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN5, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 9) & 14, function23, h0VarA0);
            } else {
                h0VarA0.N(-998722408);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var3 = g0Var2;
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final df dfVar2 = dfVar;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return df.c(this.f16505a, g0Var3, function2, function22, function23, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}