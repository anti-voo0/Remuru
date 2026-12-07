package t9;

import androidx.compose.foundation.c1;
import androidx.compose.foundation.contextmenu.e0;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.p0;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.u0;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import com.sand.airdroidkid.common.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ItemBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a?\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "", "uiEnable", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "h", "(Landroidx/compose/runtime/h0;I)V", "f", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItemBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemBlock.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ItemBlockKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,79:1\n118#2:80\n118#2:81\n118#2:82\n118#2:119\n118#2:120\n87#3:83\n84#3,9:84\n94#3:118\n81#4,6:93\n88#4,6:108\n96#4:117\n402#5,9:99\n411#5,3:114\n*S KotlinDebug\n*F\n+ 1 ItemBlock.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ItemBlockKt\n*L\n26#1:80\n29#1:81\n31#1:82\n41#1:119\n63#1:120\n23#1:83\n23#1:84,9\n23#1:118\n23#1:93,6\n23#1:108,6\n23#1:117\n23#1:99,9\n23#1:114,3\n*E\n"})
public final class p {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @k0(endOffset = 1310, key = 241543767, startOffset = 838)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l final g0 modifier, boolean z10, @qd.l final Function3<? super s0, ? super h0, ? super Integer, Unit> content, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean z11;
        o7 o7VarC0;
        Intrinsics.p(modifier, "modifier");
        Intrinsics.p(content, "content");
        h0 h0VarA0 = h0Var.a0(241543767);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= h0VarA0.P(z11) ? 32 : 16;
            }
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.t0(content) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & 147) == 146, i12 & 1)) {
                h0VarA0.E();
            } else {
                if (i13 != 0) {
                    z11 = true;
                }
                if (j0.G()) {
                    j0.Q(241543767, i12, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ItemsSection (ItemBlock.kt:21)");
                }
                float f10 = 16;
                g0 g0VarA = androidx.compose.ui.draw.l.a(androidx.compose.ui.draw.a.a(u9.h(modifier, 0.0f, 1, null), z11 ? 1.0f : 0.5f), androidx.compose.foundation.shape.o.h(f10));
                h2.f32494b.getClass();
                g0 g0VarI = c1.i(androidx.compose.foundation.y.d(g0VarA, h2.f32499g, null, 2, null), 1, w0.a.a(f.f.A8, h0VarA0, 0), androidx.compose.foundation.shape.o.h(f10));
                f1 f1VarB = p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0VarA0, 0);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                z0 z0VarU = h0VarA0.u();
                g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarI);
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
                androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarB, h0VarA0, z0VarU);
                q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                if (e0.a(((i12 >> 3) & 112) | 6, content, u0.f10483a, h0VarA0)) {
                    j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final boolean z12 = z11;
                ((m6) o7VarC0).a(new Function2() { // from class: t9.m
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return p.e(modifier, z12, content, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        z11 = z10;
        if ((i10 & i5.R0) == 0) {
        }
        if (h0VarA0.r((i12 & 147) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g0 g0Var, boolean z10, Function3 function3, int i10, int i11, h0 h0Var, int i12) {
        d(g0Var, z10, function3, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 2325, key = -1204350850, startOffset = 1860)
    @d1.e(showBackground = true)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void f(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-1204350850);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1204350850, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ItemsSectionDisabledPreview (ItemBlock.kt:60)");
            }
            d(d8.s(g0.O, 16), false, c.f118788a.d(), h0VarA0, 438, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p.g(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(int i10, h0 h0Var, int i11) {
        f(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @k0(endOffset = 1814, key = -1912386883, startOffset = 1356)
    @d1.e(showBackground = true)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void h(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-1912386883);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1912386883, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ItemsSectionEnabledPreview (ItemBlock.kt:38)");
            }
            d(d8.s(g0.O, 16), true, c.f118788a.c(), h0VarA0, 438, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p.i(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(int i10, h0 h0Var, int i11) {
        h(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}