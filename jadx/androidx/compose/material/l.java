package androidx.compose.material;

import androidx.compose.material.l;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a¢\u0001\u0010\u0011\u001a\u00020\u00012\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0013\b\b\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0015\b\b\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\b\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\b\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0081\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u008b\u0001\u0010\u0014\u001a\u00020\u00012\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0013\b\b\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0015\b\b\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\b\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0081\b¢\u0006\u0004\b\u0014\u0010\u0015\u001ax\u0010\u0016\u001a\u00020\u00012\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a=\u0010\u0019\u001a\u00020\u0001*\u00020\u00182\u0013\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a2\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010#\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010%\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010+\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(\"\u0014\u0010-\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(¨\u0006."}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/q;", "confirmButton", "Landroidx/compose/ui/g0;", "modifier", "dismissButton", "title", "text", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/ui/window/l;", "properties", "t", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;I)V", "buttons", "u", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;I)V", "k", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/s0;", "i", "(Landroidx/compose/foundation/layout/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/i;", "mainAxisSpacing", "crossAxisSpacing", "content", "r", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "a", "Landroidx/compose/ui/g0;", "TitlePadding", "b", "TextPadding", "Landroidx/compose/ui/unit/a0;", "c", "J", "TitleBaselineDistanceFromTop", "d", "TextBaselineDistanceFromTitle", "e", "TextBaselineDistanceFromTop", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,450:1\n1047#2,6:451\n1047#2,6:569\n79#3,6:457\n86#3,3:472\n89#3,2:481\n79#3,6:494\n86#3,3:509\n89#3,2:518\n93#3:523\n79#3,6:535\n86#3,3:550\n89#3,2:559\n93#3:564\n93#3:568\n79#3:575\n77#3,8:576\n86#3,3:593\n89#3,2:602\n93#3:607\n79#3,6:619\n86#3,3:634\n89#3,2:643\n93#3:648\n347#4,9:463\n356#4:483\n347#4,9:500\n356#4,3:520\n347#4,9:541\n356#4,3:561\n357#4,2:566\n347#4,9:584\n356#4,3:604\n347#4,9:625\n356#4,3:645\n4206#5,6:475\n4206#5,6:512\n4206#5,6:553\n4206#5,6:596\n4206#5,6:637\n70#6:484\n67#6,9:485\n77#6:524\n70#6:525\n67#6,9:526\n77#6:565\n87#7:608\n83#7,10:609\n94#7:649\n113#8:650\n113#8:651\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n*L\n259#1:451,6\n351#1:569,6\n249#1:457,6\n249#1:472,3\n249#1:481,2\n252#1:494,6\n252#1:509,3\n252#1:518,2\n252#1:523\n255#1:535,6\n255#1:550,3\n255#1:559,2\n255#1:564\n249#1:568\n351#1:575\n351#1:576,8\n351#1:593,3\n351#1:602,2\n351#1:607\n209#1:619,6\n209#1:634,3\n209#1:643,2\n209#1:648\n249#1:463,9\n249#1:483\n252#1:500,9\n252#1:520,3\n255#1:541,9\n255#1:561,3\n249#1:566,2\n351#1:584,9\n351#1:604,3\n209#1:625,9\n209#1:645,3\n249#1:475,6\n252#1:512,6\n255#1:553,6\n351#1:596,6\n209#1:637,6\n252#1:484\n252#1:485,9\n252#1:524\n255#1:525\n255#1:526,9\n255#1:565\n209#1:608\n209#1:609,10\n209#1:649\n441#1:650\n442#1:651\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f17986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f17987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f17988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f17989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f17990e;

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n117#2,2:451\n34#2,6:453\n119#2:459\n117#2,2:460\n34#2,6:462\n119#2:468\n1#3:469\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n*L\n264#1:451,2\n264#1:453,6\n264#1:459\n268#1:460,2\n268#1:462,6\n268#1:468\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17991a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, androidx.compose.ui.layout.t2 t2Var2, int i11, t2.a aVar) {
            if (t2Var != null) {
                t2.a.P(aVar, t2Var, 0, i10, 0.0f, 4, null);
            }
            if (t2Var2 != null) {
                t2.a.P(aVar, t2Var2, 0, i11, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00e3  */
        @Override // androidx.compose.ui.layout.f1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            androidx.compose.ui.layout.e1 e1Var2;
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            final int i10;
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            int size = list2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    e1Var = null;
                    break;
                }
                e1Var = list.get(i11);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "title")) {
                    break;
                }
                i11++;
            }
            androidx.compose.ui.layout.e1 e1Var3 = e1Var;
            final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var3 != null ? e1Var3.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null)) : null;
            int size2 = list2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size2) {
                    e1Var2 = null;
                    break;
                }
                e1Var2 = list.get(i12);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "text")) {
                    break;
                }
                i12++;
            }
            androidx.compose.ui.layout.e1 e1Var4 = e1Var2;
            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var4 != null ? e1Var4.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null)) : null;
            int iMax = Math.max(t2VarZ0 != null ? t2VarZ0.w1() : 0, t2VarZ02 != null ? t2VarZ02.w1() : 0);
            if (t2VarZ0 == null) {
                iIntValue = 0;
            } else {
                int iL = t2VarZ0.L(androidx.compose.ui.layout.b.a());
                Integer numValueOf = iL == Integer.MIN_VALUE ? null : Integer.valueOf(iL);
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            if (t2VarZ0 == null) {
                iIntValue2 = 0;
            } else {
                int iL2 = t2VarZ0.L(androidx.compose.ui.layout.b.b());
                Integer numValueOf2 = iL2 == Integer.MIN_VALUE ? null : Integer.valueOf(iL2);
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
            }
            final int iHa = h1Var.Ha(l.f17988c) - iIntValue;
            if (t2VarZ02 == null) {
                iIntValue3 = 0;
            } else {
                int iL3 = t2VarZ02.L(androidx.compose.ui.layout.b.a());
                Integer numValueOf3 = iL3 != Integer.MIN_VALUE ? Integer.valueOf(iL3) : null;
                if (numValueOf3 != null) {
                    iIntValue3 = numValueOf3.intValue();
                }
            }
            int iHa2 = t2VarZ0 == null ? h1Var.Ha(l.f17990e) : h1Var.Ha(l.f17989d);
            int iT1 = t2VarZ0 != null ? t2VarZ0.t1() + iHa : 0;
            if (t2VarZ0 == null) {
                i10 = iHa2 - iIntValue3;
            } else {
                i10 = (iIntValue2 == 0 ? iT1 - iIntValue3 : (iHa + iIntValue2) - iIntValue3) + iHa2;
            }
            if (t2VarZ02 != null) {
                if (iIntValue2 == 0) {
                    iT1 = (t2VarZ02.t1() + iHa2) - iIntValue3;
                } else {
                    iT1 = ((t2VarZ02.t1() + iHa2) - iIntValue3) - ((t2VarZ0 != null ? t2VarZ0.t1() : 0) - iIntValue2);
                }
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iT1 + iT1, null, new Function1() { // from class: androidx.compose.material.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l.a.g(t2VarZ0, iHa, t2VarZ02, i10, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,450:1\n34#2,6:451\n70#2,4:457\n70#2,6:461\n75#2:467\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n389#1:451,6\n420#1:457,4\n433#1:461,6\n420#1:467\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f17992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f17993b;

        b(float f10, float f11) {
            this.f17992a = f10;
            this.f17993b = f11;
        }

        private static final boolean g(List<androidx.compose.ui.layout.t2> list, Ref.IntRef intRef, androidx.compose.ui.layout.h1 h1Var, float f10, long j10, androidx.compose.ui.layout.t2 t2Var) {
            if (list.isEmpty()) {
                return true;
            }
            return t2Var.w1() + (h1Var.f8(f10) + intRef.f108334a) <= androidx.compose.ui.unit.c.p(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(List list, androidx.compose.ui.layout.h1 h1Var, float f10, int i10, List list2, t2.a aVar) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                List list3 = (List) list.get(i11);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i12 = 0;
                while (i12 < size2) {
                    iArr[i12] = ((androidx.compose.ui.layout.t2) list3.get(i12)).w1() + (i12 < CollectionsKt.L(list3) ? h1Var.f8(f10) : 0);
                    i12++;
                }
                int[] iArr2 = new int[size2];
                androidx.compose.foundation.layout.t.f10416a.k().f(h1Var, i10, iArr, iArr2);
                int size3 = list3.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    t2.a.P(aVar, (androidx.compose.ui.layout.t2) list3.get(i13), iArr2[i13], ((Number) list2.get(i11)).intValue(), 0.0f, 4, null);
                }
            }
            return Unit.f107790a;
        }

        private static final void i(List<List<androidx.compose.ui.layout.t2>> list, Ref.IntRef intRef, androidx.compose.ui.layout.h1 h1Var, float f10, List<androidx.compose.ui.layout.t2> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
            if (!list.isEmpty()) {
                intRef.f108334a = h1Var.f8(f10) + intRef.f108334a;
            }
            list.add(0, CollectionsKt.a6(list2));
            list3.add(Integer.valueOf(intRef2.f108334a));
            list4.add(Integer.valueOf(intRef.f108334a));
            intRef.f108334a += intRef2.f108334a;
            intRef3.f108334a = Math.max(intRef3.f108334a, intRef4.f108334a);
            list2.clear();
            intRef4.f108334a = 0;
            intRef2.f108334a = 0;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            ArrayList arrayList4 = new ArrayList();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            int i10 = 0;
            long jB = androidx.compose.ui.unit.d.b(0, androidx.compose.ui.unit.c.p(j10), 0, 0, 13, null);
            float f10 = this.f17992a;
            ArrayList arrayList5 = arrayList4;
            float f11 = this.f17993b;
            int size = list2.size();
            while (i10 < size) {
                androidx.compose.ui.layout.t2 t2VarZ0 = list2.get(i10).Z0(jB);
                long j11 = jB;
                int i11 = size;
                int i12 = i10;
                float f12 = f10;
                if (!g(arrayList5, intRef3, h1Var, f12, j10, t2VarZ0)) {
                    Ref.IntRef intRef5 = intRef4;
                    ArrayList arrayList6 = arrayList2;
                    ArrayList arrayList7 = arrayList5;
                    Ref.IntRef intRef6 = intRef;
                    ArrayList arrayList8 = arrayList3;
                    i(arrayList, intRef2, h1Var, f11, arrayList7, arrayList6, intRef5, arrayList8, intRef6, intRef3);
                    arrayList5 = arrayList7;
                    arrayList2 = arrayList6;
                    intRef4 = intRef5;
                    arrayList3 = arrayList8;
                    intRef = intRef6;
                }
                if (!arrayList5.isEmpty()) {
                    intRef3.f108334a = h1Var.f8(f12) + intRef3.f108334a;
                }
                arrayList5.add(t2VarZ0);
                intRef3.f108334a = t2VarZ0.w1() + intRef3.f108334a;
                intRef4.f108334a = Math.max(intRef4.f108334a, t2VarZ0.t1());
                i10 = i12 + 1;
                size = i11;
                f10 = f12;
                jB = j11;
                list2 = list;
            }
            if (!arrayList5.isEmpty()) {
                i(arrayList, intRef2, h1Var, this.f17993b, arrayList5, arrayList2, intRef4, arrayList3, intRef, intRef3);
                intRef2 = intRef2;
                arrayList = arrayList;
            }
            final int iP = androidx.compose.ui.unit.c.p(j10) != Integer.MAX_VALUE ? androidx.compose.ui.unit.c.p(j10) : Math.max(intRef.f108334a, androidx.compose.ui.unit.c.r(j10));
            int iMax = Math.max(intRef2.f108334a, androidx.compose.ui.unit.c.q(j10));
            final float f13 = this.f17992a;
            final ArrayList arrayList9 = arrayList3;
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iMax, null, new Function1() { // from class: androidx.compose.material.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l.b.h(arrayList, h1Var, f13, iP, arrayList9, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogImpl$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,450:1\n113#2:451\n113#2:489\n70#3:452\n67#3,9:453\n77#3:493\n79#4,6:462\n86#4,3:477\n89#4,2:486\n93#4:492\n347#5,9:468\n356#5:488\n357#5,2:490\n4206#6,6:480\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogImpl$1\n*L\n152#1:451\n153#1:489\n152#1:452\n152#1:453,9\n152#1:493\n152#1:462,6\n152#1:477,3\n152#1:486,2\n152#1:492\n152#1:468,9\n152#1:488\n152#1:490,2\n152#1:480,6\n*E\n"})
    public static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17995b;

        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        public static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17996a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17997b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                this.f17996a = function2;
                this.f17997b = function22;
            }

            @androidx.compose.runtime.internal.k0(endOffset = 7237, key = -1975681962, startOffset = 7138)
            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1975681962, i10, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:153)");
                }
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f17996a;
                if (function2 == null) {
                    h0Var.N(690531395);
                } else {
                    h0Var.N(-254819458);
                    function2.invoke(h0Var, 0);
                }
                h0Var.J();
                this.f17997b.invoke(h0Var, 0);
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
        public c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f17994a = function2;
            this.f17995b = function22;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 7261, key = -309297447, startOffset = 6875)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-309297447, i10, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:151)");
            }
            float f10 = 8;
            androidx.compose.ui.g0 g0VarT = androidx.compose.foundation.layout.d8.t(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), f10, 2);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f17994a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f17995b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarT);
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
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            l.r(f10, 12, androidx.compose.runtime.internal.a0.e(-1975681962, true, new a(function2, function22), h0Var, 54), h0Var, 438);
            h0Var.y();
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

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogImpl$2\n*L\n1#1,450:1\n*E\n"})
    public static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f17999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f18000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f18001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f18002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f18003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f18004g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11) {
            this.f17998a = function2;
            this.f17999b = g0Var;
            this.f18000c = function22;
            this.f18001d = function23;
            this.f18002e = j5Var;
            this.f18003f = j10;
            this.f18004g = j11;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 8229, key = -488319269, startOffset = 7953)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-488319269, i10, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:181)");
            }
            l.k(this.f17998a, this.f17999b, this.f18000c, this.f18001d, this.f18002e, this.f18003f, this.f18004g, h0Var, 0, 0);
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

    static {
        g0.a aVar = androidx.compose.ui.g0.O;
        float f10 = 24;
        f17986a = androidx.compose.foundation.layout.d8.w(aVar, f10, 0.0f, f10, 0.0f, 10, null);
        f17987b = androidx.compose.foundation.layout.d8.w(aVar, f10, 0.0f, f10, 28, 2, null);
        f17988c = androidx.compose.ui.unit.b0.m(40);
        f17989d = androidx.compose.ui.unit.b0.m(36);
        f17990e = androidx.compose.ui.unit.b0.m(38);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13943, key = 1213983107, startOffset = 10116)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void i(@qd.l final androidx.compose.foundation.layout.s0 s0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1213983107);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(s0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function22) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1213983107, i11, -1, "androidx.compose.material.AlertDialogBaselineLayout (AlertDialog.kt:247)");
            }
            androidx.compose.ui.g0 g0VarG = s0Var.g(androidx.compose.ui.g0.O, 1.0f, false);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = a.f17991a;
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarG);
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
            Function2 function2A = n.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (function2 == null) {
                h0VarA0.N(1809237538);
                h0VarA0.J();
            } else {
                h0VarA0.N(1809237539);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(f17986a, "title");
                e.a aVar2 = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.g0 g0VarP = s0Var.p(g0VarB, aVar2.u());
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarP);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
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
                Function2 function2A2 = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                function2.invoke(h0VarA0, j.a(aVar, h0VarA0, g0VarN2, 0));
                h0VarA0.y();
                h0VarA0.J();
            }
            if (function22 == null) {
                h0VarA0.N(1809370342);
                h0VarA0.J();
            } else {
                h0VarA0.N(1809370343);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(f17987b, "text");
                e.a aVar3 = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.g0 g0VarP2 = s0Var.p(g0VarB2, aVar3.u());
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarP2);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar.b();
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
                Function2 function2A3 = n.a(aVar, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                function22.invoke(h0VarA0, j.a(aVar, h0VarA0, g0VarN3, 0));
                h0VarA0.y();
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.j(s0Var, function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.foundation.layout.s0 s0Var, Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        i(s0Var, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    @androidx.compose.runtime.internal.k0(endOffset = 9767, key = 1945098332, startOffset = 8252)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.ui.graphics.j5 j5VarD;
        long jN;
        int i15;
        long jD;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1945098332);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 != 0) {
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
                    function24 = function22;
                    i12 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        function25 = function23;
                        i12 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j5VarD = j5Var;
                            int i20 = h0VarA0.M(j5VarD) ? 16384 : 8192;
                            i12 |= i20;
                        } else {
                            j5VarD = j5Var;
                        }
                        i12 |= i20;
                    } else {
                        j5VarD = j5Var;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            jN = j10;
                            int i21 = h0VarA0.U(jN) ? 131072 : 65536;
                            i12 |= i21;
                        } else {
                            jN = j10;
                        }
                        i12 |= i21;
                    } else {
                        jN = j10;
                    }
                    if ((i10 & 1572864) != 0) {
                        i15 = 1572864;
                        if ((i11 & 64) == 0) {
                            jD = j11;
                            int i22 = h0VarA0.U(jD) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            jD = j11;
                        }
                        i12 |= i22;
                    } else {
                        i15 = 1572864;
                        jD = j11;
                    }
                    i16 = i12;
                    if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        function26 = function24;
                        function27 = function25;
                        j5Var2 = j5VarD;
                        j12 = jN;
                        j13 = jD;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i19 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function24 = null;
                            }
                            if (i14 != 0) {
                                function25 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i17 = i16 & (-57345);
                                j5VarD = sc.f19294a.b(h0VarA0, 6).d();
                            } else {
                                i17 = i16;
                            }
                            if ((i11 & 32) != 0) {
                                jN = sc.f19294a.a(h0VarA0, 6).n();
                                i18 = i17 & (-458753);
                            } else {
                                i18 = i17;
                            }
                            if ((i11 & 64) != 0) {
                                jD = c6.d(jN, h0VarA0, (i18 >> 15) & 14);
                                i18 &= -3670017;
                            }
                            long j14 = jD;
                            long j15 = jN;
                            androidx.compose.ui.graphics.j5 j5Var3 = j5VarD;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1945098332, i18, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
                            }
                            int i23 = ((i18 >> 3) & 14) | i15;
                            int i24 = i18 >> 9;
                            h0Var2 = h0VarA0;
                            il.j(g0Var4, j5Var3, j15, j14, null, 0.0f, androidx.compose.runtime.internal.a0.e(802957984, true, new Function2() { // from class: androidx.compose.material.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.l(function24, function25, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0Var2, i23 | (i24 & org.objectweb.asm.w.Y1) | (i24 & 896) | (i24 & 7168), 48);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function26 = function24;
                            function27 = function25;
                            g0Var3 = g0Var4;
                            j5Var2 = j5Var3;
                            j12 = j15;
                            j13 = j14;
                        } else {
                            h0VarA0.E();
                            i18 = (i11 & 16) != 0 ? i16 & (-57345) : i16;
                            if ((i11 & 32) != 0) {
                                i18 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i18 &= -3670017;
                            }
                            long j142 = jD;
                            long j152 = jN;
                            androidx.compose.ui.graphics.j5 j5Var32 = j5VarD;
                            androidx.compose.ui.g0 g0Var42 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            int i232 = ((i18 >> 3) & 14) | i15;
                            int i242 = i18 >> 9;
                            h0Var2 = h0VarA0;
                            il.j(g0Var42, j5Var32, j152, j142, null, 0.0f, androidx.compose.runtime.internal.a0.e(802957984, true, new Function2() { // from class: androidx.compose.material.c
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return l.l(function24, function25, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0Var2, i232 | (i242 & org.objectweb.asm.w.Y1) | (i242 & 896) | (i242 & 7168), 48);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            function26 = function24;
                            function27 = function25;
                            g0Var3 = g0Var42;
                            j5Var2 = j5Var32;
                            j12 = j152;
                            j13 = j142;
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return l.q(function2, g0Var3, function26, function27, j5Var2, j12, j13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                function25 = function23;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function24 = function22;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            function25 = function23;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            if ((i10 & 1572864) != 0) {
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
        function24 = function22;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        function25 = function23;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 599187) == 599186, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9765, key = 802957984, startOffset = 8749)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit l(final Function2 function2, final Function2 function22, Function2 function23, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.internal.g gVarE;
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(802957984, i10, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:208)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            androidx.compose.runtime.internal.g gVarE2 = null;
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
            Function2 function2A = n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            if (function2 == null) {
                h0Var.N(-97968969);
                h0Var.J();
                gVarE = null;
            } else {
                h0Var.N(-97968968);
                gVarE = androidx.compose.runtime.internal.a0.e(1737550099, true, new Function2() { // from class: androidx.compose.material.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return l.m(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0Var, 54);
                h0Var.J();
            }
            if (function22 == null) {
                h0Var.N(-97547524);
                h0Var.J();
            } else {
                h0Var.N(-97547523);
                gVarE2 = androidx.compose.runtime.internal.a0.e(1265552690, true, new Function2() { // from class: androidx.compose.material.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return l.o(function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0Var, 54);
                h0Var.J();
            }
            i(u0Var, gVarE, gVarE2, h0Var, 6);
            if (androidx.compose.foundation.r0.a(0, function23, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9208, key = 1737550099, startOffset = 8900)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit m(final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1737550099, i10, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:213)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.c(h0Var, 6))), androidx.compose.runtime.internal.a0.e(-1654653485, true, new Function2() { // from class: androidx.compose.material.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.n(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 9182, key = -1654653485, startOffset = 9001)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1654653485, i10, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:214)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).n(), function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9690, key = 1265552690, startOffset = 9323)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1265552690, i10, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:222)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(a7.f16251a.d(h0Var, 6))), androidx.compose.runtime.internal.a0.e(-2126650894, true, new Function2() { // from class: androidx.compose.material.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.p(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    @androidx.compose.runtime.internal.k0(endOffset = 9664, key = -2126650894, startOffset = 9488)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit p(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2126650894, i10, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:225)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).d(), function2, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(function2, g0Var, function22, function23, j5Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 17775, key = 1271829505, startOffset = 14080)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void r(final float f10, final float f11, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1271829505);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.R(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.R(f11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1271829505, i11, -1, "androidx.compose.material.AlertDialogFlowRow (AlertDialog.kt:349)");
            }
            boolean z10 = ((i11 & 14) == 4) | ((i11 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new b(f10, f11);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int i12 = (i11 >> 6) & 14;
            g0.a aVar = androidx.compose.ui.g0.O;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            int i13 = ((i12 << 6) & 896) | 6;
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
            if (androidx.compose.foundation.r0.a((i13 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.s(f10, f11, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(float f10, float f11, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        r(f10, f11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7477, key = 1483448977, startOffset = 6392)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void t(@qd.l Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.l androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.l androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int i11 = i10 >> 3;
        e0.d(function0, androidx.compose.runtime.internal.a0.e(-309297447, true, new c(function22, function2), h0Var, 54), g0Var, function23, function24, j5Var, j10, j11, lVar, h0Var, (i10 & 14) | 48 | (i10 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11) | (i11 & 234881024), 0);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8229, key = -214309806, startOffset = 7538)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void u(@qd.l Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.l androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.l androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.window.b.a(function0, lVar, androidx.compose.runtime.internal.a0.e(-488319269, true, new d(function2, g0Var, function22, function23, j5Var, j10, j11), h0Var, 54), h0Var, (i10 & 14) | androidx.media3.exoplayer.i5.R0 | ((i10 >> 21) & org.objectweb.asm.w.Y1), 0);
    }
}