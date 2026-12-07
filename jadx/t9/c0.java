package t9;

import androidx.compose.foundation.layout.c9;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.f9;
import androidx.compose.foundation.layout.h9;
import androidx.compose.foundation.layout.p0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.layout.x9;
import androidx.compose.foundation.q0;
import androidx.compose.material3.ni;
import androidx.compose.material3.od;
import androidx.compose.material3.q50;
import androidx.compose.material3.qj;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.v4;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import com.sand.airdroidkid.common.f;
import com.sand.airdroidkid.common.ui.base.composeUI.fd;
import com.sand.airdroidkid.common.ui.component.m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItems.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u001au\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a]\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a[\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u000f\u0010\u001e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "", "title", "infoText", "Lkotlin/Function0;", "", "onInfoTextClick", "", "isChecked", "disabledText", "Lkotlin/Function1;", "onCheckedChange", "clickEnable", "showDivider", "y", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/h0;II)V", "subtitle", "isSelected", "onSelectionChange", "t", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/h0;II)V", "note", "onMoreClick", "m", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;II)V", "D", "(Landroidx/compose/runtime/h0;I)V", "w", "r", "p", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItems.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ListItemsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,305:1\n1047#2,6:306\n1047#2,6:373\n1047#2,6:379\n1047#2,6:428\n1047#2,6:500\n1047#2,6:549\n87#3:312\n84#3,9:313\n94#3:395\n87#3:396\n84#3,9:397\n87#3:463\n84#3,9:464\n94#3:499\n94#3:516\n87#3:517\n84#3,9:518\n87#3:556\n84#3,9:557\n94#3:702\n94#3:708\n81#4,6:322\n88#4,6:337\n81#4,6:351\n88#4,6:366\n96#4:388\n96#4:394\n81#4,6:406\n88#4,6:421\n81#4,6:441\n88#4,6:456\n81#4,6:473\n88#4,6:488\n96#4:498\n96#4:509\n96#4:515\n81#4,6:527\n88#4,6:542\n81#4,6:566\n88#4,6:581\n81#4,6:594\n88#4,6:609\n81#4,6:628\n88#4,6:643\n96#4:653\n96#4:657\n81#4,6:672\n88#4,6:687\n96#4:697\n96#4:701\n96#4:707\n402#5,9:328\n411#5:343\n402#5,9:357\n411#5:372\n412#5,2:386\n412#5,2:392\n402#5,9:412\n411#5:427\n402#5,9:447\n411#5:462\n402#5,9:479\n411#5:494\n412#5,2:496\n412#5,2:507\n412#5,2:513\n402#5,9:533\n411#5:548\n402#5,9:572\n411#5:587\n402#5,9:600\n411#5:615\n402#5,9:634\n411#5:649\n412#5,2:651\n412#5,2:655\n402#5,9:678\n411#5:693\n412#5,2:695\n412#5,2:699\n412#5,2:705\n118#6:344\n118#6:385\n118#6:390\n118#6:391\n118#6:434\n118#6:495\n118#6:506\n118#6:511\n118#6:512\n118#6:555\n118#6:616\n118#6:650\n118#6:659\n118#6:660\n118#6:694\n118#6:703\n118#6:704\n99#7,6:345\n106#7:389\n99#7,6:435\n106#7:510\n99#7,6:588\n99#7:617\n95#7,10:618\n106#7:654\n106#7:658\n99#7:661\n95#7,10:662\n106#7:698\n*S KotlinDebug\n*F\n+ 1 ListItems.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ListItemsKt\n*L\n43#1:306,6\n59#1:373,6\n69#1:379,6\n124#1:428,6\n147#1:500,6\n187#1:549,6\n50#1:312\n50#1:313,9\n50#1:395\n119#1:396\n119#1:397,9\n129#1:463\n129#1:464,9\n129#1:499\n119#1:516\n182#1:517\n182#1:518,9\n183#1:556\n183#1:557,9\n183#1:702\n182#1:708\n50#1:322,6\n50#1:337,6\n51#1:351,6\n51#1:366,6\n51#1:388\n50#1:394\n119#1:406,6\n119#1:421,6\n120#1:441,6\n120#1:456,6\n129#1:473,6\n129#1:488,6\n129#1:498\n120#1:509\n119#1:515\n182#1:527,6\n182#1:542,6\n183#1:566,6\n183#1:581,6\n190#1:594,6\n190#1:609,6\n202#1:628,6\n202#1:643,6\n202#1:653\n190#1:657\n226#1:672,6\n226#1:687,6\n226#1:697\n183#1:701\n182#1:707\n50#1:328,9\n50#1:343\n51#1:357,9\n51#1:372\n51#1:386,2\n50#1:392,2\n119#1:412,9\n119#1:427\n120#1:447,9\n120#1:462\n129#1:479,9\n129#1:494\n129#1:496,2\n120#1:507,2\n119#1:513,2\n182#1:533,9\n182#1:548\n183#1:572,9\n183#1:587\n190#1:600,9\n190#1:615\n202#1:634,9\n202#1:649\n202#1:651,2\n190#1:655,2\n226#1:678,9\n226#1:693\n226#1:695,2\n183#1:699,2\n182#1:705,2\n55#1:344\n80#1:385\n97#1:390\n98#1:391\n125#1:434\n139#1:495\n154#1:506\n160#1:511\n161#1:512\n188#1:555\n204#1:616\n219#1:650\n225#1:659\n227#1:660\n234#1:694\n249#1:703\n250#1:704\n51#1:345,6\n51#1:389\n120#1:435,6\n120#1:510\n190#1:588,6\n202#1:617\n202#1:618,10\n202#1:654\n190#1:658\n226#1:661\n226#1:662,10\n226#1:698\n*E\n"})
public final class c0 {
    private static final Unit A(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Ref.BooleanRef booleanRef, Function1 function1) {
        boolean z10 = !booleanRef.f108329a;
        booleanRef.f108329a = z10;
        function1.invoke(Boolean.valueOf(z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(g0 g0Var, String str, String str2, Function0 function0, boolean z10, String str3, Function1 function1, boolean z11, boolean z12, int i10, int i11, h0 h0Var, int i12) {
        y(g0Var, str, str2, function0, z10, str3, function1, z11, z12, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 9567, key = -1861006816, startOffset = 9330)
    @d1.e(showBackground = true, widthDp = 360)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void D(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-1861006816);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1861006816, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithSwitchPreview (ListItems.kt:258)");
            }
            x9.d.c(null, null, null, null, null, l.f118791a.i(), h0VarA0, n.c.f61245m, 31);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.E(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(int i10, h0 h0Var, int i11) {
        D(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static Unit a() {
        return Unit.f107790a;
    }

    public static Unit i(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    public static Unit l(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    @k0(endOffset = 9269, key = 1383240067, startOffset = 6148)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.m g0 g0Var, @qd.l final String title, @qd.m String str, @qd.m String str2, @qd.l final Function0<Unit> onMoreClick, boolean z10, boolean z11, @qd.m h0 h0Var, final int i10, final int i11) {
        g0 g0Var2;
        int i12;
        String str3;
        int i13;
        String str4;
        int i14;
        int i15;
        boolean z12;
        final boolean z13;
        final g0 g0Var3;
        final String str5;
        final boolean z14;
        o7 o7VarC0;
        qj qjVar;
        g0.a aVar;
        g.a aVar2;
        int i16;
        String str6;
        float f10;
        g0.a aVar3;
        int i17;
        Intrinsics.p(title, "title");
        Intrinsics.p(onMoreClick, "onMoreClick");
        h0 h0VarA0 = h0Var.a0(1383240067);
        int i18 = i11 & 1;
        if (i18 != 0) {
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
            i12 |= h0VarA0.M(title) ? 32 : 16;
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                str3 = str;
                i12 |= h0VarA0.M(str3) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    str4 = str2;
                    i12 |= h0VarA0.M(str4) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.t0(onMoreClick) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.P(z10) ? 131072 : 65536;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i12 |= 1572864;
                    z12 = z11;
                } else {
                    z12 = z11;
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.P(z12) ? 1048576 : 524288;
                    }
                }
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    g0 g0Var4 = i18 != 0 ? g0.O : g0Var2;
                    String str7 = i19 != 0 ? null : str3;
                    String str8 = i13 != 0 ? null : str4;
                    boolean z15 = i14 != 0 ? true : z10;
                    boolean z16 = i15 != 0 ? true : z12;
                    if (j0.G()) {
                        j0.Q(1383240067, i12, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithMore (ListItems.kt:180)");
                    }
                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                    t.n nVarY = tVar.y();
                    e.a aVar4 = androidx.compose.ui.e.f31990a;
                    f1 f1VarB = p0.b(nVarY, aVar4.u(), h0VarA0, 0);
                    int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                    z0 z0VarU = h0VarA0.u();
                    g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
                    g.a aVar5 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar5.b();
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
                    androidx.compose.animation.h0.a(aVar5, h0VarA0, f1VarB, h0VarA0, z0VarU);
                    q9.o(h0VarA0, g0VarN, q0.a(aVar5, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                    g0.a aVar6 = g0.O;
                    g0 g0VarH = u9.h(aVar6, 0.0f, 1, null);
                    qj qjVar2 = qj.f26453a;
                    int i20 = qj.f26454b;
                    g0 g0VarD = androidx.compose.foundation.y.d(g0VarH, qjVar2.a(h0VarA0, i20).N0(), null, 2, null);
                    boolean z17 = (57344 & i12) == 16384;
                    Object objR0 = h0VarA0.r0();
                    if (z17 || objR0 == h0.f30440a.a()) {
                        objR0 = new Function0() { // from class: t9.r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                onMoreClick.invoke();
                                return Unit.f107790a;
                            }
                        };
                        h0VarA0.h0(objR0);
                    }
                    int i21 = i12;
                    g0 g0Var5 = g0Var4;
                    g0 g0VarA = m1.a(g0VarD, z15, (Function0) objR0, h0VarA0, (i12 >> 12) & 112, 0);
                    boolean z18 = z15;
                    float f11 = 16;
                    g0 g0VarT = d8.t(g0VarA, f11, f11);
                    f1 f1VarB2 = p0.b(tVar.y(), aVar4.u(), h0VarA0, 0);
                    int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                    z0 z0VarU2 = h0VarA0.u();
                    g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarT);
                    Function0<androidx.compose.ui.node.g> function0B2 = aVar5.b();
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
                    androidx.compose.animation.h0.a(aVar5, h0VarA0, f1VarB2, h0VarA0, z0VarU2);
                    q9.o(h0VarA0, g0VarN2, q0.a(aVar5, h0VarA0, Integer.valueOf(iHashCode2), h0VarA0));
                    g0 g0VarH2 = u9.h(aVar6, 0.0f, 1, null);
                    f1 f1VarE = c9.e(tVar.s(), aVar4.w(), h0VarA0, 54);
                    int iHashCode3 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                    z0 z0VarU3 = h0VarA0.u();
                    g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarH2);
                    Function0<androidx.compose.ui.node.g> function0B3 = aVar5.b();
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
                    androidx.compose.animation.h0.a(aVar5, h0VarA0, f1VarE, h0VarA0, z0VarU3);
                    q9.o(h0VarA0, g0VarN3, q0.a(aVar5, h0VarA0, Integer.valueOf(iHashCode3), h0VarA0));
                    h9 h9Var = h9.f10034a;
                    q50.t(title, f9.q(h9Var, aVar6, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.d(qjVar2.e(h0VarA0, i20).G(), h0VarA0, 0), qjVar2.a(h0VarA0, i20).v0(), h0VarA0, 0), h0VarA0, (i21 >> 3) & 14, 0, 131068);
                    h0VarA0 = h0VarA0;
                    float f12 = 4;
                    f1 f1VarE2 = c9.e(tVar.G(f12), aVar4.q(), h0VarA0, 54);
                    int iHashCode4 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                    z0 z0VarU4 = h0VarA0.u();
                    g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, aVar6);
                    Function0<androidx.compose.ui.node.g> function0B4 = aVar5.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw null;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B4);
                    } else {
                        h0VarA0.v();
                    }
                    androidx.compose.animation.h0.a(aVar5, h0VarA0, f1VarE2, h0VarA0, z0VarU4);
                    q9.o(h0VarA0, g0VarN4, q0.a(aVar5, h0VarA0, Integer.valueOf(iHashCode4), h0VarA0));
                    if (str7 == null) {
                        h0VarA0.N(-799568359);
                        h0VarA0.J();
                        aVar = aVar6;
                        aVar2 = aVar5;
                        str6 = str7;
                        qjVar = qjVar2;
                        i16 = i20;
                    } else {
                        h0VarA0.N(-799568358);
                        qjVar = qjVar2;
                        v4 v4VarB = x9.e.b(x9.e.e(qjVar.e(h0VarA0, i20).i(), h0VarA0, 0), qjVar.a(h0VarA0, i20).r0(), h0VarA0, 0);
                        androidx.compose.ui.text.style.l.f37047b.getClass();
                        String str9 = str7;
                        aVar = aVar6;
                        aVar2 = aVar5;
                        i16 = i20;
                        q50.t(str9, null, 0L, null, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.l.h(androidx.compose.ui.text.style.l.f37053h), 0L, 0, false, 0, 0, null, v4VarB, h0VarA0, 0, 0, 130046);
                        str6 = str9;
                        h0VarA0 = h0VarA0;
                        Unit unit = Unit.f107790a;
                        h0VarA0.J();
                    }
                    androidx.compose.ui.graphics.painter.e eVarC = w0.e.c(f.h.gb, h0VarA0, 0);
                    int i22 = i16;
                    long jM0 = qjVar.a(h0VarA0, i22).M0();
                    g0.a aVar7 = aVar;
                    g0 g0VarW = u9.w(aVar7, 12);
                    int i23 = androidx.compose.ui.graphics.painter.e.f32850g;
                    ni.o(eVarC, "More", g0VarW, jM0, h0VarA0, i23 | 432, 0);
                    h0VarA0.y();
                    h0VarA0.y();
                    if (str8 == null) {
                        h0VarA0.N(763849449);
                        h0VarA0.J();
                        i17 = i22;
                        aVar3 = aVar7;
                        str4 = str8;
                        f10 = f11;
                    } else {
                        h0VarA0.N(763849450);
                        x9.a(u9.i(aVar7, 10), h0VarA0, 6);
                        f1 f1VarE3 = c9.e(tVar.G(f12), aVar4.w(), h0VarA0, 54);
                        int iHashCode5 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU5 = h0VarA0.u();
                        g0 g0VarN5 = androidx.compose.ui.n.n(h0VarA0, aVar7);
                        Function0<androidx.compose.ui.node.g> function0B5 = aVar2.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B5);
                        } else {
                            h0VarA0.v();
                        }
                        g.a aVar8 = aVar2;
                        androidx.compose.animation.h0.a(aVar8, h0VarA0, f1VarE3, h0VarA0, z0VarU5);
                        q9.o(h0VarA0, g0VarN5, q0.a(aVar8, h0VarA0, Integer.valueOf(iHashCode5), h0VarA0));
                        androidx.compose.ui.graphics.painter.e eVarC2 = w0.e.c(f.h.W5, h0VarA0, 0);
                        h2.f32494b.getClass();
                        f10 = f11;
                        ni.o(eVarC2, "Info", u9.w(aVar7, f10), h2.f32507o, h0VarA0, i23 | 3504, 0);
                        aVar3 = aVar7;
                        h0 h0Var2 = h0VarA0;
                        String str10 = str8;
                        i17 = i22;
                        q50.t(str10, f9.q(h9Var, aVar7, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.e(qjVar.e(h0VarA0, i22).y(), h0VarA0, 0), qjVar.a(h0VarA0, i22).r0(), h0VarA0, 0), h0Var2, 0, 0, 131068);
                        str4 = str10;
                        h0VarA0 = h0Var2;
                        h0VarA0.y();
                        Unit unit2 = Unit.f107790a;
                        h0VarA0.J();
                    }
                    h0VarA0.y();
                    if (z16) {
                        h0VarA0.N(-462340137);
                        h0 h0Var3 = h0VarA0;
                        od.h(d8.u(aVar3, f10, 0.0f, 2, null), 1, qjVar.a(h0VarA0, i17).O0(), h0Var3, 54, 0);
                        h0VarA0 = h0Var3;
                    } else {
                        h0VarA0.N(-471314699);
                    }
                    h0VarA0.J();
                    h0VarA0.y();
                    if (j0.G()) {
                        j0.P();
                    }
                    z14 = z16;
                    z13 = z18;
                    g0Var3 = g0Var5;
                    str5 = str6;
                } else {
                    h0VarA0.E();
                    z13 = z10;
                    g0Var3 = g0Var2;
                    str5 = str3;
                    z14 = z12;
                }
                final String str11 = str4;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: t9.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return c0.o(g0Var3, title, str5, str11, onMoreClick, z13, z14, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            str4 = str2;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            final String str112 = str4;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        str3 = str;
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        str4 = str2;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        final String str1122 = str4;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit n(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(g0 g0Var, String str, String str2, String str3, Function0 function0, boolean z10, boolean z11, int i10, int i11, h0 h0Var, int i12) {
        m(g0Var, str, str2, str3, function0, z10, z11, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 10513, key = 2145025053, startOffset = 10193)
    @d1.e(showBackground = true, widthDp = 360)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void p(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(2145025053);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(2145025053, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithMoreAndNotPreview (ListItems.kt:295)");
            }
            x9.d.c(null, null, null, null, null, l.f118791a.j(), h0VarA0, n.c.f61245m, 31);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.q(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(int i10, h0 h0Var, int i11) {
        p(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @k0(endOffset = 10132, key = 1687906305, startOffset = 9897)
    @d1.e(showBackground = true, widthDp = 360)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void r(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(1687906305);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1687906305, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithMorePreview (ListItems.kt:283)");
            }
            x9.d.c(null, null, null, null, null, l.f118791a.k(), h0VarA0, n.c.f61245m, 31);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.s(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(int i10, h0 h0Var, int i11) {
        r(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    @k0(endOffset = 6071, key = -1030227456, startOffset = 4019)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.m g0 g0Var, @qd.l final String title, @qd.m String str, final boolean z10, @qd.l final Function1<? super Boolean, Unit> onSelectionChange, boolean z11, boolean z12, @qd.m h0 h0Var, final int i10, final int i11) {
        g0 g0Var2;
        int i12;
        String str2;
        int i13;
        int i14;
        boolean z13;
        final g0 g0Var3;
        final String str3;
        final boolean z14;
        final boolean z15;
        o7 o7VarC0;
        g0.a aVar;
        qj qjVar;
        int i15;
        int i16;
        String str4;
        Intrinsics.p(title, "title");
        Intrinsics.p(onSelectionChange, "onSelectionChange");
        h0 h0VarA0 = h0Var.a0(-1030227456);
        int i17 = i11 & 1;
        if (i17 != 0) {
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
            i12 |= h0VarA0.M(title) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & i5.R0) == 0) {
                str2 = str;
                i12 |= h0VarA0.M(str2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.P(z10) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i12 |= h0VarA0.t0(onSelectionChange) ? 16384 : 8192;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else if ((i10 & n.c.f61245m) == 0) {
                i12 |= h0VarA0.P(z11) ? 131072 : 65536;
            }
            i14 = i11 & 64;
            if (i14 == 0) {
                i12 |= 1572864;
                z13 = z12;
            } else {
                z13 = z12;
                if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.P(z13) ? 1048576 : 524288;
                }
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                str3 = str2;
                z14 = z13;
                z15 = z11;
            } else {
                g0 g0Var4 = i17 != 0 ? g0.O : g0Var2;
                String str5 = i18 != 0 ? null : str2;
                boolean z16 = i13 != 0 ? true : z11;
                boolean z17 = i14 != 0 ? true : z13;
                if (j0.G()) {
                    j0.Q(-1030227456, i12, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithSelection (ListItems.kt:117)");
                }
                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                t.n nVarY = tVar.y();
                e.a aVar2 = androidx.compose.ui.e.f31990a;
                f1 f1VarB = p0.b(nVarY, aVar2.u(), h0VarA0, 0);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                z0 z0VarU = h0VarA0.u();
                g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
                g.a aVar3 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
                androidx.compose.animation.h0.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU);
                q9.o(h0VarA0, g0VarN, q0.a(aVar3, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                g0.a aVar4 = g0.O;
                g0 g0VarH = u9.h(aVar4, 0.0f, 1, null);
                qj qjVar2 = qj.f26453a;
                int i19 = qj.f26454b;
                g0 g0VarD = androidx.compose.foundation.y.d(g0VarH, qjVar2.a(h0VarA0, i19).N0(), null, 2, null);
                int i20 = i12 & 7168;
                boolean z18 = ((i12 & 57344) == 16384) | (i20 == 2048);
                Object objR0 = h0VarA0.r0();
                if (z18 || objR0 == h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: t9.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return c0.u(onSelectionChange, z10);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                int i21 = i12;
                g0 g0VarA = m1.a(g0VarD, z16, (Function0) objR0, h0VarA0, (i12 >> 12) & 112, 0);
                boolean z19 = z16;
                float f10 = 16;
                g0 g0VarT = d8.t(g0VarA, f10, f10);
                f1 f1VarE = c9.e(tVar.s(), aVar2.q(), h0VarA0, 54);
                int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                z0 z0VarU2 = h0VarA0.u();
                g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarT);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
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
                androidx.compose.animation.h0.a(aVar3, h0VarA0, f1VarE, h0VarA0, z0VarU2);
                q9.o(h0VarA0, g0VarN2, q0.a(aVar3, h0VarA0, Integer.valueOf(iHashCode2), h0VarA0));
                g0 g0VarQ = f9.q(h9.f10034a, aVar4, 1.0f, false, 2, null);
                f1 f1VarB2 = p0.b(tVar.y(), aVar2.u(), h0VarA0, 0);
                int iHashCode3 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                z0 z0VarU3 = h0VarA0.u();
                g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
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
                androidx.compose.animation.h0.a(aVar3, h0VarA0, f1VarB2, h0VarA0, z0VarU3);
                q9.o(h0VarA0, g0VarN3, q0.a(aVar3, h0VarA0, Integer.valueOf(iHashCode3), h0VarA0));
                g0 g0Var5 = g0Var4;
                q50.t(title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.d(qjVar2.e(h0VarA0, i19).G(), h0VarA0, 0), qjVar2.a(h0VarA0, i19).v0(), h0VarA0, 0), h0VarA0, (i21 >> 3) & 14, 0, 131070);
                h0 h0Var2 = h0VarA0;
                if (str5 == null) {
                    h0Var2.N(1453573066);
                    h0Var2.J();
                    str4 = str5;
                    aVar = aVar4;
                    qjVar = qjVar2;
                    i15 = i19;
                    i16 = 0;
                } else {
                    h0Var2.N(1453573067);
                    aVar = aVar4;
                    x9.a(u9.i(aVar, 4), h0Var2, 6);
                    qjVar = qjVar2;
                    i15 = i19;
                    i16 = 0;
                    String str6 = str5;
                    q50.t(str6, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.e(qjVar.e(h0Var2, i15).i(), h0Var2, 0), qjVar.a(h0Var2, i15).r0(), h0Var2, 0), h0Var2, 0, 0, 131070);
                    str4 = str6;
                    h0Var2 = h0Var2;
                    Unit unit = Unit.f107790a;
                    h0Var2.J();
                }
                h0Var2.y();
                int i22 = i20 == 2048 ? 1 : i16;
                Object objR02 = h0Var2.r0();
                if (i22 != 0 || objR02 == h0.f30440a.a()) {
                    objR02 = Integer.valueOf(z10 ? f.h.N7 : f.h.L7);
                    h0Var2.h0(objR02);
                }
                androidx.compose.ui.graphics.painter.e eVarC = w0.e.c(((Number) objR02).intValue(), h0Var2, i16);
                h2.f32494b.getClass();
                h0 h0Var3 = h0Var2;
                ni.o(eVarC, "Selected", u9.w(aVar, 20), h2.f32507o, h0Var3, androidx.compose.ui.graphics.painter.e.f32850g | 3504, 0);
                h0VarA0 = h0Var3;
                h0VarA0.y();
                if (z17) {
                    h0VarA0.N(1604741498);
                    od.h(d8.u(aVar, f10, 0.0f, 2, null), 1, qjVar.a(h0VarA0, i15).O0(), h0VarA0, 54, 0);
                    h0VarA0 = h0VarA0;
                } else {
                    h0VarA0.N(1598939352);
                }
                h0VarA0.J();
                h0VarA0.y();
                if (j0.G()) {
                    j0.P();
                }
                str3 = str4;
                z14 = z17;
                g0Var3 = g0Var5;
                z15 = z19;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: t9.y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return c0.v(g0Var3, title, str3, z10, onSelectionChange, z15, z14, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= i5.R0;
        str2 = str;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        i14 = i11 & 64;
        if (i14 == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(g0 g0Var, String str, String str2, boolean z10, Function1 function1, boolean z11, boolean z12, int i10, int i11, h0 h0Var, int i12) {
        t(g0Var, str, str2, z10, function1, z11, z12, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @k0(endOffset = 9836, key = -1586758962, startOffset = 9628)
    @d1.e(showBackground = true, widthDp = 360)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void w(@qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-1586758962);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1586758962, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithSelectionPreview (ListItems.kt:271)");
            }
            x9.d.c(null, null, null, null, null, l.f118791a.l(), h0VarA0, n.c.f61245m, 31);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: t9.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.x(i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(int i10, h0 h0Var, int i11) {
        w(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    @k0(endOffset = 3946, key = -342815557, startOffset = 1583)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(@qd.m g0 g0Var, @qd.l final String title, @qd.m String str, @qd.m Function0<Unit> function0, final boolean z10, @qd.m String str2, @qd.l Function1<? super Boolean, Unit> onCheckedChange, boolean z11, boolean z12, @qd.m h0 h0Var, final int i10, final int i11) {
        g0 g0Var2;
        int i12;
        String str3;
        int i13;
        Function0<Unit> function02;
        boolean z13;
        int i14;
        String str4;
        int i15;
        boolean z14;
        int i16;
        int i17;
        final Function1<? super Boolean, Unit> function1;
        final boolean z15;
        final g0 g0Var3;
        h0 h0Var2;
        final String str5;
        final String str6;
        final boolean z16;
        final Function0<Unit> function03;
        o7 o7VarC0;
        Function0<Unit> function04;
        boolean z17;
        g0.a aVar;
        int i18;
        final Function0<Unit> function05;
        qj qjVar;
        int i19;
        Ref.BooleanRef booleanRef;
        g0.a aVar2;
        String str7;
        Intrinsics.p(title, "title");
        Intrinsics.p(onCheckedChange, "onCheckedChange");
        h0 h0VarA0 = h0Var.a0(-342815557);
        int i20 = i11 & 1;
        if (i20 != 0) {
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
            i12 |= h0VarA0.M(title) ? 32 : 16;
        }
        int i21 = i11 & 4;
        if (i21 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                str3 = str;
                i12 |= h0VarA0.M(str3) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    function02 = function0;
                    i12 |= h0VarA0.t0(function02) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    z13 = z10;
                    i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                } else {
                    z13 = z10;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                    str4 = str2;
                } else {
                    str4 = str2;
                    if ((i10 & n.c.f61245m) == 0) {
                        i12 |= h0VarA0.M(str4) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.t0(onCheckedChange) ? 1048576 : 524288;
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                    i12 |= 12582912;
                    z14 = z11;
                } else {
                    z14 = z11;
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.P(z14) ? 8388608 : 4194304;
                    }
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                    if ((i10 & 100663296) == 0) {
                        i17 = i16;
                        i12 |= h0VarA0.P(z12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                        function1 = onCheckedChange;
                        h0VarA0.E();
                        z15 = z12;
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        str5 = str3;
                        str6 = str4;
                        z16 = z14;
                        function03 = function02;
                    } else {
                        g0 g0Var4 = i20 != 0 ? g0.O : g0Var2;
                        String str8 = i21 != 0 ? "" : str3;
                        if (i13 != 0) {
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == h0.f30440a.a()) {
                                objR0 = new q();
                                h0VarA0.h0(objR0);
                            }
                            function04 = (Function0) objR0;
                        } else {
                            function04 = function02;
                        }
                        String str9 = i14 != 0 ? "" : str4;
                        boolean z18 = i15 != 0 ? true : z14;
                        boolean z19 = i17 != 0 ? true : z12;
                        if (j0.G()) {
                            j0.Q(-342815557, i12, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ListItemWithSwitch (ListItems.kt:48)");
                        }
                        androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                        t.n nVarY = tVar.y();
                        e.a aVar3 = androidx.compose.ui.e.f31990a;
                        f1 f1VarB = p0.b(nVarY, aVar3.u(), h0VarA0, 0);
                        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
                        g.a aVar4 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
                        androidx.compose.animation.h0.a(aVar4, h0VarA0, f1VarB, h0VarA0, z0VarU);
                        q9.o(h0VarA0, g0VarN, q0.a(aVar4, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                        g0.a aVar5 = g0.O;
                        g0 g0VarH = u9.h(aVar5, 0.0f, 1, null);
                        qj qjVar2 = qj.f26453a;
                        int i22 = qj.f26454b;
                        float f10 = 16;
                        g0 g0VarT = d8.t(androidx.compose.foundation.y.d(g0VarH, qjVar2.a(h0VarA0, i22).N0(), null, 2, null), f10, 15);
                        f1 f1VarE = c9.e(tVar.s(), aVar3.q(), h0VarA0, 54);
                        int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU2 = h0VarA0.u();
                        g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarT);
                        Function0<androidx.compose.ui.node.g> function0B2 = aVar4.b();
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
                        androidx.compose.animation.h0.a(aVar4, h0VarA0, f1VarE, h0VarA0, z0VarU2);
                        q9.o(h0VarA0, g0VarN2, q0.a(aVar4, h0VarA0, Integer.valueOf(iHashCode2), h0VarA0));
                        h9 h9Var = h9.f10034a;
                        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        boolean z20 = (57344 & i12) == 16384;
                        Object objR02 = h0VarA0.r0();
                        if (z20 || objR02 == h0.f30440a.a()) {
                            objR02 = Boolean.valueOf(z13);
                            h0VarA0.h0(objR02);
                        }
                        booleanRef2.f108329a = ((Boolean) objR02).booleanValue();
                        g0 g0Var5 = g0Var4;
                        Function0<Unit> function06 = function04;
                        int i23 = i12;
                        q50.t(title, f9.q(h9Var, aVar5, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.d(qjVar2.e(h0VarA0, i22).G(), h0VarA0, 0), qjVar2.a(h0VarA0, i22).v0(), h0VarA0, 0), h0VarA0, (i12 >> 3) & 14, 0, 131068);
                        h0 h0Var3 = h0VarA0;
                        if (str8.length() > 0) {
                            h0Var3.N(-232023163);
                            i18 = i23;
                            boolean z21 = (i18 & 7168) == 2048;
                            Object objR03 = h0Var3.r0();
                            if (z21 || objR03 == h0.f30440a.a()) {
                                function05 = function06;
                                objR03 = new Function0() { // from class: t9.t
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        function05.invoke();
                                        return Unit.f107790a;
                                    }
                                };
                                h0Var3.h0(objR03);
                            } else {
                                function05 = function06;
                            }
                            boolean z22 = z18;
                            g0 g0VarA = m1.a(aVar5, z22, (Function0) objR03, h0Var3, ((i18 >> 18) & 112) | 6, 0);
                            z17 = z22;
                            if (booleanRef2.f108329a) {
                                aVar2 = aVar5;
                                str7 = str8;
                            } else {
                                aVar2 = aVar5;
                                str7 = str9;
                            }
                            booleanRef = booleanRef2;
                            qjVar = qjVar2;
                            i19 = i22;
                            aVar = aVar2;
                            q50.t(str7, g0VarA, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x9.e.b(x9.e.d(qjVar2.e(h0Var3, i22).i(), h0Var3, 0), w0.a.a(f.f.Z0, h0Var3, 0), h0Var3, 0), h0Var3, 0, 0, 131068);
                            h0Var3 = h0Var3;
                            x9.a(u9.w(aVar, 10), h0Var3, 6);
                        } else {
                            z17 = z18;
                            aVar = aVar5;
                            i18 = i23;
                            function05 = function06;
                            qjVar = qjVar2;
                            i19 = i22;
                            booleanRef = booleanRef2;
                            h0Var3.N(-234649855);
                        }
                        h0Var3.J();
                        final Ref.BooleanRef booleanRef3 = booleanRef;
                        function1 = onCheckedChange;
                        fd.d(m1.a(aVar, z17, new Function0() { // from class: t9.u
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return c0.B(booleanRef3, function1);
                            }
                        }, h0Var3, ((i18 >> 18) & 112) | 6, 0), w0.e.c(booleanRef3.f108329a ? f.h.A7 : f.h.z7, h0Var3, 0), (String) null, h0Var3, (androidx.compose.ui.graphics.painter.e.f32850g << 3) | i5.R0, 0);
                        h0Var3.y();
                        if (z19) {
                            h0Var3.N(-1885004033);
                            h0 h0Var4 = h0Var3;
                            od.h(d8.u(aVar, f10, 0.0f, 2, null), 1, qjVar.a(h0Var3, i19).O0(), h0Var4, 54, 0);
                            h0Var3 = h0Var4;
                        } else {
                            h0Var3.N(-1888698179);
                        }
                        h0Var3.J();
                        h0Var3.y();
                        if (j0.G()) {
                            j0.P();
                        }
                        h0Var2 = h0Var3;
                        str5 = str8;
                        str6 = str9;
                        z15 = z19;
                        g0Var3 = g0Var5;
                        z16 = z17;
                        function03 = function05;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        final Function1<? super Boolean, Unit> function12 = function1;
                        ((m6) o7VarC0).a(new Function2() { // from class: t9.v
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return c0.C(g0Var3, title, str5, function03, z10, str6, function12, z16, z15, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 100663296;
                i17 = i16;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function02 = function0;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        str3 = str;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function02 = function0;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final Unit z() {
        return Unit.f107790a;
    }
}