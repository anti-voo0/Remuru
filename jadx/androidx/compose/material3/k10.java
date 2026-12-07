package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.material3.k10;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0096\u0001\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ag\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001ab\u0010\u001b\u001a\u00020\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001ad\u0010\u001f\u001a\u00020\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010\u001c\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"\"\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"\"\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"\"\u0014\u0010*\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"\"\u0014\u0010,\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"\"\u0014\u0010-\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"\"\u0014\u0010/\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\"¨\u00060"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "action", "dismissAction", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "actionContentColor", "dismissActionContentColor", "content", "i", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/t00;", "snackbarData", "actionColor", "j", "(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJLandroidx/compose/runtime/h0;II)V", "text", "Landroidx/compose/ui/text/v4;", "actionTextStyle", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JJLandroidx/compose/runtime/h0;I)V", "actionTextColor", "dismissActionColor", "g", "Landroidx/compose/ui/unit/i;", "a", "F", "ContainerMaxWidth", "b", "HeightToFirstLine", "c", "HorizontalSpacing", "d", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "f", "SnackbarVerticalPadding", "TextEndExtraSpacing", "h", "LongButtonVerticalOffset", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n113#2:446\n113#2:525\n113#2:613\n113#2:773\n113#2:774\n113#2:775\n113#2:776\n113#2:777\n113#2:778\n113#2:779\n113#2:780\n87#3:447\n84#3,9:448\n94#3:612\n79#4,6:457\n86#4,3:472\n89#4,2:481\n79#4,6:494\n86#4,3:509\n89#4,2:518\n93#4:523\n79#4,6:536\n86#4,3:551\n89#4,2:560\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n93#4:611\n79#4,6:620\n86#4,3:635\n89#4,2:644\n79#4,6:657\n86#4,3:672\n89#4,2:681\n93#4:686\n79#4,6:698\n86#4,3:713\n89#4,2:722\n93#4:727\n79#4,6:739\n86#4,3:754\n89#4,2:763\n93#4:768\n93#4:772\n347#5,9:463\n356#5:483\n347#5,9:500\n356#5,3:520\n347#5,9:542\n356#5:562\n347#5,9:580\n356#5,3:600\n357#5,2:605\n357#5,2:609\n347#5,9:626\n356#5:646\n347#5,9:663\n356#5,3:683\n347#5,9:704\n356#5,3:724\n347#5,9:745\n356#5,3:765\n357#5,2:770\n4206#6,6:475\n4206#6,6:512\n4206#6,6:554\n4206#6,6:592\n4206#6,6:638\n4206#6,6:675\n4206#6,6:716\n4206#6,6:757\n70#7:484\n67#7,9:485\n77#7:524\n70#7:526\n67#7,9:527\n77#7:608\n70#7:647\n67#7,9:648\n77#7:687\n70#7:688\n67#7,9:689\n77#7:728\n70#7:729\n67#7,9:730\n77#7:769\n99#8:563\n95#8,10:564\n106#8:604\n1282#9,6:614\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt\n*L\n238#1:446\n277#1:525\n332#1:613\n437#1:773\n438#1:774\n439#1:775\n440#1:776\n441#1:777\n442#1:778\n443#1:779\n444#1:780\n260#1:447\n260#1:448,9\n260#1:612\n260#1:457,6\n260#1:472,3\n260#1:481,2\n268#1:494,6\n268#1:509,3\n268#1:518,2\n268#1:523\n275#1:536,6\n275#1:551,3\n275#1:560,2\n279#1:574,6\n279#1:589,3\n279#1:598,2\n279#1:603\n275#1:607\n260#1:611\n308#1:620,6\n308#1:635,3\n308#1:644,2\n310#1:657,6\n310#1:672,3\n310#1:681,2\n310#1:686\n312#1:698,6\n312#1:713,3\n312#1:722,2\n312#1:727\n321#1:739,6\n321#1:754,3\n321#1:763,2\n321#1:768\n308#1:772\n260#1:463,9\n260#1:483\n268#1:500,9\n268#1:520,3\n275#1:542,9\n275#1:562\n279#1:580,9\n279#1:600,3\n275#1:605,2\n260#1:609,2\n308#1:626,9\n308#1:646\n310#1:663,9\n310#1:683,3\n312#1:704,9\n312#1:724,3\n321#1:745,9\n321#1:765,3\n308#1:770,2\n260#1:475,6\n268#1:512,6\n275#1:554,6\n279#1:592,6\n308#1:638,6\n310#1:675,6\n312#1:716,6\n321#1:757,6\n268#1:484\n268#1:485,9\n268#1:524\n275#1:526\n275#1:527,9\n275#1:608\n310#1:647\n310#1:648,9\n310#1:687\n312#1:688\n312#1:689,9\n312#1:728\n321#1:729\n321#1:730,9\n321#1:769\n279#1:563\n279#1:564,10\n279#1:604\n334#1:614,6\n*E\n"})
public final class k10 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f24088d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f24091g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f24085a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24086b = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24087c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f24089e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f24090f = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f24092h = 12;

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n117#2,2:446\n34#2,6:448\n119#2:454\n117#2,2:455\n34#2,6:457\n119#2:463\n563#2,2:464\n34#2,6:466\n565#2:472\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n*L\n337#1:446,2\n337#1:448,6\n337#1:454\n339#1:455,2\n339#1:457,6\n339#1:463\n350#1:464,2\n350#1:466,6\n350#1:472\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24095c;

        a(String str, String str2, String str3) {
            this.f24093a = str;
            this.f24094b = str2;
            this.f24095c = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, androidx.compose.ui.layout.t2 t2Var2, int i11, int i12, androidx.compose.ui.layout.t2 t2Var3, int i13, int i14, t2.a aVar) {
            t2.a.e0(aVar, t2Var, 0, i10, 0.0f, 4, null);
            if (t2Var2 != null) {
                t2.a.e0(aVar, t2Var2, i11, i12, 0.0f, 4, null);
            }
            if (t2Var3 != null) {
                t2.a.e0(aVar, t2Var3, i13, i14, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0124 A[PHI: r0 r5
          0x0124: PHI (r0v12 int) = (r0v11 int), (r0v16 int), (r0v16 int) binds: [B:66:0x0147, B:59:0x0115, B:61:0x011f] A[DONT_GENERATE, DONT_INLINE]
          0x0124: PHI (r5v10 int) = (r5v9 int), (r5v16 int), (r5v16 int) binds: [B:66:0x0147, B:59:0x0115, B:61:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // androidx.compose.ui.layout.f1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            androidx.compose.ui.layout.e1 e1Var2;
            int iF8;
            int iMax;
            int iA;
            int iL;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            int iMin = Math.min(androidx.compose.ui.unit.c.p(j10), h1Var2.f8(k10.f24085a));
            String str = this.f24093a;
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            int size = list2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    e1Var = null;
                    break;
                }
                e1Var = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), str)) {
                    break;
                }
                i10++;
            }
            androidx.compose.ui.layout.e1 e1Var3 = e1Var;
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var3 != null ? e1Var3.Z0(j10) : null;
            String str2 = this.f24094b;
            int size2 = list2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    e1Var2 = null;
                    break;
                }
                e1Var2 = list.get(i11);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), str2)) {
                    break;
                }
                i11++;
            }
            androidx.compose.ui.layout.e1 e1Var4 = e1Var2;
            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var4 != null ? e1Var4.Z0(j10) : null;
            int iW1 = t2VarZ0 != null ? t2VarZ0.w1() : 0;
            int iT1 = t2VarZ0 != null ? t2VarZ0.t1() : 0;
            int iW12 = t2VarZ02 != null ? t2VarZ02.w1() : 0;
            int iT12 = t2VarZ02 != null ? t2VarZ02.t1() : 0;
            int iF82 = ((iMin - iW1) - iW12) - (iW12 == 0 ? h1Var2.f8(k10.f24091g) : 0);
            int iR = androidx.compose.ui.unit.c.r(j10);
            if (iF82 < iR) {
                iF82 = iR;
            }
            String str3 = this.f24095c;
            int size3 = list2.size();
            int i12 = 0;
            while (i12 < size3) {
                androidx.compose.ui.layout.e1 e1Var5 = list.get(i12);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var5), str3)) {
                    int i13 = iT12;
                    final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var5.Z0(androidx.compose.ui.unit.c.d(j10, 0, iF82, 0, 0, 9, null));
                    int iL2 = t2VarZ03.L(androidx.compose.ui.layout.b.a());
                    int iL3 = t2VarZ03.L(androidx.compose.ui.layout.b.b());
                    boolean z10 = true;
                    boolean z11 = (iL2 == Integer.MIN_VALUE || iL3 == Integer.MIN_VALUE) ? false : true;
                    if (iL2 != iL3 && z11) {
                        z10 = false;
                    }
                    final int i14 = iMin - iW12;
                    final int i15 = i14 - iW1;
                    if (z10) {
                        iMax = Math.max(h1Var2.f8(c0.o2.f67621a.n()), Math.max(iT1, i13));
                        iF8 = androidx.compose.material.p3.a(t2VarZ03, iMax, 2);
                        iA = (t2VarZ0 == null || (iL = t2VarZ0.L(androidx.compose.ui.layout.b.a())) == Integer.MIN_VALUE) ? 0 : (iL2 + iF8) - iL;
                    } else {
                        iF8 = h1Var2.f8(k10.f24086b) - iL2;
                        iMax = Math.max(h1Var2.f8(c0.o2.f67621a.q()), t2VarZ03.t1() + iF8);
                        if (t2VarZ0 != null) {
                            iA = androidx.compose.material.p3.a(t2VarZ0, iMax, 2);
                        }
                    }
                    final int i16 = iA;
                    final int i17 = iF8;
                    int i18 = iMax;
                    final int iA2 = t2VarZ02 != null ? androidx.compose.material.p3.a(t2VarZ02, i18, 2) : 0;
                    final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
                    return androidx.compose.ui.layout.h1.h8(h1Var2, iMin, i18, null, new Function1() { // from class: androidx.compose.material3.j10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return k10.a.g(t2VarZ03, i17, t2VarZ02, i14, iA2, t2Var, i15, i16, (t2.a) obj);
                        }
                    }, 4, null);
                }
                i12++;
                h1Var2 = h1Var;
                iT12 = iT12;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f24100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f24101f;

        /* JADX INFO: compiled from: Snackbar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f24102a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24103b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24104c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f24105d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.v4 f24106e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f24107f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ long f24108g;

            /* JADX WARN: Multi-variable type inference failed */
            a(boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.ui.text.v4 v4Var, long j10, long j11) {
                this.f24102a = z10;
                this.f24103b = function2;
                this.f24104c = function22;
                this.f24105d = function23;
                this.f24106e = v4Var;
                this.f24107f = j10;
                this.f24108g = j11;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(969655473, i10, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:121)");
                }
                if (!this.f24102a || this.f24103b == null) {
                    h0Var.N(-168976609);
                    k10.g(this.f24104c, this.f24103b, this.f24105d, this.f24106e, this.f24107f, this.f24108g, h0Var, 0);
                    h0Var.J();
                } else {
                    h0Var.N(-168990288);
                    k10.e(this.f24104c, this.f24103b, this.f24105d, this.f24106e, this.f24107f, this.f24108g, h0Var, 0);
                    h0Var.J();
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, long j10, long j11) {
            this.f24096a = z10;
            this.f24097b = function2;
            this.f24098c = function22;
            this.f24099d = function23;
            this.f24100e = j10;
            this.f24101f = j11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1343524879, i10, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:118)");
            }
            c0.o2 o2Var = c0.o2.f67621a;
            androidx.compose.runtime.y0.f(q50.I().e(ma0.e(o2Var.p(), h0Var, 6)), androidx.compose.runtime.internal.a0.e(969655473, true, new a(this.f24096a, this.f24097b, this.f24098c, this.f24099d, ma0.e(o2Var.d(), h0Var, 6), this.f24100e, this.f24101f), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t00 f24109a;

        c(t00 t00Var) {
            this.f24109a = t00Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1266389126, i10, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:246)");
            }
            q50.t(this.f24109a.a().a(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$actionComposable$1\n*L\n214#1:446,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f24110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t00 f24111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24112c;

        /* JADX INFO: compiled from: Snackbar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24113a;

            a(String str) {
                this.f24113a = str;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(521110564, i10, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:214)");
                }
                q50.t(this.f24113a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(f9Var, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        d(long j10, t00 t00Var, String str) {
            this.f24110a = j10;
            this.f24111b = t00Var;
            this.f24112c = str;
        }

        public static Unit d(t00 t00Var) {
            t00Var.c();
            return Unit.f107790a;
        }

        private static final Unit h(t00 t00Var) {
            t00Var.c();
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1378313599, i10, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:211)");
            }
            s3 s3VarG = t3.f27369a.G(0L, this.f24110a, 0L, 0L, h0Var, 24576, 13);
            boolean zM = h0Var.M(this.f24111b);
            final t00 t00Var = this.f24111b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.l10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        t00Var.c();
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            b4.p((Function0) objR0, null, false, null, s3VarG, null, null, null, null, androidx.compose.runtime.internal.a0.e(521110564, true, new a(this.f24112c), h0Var, 54), h0Var, 805306368, 494);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,445:1\n1282#2,6:446\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$Snackbar$dismissActionComposable$1\n*L\n225#1:446,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t00 f24114a;

        e(t00 t00Var) {
            this.f24114a = t00Var;
        }

        public static Unit d(t00 t00Var) {
            t00Var.dismiss();
            return Unit.f107790a;
        }

        private static final Unit h(t00 t00Var) {
            t00Var.dismiss();
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1812633777, i10, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:223)");
            }
            boolean zM = h0Var.M(this.f24114a);
            final t00 t00Var = this.f24114a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.m10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        t00Var.dismiss();
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            ei.D((Function0) objR0, null, false, null, null, null, b7.f20477a.a(), h0Var, 1572864, 62);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        float f10 = 8;
        f24088d = f10;
        f24091g = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v27 */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void e(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.ui.text.v4 v4Var, final long j10, long j11, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        long j12;
        ?? r62;
        float f10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-264666338);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.U(j10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            j12 = j11;
            i11 |= h0VarA0.U(j12) ? 131072 : 65536;
        } else {
            j12 = j11;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-264666338, i11, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:258)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.D(aVar, 0.0f, f24085a, 1, null), 0.0f, 1, null), f24087c, 0.0f, 0.0f, f24089e, 6, null);
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            t.n nVarY = tVar.y();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            int i12 = i11;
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.c.j(aVar, f24086b, f24092h);
            float f11 = f24088d;
            androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(g0VarJ, 0.0f, 0.0f, f11, 0.0f, 11, null);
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
            function2.invoke(h0VarA0, Integer.valueOf(i12 & 14));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarP = u0Var.p(aVar, aVar2.s());
            if (function23 == null) {
                f10 = f11;
                r62 = 0;
            } else {
                r62 = 0;
                f10 = 0;
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.d8.w(g0VarP, 0.0f, 0.0f, f10, 0.0f, 11, null);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), r62);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, r62);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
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
            Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar2.w(), h0VarA0, 0);
            int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, aVar);
            Function0<androidx.compose.ui.node.g> function0B4 = aVar3.b();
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
            Function2 function2A4 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarE, h0VarA0, z0VarU4);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                androidx.compose.material.o.a(iJ4, h0VarA0, iJ4, function2A4);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar3.g());
            androidx.compose.runtime.h6[] h6VarArr = {f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(v4Var)};
            int i13 = androidx.compose.runtime.h6.f30453i;
            androidx.compose.runtime.y0.g(h6VarArr, function22, h0VarA0, (i12 & org.objectweb.asm.w.Y1) | i13);
            if (function23 != null) {
                h0VarA0.N(916269829);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j12)), function23, h0VarA0, i13 | ((i12 >> 3) & org.objectweb.asm.w.Y1));
                h0VarA0.J();
            } else {
                h0VarA0.N(916475483);
                h0VarA0.J();
            }
            h0VarA0.y();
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
            final long j13 = j12;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k10.f(function2, function22, function23, v4Var, j10, j13, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function2 function2, Function2 function22, Function2 function23, androidx.compose.ui.text.v4 v4Var, long j10, long j11, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        e(function2, function22, function23, v4Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void g(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.ui.text.v4 v4Var, final long j10, final long j11, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-931325388);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.U(j10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.U(j11) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-931325388, i11, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:303)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, f24087c, 0.0f, function23 == null ? f24088d : 0, 0.0f, 10, null);
            Object objR0 = h0VarA0.r0();
            int i12 = i11;
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a("action", "dismissAction", "text");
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar, "text"), 0.0f, f24090f, 1, null);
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            function2.invoke(h0VarA0, Integer.valueOf(i12 & 14));
            h0VarA0.y();
            if (function22 != null) {
                h0VarA0.N(-1014168049);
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
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(v4Var)}, function22, h0VarA0, androidx.compose.runtime.h6.f30453i | (i12 & org.objectweb.asm.w.Y1));
                h0VarA0.y();
                h0VarA0.J();
            } else {
                h0VarA0.N(-1013852841);
                h0VarA0.J();
            }
            if (function23 != null) {
                h0VarA0.N(-1013804481);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "dismissAction");
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar2.b();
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
                Function2 function2A4 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK3, h0VarA0, z0VarU4);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0VarA0, iJ4, function2A4);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar2.g());
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j11)), function23, h0VarA0, androidx.compose.runtime.h6.f30453i | ((i12 >> 3) & org.objectweb.asm.w.Y1));
                h0VarA0.y();
                h0VarA0.J();
            } else {
                h0VarA0.N(-1013535401);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k10.h(function2, function22, function23, v4Var, j10, j11, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function22, Function2 function23, androidx.compose.ui.text.v4 v4Var, long j10, long j11, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(function2, function22, function23, v4Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0107  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i14;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j15;
        final long j16;
        final long j17;
        final long j18;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5VarF;
        long jC;
        long jD;
        long jB;
        long jE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1218779924);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function24 = function2;
                i12 |= h0VarA0.t0(function24) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function25 = function22;
                    i12 |= h0VarA0.t0(function25) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5Var2 = j5Var;
                            int i18 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                            i12 |= i18;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i18;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j14 = j10;
                            int i19 = h0VarA0.U(j14) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            j14 = j10;
                        }
                        i12 |= i19;
                    } else {
                        j14 = j10;
                    }
                    if ((i10 & 1572864) != 0) {
                        i15 = i16;
                        i12 |= ((i11 & 64) == 0 && h0VarA0.U(j11)) ? 1048576 : 524288;
                    } else {
                        i15 = i16;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.U(j12)) ? 8388608 : 4194304;
                    }
                    if ((100663296 & i10) == 0) {
                        i12 |= ((i11 & 256) == 0 && h0VarA0.U(j13)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i11 & 512) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if (i17 != 0) {
                                    function24 = null;
                                }
                                function28 = i13 == 0 ? function25 : null;
                                z13 = i14 == 0 ? z11 : false;
                                if ((i11 & 16) != 0) {
                                    j5VarF = u00.f27677a.f(h0VarA0, 6);
                                    i12 &= -57345;
                                } else {
                                    j5VarF = j5Var2;
                                }
                                if ((i11 & 32) != 0) {
                                    jC = u00.f27677a.c(h0VarA0, 6);
                                    i12 &= -458753;
                                } else {
                                    jC = j14;
                                }
                                if ((i11 & 64) != 0) {
                                    jD = u00.f27677a.d(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    jD = j11;
                                }
                                if ((i11 & 128) != 0) {
                                    jB = u00.f27677a.b(h0VarA0, 6);
                                    i12 &= -29360129;
                                } else {
                                    jB = j12;
                                }
                                if ((i11 & 256) != 0) {
                                    jE = u00.f27677a.e(h0VarA0, 6);
                                    i12 &= -234881025;
                                } else {
                                    jE = j13;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                if ((i11 & 128) != 0) {
                                    i12 &= -29360129;
                                }
                                if ((i11 & 256) != 0) {
                                    i12 &= -234881025;
                                }
                                g0Var3 = g0Var;
                                jE = j13;
                                function28 = function25;
                                z13 = z11;
                                j5VarF = j5Var2;
                                jC = j14;
                                jD = j11;
                                jB = j12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1218779924, i12, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:110)");
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var3;
                            int i20 = i12 >> 9;
                            t10.c(g0Var4, j5VarF, jC, jD, 0.0f, c0.o2.f67621a.g(), null, androidx.compose.runtime.internal.a0.e(-1343524879, true, new b(z13, function24, function23, function28, jB, jE), h0VarA0, 54), h0VarA0, (i12 & 14) | 12779520 | (i20 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168), 80);
                            g0Var2 = g0Var4;
                            h0Var2 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j5Var3 = j5VarF;
                            function26 = function24;
                            j15 = jC;
                            j16 = jD;
                            j17 = jB;
                            z12 = z13;
                            j18 = jE;
                            function27 = function28;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            function26 = function24;
                            function27 = function25;
                            z12 = z11;
                            j5Var3 = j5Var2;
                            j15 = j14;
                            j16 = j11;
                            j17 = j12;
                            j18 = j13;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i10
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k10.k(g0Var2, function26, function27, z12, j5Var3, j15, j16, j17, j18, function23, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 805306368;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((100663296 & i10) == 0) {
                }
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function25 = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z11 = z10;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((100663296 & i10) == 0) {
            }
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function24 = function2;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function25 = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z11 = z10;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((100663296 & i10) == 0) {
        }
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0107  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final t00 t00Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j15;
        long j16;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j17;
        final long j18;
        final long j19;
        final long j20;
        final long j21;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarF;
        long jC;
        long jD;
        long jA;
        long jB;
        long jE;
        long j22;
        long j23;
        long j24;
        androidx.compose.ui.graphics.j5 j5Var4;
        boolean z13;
        androidx.compose.runtime.internal.g gVar;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(274621471);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(t00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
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
                        j5Var2 = j5Var;
                        int i18 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i18;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i18;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j15 = j10;
                        int i19 = h0VarA0.U(j15) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j15 = j10;
                    }
                    i12 |= i19;
                } else {
                    j15 = j10;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        j16 = j11;
                        int i20 = h0VarA0.U(j16) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        j16 = j11;
                    }
                    i12 |= i20;
                } else {
                    j16 = j11;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        i16 = i12;
                        i15 = i17;
                        int i21 = h0VarA0.U(j12) ? 1048576 : 524288;
                        i14 = i16 | i21;
                    } else {
                        i16 = i12;
                        i15 = i17;
                    }
                    i14 = i16 | i21;
                } else {
                    i14 = i12;
                    i15 = i17;
                }
                if ((i10 & 12582912) == 0) {
                    i14 |= ((i11 & 128) == 0 && h0VarA0.U(j13)) ? 8388608 : 4194304;
                }
                if ((100663296 & i10) == 0) {
                    i14 |= ((i11 & 256) == 0 && h0VarA0.U(j14)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((38347923 & i14) != 38347922, i14 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z14 = i13 == 0 ? z11 : false;
                        if ((i11 & 8) != 0) {
                            j5VarF = u00.f27677a.f(h0VarA0, 6);
                            i14 &= -7169;
                        } else {
                            j5VarF = j5Var2;
                        }
                        if ((i11 & 16) != 0) {
                            jC = u00.f27677a.c(h0VarA0, 6);
                            i14 &= -57345;
                        } else {
                            jC = j15;
                        }
                        if ((i11 & 32) != 0) {
                            jD = u00.f27677a.d(h0VarA0, 6);
                            i14 &= -458753;
                        } else {
                            jD = j16;
                        }
                        if ((i11 & 64) != 0) {
                            jA = u00.f27677a.a(h0VarA0, 6);
                            i14 &= -3670017;
                        } else {
                            jA = j12;
                        }
                        if ((i11 & 128) != 0) {
                            jB = u00.f27677a.b(h0VarA0, 6);
                            i14 &= -29360129;
                        } else {
                            jB = j13;
                        }
                        if ((i11 & 256) != 0) {
                            i14 &= -234881025;
                            j23 = jD;
                            j24 = jB;
                            jE = u00.f27677a.e(h0VarA0, 6);
                            j5Var4 = j5VarF;
                            j22 = jC;
                        } else {
                            jE = j14;
                            j22 = jC;
                            j23 = jD;
                            j24 = jB;
                            j5Var4 = j5VarF;
                        }
                        z13 = z14;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i14 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i14 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i14 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i14 &= -3670017;
                        }
                        if ((i11 & 128) != 0) {
                            i14 &= -29360129;
                        }
                        if ((i11 & 256) != 0) {
                            i14 &= -234881025;
                        }
                        j24 = j13;
                        jE = j14;
                        g0Var3 = g0Var2;
                        z13 = z11;
                        j5Var4 = j5Var2;
                        j22 = j15;
                        j23 = j16;
                        jA = j12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(274621471, i14, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:206)");
                    }
                    String strD = t00Var.a().d();
                    androidx.compose.runtime.internal.g gVarE = null;
                    if (strD != null) {
                        h0VarA0.N(-663815981);
                        androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-1378313599, true, new d(jA, t00Var, strD), h0VarA0, 54);
                        h0VarA0.J();
                        gVar = gVarE2;
                    } else {
                        h0VarA0.N(-663517017);
                        h0VarA0.J();
                        gVar = null;
                    }
                    if (t00Var.a().c()) {
                        h0VarA0.N(-663364652);
                        gVarE = androidx.compose.runtime.internal.a0.e(-1812633777, true, new e(t00Var), h0VarA0, 54);
                        h0VarA0.J();
                    } else {
                        h0VarA0.N(-662974393);
                        h0VarA0.J();
                    }
                    int i22 = i14 << 3;
                    h0Var2 = h0VarA0;
                    i(androidx.compose.foundation.layout.d8.s(g0Var3, 12), gVar, gVarE, z13, j5Var4, j22, j23, j24, jE, androidx.compose.runtime.internal.a0.e(-1266389126, true, new c(t00Var), h0VarA0, 54), h0Var2, (i22 & 3670016) | (i22 & 7168) | 805306368 | (57344 & i22) | (458752 & i22) | (29360128 & i14) | (234881024 & i14), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    j19 = jA;
                    z12 = z13;
                    j5Var3 = j5Var4;
                    j17 = j22;
                    j18 = j23;
                    j20 = j24;
                    j21 = jE;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    z12 = z11;
                    j5Var3 = j5Var2;
                    j17 = j15;
                    j18 = j16;
                    j19 = j12;
                    j20 = j13;
                    j21 = j14;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return k10.l(t00Var, g0Var3, z12, j5Var3, j17, j18, j19, j20, j21, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
            if ((i10 & 12582912) == 0) {
            }
            if ((100663296 & i10) == 0) {
            }
            if (h0VarA0.r((38347923 & i14) != 38347922, i14 & 1)) {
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
        if ((i10 & 12582912) == 0) {
        }
        if ((100663296 & i10) == 0) {
        }
        if (h0VarA0.r((38347923 & i14) != 38347922, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, Function2 function23, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(g0Var, function2, function22, z10, j5Var, j10, j11, j12, j13, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(t00 t00Var, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, long j14, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(t00Var, g0Var, z10, j5Var, j10, j11, j12, j13, j14, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}