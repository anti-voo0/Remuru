package androidx.compose.material3;

import androidx.compose.material3.d60;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TimePickerDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a·\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u009f\u0001\u0010\u0016\u001a\u00020\u00012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aS\u0010\u0019\u001a\u00020\u00012\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/runtime/q;", "confirmButton", "title", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/window/l;", "properties", "modeToggleButton", "dismissButton", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "f", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "actions", "d", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,336:1\n1282#2,6:337\n79#3:343\n77#3,8:344\n86#3,3:361\n89#3,2:370\n93#3:375\n347#4,9:352\n356#4,3:372\n4206#5,6:364\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt\n*L\n139#1:337,6\n235#1:343\n235#1:344,8\n235#1:361,3\n235#1:370,2\n235#1:375\n235#1:352,9\n235#1:372,3\n235#1:364,6\n*E\n"})
public final class d60 {

    /* JADX INFO: compiled from: TimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$content$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,336:1\n70#2:337\n67#2,9:338\n77#2:377\n70#2:378\n67#2,9:379\n77#2:418\n79#3,6:347\n86#3,3:362\n89#3,2:371\n93#3:376\n79#3,6:388\n86#3,3:403\n89#3,2:412\n93#3:417\n79#3,6:429\n86#3,3:444\n89#3,2:453\n93#3:458\n347#4,9:353\n356#4,3:373\n347#4,9:394\n356#4,3:414\n347#4,9:435\n356#4,3:455\n4206#5,6:365\n4206#5,6:406\n4206#5,6:447\n87#6:419\n84#6,9:420\n94#6:459\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$content$1\n*L\n134#1:337\n134#1:338,9\n134#1:377\n135#1:378\n135#1:379,9\n135#1:418\n134#1:347,6\n134#1:362,3\n134#1:371,2\n134#1:376\n135#1:388,6\n135#1:403,3\n135#1:412,2\n135#1:417\n136#1:429,6\n136#1:444,3\n136#1:453,2\n136#1:458\n134#1:353,9\n134#1:373,3\n135#1:394,9\n135#1:414,3\n136#1:435,9\n136#1:455,3\n134#1:365,6\n135#1:406,6\n136#1:447,6\n136#1:419\n136#1:420,9\n136#1:459\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21376c;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f21374a = function3;
            this.f21375b = function2;
            this.f21376c = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(468305759, i10, -1, "androidx.compose.material3.TimePickerCustomLayout.<anonymous> (TimePickerDialog.kt:133)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "title");
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21375b;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            function2.invoke(h0Var, 0);
            h0Var.y();
            androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "actions");
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f21376c;
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarB2);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK2, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
            function22.invoke(h0Var, 0);
            h0Var.y();
            androidx.compose.ui.g0 g0VarB3 = androidx.compose.ui.layout.n0.b(aVar, "timePickerContent");
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21374a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), aVar2.u(), h0Var, 0);
            int iJ3 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarB3);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B3);
            } else {
                h0Var.v();
            }
            Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0Var, f1VarB, h0Var, z0VarU3);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0Var, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN3, aVar3.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,336:1\n563#2,2:337\n34#2,6:339\n565#2:345\n563#2,2:346\n34#2,6:348\n565#2:354\n563#2,2:355\n34#2,6:357\n565#2:363\n113#3:364\n113#3:365\n113#3:366\n113#3:367\n113#3:368\n113#3:369\n113#3:370\n113#3:371\n113#3:372\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n*L\n140#1:337,2\n140#1:339,6\n140#1:345\n141#1:346,2\n141#1:348,6\n141#1:354\n142#1:355,2\n142#1:357,6\n142#1:363\n144#1:364\n145#1:365\n146#1:366\n147#1:367\n148#1:368\n149#1:369\n151#1:370\n152#1:371\n207#1:372\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21377a = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(boolean z10, int i10, androidx.compose.ui.layout.t2 t2Var, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, int i13, int i14, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var3, int i15, int i16, int i17, int i18, t2.a aVar) {
            if (z10) {
                int iT1 = i13 - ((t2Var2.t1() + ((t2Var.t1() + i10) + i11)) + i12);
                int iF8 = i13 >= i14 ? h1Var.f8(16) : 0;
                t2.a.P(aVar, t2Var3, i15, i15, 0.0f, 4, null);
                int i19 = iT1 / 2;
                int i20 = i10 + i19;
                t2.a.P(aVar, t2Var, i16, i20, 0.0f, 4, null);
                t2.a.P(aVar, t2Var2, i16, (((t2Var.t1() + i20) + i11) - iF8) + i19, 0.0f, 4, null);
            } else {
                t2.a.P(aVar, t2Var3, i15, i17, 0.0f, 4, null);
                int iA = androidx.compose.material.o3.a(t2Var, i18, 2);
                int iT12 = t2Var3.t1() + i17;
                t2.a.P(aVar, t2Var, iA, iT12, 0.0f, 4, null);
                t2.a.P(aVar, t2Var2, androidx.compose.material.o3.a(t2Var2, i18, 2), t2Var.t1() + iT12, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int i10;
            boolean z10;
            int iT1;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            int size = list.size();
            int i11 = 0;
            while (i11 < size) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i11);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "title")) {
                    List<? extends androidx.compose.ui.layout.e1> list2 = list;
                    int size2 = list2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "timePickerContent")) {
                            int size3 = list2.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                androidx.compose.ui.layout.e1 e1Var3 = list.get(i13);
                                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "actions")) {
                                    float f10 = 24;
                                    final int iF8 = h1Var2.f8(f10);
                                    final int iF82 = h1Var2.f8(androidx.media3.exoplayer.i5.R0);
                                    final int iF83 = h1Var2.f8(f10);
                                    final int iF84 = h1Var2.f8(16);
                                    final int iF85 = h1Var2.f8(4);
                                    final int iF86 = h1Var2.f8(8);
                                    final int iF87 = h1Var2.f8(f10);
                                    int iF88 = h1Var2.f8(f10);
                                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var2.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null));
                                    if (t2VarZ0.w1() <= t2VarZ0.t1() || t2VarZ0.t1() < MathKt.b1(h1Var2.va(t70.I1()))) {
                                        i10 = iF88;
                                        z10 = false;
                                    } else {
                                        i10 = iF88;
                                        z10 = true;
                                    }
                                    final int iW1 = (iF8 * 2) + (z10 ? t2VarZ0.w1() : t2VarZ0.w1());
                                    final boolean z11 = z10;
                                    final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var3.Z0(androidx.compose.ui.unit.c.d(j10, 0, t2VarZ0.w1(), 0, 0, 8, null));
                                    final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, t2VarZ0.w1(), 0, 0, 8, null));
                                    if (z11) {
                                        iT1 = t2VarZ02.t1() + t2VarZ0.t1() + iF86 + iF84 + iF85;
                                        if (androidx.compose.ui.unit.c.i(j10)) {
                                            iT1 = androidx.compose.ui.unit.c.o(j10);
                                        }
                                    } else {
                                        iT1 = i10 + t2VarZ02.t1() + t2VarZ0.t1() + t2VarZ03.t1() + iF87;
                                    }
                                    final int i14 = iT1;
                                    return androidx.compose.ui.layout.h1.h8(h1Var, iW1, i14, null, new Function1() { // from class: androidx.compose.material3.e60
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return d60.b.g(z11, iF84, t2VarZ0, iF85, t2VarZ02, iF86, i14, iF82, h1Var, t2VarZ03, iF83, iF8, iF87, iW1, (t2.a) obj);
                                        }
                                    }, 4, null);
                                }
                                i13++;
                                h1Var2 = h1Var;
                            }
                            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                        }
                        i12++;
                        h1Var2 = h1Var;
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                i11++;
                h1Var2 = h1Var;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: TimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21381d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21382e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f21383f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f21384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21385h;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, long j10, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f21378a = function2;
            this.f21379b = function22;
            this.f21380c = g0Var;
            this.f21381d = function23;
            this.f21382e = function24;
            this.f21383f = j5Var;
            this.f21384g = j10;
            this.f21385h = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(296331566, i10, -1, "androidx.compose.material3.TimePickerDialog.<anonymous> (TimePickerDialog.kt:81)");
            }
            d60.g(this.f21378a, this.f21379b, this.f21380c, this.f21381d, this.f21382e, this.f21383f, this.f21384g, this.f21385h, h0Var, 0, 0);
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

    /* JADX INFO: compiled from: TimePickerDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21390e;

        /* JADX INFO: compiled from: TimePickerDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerDialogLayout$1$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,336:1\n99#2:337\n96#2,9:338\n106#2:377\n79#3,6:347\n86#3,3:362\n89#3,2:371\n93#3:376\n347#4,9:353\n356#4,3:373\n4206#5,6:365\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerDialogLayout$1$1\n*L\n114#1:337\n114#1:338,9\n114#1:377\n114#1:347,6\n114#1:362,3\n114#1:371,2\n114#1:376\n114#1:353,9\n114#1:373,3\n114#1:365,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21392b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21393c;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23) {
                this.f21391a = function2;
                this.f21392b = function22;
                this.f21393c = function23;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(2122920701, i10, -1, "androidx.compose.material3.TimePickerDialogLayout.<anonymous>.<anonymous> (TimePickerDialog.kt:113)");
                }
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(aVar, 0.0f, 1, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21391a;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f21392b;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f21393c;
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.w(), h0Var, 0);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarH);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
                if (function2 == null) {
                    h0Var.N(675833080);
                } else {
                    h0Var.N(2100011049);
                    function2.invoke(h0Var, 0);
                }
                h0Var.J();
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.f9.q(h9Var, aVar, 1.0f, false, 2, null), h0Var, 0);
                if (function22 == null) {
                    h0Var.N(675935256);
                } else {
                    h0Var.N(2100014345);
                    function22.invoke(h0Var, 0);
                }
                h0Var.J();
                if (androidx.compose.material.sb.a(function23, h0Var, 0)) {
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
        d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24) {
            this.f21386a = function2;
            this.f21387b = function3;
            this.f21388c = function22;
            this.f21389d = function23;
            this.f21390e = function24;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1522143641, i10, -1, "androidx.compose.material3.TimePickerDialogLayout.<anonymous> (TimePickerDialog.kt:110)");
            }
            d60.d(this.f21386a, androidx.compose.runtime.internal.a0.e(2122920701, true, new a(this.f21388c, this.f21389d, this.f21390e), h0Var, 54), this.f21387b, h0Var, 48);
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

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-493479138);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-493479138, i11, -1, "androidx.compose.material3.TimePickerCustomLayout (TimePickerDialog.kt:130)");
            }
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(468305759, true, new a(function3, function2, function22), h0VarA0, 54);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = b.f21377a;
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) gVarE).invoke(h0VarA0, androidx.compose.material.j.a(aVar2, h0VarA0, g0VarN, 6));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.a60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return d60.e(function2, function22, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function2 function2, Function2 function22, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d(function2, function22, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0108  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.window.l lVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.window.l lVar2;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.window.l lVar3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarI;
        long jG;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        int i19;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(951250327);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function25 = function2;
        } else {
            function25 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function25) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                function26 = function22;
                i12 |= h0VarA0.t0(function26) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        lVar2 = lVar;
                        i12 |= h0VarA0.M(lVar2) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            function27 = function23;
                            i12 |= h0VarA0.t0(function27) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 == 0) {
                            if ((1572864 & i10) == 0) {
                                function28 = function24;
                                i12 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                            }
                            if ((i10 & 12582912) == 0) {
                                i12 |= ((i11 & 128) == 0 && h0VarA0.M(j5Var)) ? 8388608 : 4194304;
                            }
                            if ((i10 & 100663296) != 0) {
                                i17 = i12 | (((i11 & 256) == 0 && h0VarA0.U(j10)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                            } else {
                                i17 = i12;
                            }
                            int i20 = i17;
                            if ((i11 & 512) == 0) {
                                i18 = i20 | 805306368;
                            } else if ((i10 & 805306368) == 0) {
                                i18 = i20 | (h0VarA0.t0(function3) ? 536870912 : 268435456);
                            } else {
                                i18 = i20;
                            }
                            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                lVar3 = lVar2;
                                function29 = function27;
                                function210 = function28;
                                j5Var2 = j5Var;
                                j11 = j10;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i13 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    androidx.compose.ui.window.l lVar4 = i14 != 0 ? new androidx.compose.ui.window.l(false, false, false, 3, (DefaultConstructorMarker) null) : lVar2;
                                    if (i15 != 0) {
                                        function27 = null;
                                    }
                                    if (i16 != 0) {
                                        function28 = null;
                                    }
                                    if ((i11 & 128) != 0) {
                                        j5VarI = z50.f29357a.i(h0VarA0, 6);
                                        i18 &= -29360129;
                                    } else {
                                        j5VarI = j5Var;
                                    }
                                    if ((i11 & 256) != 0) {
                                        i18 &= -234881025;
                                        j5Var3 = j5VarI;
                                        jG = z50.f29357a.g(h0VarA0, 6);
                                    } else {
                                        jG = j10;
                                        j5Var3 = j5VarI;
                                    }
                                    function211 = function27;
                                    i19 = i18;
                                    lVar2 = lVar4;
                                    g0Var4 = g0Var2;
                                    function212 = function28;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 128) != 0) {
                                        i18 &= -29360129;
                                    }
                                    if ((i11 & 256) != 0) {
                                        i18 &= -234881025;
                                    }
                                    j5Var3 = j5Var;
                                    jG = j10;
                                    function211 = function27;
                                    function212 = function28;
                                    i19 = i18;
                                    g0Var4 = g0Var2;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(951250327, i19, -1, "androidx.compose.material3.TimePickerDialog (TimePickerDialog.kt:79)");
                                }
                                androidx.compose.ui.window.b.a(function0, lVar2, androidx.compose.runtime.internal.a0.e(296331566, true, new c(function25, function26, g0Var4, function211, function212, j5Var3, jG, function3), h0VarA0, 54), h0VarA0, ((i19 >> 9) & org.objectweb.asm.w.Y1) | (i19 & 14) | androidx.media3.exoplayer.i5.R0, 0);
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                lVar3 = lVar2;
                                g0Var3 = g0Var4;
                                function29 = function211;
                                function210 = function212;
                                j5Var2 = j5Var3;
                                j11 = jG;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c60
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return d60.i(function0, function2, function22, g0Var3, lVar3, function29, function210, j5Var2, j11, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 1572864;
                        function28 = function24;
                        if ((i10 & 12582912) == 0) {
                        }
                        if ((i10 & 100663296) != 0) {
                        }
                        int i202 = i17;
                        if ((i11 & 512) == 0) {
                        }
                        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function27 = function23;
                    i16 = i11 & 64;
                    if (i16 == 0) {
                    }
                    function28 = function24;
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) != 0) {
                    }
                    int i2022 = i17;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                lVar2 = lVar;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                function27 = function23;
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                function28 = function24;
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) != 0) {
                }
                int i20222 = i17;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            lVar2 = lVar;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            function27 = function23;
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            function28 = function24;
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) != 0) {
            }
            int i202222 = i17;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        function26 = function22;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        lVar2 = lVar;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        function27 = function23;
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        function28 = function24;
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) != 0) {
        }
        int i2022222 = i17;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.ui.graphics.j5 j5VarI;
        long jG;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final long j11;
        androidx.compose.runtime.o7 o7VarC0;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-401873644);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function25 = function22;
                i12 |= h0VarA0.t0(function25) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function26 = function23;
                        i12 |= h0VarA0.t0(function26) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            function27 = function24;
                            i12 |= h0VarA0.t0(function27) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            if ((i11 & 32) == 0) {
                                j5VarI = j5Var;
                                int i19 = h0VarA0.M(j5VarI) ? 131072 : 65536;
                                i12 |= i19;
                            } else {
                                j5VarI = j5Var;
                            }
                            i12 |= i19;
                        } else {
                            j5VarI = j5Var;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                jG = j10;
                                int i20 = h0VarA0.U(jG) ? 1048576 : 524288;
                                i12 |= i20;
                            } else {
                                jG = j10;
                            }
                            i12 |= i20;
                        } else {
                            jG = j10;
                        }
                        if ((i11 & 128) == 0) {
                            if ((i10 & 12582912) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                            }
                            i16 = i12;
                            if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function28 = function26;
                                function29 = function27;
                                j11 = jG;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i13 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i14 != 0) {
                                        function26 = null;
                                    }
                                    if (i15 != 0) {
                                        function27 = null;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i17 = i16 & (-458753);
                                        j5VarI = z50.f29357a.i(h0VarA0, 6);
                                    } else {
                                        i17 = i16;
                                    }
                                    if ((i11 & 64) != 0) {
                                        jG = z50.f29357a.g(h0VarA0, 6);
                                        i18 = i17 & (-3670017);
                                    } else {
                                        i18 = i17;
                                    }
                                } else {
                                    h0VarA0.E();
                                    i18 = (i11 & 32) != 0 ? i16 & (-458753) : i16;
                                    if ((i11 & 64) != 0) {
                                        i18 &= -3670017;
                                    }
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-401873644, i18, -1, "androidx.compose.material3.TimePickerDialogLayout (TimePickerDialog.kt:104)");
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = function27;
                                long j12 = jG;
                                h0Var2 = h0VarA0;
                                t10.c(androidx.compose.foundation.y.c(g0Var2, jG, j5VarI), j5VarI, 0L, 0L, c0.y.f68306a.g(), 0.0f, null, androidx.compose.runtime.internal.a0.e(1522143641, true, new d(function25, function3, function26, function210, function2), h0VarA0, 54), h0Var2, ((i18 >> 12) & org.objectweb.asm.w.Y1) | 12607488, 108);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function28 = function26;
                                j11 = j12;
                                function29 = function210;
                            }
                            final androidx.compose.ui.g0 g0Var3 = g0Var2;
                            final androidx.compose.ui.graphics.j5 j5Var2 = j5VarI;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.b60
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return d60.h(function2, function22, g0Var3, function28, function29, j5Var2, j11, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i16 = i12;
                        if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
                        }
                        final androidx.compose.ui.g0 g0Var32 = g0Var2;
                        final androidx.compose.ui.graphics.j5 j5Var22 = j5VarI;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function27 = function24;
                    if ((196608 & i10) == 0) {
                    }
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i11 & 128) == 0) {
                    }
                    i16 = i12;
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var322 = g0Var2;
                    final androidx.compose.ui.graphics.j5 j5Var222 = j5VarI;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function26 = function23;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                function27 = function24;
                if ((196608 & i10) == 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if ((i11 & 128) == 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var3222 = g0Var2;
                final androidx.compose.ui.graphics.j5 j5Var2222 = j5VarI;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function26 = function23;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            function27 = function24;
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if ((i11 & 128) == 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var32222 = g0Var2;
            final androidx.compose.ui.graphics.j5 j5Var22222 = j5VarI;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        function25 = function22;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function26 = function23;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        function27 = function24;
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if ((i11 & 128) == 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i16 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var322222 = g0Var2;
        final androidx.compose.ui.graphics.j5 j5Var222222 = j5VarI;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, long j10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(function2, function22, g0Var, function23, function24, j5Var, j10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0, Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, androidx.compose.ui.window.l lVar, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, long j10, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(function0, function2, function22, g0Var, lVar, function23, function24, j5Var, j10, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}