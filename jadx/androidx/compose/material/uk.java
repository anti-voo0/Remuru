package androidx.compose.material;

import androidx.compose.foundation.layout.t;
import androidx.compose.material.uk;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\u001au\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a]\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\"\u0010\u0017\u001a\u00020\u00032\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001a\u001a\u00020\u00032\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010\u001c\u001a\u00020\u00032\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e\"\u0014\u0010#\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001e\"\u0014\u0010%\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001e\"\u0014\u0010'\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001e\"\u0014\u0010)\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001e\"\u0014\u0010+\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001e\"\u0014\u0010-\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001e\"\u0014\u0010/\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001e¨\u00060"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "action", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/unit/i;", "elevation", "content", "q", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material/tj;", "snackbarData", "actionColor", "r", "(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJFLandroidx/compose/runtime/h0;II)V", "B", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "text", "m", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "o", "a", "F", "HeightToFirstLine", "b", "HorizontalSpacing", "c", "HorizontalSpacingButtonSide", "d", "SeparateButtonExtraY", "e", "SnackbarVerticalPadding", "f", "TextEndExtraSpacing", "g", "LongButtonVerticalOffset", "h", "SnackbarMinHeightOneLine", "i", "SnackbarMinHeightTwoLines", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,381:1\n113#2:382\n113#2:383\n113#2:384\n113#2:712\n113#2:713\n113#2:714\n113#2:715\n113#2:716\n113#2:717\n113#2:718\n113#2:719\n113#2:720\n1047#3,6:385\n1047#3,6:588\n1047#3,6:706\n79#4:391\n77#4,8:392\n86#4,3:409\n89#4,2:418\n79#4,6:431\n86#4,3:446\n89#4,2:455\n93#4:460\n93#4:464\n79#4,6:475\n86#4,3:490\n89#4,2:499\n79#4,6:512\n86#4,3:527\n89#4,2:536\n93#4:541\n79#4,6:553\n86#4,3:568\n89#4,2:577\n93#4:582\n93#4:586\n79#4,6:594\n86#4,3:609\n89#4,2:618\n79#4,6:631\n86#4,3:646\n89#4,2:655\n93#4:660\n79#4,6:672\n86#4,3:687\n89#4,2:696\n93#4:701\n93#4:705\n347#5,9:400\n356#5:420\n347#5,9:437\n356#5,3:457\n357#5,2:462\n347#5,9:481\n356#5:501\n347#5,9:518\n356#5,3:538\n347#5,9:559\n356#5,3:579\n357#5,2:584\n347#5,9:600\n356#5:620\n347#5,9:637\n356#5,3:657\n347#5,9:678\n356#5,3:698\n357#5,2:703\n4206#6,6:412\n4206#6,6:449\n4206#6,6:493\n4206#6,6:530\n4206#6,6:571\n4206#6,6:612\n4206#6,6:649\n4206#6,6:690\n70#7:421\n67#7,9:422\n77#7:461\n70#7:502\n67#7,9:503\n77#7:542\n70#7:543\n67#7,9:544\n77#7:583\n70#7:621\n67#7,9:622\n77#7:661\n70#7:662\n67#7,9:663\n77#7:702\n87#8:465\n84#8,9:466\n94#8:587\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt\n*L\n92#1:382\n165#1:383\n181#1:384\n372#1:712\n373#1:713\n374#1:714\n375#1:715\n376#1:716\n377#1:717\n378#1:718\n379#1:719\n380#1:720\n244#1:385,6\n320#1:588,6\n173#1:706,6\n237#1:391\n237#1:392,8\n237#1:409,3\n237#1:418,2\n238#1:431,6\n238#1:446,3\n238#1:455,2\n238#1:460\n237#1:464\n291#1:475,6\n291#1:490,3\n291#1:499,2\n300#1:512,6\n300#1:527,3\n300#1:536,2\n300#1:541\n306#1:553,6\n306#1:568,3\n306#1:577,2\n306#1:582\n291#1:586\n314#1:594,6\n314#1:609,3\n314#1:618,2\n316#1:631,6\n316#1:646,3\n316#1:655,2\n316#1:660\n317#1:672,6\n317#1:687,3\n317#1:696,2\n317#1:701\n314#1:705\n237#1:400,9\n237#1:420\n238#1:437,9\n238#1:457,3\n237#1:462,2\n291#1:481,9\n291#1:501\n300#1:518,9\n300#1:538,3\n306#1:559,9\n306#1:579,3\n291#1:584,2\n314#1:600,9\n314#1:620\n316#1:637,9\n316#1:657,3\n317#1:678,9\n317#1:698,3\n314#1:703,2\n237#1:412,6\n238#1:449,6\n291#1:493,6\n300#1:530,6\n306#1:571,6\n314#1:612,6\n316#1:649,6\n317#1:690,6\n238#1:421\n238#1:422,9\n238#1:461\n300#1:502\n300#1:503,9\n300#1:542\n306#1:543\n306#1:544,9\n306#1:583\n316#1:621\n316#1:622,9\n316#1:661\n317#1:662\n317#1:663,9\n317#1:702\n291#1:465\n291#1:466,9\n291#1:587\n*E\n"})
public final class uk {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19520c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19523f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19518a = 30;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19519b = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19521d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19522e = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f19524g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f19525h = 48;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f19526i = 68;

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n563#2,2:382\n34#2,6:384\n565#2:390\n563#2,2:391\n34#2,6:393\n565#2:399\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n*L\n322#1:382,2\n322#1:384,6\n322#1:390\n328#1:391,2\n328#1:393,6\n328#1:399\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19528b;

        a(String str, String str2) {
            this.f19527a = str;
            this.f19528b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, androidx.compose.ui.layout.t2 t2Var2, int i11, int i12, t2.a aVar) {
            t2.a.e0(aVar, t2Var, 0, i10, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var2, i11, i12, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int iMax;
            int iA;
            final int i10;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            String str = this.f19527a;
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i11);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), str)) {
                    long j11 = j10;
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j11);
                    int iP = (androidx.compose.ui.unit.c.p(j11) - t2VarZ0.w1()) - h1Var2.f8(uk.f19523f);
                    int iR = androidx.compose.ui.unit.c.r(j11);
                    int i12 = iP < iR ? iR : iP;
                    String str2 = this.f19528b;
                    int size2 = list.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i13);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), str2)) {
                            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.c.d(j11, 0, i12, 0, 0, 9, null));
                            int iL = t2VarZ02.L(androidx.compose.ui.layout.b.a());
                            int iL2 = t2VarZ02.L(androidx.compose.ui.layout.b.b());
                            boolean z10 = true;
                            boolean z11 = (iL == Integer.MIN_VALUE || iL2 == Integer.MIN_VALUE) ? false : true;
                            if (iL != iL2 && z11) {
                                z10 = false;
                            }
                            final int iP2 = androidx.compose.ui.unit.c.p(j10) - t2VarZ0.w1();
                            if (z10) {
                                iMax = Math.max(h1Var2.f8(uk.f19525h), t2VarZ0.t1());
                                int iA2 = p3.a(t2VarZ02, iMax, 2);
                                int iL3 = t2VarZ0.L(androidx.compose.ui.layout.b.a());
                                iA = iL3 != Integer.MIN_VALUE ? (iL + iA2) - iL3 : 0;
                                i10 = iA2;
                            } else {
                                int iF8 = h1Var2.f8(uk.f19518a) - iL;
                                iMax = Math.max(h1Var2.f8(uk.f19526i), t2VarZ02.t1() + iF8);
                                iA = p3.a(t2VarZ0, iMax, 2);
                                i10 = iF8;
                            }
                            final int i14 = iA;
                            return androidx.compose.ui.layout.h1.h8(h1Var2, androidx.compose.ui.unit.c.p(j10), iMax, null, new Function1() { // from class: androidx.compose.material.tk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return uk.a.g(t2VarZ02, i10, t2VarZ0, iP2, i14, (t2.a) obj);
                                }
                            }, 4, null);
                        }
                        i13++;
                        h1Var2 = h1Var;
                        j11 = j10;
                    }
                    throw s2.a("Collection contains no element matching the predicate.");
                }
                i11++;
                h1Var2 = h1Var;
            }
            throw s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n34#2,6:382\n34#2,6:388\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n*L\n250#1:382,6\n281#1:388,6\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f19529a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(ArrayList arrayList, int i10, t2.a aVar) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) arrayList.get(i11);
                t2.a.e0(aVar, t2Var, 0, p3.a(t2Var, i10, 2), 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            boolean z10 = false;
            int iL = Integer.MIN_VALUE;
            int iL2 = Integer.MIN_VALUE;
            int iMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.t2 t2VarZ0 = list.get(i10).Z0(j10);
                arrayList.add(t2VarZ0);
                if (t2VarZ0.L(androidx.compose.ui.layout.b.a()) != Integer.MIN_VALUE && (iL == Integer.MIN_VALUE || t2VarZ0.L(androidx.compose.ui.layout.b.a()) < iL)) {
                    iL = t2VarZ0.L(androidx.compose.ui.layout.b.a());
                }
                if (t2VarZ0.L(androidx.compose.ui.layout.b.b()) != Integer.MIN_VALUE && (iL2 == Integer.MIN_VALUE || t2VarZ0.L(androidx.compose.ui.layout.b.b()) > iL2)) {
                    iL2 = t2VarZ0.L(androidx.compose.ui.layout.b.b());
                }
                iMax = Math.max(iMax, t2VarZ0.t1());
            }
            if (iL != Integer.MIN_VALUE && iL2 != Integer.MIN_VALUE) {
                z10 = true;
            }
            final int iMax2 = Math.max(h1Var.f8((iL == iL2 || !z10) ? uk.f19525h : uk.f19526i), iMax);
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), iMax2, null, new Function1() { // from class: androidx.compose.material.vk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return uk.b.g(arrayList, iMax2, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    static {
        float f10 = 8;
        f19520c = f10;
        f19523f = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(tj tjVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(tjVar, g0Var, z10, j5Var, j10, j11, j12, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11884, key = 343813818, startOffset = 9960)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void B(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(343813818);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(343813818, i11, -1, "androidx.compose.material.TextOnlySnackbar (Snackbar.kt:235)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = b.f19529a;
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
            androidx.compose.ui.g0 g0VarT = androidx.compose.foundation.layout.d8.t(aVar, f19519b, f19522e);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarT);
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
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.mk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uk.C(function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        B(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static Unit g(tj tjVar) {
        tjVar.c();
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12531, key = -1534293206, startOffset = 11906)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void m(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1534293206);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1534293206, i11, -1, "androidx.compose.material.NewLineButtonSnackbar (Snackbar.kt:289)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(aVar, 0.0f, 1, null);
            float f10 = f19519b;
            float f11 = f19520c;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0VarH, f10, 0.0f, f11, f19521d, 2, null);
            t.n nVarY = androidx.compose.foundation.layout.t.f10416a.y();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar2.u(), h0VarA0, 0);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW);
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
            Function2 function2A = n.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.c.j(aVar, f19518a, f19524g), 0.0f, 0.0f, f11, 0.0f, 11, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW2);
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
            Function2 function2A2 = n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
            function2.invoke(h0VarA0, Integer.valueOf(i11 & 14));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarP = u0Var.p(aVar, aVar2.s());
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarP);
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
            Function2 function2A3 = n.a(aVar3, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                o.a(iJ3, h0VarA0, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
            function22.invoke(h0VarA0, Integer.valueOf((i11 >> 3) & 14));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.rk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uk.n(function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        m(function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 15265, key = 1302703572, startOffset = 12553)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void o(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1302703572);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1302703572, i11, -1, "androidx.compose.material.OneRowSnackbar (Snackbar.kt:310)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, f19519b, 0.0f, f19520c, 0.0f, 10, null);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a("action", "text");
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW);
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
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar, "text"), 0.0f, f19522e, 1, null);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarU);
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
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "action");
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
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
            function22.invoke(h0VarA0, Integer.valueOf((i11 >> 3) & 14));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.qk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uk.p(function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        o(function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    @androidx.compose.runtime.internal.k0(endOffset = 4895, key = -662779944, startOffset = 3891)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i13;
        final boolean z11;
        androidx.compose.ui.graphics.j5 j5VarE;
        long j12;
        long j13;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final long j15;
        final float f11;
        androidx.compose.runtime.o7 o7VarC0;
        long jA;
        long jN;
        float f12;
        long j16;
        int i15;
        boolean z13;
        long j17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-662779944);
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
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function23 = function2;
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarE = j5Var;
                        int i18 = h0VarA0.M(j5VarE) ? 2048 : 1024;
                        i12 |= i18;
                    } else {
                        j5VarE = j5Var;
                    }
                    i12 |= i18;
                } else {
                    j5VarE = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j12 = j10;
                        int i19 = h0VarA0.U(j12) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j12 = j10;
                    }
                    i12 |= i19;
                } else {
                    j12 = j10;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        j13 = j11;
                        int i20 = h0VarA0.U(j13) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        j13 = j11;
                    }
                    i12 |= i20;
                } else {
                    j13 = j11;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                }
                if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i16 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        }
                        boolean z14 = i13 == 0 ? z11 : false;
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            j5VarE = sc.f19294a.b(h0VarA0, 6).e();
                        }
                        if ((i11 & 16) != 0) {
                            jA = uj.f19515a.a(h0VarA0, 6);
                            i12 &= -57345;
                        } else {
                            jA = j12;
                        }
                        if ((i11 & 32) != 0) {
                            jN = sc.f19294a.a(h0VarA0, 6).n();
                            i12 &= -458753;
                        } else {
                            jN = j13;
                        }
                        f12 = i14 != 0 ? 6 : f10;
                        j16 = jA;
                        i15 = 1572864;
                        z11 = z14;
                        z13 = true;
                        j17 = jN;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        f12 = f10;
                        i15 = 1572864;
                        z13 = true;
                        j17 = j13;
                        j16 = j12;
                    }
                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                    androidx.compose.ui.graphics.j5 j5Var3 = j5VarE;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-662779944, i12, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
                    }
                    int i21 = i12 >> 6;
                    h0Var2 = h0VarA0;
                    il.j(g0Var4, j5Var3, j16, j17, null, f12, androidx.compose.runtime.internal.a0.e(-1429068516, z13, new Function2() { // from class: androidx.compose.material.ok
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return uk.s(function23, function22, z11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0Var2, i15 | (i12 & 14) | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896) | (i21 & 7168) | ((i12 >> 3) & org.objectweb.asm.w.f117652d), 16);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    function24 = function23;
                    z12 = z11;
                    g0Var3 = g0Var4;
                    j5Var2 = j5Var3;
                    j14 = j16;
                    j15 = j17;
                    f11 = f12;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    function24 = function23;
                    z12 = z11;
                    j5Var2 = j5VarE;
                    j14 = j12;
                    j15 = j13;
                    f11 = f10;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return uk.v(g0Var3, function24, z12, j5Var2, j14, j15, f11, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function23 = function2;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    @androidx.compose.runtime.internal.k0(endOffset = 8227, key = 258660814, startOffset = 7050)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final tj tjVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, float f10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarE;
        long j13;
        long j14;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final float f11;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j15;
        final long j16;
        final long j17;
        androidx.compose.runtime.o7 o7VarC0;
        long jA;
        long jN;
        long jB;
        float f12;
        long j18;
        final long j19;
        int i15;
        boolean z13;
        long j20;
        final tj tjVar2;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(258660814);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(tjVar) : h0VarA0.t0(tjVar) ? 4 : 2) | i10;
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
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarE = j5Var;
                        int i17 = h0VarA0.M(j5VarE) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        j5VarE = j5Var;
                    }
                    i12 |= i17;
                } else {
                    j5VarE = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j13 = j10;
                        int i18 = h0VarA0.U(j13) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        j13 = j10;
                    }
                    i12 |= i18;
                } else {
                    j13 = j10;
                }
                if ((196608 & i10) == 0) {
                    j14 = j11;
                    i12 |= ((i11 & 32) == 0 && h0VarA0.U(j14)) ? 131072 : 65536;
                } else {
                    j14 = j11;
                }
                if ((1572864 & i10) == 0) {
                    i12 |= ((i11 & 64) == 0 && h0VarA0.U(j12)) ? 1048576 : 524288;
                }
                i14 = i11 & 128;
                if (i14 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i16 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        boolean z14 = i13 == 0 ? z11 : false;
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            j5VarE = sc.f19294a.b(h0VarA0, 6).e();
                        }
                        if ((i11 & 16) != 0) {
                            jA = uj.f19515a.a(h0VarA0, 6);
                            i12 &= -57345;
                        } else {
                            jA = j13;
                        }
                        if ((i11 & 32) != 0) {
                            jN = sc.f19294a.a(h0VarA0, 6).n();
                            i12 &= -458753;
                        } else {
                            jN = j14;
                        }
                        if ((i11 & 64) != 0) {
                            jB = uj.f19515a.b(h0VarA0, 6);
                            i12 &= -3670017;
                        } else {
                            jB = j12;
                        }
                        f12 = i14 != 0 ? 6 : f10;
                        j18 = jN;
                        j19 = jB;
                        i15 = 12582912;
                        z13 = z14;
                        j20 = jA;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                        }
                        j19 = j12;
                        f12 = f10;
                        j20 = j13;
                        j18 = j14;
                        i15 = 12582912;
                        z13 = z11;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(258660814, i12, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
                    }
                    final String strD = tjVar.d();
                    if (strD != null) {
                        h0VarA0.N(593497188);
                        tjVar2 = tjVar;
                        gVarE = androidx.compose.runtime.internal.a0.e(1843479216, true, new Function2() { // from class: androidx.compose.material.hk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return uk.w(j19, tjVar2, strD, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54);
                        h0VarA0.J();
                    } else {
                        tjVar2 = tjVar;
                        h0VarA0.N(593796152);
                        h0VarA0.J();
                        gVarE = null;
                    }
                    h0Var2 = h0VarA0;
                    androidx.compose.ui.graphics.j5 j5Var3 = j5VarE;
                    q(androidx.compose.foundation.layout.d8.s(g0Var2, 12), gVarE, z13, j5Var3, j20, j18, f12, androidx.compose.runtime.internal.a0.e(-261845785, true, new Function2() { // from class: androidx.compose.material.kk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return uk.z(tjVar2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0VarA0, 54), h0Var2, i15 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | ((i12 >> 3) & 3670016), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    j17 = j19;
                    g0Var3 = g0Var2;
                    z12 = z13;
                    j5Var2 = j5Var3;
                    j15 = j20;
                    j16 = j18;
                    f11 = f12;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    f11 = f10;
                    g0Var3 = g0Var2;
                    z12 = z11;
                    j5Var2 = j5VarE;
                    j15 = j13;
                    j16 = j14;
                    j17 = j12;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.lk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return uk.A(tjVar, g0Var3, z12, j5Var2, j15, j16, j17, f11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i14 = i11 & 128;
            if (i14 != 0) {
            }
            if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i14 = i11 & 128;
        if (i14 != 0) {
        }
        if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4893, key = -1429068516, startOffset = 4429)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit s(final Function2 function2, final Function2 function22, final boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1429068516, i10, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:101)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.c(h0Var, 6))), androidx.compose.runtime.internal.a0.e(1236486620, true, new Function2() { // from class: androidx.compose.material.jk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uk.t(function2, function22, z10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 4887, key = 1236486620, startOffset = 4510)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit t(final Function2 function2, final Function2 function22, final boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1236486620, i10, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:102)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).d(), androidx.compose.runtime.internal.a0.e(1789628237, true, new Function2() { // from class: androidx.compose.material.nk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uk.u(function2, function22, z10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4877, key = 1789628237, startOffset = 4619)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(Function2 function2, Function2 function22, boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1789628237, i10, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:104)");
            }
            if (function2 == null) {
                h0Var.N(1845819398);
                B(function22, h0Var, 0);
                h0Var.J();
            } else if (z10) {
                h0Var.N(1845821491);
                m(function22, function2, h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(1845823628);
                o(function22, function2, h0Var, 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(androidx.compose.ui.g0 g0Var, Function2 function2, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(g0Var, function2, z10, j5Var, j10, j11, f10, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7855, key = 1843479216, startOffset = 7587)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(long j10, final tj tjVar, final String str, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1843479216, i10, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:170)");
            }
            s4 s4VarM = t4.f19364a.m(0L, j10, 0L, h0Var, 3072, 5);
            boolean zT0 = h0Var.t0(tjVar);
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.sk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return uk.g(tjVar);
                    }
                };
                h0Var.h0(objR0);
            }
            a5.n((Function0) objR0, null, false, null, null, null, null, s4VarM, null, androidx.compose.runtime.internal.a0.e(-929149933, true, new Function3() { // from class: androidx.compose.material.ik
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return uk.y(str, (androidx.compose.foundation.layout.f9) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            }, h0Var, 54), h0Var, 805306368, 382);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final Unit x(tj tjVar) {
        tjVar.c();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7822, key = -929149933, startOffset = 7801)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit y(String str, androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-929149933, i10, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:173)");
            }
            hq.o(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 131070);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8006, key = -261845785, startOffset = 7976)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit z(tj tjVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-261845785, i10, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:181)");
            }
            hq.o(tjVar.a(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 131070);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }
}