package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.compose.ui.layout.t2;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a¤\u0002\u0010(\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u0013\b\u0002\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\u0013\b\u0002\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0013\b\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162 \b\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b(\u0010)\u001a\u009c\u0002\u0010*\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u0013\b\u0002\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\u0013\b\u0002\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0013\b\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162 \b\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b*\u0010+\u001a¥\u0001\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00142\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b.2\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b.2\u0016\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b.2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b.2\u0006\u0010\b\u001a\u00020\u00072\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b.H\u0003¢\u0006\u0004\b1\u00102\"\"\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0014\u0010<\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Landroidx/compose/material/w9;", "drawerState", "Landroidx/compose/material/gk;", "snackbarHostState", "Landroidx/compose/material/bi;", "E", "(Landroidx/compose/material/w9;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/bi;", "Landroidx/compose/foundation/layout/qa;", "contentWindowInsets", "Landroidx/compose/ui/g0;", "modifier", "scaffoldState", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "topBar", "bottomBar", "Lkotlin/Function1;", "snackbarHost", "floatingActionButton", "Landroidx/compose/material/eb;", "floatingActionButtonPosition", "", "isFloatingActionButtonDocked", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "drawerContent", "drawerGesturesEnabled", "Landroidx/compose/ui/graphics/j5;", "drawerShape", "Landroidx/compose/ui/unit/i;", "drawerElevation", "Landroidx/compose/ui/graphics/h2;", "drawerBackgroundColor", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "Landroidx/compose/foundation/layout/g8;", "content", "p", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "o", "(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "isFabDocked", "fabPosition", "Landroidx/compose/ui/n0;", "snackbar", "fab", "q", "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material/db;", "a", "Landroidx/compose/runtime/g6;", "D", "()Landroidx/compose/runtime/g6;", "LocalFabPlacement", "b", "F", "FabSpacing", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,583:1\n1047#2,6:584\n1047#2,6:590\n1047#2,6:596\n1047#2,6:603\n1047#2,6:609\n1047#2,6:615\n113#3:602\n113#3:756\n113#3:767\n34#4,6:621\n34#4,6:627\n34#4,6:633\n34#4,6:639\n34#4,6:645\n150#4,3:651\n34#4,6:654\n153#4:660\n168#4,13:661\n150#4,3:674\n34#4,6:677\n153#4:683\n168#4,13:684\n150#4,3:697\n34#4,6:700\n153#4:706\n168#4,13:707\n168#4,13:720\n150#4,3:733\n34#4,6:736\n153#4:742\n168#4,13:743\n150#4,3:757\n34#4,6:760\n153#4:766\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n*L\n73#1:584,6\n74#1:590,6\n199#1:596,6\n385#1:603,6\n401#1:609,6\n204#1:615,6\n326#1:602\n521#1:756\n574#1:767\n542#1:621,6\n543#1:627,6\n544#1:633,6\n546#1:639,6\n548#1:645,6\n408#1:651,3\n408#1:654,6\n408#1:660\n412#1:661,13\n415#1:674,3\n415#1:677,6\n415#1:683\n425#1:684,13\n428#1:697,3\n428#1:700,6\n428#1:706\n439#1:707,13\n440#1:720,13\n482#1:733,3\n482#1:736,6\n482#1:742\n484#1:743,13\n537#1:757,3\n537#1:760,6\n537#1:766\n*E\n"})
public final class zh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<db> f20099a = new androidx.compose.runtime.e9(new mh(), null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f20100b = 16;

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/material/zh$a", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "<set-?>", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/compose/foundation/layout/g8;", "f", "(Landroidx/compose/foundation/layout/g8;)V", "paddingHolder", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,583:1\n113#2:584\n85#3:585\n117#3,2:586\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt$ScaffoldLayout$contentPadding$1$1\n*L\n387#1:584\n387#1:585\n387#1:586,2\n*E\n"})
    public static final class a implements androidx.compose.foundation.layout.g8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.compose.runtime.e5 f20101b = androidx.compose.runtime.y8.g(androidx.compose.foundation.layout.d8.f(0), null, 2, null);

        a() {
        }

        @Override // androidx.compose.foundation.layout.g8
        public float a() {
            return e().a();
        }

        @Override // androidx.compose.foundation.layout.g8
        public float b(androidx.compose.ui.unit.x xVar) {
            return e().b(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float c(androidx.compose.ui.unit.x xVar) {
            return e().c(xVar);
        }

        @Override // androidx.compose.foundation.layout.g8
        public float d() {
            return e().d();
        }

        public final androidx.compose.foundation.layout.g8 e() {
            return (androidx.compose.foundation.layout.g8) this.f20101b.getValue();
        }

        public final void f(androidx.compose.foundation.layout.g8 g8Var) {
            this.f20101b.setValue(g8Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10567, key = 545329543, startOffset = 10518)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit A(Function3 function3, bi biVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(545329543, i10, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:217)");
            }
            function3.r(biVar.b(), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11221, key = -1888468172, startOffset = 11202)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit B(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1888468172, i10, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:235)");
            }
            function3.r(androidx.compose.ui.g0.O, h0Var, 54);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, bi biVar, Function2 function2, Function2 function22, Function3 function3, Function2 function23, int i10, boolean z10, Function3 function32, boolean z11, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, long j13, long j14, Function3 function33, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        p(qaVar, g0Var, biVar, function2, function22, function3, function23, i10, z10, function32, z11, j5Var, f10, j10, j11, j12, j13, j14, function33, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<db> D() {
        return f20099a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3071, key = 1569641925, startOffset = 2818)
    @qd.l
    @androidx.compose.runtime.q
    public static final bi E(@qd.m w9 w9Var, @qd.m gk gkVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            w9Var = o9.u0(x9.Closed, null, h0Var, 6, 2);
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new gk();
                h0Var.h0(objR0);
            }
            gkVar = (gk) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1569641925, i10, -1, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:73)");
        }
        Object objR02 = h0Var.r0();
        if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new bi(w9Var, gkVar);
            h0Var.h0(objR02);
        }
        bi biVar = (bi) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return biVar;
    }

    public static /* synthetic */ db f() {
        return null;
    }

    private static final db n() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    @androidx.compose.runtime.internal.k0(endOffset = 16658, key = 1135600301, startOffset = 15126)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.m androidx.compose.ui.g0 g0Var, @qd.m bi biVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, int i10, boolean z10, @qd.m Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, long j13, long j14, @qd.l final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        androidx.compose.ui.g0 g0Var2;
        int i14;
        bi biVarE;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2K;
        int i16;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3P;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2I;
        int i18;
        int iB;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        long j15;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final long j16;
        final long j17;
        final long j18;
        final long j19;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final androidx.compose.ui.g0 g0Var3;
        final bi biVar2;
        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final int i28;
        final boolean z12;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f11;
        final long j20;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarC;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        int i29;
        androidx.compose.ui.graphics.j5 j5Var3;
        long jN;
        long jD;
        int i30;
        long jD2;
        long jC;
        int i31;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37;
        int i32;
        boolean z14;
        long j21;
        long j22;
        long j23;
        long jD3;
        int i33;
        float f12;
        int i34;
        long j24;
        androidx.compose.ui.g0 g0Var4;
        bi biVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        boolean z15;
        androidx.compose.ui.graphics.j5 j5Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function38;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1135600301);
        int i35 = i13 & 1;
        if (i35 != 0) {
            i14 = i11 | 6;
            g0Var2 = g0Var;
        } else if ((i11 & 6) == 0) {
            g0Var2 = g0Var;
            i14 = (h0VarA0.M(g0Var2) ? 4 : 2) | i11;
        } else {
            g0Var2 = g0Var;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            if ((i13 & 2) == 0) {
                biVarE = biVar;
                int i36 = h0VarA0.M(biVarE) ? 32 : 16;
                i14 |= i36;
            } else {
                biVarE = biVar;
            }
            i14 |= i36;
        } else {
            biVarE = biVar;
        }
        int i37 = i13 & 4;
        if (i37 != 0) {
            i14 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                i14 |= h0VarA0.t0(function2) ? 256 : 128;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    function2K = function22;
                    i14 |= h0VarA0.t0(function2K) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        function3P = function3;
                        i14 |= h0VarA0.t0(function3P) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        function2I = function23;
                    } else {
                        function2I = function23;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.t0(function2I) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        iB = i10;
                    } else {
                        iB = i10;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.T(iB) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.P(z10) ? 8388608 : 4194304;
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function32) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 != 0) {
                            i14 |= 805306368;
                        } else {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.P(z11) ? 536870912 : 268435456;
                            }
                            if ((i12 & 6) != 0) {
                                i24 = i12 | (((i13 & 1024) == 0 && h0VarA0.M(j5Var)) ? 4 : 2);
                            } else {
                                i24 = i12;
                            }
                            i25 = i13 & 2048;
                            if (i25 != 0) {
                                if ((i12 & 48) == 0) {
                                    i26 = i25;
                                    i24 |= h0VarA0.R(f10) ? 32 : 16;
                                }
                                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i27 = i35;
                                    i24 |= ((i13 & 4096) == 0 && h0VarA0.U(j10)) ? 256 : 128;
                                } else {
                                    i27 = i35;
                                }
                                if ((i12 & 3072) == 0) {
                                    j15 = j11;
                                    i24 |= ((i13 & 8192) == 0 && h0VarA0.U(j15)) ? 2048 : 1024;
                                } else {
                                    j15 = j11;
                                }
                                if ((i12 & 24576) == 0) {
                                    i24 |= ((i13 & 16384) == 0 && h0VarA0.U(j12)) ? 16384 : 8192;
                                }
                                if ((i12 & n.c.f61245m) == 0) {
                                    i24 |= ((i13 & 32768) == 0 && h0VarA0.U(j13)) ? 131072 : 65536;
                                }
                                if ((i12 & 1572864) == 0) {
                                    i24 |= ((i13 & 65536) == 0 && h0VarA0.U(j14)) ? 1048576 : 524288;
                                }
                                if ((i12 & 12582912) == 0) {
                                    i24 |= h0VarA0.t0(function33) ? 8388608 : 4194304;
                                }
                                if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
                                    h0VarA0.u0();
                                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                                        if (i27 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if ((i13 & 2) != 0) {
                                            biVarE = E(null, null, h0VarA0, 0, 3);
                                            i14 &= -113;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2N = i37 != 0 ? u6.f19456a.n() : function2;
                                        if (i15 != 0) {
                                            function2K = u6.f19456a.k();
                                        }
                                        if (i16 != 0) {
                                            function3P = u6.f19456a.p();
                                        }
                                        if (i17 != 0) {
                                            function2I = u6.f19456a.i();
                                        }
                                        if (i18 != 0) {
                                            eb.f16843b.getClass();
                                            iB = eb.b();
                                        }
                                        boolean z16 = i19 != 0 ? false : z10;
                                        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function39 = i21 == 0 ? function32 : null;
                                        boolean z17 = i23 == 0 ? z11 : true;
                                        if ((i13 & 1024) != 0) {
                                            j5VarC = sc.f19294a.b(h0VarA0, 6).c();
                                            i24 &= -15;
                                        } else {
                                            j5VarC = j5Var;
                                        }
                                        int i38 = i24;
                                        float fC = i26 != 0 ? i8.f17579a.c() : f10;
                                        if ((i13 & 4096) != 0) {
                                            function36 = function39;
                                            i29 = i38 & (-897);
                                            j5Var3 = j5VarC;
                                            jN = sc.f19294a.a(h0VarA0, 6).n();
                                        } else {
                                            function36 = function39;
                                            i29 = i38;
                                            j5Var3 = j5VarC;
                                            jN = j10;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            jD = c6.d(jN, h0VarA0, (i29 >> 6) & 14);
                                            i29 &= -7169;
                                        } else {
                                            jD = j11;
                                        }
                                        long j25 = jN;
                                        if ((i13 & 16384) != 0) {
                                            i30 = 6;
                                            jD2 = i8.f17579a.d(h0VarA0, 6);
                                            i29 &= -57345;
                                        } else {
                                            i30 = 6;
                                            jD2 = j12;
                                        }
                                        if ((i13 & 32768) != 0) {
                                            jC = sc.f19294a.a(h0VarA0, i30).c();
                                            i29 &= -458753;
                                        } else {
                                            jC = j13;
                                        }
                                        if ((i13 & 65536) != 0) {
                                            f12 = fC;
                                            jD3 = c6.d(jC, h0VarA0, (i29 >> 15) & 14);
                                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = function2N;
                                            function38 = function36;
                                            boolean z18 = z16;
                                            j5Var4 = j5Var3;
                                            long j26 = jC;
                                            i33 = (-3670017) & i29;
                                            i31 = i14;
                                            function37 = function3P;
                                            i32 = iB;
                                            z14 = z17;
                                            j21 = j25;
                                            j22 = jD2;
                                            i34 = 0;
                                            j23 = j26;
                                            j24 = jD;
                                            g0Var4 = g0Var2;
                                            biVar3 = biVarE;
                                            function27 = function2I;
                                            z15 = z18;
                                            function28 = function2K;
                                            function29 = function210;
                                        } else {
                                            i31 = i14;
                                            function37 = function3P;
                                            i32 = iB;
                                            z14 = z17;
                                            j21 = j25;
                                            j22 = jD2;
                                            j23 = jC;
                                            jD3 = j14;
                                            i33 = i29;
                                            f12 = fC;
                                            i34 = 0;
                                            j24 = jD;
                                            g0Var4 = g0Var2;
                                            biVar3 = biVarE;
                                            function27 = function2I;
                                            z15 = z16;
                                            j5Var4 = j5Var3;
                                            function28 = function2K;
                                            function29 = function2N;
                                            function38 = function36;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i13 & 2) != 0) {
                                            i14 &= -113;
                                        }
                                        if ((i13 & 1024) != 0) {
                                            i24 &= -15;
                                        }
                                        i33 = i24;
                                        if ((i13 & 4096) != 0) {
                                            i33 &= -897;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            i33 &= -7169;
                                        }
                                        if ((i13 & 16384) != 0) {
                                            i33 &= -57345;
                                        }
                                        if ((i13 & 32768) != 0) {
                                            i33 &= -458753;
                                        }
                                        if ((i13 & 65536) != 0) {
                                            i33 &= -3670017;
                                        }
                                        function38 = function32;
                                        j5Var4 = j5Var;
                                        f12 = f10;
                                        j21 = j10;
                                        j22 = j12;
                                        j23 = j13;
                                        jD3 = j14;
                                        i34 = 0;
                                        j24 = j15;
                                        g0Var4 = g0Var2;
                                        i31 = i14;
                                        biVar3 = biVarE;
                                        function37 = function3P;
                                        function27 = function2I;
                                        i32 = iB;
                                        z15 = z10;
                                        z14 = z11;
                                        function28 = function2K;
                                        function29 = function2;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1135600301, i31, i33, "androidx.compose.material.Scaffold (Scaffold.kt:323)");
                                        i34 = 0;
                                    }
                                    int i39 = i33 << 3;
                                    h0Var2 = h0VarA0;
                                    p(androidx.compose.foundation.layout.ya.e(i34, 0.0f, 0.0f, 0.0f, 14, null), g0Var4, biVar3, function29, function28, function37, function27, i32, z15, function38, z14, j5Var4, f12, j21, j24, j22, j23, jD3, function33, h0Var2, (i31 << 3) & 2147483632, ((i31 >> 27) & 14) | (i39 & org.objectweb.asm.w.Y1) | (i39 & 896) | (i39 & 7168) | (57344 & i39) | (458752 & i39) | (3670016 & i39) | (29360128 & i39) | (i39 & 234881024), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    biVar2 = biVar3;
                                    function24 = function29;
                                    function25 = function28;
                                    function35 = function37;
                                    function26 = function27;
                                    i28 = i32;
                                    z12 = z15;
                                    function34 = function38;
                                    z13 = z14;
                                    j5Var2 = j5Var4;
                                    f11 = f12;
                                    j20 = j21;
                                    j16 = j24;
                                    j17 = j22;
                                    j18 = j23;
                                    j19 = jD3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    function24 = function2;
                                    function34 = function32;
                                    j16 = j11;
                                    j17 = j12;
                                    j18 = j13;
                                    j19 = j14;
                                    function25 = function2K;
                                    g0Var3 = g0Var2;
                                    biVar2 = biVarE;
                                    function35 = function3P;
                                    function26 = function2I;
                                    i28 = iB;
                                    z12 = z10;
                                    z13 = z11;
                                    j5Var2 = j5Var;
                                    f11 = f10;
                                    j20 = j10;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.yh
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return zh.w(g0Var3, biVar2, function24, function25, function35, function26, i28, z12, function34, z13, j5Var2, f11, j20, j16, j17, j18, j19, function33, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i24 |= 48;
                            i26 = i25;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            if ((i12 & 3072) == 0) {
                            }
                            if ((i12 & 24576) == 0) {
                            }
                            if ((i12 & n.c.f61245m) == 0) {
                            }
                            if ((i12 & 1572864) == 0) {
                            }
                            if ((i12 & 12582912) == 0) {
                            }
                            if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i23 = i22;
                        if ((i12 & 6) != 0) {
                        }
                        i25 = i13 & 2048;
                        if (i25 != 0) {
                        }
                        i26 = i25;
                        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        if ((i12 & 3072) == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        if ((i12 & n.c.f61245m) == 0) {
                        }
                        if ((i12 & 1572864) == 0) {
                        }
                        if ((i12 & 12582912) == 0) {
                        }
                        if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 512;
                    if (i22 != 0) {
                    }
                    i23 = i22;
                    if ((i12 & 6) != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 != 0) {
                    }
                    i26 = i25;
                    if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    if ((i12 & n.c.f61245m) == 0) {
                    }
                    if ((i12 & 1572864) == 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3P = function3;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 512;
                if (i22 != 0) {
                }
                i23 = i22;
                if ((i12 & 6) != 0) {
                }
                i25 = i13 & 2048;
                if (i25 != 0) {
                }
                i26 = i25;
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                if ((i12 & n.c.f61245m) == 0) {
                }
                if ((i12 & 1572864) == 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2K = function22;
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            function3P = function3;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 512;
            if (i22 != 0) {
            }
            i23 = i22;
            if ((i12 & 6) != 0) {
            }
            i25 = i13 & 2048;
            if (i25 != 0) {
            }
            i26 = i25;
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            if ((i12 & n.c.f61245m) == 0) {
            }
            if ((i12 & 1572864) == 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        function2K = function22;
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        function3P = function3;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 512;
        if (i22 != 0) {
        }
        i23 = i22;
        if ((i12 & 6) != 0) {
        }
        i25 = i13 & 2048;
        if (i25 != 0) {
        }
        i26 = i25;
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & n.c.f61245m) == 0) {
        }
        if ((i12 & 1572864) == 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if (h0VarA0.r(((306783379 & i14) == 306783378 && (i24 & 4793491) == 4793490) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:316:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    @androidx.compose.runtime.internal.k0(endOffset = 11277, key = 50073903, startOffset = 8476)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m bi biVar, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, int i10, boolean z10, @qd.m Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, long j13, long j14, @qd.l final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        bi biVarE;
        int i15;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i17;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        long j15;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final int i28;
        final boolean z12;
        final long j16;
        final long j17;
        final long j18;
        final long j19;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        final androidx.compose.ui.g0 g0Var3;
        final bi biVar2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f11;
        final long j20;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2M;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3L;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2J;
        int iB;
        boolean z14;
        boolean z15;
        androidx.compose.ui.graphics.j5 j5VarC;
        float fC;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37;
        int i29;
        long jN;
        long jD;
        int i30;
        long jD2;
        int i31;
        int i32;
        long jC;
        int i33;
        long j21;
        long j22;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function38;
        int i34;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function39;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function310;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(50073903);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(qaVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i35 = i13 & 2;
        if (i35 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i13 & 4) == 0) {
                    biVarE = biVar;
                    int i36 = h0VarA0.M(biVarE) ? 256 : 128;
                    i14 |= i36;
                } else {
                    biVarE = biVar;
                }
                i14 |= i36;
            } else {
                biVarE = biVar;
            }
            i15 = i13 & 8;
            int i37 = 1024;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    i14 |= h0VarA0.t0(function2) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        function24 = function22;
                        i14 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        function34 = function3;
                    } else {
                        function34 = function3;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.t0(function34) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        function25 = function23;
                    } else {
                        function25 = function23;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.T(i10) ? 8388608 : 4194304;
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i14 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i21 = i13 & 512;
                    if (i21 == 0) {
                        i14 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i22 = i21;
                            i14 |= h0VarA0.t0(function32) ? 536870912 : 268435456;
                        }
                        i23 = i13 & 1024;
                        if (i23 != 0) {
                            i25 = i12 | 6;
                            i24 = i23;
                        } else if ((i12 & 6) == 0) {
                            i24 = i23;
                            i25 = i12 | (h0VarA0.P(z11) ? 4 : 2);
                        } else {
                            i24 = i23;
                            i25 = i12;
                        }
                        if ((i12 & 48) == 0) {
                            i25 |= ((i13 & 2048) == 0 && h0VarA0.M(j5Var)) ? 32 : 16;
                        }
                        int i38 = i25;
                        i26 = i13 & 4096;
                        if (i26 == 0) {
                            i27 = i38;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i27 |= h0VarA0.R(f10) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                if ((i13 & 8192) == 0 && h0VarA0.U(j10)) {
                                    i37 = 2048;
                                }
                                i27 |= i37;
                            }
                            if ((i12 & 24576) == 0) {
                                i27 |= ((i13 & 16384) == 0 && h0VarA0.U(j11)) ? 16384 : 8192;
                            }
                            if ((i12 & n.c.f61245m) == 0) {
                                i27 |= ((i13 & 32768) == 0 && h0VarA0.U(j12)) ? 131072 : 65536;
                            }
                            if ((i12 & 1572864) == 0) {
                                i27 |= ((i13 & 65536) == 0 && h0VarA0.U(j13)) ? 1048576 : 524288;
                            }
                            if ((i12 & 12582912) != 0) {
                                j15 = j14;
                                i27 |= ((i13 & 131072) == 0 && h0VarA0.U(j15)) ? 8388608 : 4194304;
                            } else {
                                j15 = j14;
                            }
                            if ((i12 & 100663296) == 0) {
                                i27 |= h0VarA0.t0(function33) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function26 = function2;
                                i28 = i10;
                                z12 = z10;
                                j16 = j11;
                                j17 = j12;
                                j18 = j13;
                                j19 = j14;
                                function27 = function24;
                                function35 = function34;
                                g0Var3 = g0Var2;
                                biVar2 = biVarE;
                                function28 = function25;
                                function36 = function32;
                                z13 = z11;
                                j5Var2 = j5Var;
                                f11 = f10;
                                j20 = j10;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i35 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if ((i13 & 4) != 0) {
                                        i14 &= -897;
                                        biVarE = E(null, null, h0VarA0, 0, 3);
                                    }
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2O = i15 != 0 ? u6.f19456a.o() : function2;
                                    function2M = i16 != 0 ? u6.f19456a.m() : function24;
                                    function3L = i17 != 0 ? u6.f19456a.l() : function34;
                                    function2J = i18 != 0 ? u6.f19456a.j() : function25;
                                    if (i19 != 0) {
                                        eb.f16843b.getClass();
                                        iB = eb.b();
                                    } else {
                                        iB = i10;
                                    }
                                    z14 = i20 != 0 ? false : z10;
                                    Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function311 = i22 == 0 ? function32 : null;
                                    z15 = i24 != 0 ? true : z11;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = function2O;
                                    if ((i13 & 2048) != 0) {
                                        j5VarC = sc.f19294a.b(h0VarA0, 6).c();
                                        i27 &= -113;
                                    } else {
                                        j5VarC = j5Var;
                                    }
                                    int i39 = i27;
                                    fC = i26 != 0 ? i8.f17579a.c() : f10;
                                    if ((i13 & 8192) != 0) {
                                        function37 = function311;
                                        i29 = i14;
                                        jN = sc.f19294a.a(h0VarA0, 6).n();
                                        i39 &= -7169;
                                    } else {
                                        function37 = function311;
                                        i29 = i14;
                                        jN = j10;
                                    }
                                    if ((i13 & 16384) != 0) {
                                        jD = c6.d(jN, h0VarA0, (i39 >> 9) & 14);
                                        i39 &= -57345;
                                    } else {
                                        jD = j11;
                                    }
                                    if ((i13 & 32768) != 0) {
                                        i30 = 6;
                                        jD2 = i8.f17579a.d(h0VarA0, 6);
                                        i39 &= -458753;
                                    } else {
                                        i30 = 6;
                                        jD2 = j12;
                                    }
                                    if ((i13 & 65536) != 0) {
                                        i32 = i39 & (-3670017);
                                        i31 = i29;
                                        jC = sc.f19294a.a(h0VarA0, i30).c();
                                    } else {
                                        i31 = i29;
                                        i32 = i39;
                                        jC = j13;
                                    }
                                    if ((i13 & 131072) != 0) {
                                        long jD3 = c6.d(jC, h0VarA0, (i32 >> 18) & 14);
                                        i32 &= -29360129;
                                        i33 = i31;
                                        j21 = jD3;
                                    } else {
                                        i33 = i31;
                                        j21 = j14;
                                    }
                                    j22 = jC;
                                    function38 = function37;
                                    i34 = i32;
                                    function29 = function210;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 4) != 0) {
                                        i14 &= -897;
                                    }
                                    if ((i13 & 2048) != 0) {
                                        i27 &= -113;
                                    }
                                    int i40 = i27;
                                    if ((i13 & 8192) != 0) {
                                        i40 &= -7169;
                                    }
                                    if ((i13 & 16384) != 0) {
                                        i40 &= -57345;
                                    }
                                    if ((i13 & 32768) != 0) {
                                        i40 &= -458753;
                                    }
                                    if ((i13 & 65536) != 0) {
                                        i40 &= -3670017;
                                    }
                                    if ((i13 & 131072) != 0) {
                                        i40 &= -29360129;
                                    }
                                    z14 = z10;
                                    function38 = function32;
                                    z15 = z11;
                                    j5VarC = j5Var;
                                    fC = f10;
                                    jD = j11;
                                    jD2 = j12;
                                    j22 = j13;
                                    i34 = i40;
                                    j21 = j15;
                                    function2M = function24;
                                    function3L = function34;
                                    function2J = function25;
                                    function29 = function2;
                                    iB = i10;
                                    i33 = i14;
                                    jN = j10;
                                }
                                h0VarA0.i0();
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = function29;
                                if (androidx.compose.runtime.j0.G()) {
                                    function39 = function38;
                                    androidx.compose.runtime.j0.Q(50073903, i33, i34, "androidx.compose.material.Scaffold (Scaffold.kt:197)");
                                } else {
                                    function39 = function38;
                                }
                                boolean z16 = (i33 & 14) == 4;
                                Object objR0 = h0VarA0.r0();
                                if (z16 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new ne(qaVar);
                                    h0VarA0.h0(objR0);
                                }
                                final ne neVar = (ne) objR0;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function2M;
                                final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function312 = function3L;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = function2J;
                                final bi biVar3 = biVarE;
                                final int i41 = iB;
                                final boolean z17 = z14;
                                final long j23 = j22;
                                final long j24 = j21;
                                int i42 = i34;
                                final androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1236753028, true, new Function3() { // from class: androidx.compose.material.qh
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object r(Object obj, Object obj2, Object obj3) {
                                        return zh.x(neVar, qaVar, j23, j24, z17, i41, function211, function33, function213, function212, function312, biVar3, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                    }
                                }, h0VarA0, 54);
                                if (function39 != null) {
                                    h0VarA0.N(1400257547);
                                    int i43 = i42 << 9;
                                    Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function313 = function39;
                                    o9.W(function313, g0Var2, biVarE.a(), z15, j5VarC, fC, jN, jD, jD2, androidx.compose.runtime.internal.a0.e(-1888468172, true, new Function2() { // from class: androidx.compose.material.rh
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return zh.B(gVarE, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    }, h0VarA0, 54), h0VarA0, ((i33 >> 27) & 14) | 805306368 | (i33 & org.objectweb.asm.w.Y1) | (i43 & 7168) | (57344 & i43) | (458752 & i43) | (3670016 & i43) | (29360128 & i43) | (i43 & 234881024), 0);
                                    function310 = function313;
                                    h0Var2 = h0VarA0;
                                    h0Var2.J();
                                } else {
                                    function310 = function39;
                                    h0Var2 = h0VarA0;
                                    h0Var2.N(1400739380);
                                    ((androidx.compose.runtime.internal.z) gVarE).r(g0Var2, h0Var2, Integer.valueOf(((i33 >> 3) & 14) | 48));
                                    h0Var2.J();
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function27 = function2M;
                                biVar2 = biVarE;
                                i28 = iB;
                                z12 = z14;
                                f11 = fC;
                                j17 = jD2;
                                j19 = j24;
                                j20 = jN;
                                function35 = function3L;
                                function28 = function2J;
                                z13 = z15;
                                j16 = jD;
                                j18 = j23;
                                function36 = function310;
                                g0Var3 = g0Var2;
                                j5Var2 = j5VarC;
                                function26 = function211;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.sh
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return zh.C(qaVar, g0Var3, biVar2, function26, function27, function35, function28, i28, z12, function36, z13, j5Var2, f11, j20, j16, j17, j18, j19, function33, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i27 = i38 | androidx.media3.exoplayer.i5.R0;
                        if ((i12 & 3072) == 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        if ((i12 & n.c.f61245m) == 0) {
                        }
                        if ((i12 & 1572864) == 0) {
                        }
                        if ((i12 & 12582912) != 0) {
                        }
                        if ((i12 & 100663296) == 0) {
                        }
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i22 = i21;
                    i23 = i13 & 1024;
                    if (i23 != 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    int i382 = i25;
                    i26 = i13 & 4096;
                    if (i26 == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    if ((i12 & n.c.f61245m) == 0) {
                    }
                    if ((i12 & 1572864) == 0) {
                    }
                    if ((i12 & 12582912) != 0) {
                    }
                    if ((i12 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function24 = function22;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i13 & 512;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i13 & 1024;
                if (i23 != 0) {
                }
                if ((i12 & 48) == 0) {
                }
                int i3822 = i25;
                i26 = i13 & 4096;
                if (i26 == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                if ((i12 & n.c.f61245m) == 0) {
                }
                if ((i12 & 1572864) == 0) {
                }
                if ((i12 & 12582912) != 0) {
                }
                if ((i12 & 100663296) == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            function24 = function22;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i13 & 512;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i13 & 1024;
            if (i23 != 0) {
            }
            if ((i12 & 48) == 0) {
            }
            int i38222 = i25;
            i26 = i13 & 4096;
            if (i26 == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            if ((i12 & n.c.f61245m) == 0) {
            }
            if ((i12 & 1572864) == 0) {
            }
            if ((i12 & 12582912) != 0) {
            }
            if ((i12 & 100663296) == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i15 = i13 & 8;
        int i372 = 1024;
        if (i15 == 0) {
        }
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        function24 = function22;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i13 & 512;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i13 & 1024;
        if (i23 != 0) {
        }
        if ((i12 & 48) == 0) {
        }
        int i382222 = i25;
        i26 = i13 & 4096;
        if (i26 == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & n.c.f61245m) == 0) {
        }
        if ((i12 & 1572864) == 0) {
        }
        if ((i12 & 12582912) != 0) {
        }
        if ((i12 & 100663296) == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & 38347923) != 38347922, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25978, key = 675142332, startOffset = 17706)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    private static final void q(final boolean z10, final int i10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.foundation.layout.qa qaVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(675142332);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.T(i10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            function32 = function3;
            i12 |= h0VarA0.t0(function32) ? 2048 : 1024;
        } else {
            function32 = function3;
        }
        if ((i11 & 24576) == 0) {
            i12 |= h0VarA0.t0(function22) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            function25 = function23;
            i12 |= h0VarA0.t0(function25) ? 131072 : 65536;
        } else {
            function25 = function23;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= h0VarA0.M(qaVar) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(675142332, i12, -1, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:379)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new a();
                h0VarA0.h0(objR0);
            }
            final a aVar2 = (a) objR0;
            boolean z11 = ((i12 & 7168) == 2048) | ((i12 & 896) == 256) | ((57344 & i12) == 16384) | ((3670016 & i12) == 1048576) | ((458752 & i12) == 131072) | ((i12 & org.objectweb.asm.w.Y1) == 32) | ((i12 & 14) == 4) | ((29360128 & i12) == 8388608);
            Object objR02 = h0VarA0.r0();
            if (z11 || objR02 == aVar.a()) {
                final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26 = function25;
                i13 = 0;
                Function2 function27 = new Function2() { // from class: androidx.compose.material.th
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return zh.r(function2, function22, function26, i10, z10, qaVar, aVar2, function24, function33, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0VarA0.h0(function27);
                objR02 = function27;
            } else {
                i13 = 0;
            }
            androidx.compose.ui.layout.k3.a(null, (Function2) objR02, h0VarA0, i13, 1);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.uh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return zh.v(z10, i10, function2, function3, function22, function23, qaVar, function24, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028f A[LOOP:3: B:99:0x028d->B:100:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03aa A[LOOP:4: B:144:0x03a8->B:145:0x03aa, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.ui.layout.g1 r(Function2 function2, Function2 function22, Function2 function23, int i10, boolean z10, androidx.compose.foundation.layout.qa qaVar, final a aVar, final Function2 function24, final Function3 function3, androidx.compose.ui.layout.n3 n3Var, androidx.compose.ui.unit.c cVar) {
        Object obj;
        Object obj2;
        ArrayList arrayList;
        int i11;
        final db dbVar;
        final ArrayList arrayList2;
        int size;
        int iA;
        Object obj3;
        final Integer numValueOf;
        int i12;
        float fD;
        int size2;
        int iA2;
        int iA3;
        int iF8;
        int iIntValue;
        Object obj4;
        Object obj5;
        int iF82;
        int iF83;
        int iP = androidx.compose.ui.unit.c.p(cVar.x());
        final int iO = androidx.compose.ui.unit.c.o(cVar.x());
        long jD = androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, 0, 0, 10, null);
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(ai.TopBar, function2);
        final ArrayList arrayList3 = new ArrayList(listW6.size());
        for (int iA4 = 0; iA4 < listW6.size(); iA4 = androidx.compose.foundation.lazy.layout.h1.a(listW6.get(iA4), jD, arrayList3, iA4, 1)) {
        }
        long j10 = jD;
        if (arrayList3.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList3.get(0);
            int iT1 = ((androidx.compose.ui.layout.t2) obj).t1();
            int iL = CollectionsKt.L(arrayList3);
            if (1 <= iL) {
                int i13 = 1;
                while (true) {
                    Object obj6 = arrayList3.get(i13);
                    int iT12 = ((androidx.compose.ui.layout.t2) obj6).t1();
                    if (iT1 < iT12) {
                        iT1 = iT12;
                        obj = obj6;
                    }
                    if (i13 == iL) {
                        break;
                    }
                    i13++;
                }
            }
        }
        androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) obj;
        final int iT13 = t2Var != null ? t2Var.t1() : 0;
        List<androidx.compose.ui.layout.e1> listW62 = n3Var.w6(ai.Snackbar, function22);
        ArrayList arrayList4 = new ArrayList(listW62.size());
        int size3 = listW62.size();
        int iA5 = 0;
        while (iA5 < size3) {
            iA5 = androidx.compose.foundation.lazy.layout.h1.a(listW62.get(iA5), androidx.compose.ui.unit.d.q(j10, (-qaVar.d(n3Var, n3Var.getLayoutDirection())) - qaVar.b(n3Var, n3Var.getLayoutDirection()), -qaVar.c(n3Var)), arrayList4, iA5, 1);
            iP = iP;
        }
        int i14 = iP;
        ArrayList arrayList5 = arrayList4;
        if (arrayList5.isEmpty()) {
            arrayList = arrayList5;
            obj2 = null;
        } else {
            obj2 = arrayList5.get(0);
            int iT14 = ((androidx.compose.ui.layout.t2) obj2).t1();
            int iL2 = CollectionsKt.L(arrayList5);
            if (1 <= iL2) {
                Object obj7 = obj2;
                int i15 = iT14;
                int i16 = 1;
                while (true) {
                    Object obj8 = arrayList5.get(i16);
                    arrayList = arrayList5;
                    int iT15 = ((androidx.compose.ui.layout.t2) obj8).t1();
                    if (i15 < iT15) {
                        i15 = iT15;
                        obj7 = obj8;
                    }
                    if (i16 == iL2) {
                        break;
                    }
                    i16++;
                    arrayList5 = arrayList;
                }
                obj2 = obj7;
            } else {
                arrayList = arrayList5;
            }
        }
        androidx.compose.ui.layout.t2 t2Var2 = (androidx.compose.ui.layout.t2) obj2;
        int iT16 = t2Var2 != null ? t2Var2.t1() : 0;
        List<androidx.compose.ui.layout.e1> listW63 = n3Var.w6(ai.Fab, function23);
        final ArrayList arrayList6 = new ArrayList(listW63.size());
        int size4 = listW63.size();
        int iA6 = 0;
        while (iA6 < size4) {
            iA6 = androidx.compose.foundation.lazy.layout.h1.a(listW63.get(iA6), androidx.compose.ui.unit.d.q(j10, (-qaVar.d(n3Var, n3Var.getLayoutDirection())) - qaVar.b(n3Var, n3Var.getLayoutDirection()), -qaVar.c(n3Var)), arrayList6, iA6, 1);
            listW63 = listW63;
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.isEmpty()) {
                i11 = iT16;
                obj4 = null;
            } else {
                obj4 = arrayList6.get(0);
                int iW1 = ((androidx.compose.ui.layout.t2) obj4).w1();
                int iL3 = CollectionsKt.L(arrayList6);
                if (1 <= iL3) {
                    Object obj9 = obj4;
                    int i17 = iW1;
                    int i18 = 1;
                    while (true) {
                        Object obj10 = arrayList6.get(i18);
                        i11 = iT16;
                        int iW12 = ((androidx.compose.ui.layout.t2) obj10).w1();
                        if (i17 < iW12) {
                            i17 = iW12;
                            obj9 = obj10;
                        }
                        if (i18 == iL3) {
                            break;
                        }
                        i18++;
                        iT16 = i11;
                    }
                    obj4 = obj9;
                } else {
                    i11 = iT16;
                }
            }
            androidx.compose.ui.layout.t2 t2Var3 = (androidx.compose.ui.layout.t2) obj4;
            int iW13 = t2Var3 != null ? t2Var3.w1() : 0;
            if (arrayList6.isEmpty()) {
                obj5 = null;
            } else {
                obj5 = arrayList6.get(0);
                int iT17 = ((androidx.compose.ui.layout.t2) obj5).t1();
                int iL4 = CollectionsKt.L(arrayList6);
                if (1 <= iL4) {
                    Object obj11 = obj5;
                    int i19 = iT17;
                    int i20 = 1;
                    while (true) {
                        Object obj12 = arrayList6.get(i20);
                        Object obj13 = obj11;
                        int iT18 = ((androidx.compose.ui.layout.t2) obj12).t1();
                        if (i19 < iT18) {
                            i19 = iT18;
                            obj11 = obj12;
                        } else {
                            obj11 = obj13;
                        }
                        if (i20 == iL4) {
                            break;
                        }
                        i20++;
                    }
                    obj5 = obj11;
                }
            }
            androidx.compose.ui.layout.t2 t2Var4 = (androidx.compose.ui.layout.t2) obj5;
            int iT19 = t2Var4 != null ? t2Var4.t1() : 0;
            if (iW13 != 0 && iT19 != 0) {
                eb.f16843b.getClass();
                if (i10 != eb.c()) {
                    if (i10 != eb.b()) {
                        iF82 = (i14 - iW13) / 2;
                    } else if (n3Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                        iF83 = n3Var.f8(f20100b);
                        iF82 = (i14 - iF83) - iW13;
                    } else {
                        iF82 = n3Var.f8(f20100b);
                    }
                    dbVar = new db(z10, iF82, iW13, iT19);
                } else if (n3Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                    iF82 = n3Var.f8(f20100b);
                    dbVar = new db(z10, iF82, iW13, iT19);
                } else {
                    iF83 = n3Var.f8(f20100b);
                    iF82 = (i14 - iF83) - iW13;
                    dbVar = new db(z10, iF82, iW13, iT19);
                }
            }
            List<androidx.compose.ui.layout.e1> listW64 = n3Var.w6(ai.BottomBar, new androidx.compose.runtime.internal.z(-502652347, true, new Function2() { // from class: androidx.compose.material.nh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj14, Object obj15) {
                    return zh.u(dbVar, function24, (androidx.compose.runtime.h0) obj14, ((Integer) obj15).intValue());
                }
            }));
            arrayList2 = new ArrayList(listW64.size());
            size = listW64.size();
            iA = 0;
            while (iA < size) {
                long j11 = j10;
                iA = androidx.compose.foundation.lazy.layout.h1.a(listW64.get(iA), j11, arrayList2, iA, 1);
                j10 = j11;
            }
            long j12 = j10;
            if (arrayList2.isEmpty()) {
                obj3 = arrayList2.get(0);
                int iT110 = ((androidx.compose.ui.layout.t2) obj3).t1();
                int iL5 = CollectionsKt.L(arrayList2);
                if (1 <= iL5) {
                    int i21 = 1;
                    while (true) {
                        Object obj14 = arrayList2.get(i21);
                        int iT111 = ((androidx.compose.ui.layout.t2) obj14).t1();
                        if (iT110 < iT111) {
                            obj3 = obj14;
                            iT110 = iT111;
                        }
                        if (i21 == iL5) {
                            break;
                        }
                        i21++;
                    }
                }
            } else {
                obj3 = null;
            }
            androidx.compose.ui.layout.t2 t2Var5 = (androidx.compose.ui.layout.t2) obj3;
            Integer numValueOf2 = t2Var5 == null ? Integer.valueOf(t2Var5.t1()) : null;
            if (dbVar == null) {
                if (numValueOf2 == null) {
                    iA3 = n3Var.f8(f20100b) + dbVar.a();
                    iF8 = qaVar.c(n3Var);
                } else if (z10) {
                    iIntValue = numValueOf2.intValue() + (dbVar.a() / 2);
                    numValueOf = Integer.valueOf(iIntValue);
                } else {
                    iA3 = dbVar.a() + numValueOf2.intValue();
                    iF8 = n3Var.f8(f20100b);
                }
                iIntValue = iF8 + iA3;
                numValueOf = Integer.valueOf(iIntValue);
            } else {
                numValueOf = null;
            }
            final int iIntValue2 = i11 == 0 ? i11 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : qaVar.c(n3Var)) : 0;
            androidx.compose.foundation.layout.g8 g8VarI = androidx.compose.foundation.layout.ya.i(qaVar, n3Var);
            if (arrayList3.isEmpty()) {
                i12 = 0;
                fD = 0;
            } else {
                fD = g8VarI.d();
                i12 = 0;
            }
            aVar.f(androidx.compose.foundation.layout.d8.i(androidx.compose.foundation.layout.d8.o(g8VarI, n3Var.getLayoutDirection()), fD, androidx.compose.foundation.layout.d8.n(g8VarI, n3Var.getLayoutDirection()), (!arrayList2.isEmpty() || numValueOf2 == null) ? g8VarI.a() : n3Var.I4(numValueOf2.intValue())));
            int i22 = iO - iT13;
            List<androidx.compose.ui.layout.e1> listW65 = n3Var.w6(ai.MainContent, new androidx.compose.runtime.internal.z(-574531306, true, new Function2() { // from class: androidx.compose.material.oh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj15, Object obj16) {
                    return zh.s(function3, aVar, (androidx.compose.runtime.h0) obj15, ((Integer) obj16).intValue());
                }
            }));
            final ArrayList arrayList7 = new ArrayList(listW65.size());
            size2 = listW65.size();
            iA2 = i12;
            while (iA2 < size2) {
                long j13 = j12;
                iA2 = androidx.compose.foundation.lazy.layout.h1.a(listW65.get(iA2), androidx.compose.ui.unit.c.d(j13, 0, 0, 0, i22, 7, null), arrayList7, iA2, 1);
                j12 = j13;
            }
            final Integer num = numValueOf2;
            final db dbVar2 = dbVar;
            final ArrayList arrayList8 = arrayList;
            return androidx.compose.ui.layout.h1.h8(n3Var, i14, iO, null, new Function1() { // from class: androidx.compose.material.ph
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj15) {
                    return zh.t(arrayList7, arrayList3, arrayList8, arrayList2, arrayList6, iT13, iO, iIntValue2, num, dbVar2, numValueOf, (t2.a) obj15);
                }
            }, 4, null);
        }
        i11 = iT16;
        dbVar = null;
        List<androidx.compose.ui.layout.e1> listW642 = n3Var.w6(ai.BottomBar, new androidx.compose.runtime.internal.z(-502652347, true, new Function2() { // from class: androidx.compose.material.nh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj142, Object obj15) {
                return zh.u(dbVar, function24, (androidx.compose.runtime.h0) obj142, ((Integer) obj15).intValue());
            }
        }));
        arrayList2 = new ArrayList(listW642.size());
        size = listW642.size();
        iA = 0;
        while (iA < size) {
        }
        long j122 = j10;
        if (arrayList2.isEmpty()) {
        }
        androidx.compose.ui.layout.t2 t2Var52 = (androidx.compose.ui.layout.t2) obj3;
        if (t2Var52 == null) {
        }
        if (dbVar == null) {
        }
        if (i11 == 0) {
        }
        androidx.compose.foundation.layout.g8 g8VarI2 = androidx.compose.foundation.layout.ya.i(qaVar, n3Var);
        if (arrayList3.isEmpty()) {
        }
        aVar.f(androidx.compose.foundation.layout.d8.i(androidx.compose.foundation.layout.d8.o(g8VarI2, n3Var.getLayoutDirection()), fD, androidx.compose.foundation.layout.d8.n(g8VarI2, n3Var.getLayoutDirection()), (!arrayList2.isEmpty() || numValueOf2 == null) ? g8VarI2.a() : n3Var.I4(numValueOf2.intValue())));
        int i222 = iO - iT13;
        List<androidx.compose.ui.layout.e1> listW652 = n3Var.w6(ai.MainContent, new androidx.compose.runtime.internal.z(-574531306, true, new Function2() { // from class: androidx.compose.material.oh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj15, Object obj16) {
                return zh.s(function3, aVar, (androidx.compose.runtime.h0) obj15, ((Integer) obj16).intValue());
            }
        }));
        final List arrayList72 = new ArrayList(listW652.size());
        size2 = listW652.size();
        iA2 = i12;
        while (iA2 < size2) {
        }
        final Integer num2 = numValueOf2;
        final db dbVar22 = dbVar;
        final List arrayList82 = arrayList;
        return androidx.compose.ui.layout.h1.h8(n3Var, i14, iO, null, new Function1() { // from class: androidx.compose.material.ph
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj15) {
                return zh.t(arrayList72, arrayList3, arrayList82, arrayList2, arrayList6, iT13, iO, iIntValue2, num2, dbVar22, numValueOf, (t2.a) obj15);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 25081, key = -574531306, startOffset = 25054)
    @androidx.compose.runtime.q
    public static final Unit s(Function3 function3, a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-574531306, i10, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:535)");
            }
            function3.r(aVar, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(List list, List list2, List list3, List list4, List list5, int i10, int i11, int i12, Integer num, db dbVar, Integer num2, t2.a aVar) {
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(i13), 0, i10, 0.0f, 4, null);
        }
        int size2 = list2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list2.get(i14), 0, 0, 0.0f, 4, null);
        }
        int size3 = list3.size();
        for (int i15 = 0; i15 < size3; i15++) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list3.get(i15), 0, i11 - i12, 0.0f, 4, null);
        }
        int size4 = list4.size();
        for (int i16 = 0; i16 < size4; i16++) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list4.get(i16), 0, i11 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
        }
        int size5 = list5.size();
        for (int i17 = 0; i17 < size5; i17++) {
            t2.a.P(aVar, (androidx.compose.ui.layout.t2) list5.get(i17), dbVar != null ? dbVar.b() : 0, i11 - (num2 != null ? num2.intValue() : 0), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 22787, key = -502652347, startOffset = 22590)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(db dbVar, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-502652347, i10, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:476)");
            }
            androidx.compose.runtime.y0.f(f20099a.e(dbVar), function2, h0Var, androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(boolean z10, int i10, Function2 function2, Function3 function3, Function2 function22, Function2 function23, androidx.compose.foundation.layout.qa qaVar, Function2 function24, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(z10, i10, function2, function3, function22, function23, qaVar, function24, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(androidx.compose.ui.g0 g0Var, bi biVar, Function2 function2, Function2 function22, Function3 function3, Function2 function23, int i10, boolean z10, Function3 function32, boolean z11, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, long j13, long j14, Function3 function33, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        o(g0Var, biVar, function2, function22, function3, function23, i10, z10, function32, z11, j5Var, f10, j10, j11, j12, j13, j14, function33, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10701, key = -1236753028, startOffset = 9677)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit x(final ne neVar, final androidx.compose.foundation.layout.qa qaVar, long j10, long j11, final boolean z10, final int i10, final Function2 function2, final Function3 function3, final Function2 function22, final Function2 function23, final Function3 function32, final bi biVar, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (h0Var.M(g0Var) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (h0Var.r((i12 & 19) != 18, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1236753028, i12, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:201)");
            }
            boolean zM = h0Var.M(neVar) | h0Var.M(qaVar);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material.vh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return zh.y(neVar, qaVar, (androidx.compose.foundation.layout.qa) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            il.j(androidx.compose.foundation.layout.nb.c(g0Var, (Function1) objR0), null, j10, j11, null, 0.0f, androidx.compose.runtime.internal.a0.e(-1761194824, true, new Function2() { // from class: androidx.compose.material.wh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return zh.z(z10, i10, function2, function3, function22, neVar, function23, function32, biVar, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 1572864, 50);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(ne neVar, androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.layout.qa qaVar2) {
        neVar.f(androidx.compose.foundation.layout.ya.j(qaVar, qaVar2));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10691, key = -1761194824, startOffset = 10195)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit z(boolean z10, int i10, Function2 function2, Function3 function3, Function2 function22, ne neVar, Function2 function23, final Function3 function32, final bi biVar, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1761194824, i11, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:211)");
            }
            q(z10, i10, function2, function3, androidx.compose.runtime.internal.a0.e(545329543, true, new Function2() { // from class: androidx.compose.material.xh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return zh.A(function32, biVar, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), function22, neVar, function23, h0Var, 24576);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }
}