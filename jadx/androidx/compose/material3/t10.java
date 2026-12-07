package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aj\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u008e\u0001\u0010\u0017\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0096\u0001\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u009c\u0001\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00132\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u001d2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\"H\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007H\u0003¢\u0006\u0004\b&\u0010'\"\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "color", "contentColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/l1;", "border", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "selected", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "e", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "backgroundColor", "", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;", "elevation", "k", "(JFLandroidx/compose/runtime/h0;I)J", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "i", "()Landroidx/compose/runtime/g6;", "LocalAbsoluteTonalElevation", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,488:1\n113#2:489\n113#2:490\n113#2:493\n113#2:494\n113#2:503\n113#2:504\n113#2:513\n113#2:514\n113#2:523\n75#3:491\n75#3:501\n75#3:511\n75#3:521\n49#4:492\n49#4:502\n49#4:512\n49#4:522\n1282#5,6:495\n1282#5,6:505\n1282#5,6:515\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt\n*L\n101#1:489\n102#1:490\n203#1:493\n204#1:494\n309#1:503\n310#1:504\n416#1:513\n417#1:514\n487#1:523\n106#1:491\n211#1:501\n317#1:511\n424#1:521\n106#1:492\n211#1:502\n317#1:512\n424#1:522\n210#1:495,6\n316#1:505,6\n423#1:515,6\n*E\n"})
public final class t10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> f27323a = androidx.compose.runtime.y0.l(null, new r10(), 1, null);

    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n1282#4,6:491\n1282#4,6:497\n70#5:503\n67#5,9:504\n77#5:543\n79#6,6:513\n86#6,3:528\n89#6,2:537\n93#6:542\n347#7,9:519\n356#7,3:539\n4206#8,6:531\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$1\n*L\n119#1:489\n121#1:491,6\n127#1:497,6\n111#1:503\n111#1:504,9\n111#1:543\n111#1:513,6\n111#1:528,3\n111#1:537,2\n111#1:542\n111#1:519,9\n111#1:539,3\n111#1:531,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f27327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f27328e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f27329f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27330g;

        /* JADX INFO: renamed from: androidx.compose.material3.t10$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Surface.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0198a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0198a f27331a = new C0198a();

            C0198a() {
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27324a = g0Var;
            this.f27325b = j5Var;
            this.f27326c = j10;
            this.f27327d = f10;
            this.f27328e = l1Var;
            this.f27329f = f11;
            this.f27330g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.B1(k0Var, true);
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
                androidx.compose.runtime.j0.Q(421772006, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
            }
            androidx.compose.ui.g0 g0VarJ = t10.j(this.f27324a, this.f27325b, t10.k(this.f27326c, this.f27327d, h0Var, 0), this.f27328e, ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).va(this.f27329f));
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new s10();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0VarJ, false, (Function1) objR0);
            Unit unit = Unit.f107790a;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = C0198a.f27331a;
                h0Var.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(g0VarE, unit, (PointerInputEventHandler) objR02);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f27330g;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE2);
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
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$2\n*L\n225#1:489\n216#1:491\n216#1:492,9\n216#1:531\n216#1:501,6\n216#1:516,3\n216#1:525,2\n216#1:530\n216#1:507,9\n216#1:527,3\n216#1:519,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f27335d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f27336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27337f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f27338g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f27339h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f27340i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27341j;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, boolean z10, Function0<Unit> function0, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27332a = g0Var;
            this.f27333b = j5Var;
            this.f27334c = j10;
            this.f27335d = f10;
            this.f27336e = l1Var;
            this.f27337f = jVar;
            this.f27338g = z10;
            this.f27339h = function0;
            this.f27340i = f11;
            this.f27341j = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(849208527, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:215)");
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.material3.internal.n1.c(androidx.compose.foundation.a2.o(t10.j(xi.j(this.f27332a), this.f27333b, t10.k(this.f27334c, this.f27335d, h0Var, 0), this.f27336e, ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).va(this.f27340i)), this.f27337f, ht.e(false, 0.0f, 0L, 7, null), this.f27338g, null, null, this.f27339h, 24, null), null, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f27341j;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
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

    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$3\n*L\n331#1:489\n322#1:491\n322#1:492,9\n322#1:531\n322#1:501,6\n322#1:516,3\n322#1:525,2\n322#1:530\n322#1:507,9\n322#1:527,3\n322#1:519,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f27345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f27346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f27347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27348g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f27349h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f27350i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f27351j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27352k;

        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function0<Unit> function0, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27342a = g0Var;
            this.f27343b = j5Var;
            this.f27344c = j10;
            this.f27345d = f10;
            this.f27346e = l1Var;
            this.f27347f = z10;
            this.f27348g = jVar;
            this.f27349h = z11;
            this.f27350i = function0;
            this.f27351j = f11;
            this.f27352k = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1508735219, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:321)");
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.material3.internal.n1.c(androidx.compose.foundation.selection.e.c(t10.j(xi.j(this.f27342a), this.f27343b, t10.k(this.f27344c, this.f27345d, h0Var, 0), this.f27346e, ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).va(this.f27351j)), this.f27347f, this.f27348g, ht.e(false, 0.0f, 0L, 7, null), this.f27349h, null, this.f27350i, 16, null), null, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f27352k;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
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

    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$4\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,488:1\n75#2:489\n1#3:490\n70#4:491\n67#4,9:492\n77#4:531\n79#5,6:501\n86#5,3:516\n89#5,2:525\n93#5:530\n347#6,9:507\n356#6,3:527\n4206#7,6:519\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material3/SurfaceKt$Surface$4\n*L\n438#1:489\n429#1:491\n429#1:492,9\n429#1:531\n429#1:501,6\n429#1:516,3\n429#1:525,2\n429#1:530\n429#1:507,9\n429#1:527,3\n429#1:519,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f27355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f27356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f27357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f27358f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27359g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f27360h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f27361i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f27362j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27363k;

        /* JADX WARN: Multi-variable type inference failed */
        d(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function1<? super Boolean, Unit> function1, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27353a = g0Var;
            this.f27354b = j5Var;
            this.f27355c = j10;
            this.f27356d = f10;
            this.f27357e = l1Var;
            this.f27358f = z10;
            this.f27359g = jVar;
            this.f27360h = z11;
            this.f27361i = function1;
            this.f27362j = f11;
            this.f27363k = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1839065134, i10, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:428)");
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.material3.internal.n1.c(androidx.compose.foundation.selection.j.d(t10.j(xi.j(this.f27353a), this.f27354b, t10.k(this.f27355c, this.f27356d, h0Var, 0), this.f27357e, ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).va(this.f27362j)), this.f27358f, this.f27359g, ht.e(false, 0.0f, 0L, 7, null), this.f27360h, null, this.f27361i, 16, null), null, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f27363k;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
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

    public static androidx.compose.ui.unit.i a() {
        return androidx.compose.ui.unit.i.d(0);
    }

    private static final androidx.compose.ui.unit.i b() {
        return androidx.compose.ui.unit.i.d(0);
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void c(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            j5Var = androidx.compose.ui.graphics.w4.a();
        }
        if ((i11 & 4) != 0) {
            j10 = qj.f26453a.a(h0Var, 6).M0();
        }
        if ((i11 & 8) != 0) {
            j11 = r6.g(j10, h0Var, (i10 >> 6) & 14);
        }
        if ((i11 & 16) != 0) {
            f10 = 0;
        }
        if ((i11 & 32) != 0) {
            f11 = 0;
        }
        if ((i11 & 64) != 0) {
            l1Var = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1093433818, i10, -1, "androidx.compose.material3.Surface (Surface.kt:104)");
        }
        androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g6Var = f27323a;
        float fU = f10 + ((androidx.compose.ui.unit.i) h0Var.f0(g6Var)).u();
        androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j11)), g6Var.e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(421772006, true, new a(g0Var, j5Var, j10, fU, l1Var, f11, function2), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void d(boolean z10, @qd.l Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        androidx.compose.ui.g0 g0Var2 = (i12 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        boolean z12 = (i12 & 8) != 0 ? true : z11;
        androidx.compose.ui.graphics.j5 j5VarA = (i12 & 16) != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var;
        long jM0 = (i12 & 32) != 0 ? qj.f26453a.a(h0Var, 6).M0() : j10;
        long jG = (i12 & 64) != 0 ? r6.g(jM0, h0Var, (i10 >> 15) & 14) : j11;
        float f12 = (i12 & 128) != 0 ? 0 : f10;
        float f13 = (i12 & 256) != 0 ? 0 : f11;
        androidx.compose.foundation.l1 l1Var2 = (i12 & 512) != 0 ? null : l1Var;
        androidx.compose.foundation.interaction.j jVar2 = (i12 & 1024) == 0 ? jVar : null;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1416521139, i10, i11, "androidx.compose.material3.Surface (Surface.kt:313)");
        }
        if (jVar2 == null) {
            h0Var.N(1528143336);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar2 = (androidx.compose.foundation.interaction.j) objR0;
        } else {
            h0Var.N(-227800369);
        }
        h0Var.J();
        androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g6Var = f27323a;
        float fU = ((androidx.compose.ui.unit.i) h0Var.f0(g6Var)).u() + f12;
        androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(jG)), g6Var.e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(1508735219, true, new c(g0Var2, j5VarA, jM0, fU, l1Var2, z10, jVar2, z12, function0, f13, function2), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void e(boolean z10, @qd.l Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        androidx.compose.ui.g0 g0Var2 = (i12 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        boolean z12 = (i12 & 8) != 0 ? true : z11;
        androidx.compose.ui.graphics.j5 j5VarA = (i12 & 16) != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var;
        long jM0 = (i12 & 32) != 0 ? qj.f26453a.a(h0Var, 6).M0() : j10;
        long jG = (i12 & 64) != 0 ? r6.g(jM0, h0Var, (i10 >> 15) & 14) : j11;
        float f12 = (i12 & 128) != 0 ? 0 : f10;
        float f13 = (i12 & 256) != 0 ? 0 : f11;
        androidx.compose.foundation.l1 l1Var2 = (i12 & 512) != 0 ? null : l1Var;
        androidx.compose.foundation.interaction.j jVar2 = (i12 & 1024) == 0 ? jVar : null;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1931279214, i10, i11, "androidx.compose.material3.Surface (Surface.kt:420)");
        }
        if (jVar2 == null) {
            h0Var.N(643421417);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar2 = (androidx.compose.foundation.interaction.j) objR0;
        } else {
            h0Var.N(-533434450);
        }
        h0Var.J();
        androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g6Var = f27323a;
        float fU = ((androidx.compose.ui.unit.i) h0Var.f0(g6Var)).u() + f12;
        androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(jG)), g6Var.e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(-1839065134, true, new d(g0Var2, j5VarA, jM0, fU, l1Var2, z10, jVar2, z12, function1, f13, function2), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void f(@qd.l Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        androidx.compose.ui.g0 g0Var2 = (i12 & 2) != 0 ? androidx.compose.ui.g0.O : g0Var;
        boolean z11 = (i12 & 4) != 0 ? true : z10;
        androidx.compose.ui.graphics.j5 j5VarA = (i12 & 8) != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var;
        long jM0 = (i12 & 16) != 0 ? qj.f26453a.a(h0Var, 6).M0() : j10;
        long jG = (i12 & 32) != 0 ? r6.g(jM0, h0Var, (i10 >> 12) & 14) : j11;
        float f12 = (i12 & 64) != 0 ? 0 : f10;
        float f13 = (i12 & 128) != 0 ? 0 : f11;
        androidx.compose.foundation.l1 l1Var2 = (i12 & 256) != 0 ? null : l1Var;
        androidx.compose.foundation.interaction.j jVar2 = (i12 & 512) == 0 ? jVar : null;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1472753265, i10, i11, "androidx.compose.material3.Surface (Surface.kt:207)");
        }
        if (jVar2 == null) {
            h0Var.N(-1701037204);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.foundation.interaction.i.a();
                h0Var.h0(objR0);
            }
            jVar2 = (androidx.compose.foundation.interaction.j) objR0;
        } else {
            h0Var.N(2023337163);
        }
        h0Var.J();
        androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g6Var = f27323a;
        float fU = ((androidx.compose.ui.unit.i) h0Var.f0(g6Var)).u() + f12;
        androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(jG)), g6Var.e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(849208527, true, new b(g0Var2, j5VarA, jM0, fU, l1Var2, jVar2, z11, function0, f13, function2), h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> i() {
        return f27323a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.a9
    public static final androidx.compose.ui.g0 j(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, androidx.compose.foundation.l1 l1Var, float f10) {
        androidx.compose.ui.graphics.j5 j5Var2;
        androidx.compose.ui.g0 g0VarG;
        if (f10 > 0.0f) {
            j5Var2 = j5Var;
            g0VarG = androidx.compose.ui.graphics.i3.g(androidx.compose.ui.g0.O, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f10, 0.0f, 0.0f, 0.0f, 0.0f, 0L, j5Var2, false, null, 0L, 0L, 0, 124895, null);
        } else {
            j5Var2 = j5Var;
            g0VarG = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0VarW3 = g0Var.w3(g0VarG);
        androidx.compose.ui.g0 g0VarK = androidx.compose.ui.g0.O;
        if (l1Var != null) {
            g0VarK = androidx.compose.foundation.c1.k(g0VarK, l1Var.d(), l1Var.c(), j5Var2);
        }
        return androidx.compose.ui.draw.l.a(androidx.compose.foundation.y.c(g0VarW3.w3(g0VarK), j10, j5Var2), j5Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final long k(long j10, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2079918090, i10, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:478)");
        }
        long jE = r6.e(qj.f26453a.a(h0Var, 6), j10, f10, h0Var, (i10 << 3) & 1008);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jE;
    }
}