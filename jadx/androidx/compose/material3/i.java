package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.material3.i;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aD\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001aÄ\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a£\u0001\u0010\u001e\u001a\u00020\u00012\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a2\u0010\"\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\"\u0010#\"\u001a\u0010(\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u001a\u0010+\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'\"\u0014\u0010-\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010%\"\u0014\u0010/\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010%\"\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102\"\u0014\u00106\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102\"\u0014\u00108\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102\" \u0010>\u001a\b\u0012\u0004\u0012\u00020:098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/window/l;", "properties", "Landroidx/compose/runtime/q;", "content", "o", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "g", "confirmButton", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "m", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JJJJFLandroidx/compose/ui/window/l;Landroidx/compose/runtime/h0;II)V", "buttons", "buttonContentColor", "i", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;JFJJJJLandroidx/compose/runtime/h0;III)V", "mainAxisSpacing", "crossAxisSpacing", "k", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "a", "F", "y", "()F", "DialogMinWidth", "b", "x", "DialogMaxWidth", "c", "ButtonsMainAxisSpacing", "d", "ButtonsCrossAxisSpacing", "Landroidx/compose/foundation/layout/g8;", "e", "Landroidx/compose/foundation/layout/g8;", "DialogPadding", "f", "IconPadding", "TitlePadding", "h", "TextPadding", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/n2;", "Landroidx/compose/runtime/g6;", "z", "()Landroidx/compose/runtime/g6;", "LocalBasicAlertDialogOverride", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,513:1\n75#2:514\n1282#3,6:515\n79#4:521\n77#4,8:522\n86#4,3:539\n89#4,2:548\n93#4:553\n347#5,9:530\n356#5,3:550\n4206#6,6:542\n113#7:554\n113#7:555\n113#7:556\n113#7:557\n113#7:558\n113#7:559\n113#7:560\n113#7:561\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt\n*L\n145#1:514\n381#1:515,6\n381#1:521\n381#1:522,8\n381#1:539,3\n381#1:548,2\n381#1:553\n381#1:530,9\n381#1:550,3\n381#1:542,6\n468#1:554\n469#1:555\n471#1:556\n472#1:557\n475#1:558\n476#1:559\n477#1:560\n478#1:561\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22618h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f22611a = 280;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f22612b = 560;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f22613c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f22614d = 12;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<n2> f22619i = androidx.compose.runtime.y0.l(null, new g(), 1, null);

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,513:1\n87#2:514\n84#2,9:515\n94#2:595\n79#3,6:524\n86#3,3:539\n89#3,2:548\n79#3,6:561\n86#3,3:576\n89#3,2:585\n93#3:590\n93#3:594\n347#4,9:530\n356#4:550\n347#4,9:567\n356#4,3:587\n357#4,2:592\n4206#5,6:542\n4206#5,6:579\n70#6:551\n67#6,9:552\n77#6:591\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1\n*L\n316#1:514\n316#1:515,9\n316#1:595\n316#1:524,6\n316#1:539,3\n316#1:548,2\n359#1:561,6\n359#1:576,3\n359#1:585,2\n359#1:590\n316#1:594\n316#1:530,9\n316#1:550\n359#1:567,9\n359#1:587,3\n316#1:592,2\n316#1:542,6\n359#1:579,6\n359#1:551\n359#1:552,9\n359#1:591\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f22623d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f22624e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f22625f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f22626g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22627h;

        /* JADX INFO: renamed from: androidx.compose.material3.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$1$1\n*L\n319#1:514\n319#1:515,9\n319#1:554\n319#1:524,6\n319#1:539,3\n319#1:548,2\n319#1:553\n319#1:530,9\n319#1:550,3\n319#1:542,6\n*E\n"})
        static final class C0164a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.s0 f22628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22629b;

            /* JADX WARN: Multi-variable type inference failed */
            C0164a(androidx.compose.foundation.layout.s0 s0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f22628a = s0Var;
                this.f22629b = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1128150638, i10, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:318)");
                }
                androidx.compose.foundation.layout.s0 s0Var = this.f22628a;
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, i.f22616f);
                e.a aVar = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.g0 g0VarP = s0Var.p(g0VarQ, aVar.m());
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22629b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarP);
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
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
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$2$1\n*L\n329#1:514\n329#1:515,9\n329#1:554\n329#1:524,6\n329#1:539,3\n329#1:548,2\n329#1:553\n329#1:530,9\n329#1:550,3\n329#1:542,6\n*E\n"})
        static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.s0 f22630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22631b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22632c;

            /* JADX WARN: Multi-variable type inference failed */
            b(androidx.compose.foundation.layout.s0 s0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                this.f22630a = s0Var;
                this.f22631b = function2;
                this.f22632c = function22;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(71284337, i10, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:328)");
                }
                androidx.compose.ui.g0 g0VarP = this.f22630a.p(androidx.compose.foundation.layout.d8.q(androidx.compose.ui.g0.O, i.f22617g), this.f22631b == null ? androidx.compose.ui.e.f31990a.u() : androidx.compose.ui.e.f31990a.m());
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22632c;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarP);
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
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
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
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,513:1\n70#2:514\n67#2,9:515\n77#2:554\n79#3,6:524\n86#3,3:539\n89#3,2:548\n93#3:553\n347#4,9:530\n356#4,3:550\n4206#5,6:542\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogContent$1$1$3$1\n*L\n350#1:514\n350#1:515,9\n350#1:554\n350#1:524,6\n350#1:539,3\n350#1:548,2\n350#1:553\n350#1:530,9\n350#1:550,3\n350#1:542,6\n*E\n"})
        static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.layout.s0 f22633a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22634b;

            /* JADX WARN: Multi-variable type inference failed */
            c(androidx.compose.foundation.layout.s0 s0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f22633a = s0Var;
                this.f22634b = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(705583346, i10, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:349)");
                }
                androidx.compose.foundation.layout.s0 s0Var = this.f22633a;
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(s0Var.g(androidx.compose.ui.g0.O, 1.0f, false), i.f22618h);
                e.a aVar = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.g0 g0VarP = s0Var.p(g0VarQ, aVar.u());
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22634b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarP);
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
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
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, long j10, long j11, long j12, long j13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24) {
            this.f22620a = function2;
            this.f22621b = function22;
            this.f22622c = function23;
            this.f22623d = j10;
            this.f22624e = j11;
            this.f22625f = j12;
            this.f22626g = j13;
            this.f22627h = function24;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g.a aVar;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-652798794, i10, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:315)");
            }
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(aVar2, i.f22615e);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22620a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f22621b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f22622c;
            long j10 = this.f22623d;
            long j11 = this.f22624e;
            long j12 = this.f22625f;
            long j13 = this.f22626g;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f22627h;
            t.n nVarY = androidx.compose.foundation.layout.t.f10416a.y();
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar3.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar4.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            if (function2 == null) {
                h0Var.N(346092326);
            } else {
                h0Var.N(346092327);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), androidx.compose.runtime.internal.a0.e(-1128150638, true, new C0164a(u0Var, function2), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
            }
            h0Var.J();
            if (function22 == null) {
                h0Var.N(346396529);
                h0Var.J();
                aVar = aVar4;
            } else {
                h0Var.N(346396530);
                aVar = aVar4;
                androidx.compose.material3.internal.k3.b(j11, ma0.e(c0.y.f68306a.j(), h0Var, 6), androidx.compose.runtime.internal.a0.e(71284337, true, new b(u0Var, function2, function22), h0Var, 54), h0Var, androidx.media3.exoplayer.i5.R0);
                h0Var.J();
            }
            if (function23 == null) {
                h0Var.N(347174009);
            } else {
                h0Var.N(347174010);
                androidx.compose.material3.internal.k3.b(j12, ma0.e(c0.y.f68306a.n(), h0Var, 6), androidx.compose.runtime.internal.a0.e(705583346, true, new c(u0Var, function23), h0Var, 54), h0Var, androidx.media3.exoplayer.i5.R0);
            }
            h0Var.J();
            androidx.compose.ui.g0 g0VarP = u0Var.p(aVar2, aVar3.s());
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarP);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar.g());
            androidx.compose.material3.internal.k3.b(j13, ma0.e(c0.y.f68306a.d(), h0Var, 6), function24, h0Var, 0);
            if (h.a(h0Var)) {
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
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n34#2,6:514\n70#2,4:520\n70#2,6:524\n75#2:530\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n417#1:514,6\n444#1:520,4\n460#1:524,6\n444#1:530\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f22635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f22636b;

        b(float f10, float f11) {
            this.f22635a = f10;
            this.f22636b = f11;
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
                androidx.compose.foundation.layout.t.f10416a.o().c(h1Var, i10, iArr, h1Var.getLayoutDirection(), iArr2);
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
            int i10;
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            ArrayList arrayList4 = new ArrayList();
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.IntRef intRef4 = new Ref.IntRef();
            float f10 = this.f22635a;
            ArrayList arrayList5 = arrayList4;
            float f11 = this.f22636b;
            int i11 = 0;
            for (int size = list2.size(); i11 < size; size = i10) {
                ArrayList arrayList6 = arrayList;
                androidx.compose.ui.layout.t2 t2VarZ0 = list2.get(i11).Z0(j10);
                int i12 = i11;
                if (g(arrayList5, intRef3, h1Var, f10, j10, t2VarZ0)) {
                    i10 = size;
                    arrayList = arrayList6;
                } else {
                    Ref.IntRef intRef5 = intRef4;
                    ArrayList arrayList7 = arrayList2;
                    ArrayList arrayList8 = arrayList5;
                    Ref.IntRef intRef6 = intRef;
                    ArrayList arrayList9 = arrayList3;
                    i10 = size;
                    arrayList = arrayList6;
                    i(arrayList, intRef2, h1Var, f11, arrayList8, arrayList7, intRef5, arrayList9, intRef6, intRef3);
                    arrayList5 = arrayList8;
                    arrayList2 = arrayList7;
                    intRef4 = intRef5;
                    arrayList3 = arrayList9;
                    intRef = intRef6;
                }
                if (!arrayList5.isEmpty()) {
                    intRef3.f108334a = h1Var.f8(f10) + intRef3.f108334a;
                }
                arrayList5.add(t2VarZ0);
                intRef3.f108334a = t2VarZ0.w1() + intRef3.f108334a;
                intRef4.f108334a = Math.max(intRef4.f108334a, t2VarZ0.t1());
                i11 = i12 + 1;
                list2 = list;
            }
            if (!arrayList5.isEmpty()) {
                ArrayList arrayList10 = arrayList;
                i(arrayList10, intRef2, h1Var, this.f22636b, arrayList5, arrayList2, intRef4, arrayList3, intRef, intRef3);
                intRef2 = intRef2;
                arrayList = arrayList10;
            }
            final int iMax = Math.max(intRef.f108334a, androidx.compose.ui.unit.c.r(j10));
            int iMax2 = Math.max(intRef2.f108334a, androidx.compose.ui.unit.c.q(j10));
            final float f12 = this.f22635a;
            final ArrayList arrayList11 = arrayList3;
            return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new Function1() { // from class: androidx.compose.material3.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i.b.h(arrayList, h1Var, f12, iMax, arrayList11, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f22640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f22641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f22642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f22643g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f22644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f22645i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22646j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22647k;

        /* JADX INFO: compiled from: AlertDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22648a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22649b;

            /* JADX INFO: renamed from: androidx.compose.material3.i$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AlertDialog.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0165a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22650a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22651b;

                /* JADX WARN: Multi-variable type inference failed */
                C0165a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                    this.f22650a = function2;
                    this.f22651b = function22;
                }

                @androidx.compose.runtime.q
                @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                    if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                        h0Var.E();
                        return;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-459506658, i10, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:272)");
                    }
                    Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22650a;
                    if (function2 == null) {
                        h0Var.N(-1102039173);
                    } else {
                        h0Var.N(795734342);
                        function2.invoke(h0Var, 0);
                    }
                    h0Var.J();
                    this.f22651b.invoke(h0Var, 0);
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
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
                this.f22648a = function2;
                this.f22649b = function22;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1367541877, i10, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous> (AlertDialog.kt:268)");
                }
                i.k(i.f22613c, i.f22614d, androidx.compose.runtime.internal.a0.e(-459506658, true, new C0165a(this.f22648a, this.f22649b), h0Var, 54), h0Var, 438);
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
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, long j11, long j12, long j13, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25) {
            this.f22637a = function2;
            this.f22638b = function22;
            this.f22639c = function23;
            this.f22640d = j5Var;
            this.f22641e = j10;
            this.f22642f = f10;
            this.f22643g = j11;
            this.f22644h = j12;
            this.f22645i = j13;
            this.f22646j = function24;
            this.f22647k = function25;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(527420759, i10, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous> (AlertDialog.kt:266)");
            }
            i.i(androidx.compose.runtime.internal.a0.e(1367541877, true, new a(this.f22646j, this.f22647k), h0Var, 54), null, this.f22637a, this.f22638b, this.f22639c, this.f22640d, this.f22641e, this.f22642f, r6.r(c0.y.f68306a.c(), h0Var, 6), this.f22643g, this.f22644h, this.f22645i, h0Var, 6, 0, 2);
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
        float f10 = 24;
        f22615e = androidx.compose.foundation.layout.d8.f(f10);
        float f11 = 16;
        f22616f = androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 0.0f, f11, 7, null);
        f22617g = androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 0.0f, f11, 7, null);
        f22618h = androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 0.0f, f10, 7, null);
    }

    public static n2 b() {
        return sb.f27121a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Deprecated(message = "Use BasicAlertDialog instead", replaceWith = @ReplaceWith(expression = "BasicAlertDialog(onDismissRequest, modifier, properties, content)", imports = {}))
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.window.l lVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final androidx.compose.ui.window.l lVar2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(402506956);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else if ((i10 & 6) == 0) {
            function02 = function0;
            i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
        } else {
            function02 = function0;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i12 |= h0VarA0.M(lVar) ? 256 : 128;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                    function22 = function2;
                } else {
                    function22 = function2;
                    if ((i10 & 3072) == 0) {
                        i12 |= h0VarA0.t0(function22) ? 2048 : 1024;
                    }
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    androidx.compose.ui.window.l lVar3 = i13 != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(402506956, i12, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:215)");
                    }
                    o(function02, g0Var4, lVar3, function22, h0VarA0, i12 & 8190, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    lVar2 = lVar3;
                } else {
                    h0VarA0.E();
                    lVar2 = lVar;
                    g0Var3 = g0Var2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return i.h(function0, g0Var3, lVar2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            if ((i11 & 8) != 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        if ((i11 & 8) != 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.window.l lVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(function0, g0Var, lVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.l final androidx.compose.ui.graphics.j5 j5Var, final long j10, final float f10, final long j11, final long j12, final long j13, final long j14, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        long j15;
        int i14;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1378716401);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i15 = i12 & 2;
        if (i15 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
                function25 = function22;
            } else {
                function25 = function22;
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i13 |= h0VarA0.t0(function25) ? 256 : 128;
                }
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    function26 = function23;
                    i13 |= h0VarA0.t0(function26) ? 2048 : 1024;
                }
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function27 = function24;
                        i13 |= h0VarA0.t0(function27) ? 16384 : 8192;
                    }
                    if ((i12 & 32) == 0) {
                        i13 |= n.c.f61245m;
                    } else {
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(j5Var) ? 131072 : 65536;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                            j15 = j10;
                        } else {
                            j15 = j10;
                            if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.U(j15) ? 1048576 : 524288;
                            }
                        }
                        if ((i12 & 128) != 0) {
                            i13 |= 12582912;
                        } else {
                            if ((i10 & 12582912) == 0) {
                                i13 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                            }
                            if ((i12 & 256) == 0) {
                                i13 |= 100663296;
                            } else if ((i10 & 100663296) == 0) {
                                i13 |= h0VarA0.U(j11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i12 & 512) == 0) {
                                i13 |= 805306368;
                            } else if ((i10 & 805306368) == 0) {
                                i13 |= h0VarA0.U(j12) ? 536870912 : 268435456;
                            }
                            if ((i12 & 1024) == 0) {
                                i14 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i14 = i11 | (h0VarA0.U(j13) ? 4 : 2);
                            } else {
                                i14 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                if ((i11 & 48) == 0) {
                                    i14 |= h0VarA0.U(j14) ? 32 : 16;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
                                    androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1378716401, i13, i14, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:308)");
                                    }
                                    int i16 = i13 >> 12;
                                    t10.c(g0Var4, j5Var, j15, 0L, f10, 0.0f, null, androidx.compose.runtime.internal.a0.e(-652798794, true, new a(function25, function26, function27, j12, j13, j14, j11, function2), h0VarA0, 54), h0VarA0, ((i13 >> 3) & 14) | 12582912 | (i16 & org.objectweb.asm.w.Y1) | (i16 & 896) | ((i13 >> 9) & 57344), 104);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                } else {
                                    h0VarA0.E();
                                    g0Var3 = g0Var2;
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return i.j(function2, g0Var3, function22, function23, function24, j5Var, j10, f10, j11, j12, j13, j14, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i14 |= 48;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i12 & 256) == 0) {
                        }
                        if ((i12 & 512) == 0) {
                        }
                        if ((i12 & 1024) == 0) {
                        }
                        if ((i12 & 2048) != 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    if ((i12 & 64) != 0) {
                    }
                    if ((i12 & 128) != 0) {
                    }
                    if ((i12 & 256) == 0) {
                    }
                    if ((i12 & 512) == 0) {
                    }
                    if ((i12 & 1024) == 0) {
                    }
                    if ((i12 & 2048) != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function27 = function24;
                if ((i12 & 32) == 0) {
                }
                if ((i12 & 64) != 0) {
                }
                if ((i12 & 128) != 0) {
                }
                if ((i12 & 256) == 0) {
                }
                if ((i12 & 512) == 0) {
                }
                if ((i12 & 1024) == 0) {
                }
                if ((i12 & 2048) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            function26 = function23;
            if ((i12 & 16) != 0) {
            }
            function27 = function24;
            if ((i12 & 32) == 0) {
            }
            if ((i12 & 64) != 0) {
            }
            if ((i12 & 128) != 0) {
            }
            if ((i12 & 256) == 0) {
            }
            if ((i12 & 512) == 0) {
            }
            if ((i12 & 1024) == 0) {
            }
            if ((i12 & 2048) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i12 & 4) == 0) {
        }
        if ((i12 & 8) == 0) {
        }
        function26 = function23;
        if ((i12 & 16) != 0) {
        }
        function27 = function24;
        if ((i12 & 32) == 0) {
        }
        if ((i12 & 64) != 0) {
        }
        if ((i12 & 128) != 0) {
        }
        if ((i12 & 256) == 0) {
        }
        if ((i12 & 512) == 0) {
        }
        if ((i12 & 1024) == 0) {
        }
        if ((i12 & 2048) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i14 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, long j11, long j12, long j13, long j14, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        i(function2, g0Var, function22, function23, function24, j5Var, j10, f10, j11, j12, j13, j14, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void k(final float f10, final float f11, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-917637668);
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
                androidx.compose.runtime.j0.Q(-917637668, i11, -1, "androidx.compose.material3.AlertDialogFlowRow (AlertDialog.kt:379)");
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.l(f10, f11, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(float f10, float f11, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(f10, f11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void m(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final androidx.compose.ui.g0 g0Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.l final androidx.compose.ui.graphics.j5 j5Var, final long j10, final long j11, final long j12, final long j13, final float f10, @qd.l final androidx.compose.ui.window.l lVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i13;
        float f11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-867616355);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            function26 = function2;
            i12 |= h0VarA0.t0(function26) ? 32 : 16;
        } else {
            function26 = function2;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function27 = function22;
            i12 |= h0VarA0.t0(function27) ? 2048 : 1024;
        } else {
            function27 = function22;
        }
        if ((i10 & 24576) == 0) {
            function28 = function23;
            i12 |= h0VarA0.t0(function28) ? 16384 : 8192;
        } else {
            function28 = function23;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function25) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.U(j10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.U(j11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.U(j12) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.U(j13) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            f11 = f10;
            i13 |= h0VarA0.R(f11) ? 256 : 128;
        } else {
            f11 = f10;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.M(lVar) ? 2048 : 1024;
        }
        int i14 = i13;
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i14 & 1171) == 1170) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-867616355, i12, i14, "androidx.compose.material3.AlertDialogImpl (AlertDialog.kt:260)");
            }
            o(function0, g0Var, lVar, androidx.compose.runtime.internal.a0.e(527420759, true, new c(function28, function24, function25, j5Var, j10, f11, j11, j12, j13, function27, function26), h0VarA0, 54), h0VarA0, (i12 & 14) | 3072 | ((i12 >> 3) & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896), 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.n(function0, function2, g0Var, function22, function23, function24, function25, j5Var, j10, j11, j12, j13, f10, lVar, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function2 function24, Function2 function25, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, long j12, long j13, float f10, androidx.compose.ui.window.l lVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(function0, function2, g0Var, function22, function23, function24, function25, j5Var, j10, j11, j12, j13, f10, lVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.window.l lVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.window.l lVar2;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(24925658);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    lVar2 = lVar;
                    i12 |= h0VarA0.M(lVar2) ? 256 : 128;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    g0Var3 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if (i13 != 0) {
                        lVar2 = new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null);
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(24925658, i12, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:143)");
                    }
                    ((n2) h0VarA0.f0(f22619i)).a(new o2(function0, g0Var3, lVar2, function2), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                }
                final androidx.compose.ui.window.l lVar3 = lVar2;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var4 = g0Var3;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return i.p(function0, g0Var4, lVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            lVar2 = lVar;
            if ((i11 & 8) != 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            final androidx.compose.ui.window.l lVar32 = lVar2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        lVar2 = lVar;
        if ((i11 & 8) != 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        final androidx.compose.ui.window.l lVar322 = lVar2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.ui.window.l lVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(function0, g0Var, lVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final n2 q() {
        return sb.f27121a;
    }

    public static final float x() {
        return f22612b;
    }

    public static final float y() {
        return f22611a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<n2> z() {
        return f22619i;
    }
}