package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/bd;", "Landroidx/compose/material3/ia0;", "<init>", "()V", "Landroidx/compose/material3/ja0;", "", "a", "(Landroidx/compose/material3/ja0;Landroidx/compose/runtime/h0;I)V", "", "hideTopRowSemantics", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultTwoRowsTopAppBarOverride\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3517:1\n97#2:3518\n166#2:3519\n97#2:3521\n166#2:3522\n139#3:3520\n139#3:3523\n75#4:3524\n1#5:3525\n1282#6,6:3526\n1282#6,6:3532\n1282#6,6:3538\n1282#6,6:3544\n1282#6,6:3550\n1282#6,6:3556\n1282#6,6:3562\n1282#6,6:3568\n1282#6,6:3574\n1282#6,6:3580\n1282#6,6:3661\n1282#6,6:3667\n70#7:3586\n67#7,9:3587\n77#7:3681\n79#8,6:3596\n86#8,3:3611\n89#8,2:3620\n79#8,6:3634\n86#8,3:3649\n89#8,2:3658\n93#8:3676\n93#8:3680\n347#9,9:3602\n356#9:3622\n347#9,9:3640\n356#9:3660\n357#9,2:3674\n357#9,2:3678\n4206#10,6:3614\n4206#10,6:3652\n87#11:3623\n83#11,10:3624\n94#11:3677\n52#12:3673\n85#13:3682\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultTwoRowsTopAppBarOverride\n*L\n2734#1:3518\n2734#1:3519\n2737#1:3521\n2737#1:3522\n2734#1:3520\n2737#1:3523\n2743#1:3524\n2750#1:3526,6\n2751#1:3532,6\n2762#1:3538,6\n2763#1:3544,6\n2767#1:3550,6\n2778#1:3556,6\n2781#1:3562,6\n2798#1:3568,6\n2799#1:3574,6\n2800#1:3580,6\n2808#1:3661,6\n2834#1:3667,6\n2794#1:3586\n2794#1:3587,9\n2794#1:3681\n2794#1:3596,6\n2794#1:3611,3\n2794#1:3620,2\n2802#1:3634,6\n2802#1:3649,3\n2802#1:3658,2\n2802#1:3676\n2794#1:3680\n2794#1:3602,9\n2794#1:3622\n2802#1:3640,9\n2802#1:3660\n2802#1:3674,2\n2794#1:3678,2\n2794#1:3614,6\n2802#1:3652,6\n2802#1:3623\n2802#1:3624,10\n2802#1:3677\n2850#1:3673\n2767#1:3682\n*E\n"})
public final class bd implements ia0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final bd f20549a = new bd();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f20550b = 0;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20551a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultTwoRowsTopAppBarOverride$TwoRowsTopAppBar$actionsRow$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2:3518\n95#2,10:3519\n106#2:3559\n79#3,6:3529\n86#3,3:3544\n89#3,2:3553\n93#3:3558\n347#4,9:3535\n356#4,3:3555\n4206#5,6:3547\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultTwoRowsTopAppBarOverride$TwoRowsTopAppBar$actionsRow$1\n*L\n2756#1:3518\n2756#1:3519,10\n2756#1:3559\n2756#1:3529,6\n2756#1:3544,3\n2756#1:3553,2\n2756#1:3558\n2756#1:3535,9\n2756#1:3555,3\n2756#1:3547,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ja0 f20552a;

        b(ja0 ja0Var) {
            this.f20552a = ja0Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1333673671, i10, -1, "androidx.compose.material3.DefaultTwoRowsTopAppBarOverride.TwoRowsTopAppBar.<anonymous> (AppBar.kt:2755)");
            }
            t.e eVarO = androidx.compose.foundation.layout.t.f10416a.o();
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3A = this.f20552a.a();
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarO, cVarQ, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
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
            function3A.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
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

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function0<androidx.compose.ui.graphics.h2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ja0 f20553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f20554b;

        c(ja0 ja0Var, Function0<Float> function0) {
            this.f20553a = ja0Var;
            this.f20554b = function0;
        }

        public final long d() {
            return this.f20553a.c().a(this.f20554b.invoke().floatValue());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.h2 invoke() {
            return androidx.compose.ui.graphics.h2.n(d());
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultTwoRowsTopAppBarOverride$TwoRowsTopAppBar$appBarDragModifier$2$1", f = "AppBar.kt", i = {}, l = {2782}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f20556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ja0 f20557c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ja0 ja0Var, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f20557c = ja0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20555a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f20556b;
                ga0 state = this.f20557c.g().getState();
                androidx.compose.animation.core.g0<Float> g0VarD = this.f20557c.g().d();
                androidx.compose.animation.core.n<Float> nVarC = this.f20557c.g().c();
                this.f20555a = 1;
                if (p1.h1(state, f10, g0VarD, nVarC, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            d dVar = new d(this.f20557c, continuation);
            dVar.f20556b = f10;
            return dVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    private bd() {
    }

    public static /* synthetic */ float f() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(Function0 function0) {
        return 1.0f - ((Number) function0.invoke()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(Function0 function0) {
        return ((Number) function0.invoke()).floatValue() < 0.5f;
    }

    private static final boolean n(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(ja0 ja0Var, float f10) {
        ga0 state = ja0Var.g().getState();
        state.l(state.h() + f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, ((androidx.compose.ui.graphics.h2) function0.invoke()).M(), 0L, 0L, 0.0f, null, null, 0, 126, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        return Unit.f107790a;
    }

    private static final float r() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float s(ja0 ja0Var) {
        ga0 state;
        da0 da0VarG = ja0Var.g();
        if (da0VarG == null || (state = da0VarG.getState()) == null) {
            return 0.0f;
        }
        return state.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(bd bdVar, ja0 ja0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        bdVar.a(ja0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float u(ja0 ja0Var) {
        ga0 state;
        da0 da0VarG = ja0Var.g();
        if (da0VarG == null || (state = da0VarG.getState()) == null) {
            return 0.0f;
        }
        return state.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float v(Function0 function0) {
        return p1.b1().a(((Number) function0.invoke()).floatValue());
    }

    @Override // androidx.compose.material3.ia0
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final ja0 ja0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.ui.g0 g0VarG;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1640665680);
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0VarA0.M(ja0Var) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1640665680, i11, -1, "androidx.compose.material3.DefaultTwoRowsTopAppBarOverride.TwoRowsTopAppBar (AppBar.kt:2732)");
            }
            if (Float.isNaN(ja0Var.b()) || (Float.floatToRawIntBits(ja0Var.b()) & Integer.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The collapsedHeight is expected to be specified and finite");
            }
            if (Float.isNaN(ja0Var.d()) || (Float.floatToRawIntBits(ja0Var.d()) & Integer.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            if (androidx.compose.ui.unit.i.f(ja0Var.d(), ja0Var.b()) < 0) {
                throw new IllegalArgumentException("The expandedHeight is expected to be greater or equal to the collapsedHeight");
            }
            int iF8 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).f8(ja0Var.o());
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material3.rc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(bd.u(ja0Var));
                    }
                };
                h0VarA0.h0(objR0);
            }
            final Function0 function0 = (Function0) objR0;
            boolean zM = (i12 == 4) | h0VarA0.M(function0);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new c(ja0Var, function0);
                h0VarA0.h0(objR02);
            }
            final Function0 function02 = (Function0) objR02;
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1333673671, true, new b(ja0Var), h0VarA0, 54);
            boolean zM2 = h0VarA0.M(function0);
            Object objR03 = h0VarA0.r0();
            if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function0() { // from class: androidx.compose.material3.sc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(bd.v(function0));
                    }
                };
                h0VarA0.h0(objR03);
            }
            Function0 function03 = (Function0) objR03;
            boolean zM3 = h0VarA0.M(function0);
            Object objR04 = h0VarA0.r0();
            if (zM3 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material3.tc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(bd.l(function0));
                    }
                };
                h0VarA0.h0(objR04);
            }
            Function0 function04 = (Function0) objR04;
            boolean zM4 = h0VarA0.M(function0);
            Object objR05 = h0VarA0.r0();
            if (zM4 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                objR05 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.uc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(bd.m(function0));
                    }
                });
                h0VarA0.h0(objR05);
            }
            androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR05;
            boolean z11 = !n(d9Var);
            if (ja0Var.g() == null || ja0Var.g().b()) {
                h0VarA0.N(-340499894);
                h0VarA0.J();
                g0VarG = androidx.compose.ui.g0.O;
            } else {
                h0VarA0.N(-341140385);
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                boolean z12 = i12 == 4;
                Object objR06 = h0VarA0.r0();
                if (z12 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR06 = new Function1() { // from class: androidx.compose.material3.vc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return bd.o(ja0Var, ((Float) obj).floatValue());
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                androidx.compose.foundation.gestures.x2 x2VarH = androidx.compose.foundation.gestures.u2.h((Function1) objR06, h0VarA0, 0);
                boolean z13 = i12 == 4;
                Object objR07 = h0VarA0.r0();
                if (z13 || objR07 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR07 = new d(ja0Var, null);
                    h0VarA0.h0(objR07);
                }
                g0VarG = androidx.compose.foundation.gestures.u2.g(aVar, x2VarH, u3Var, false, null, false, null, (Function3) objR07, false, 188, null);
                h0VarA0.J();
            }
            androidx.compose.ui.g0 g0VarW3 = ja0Var.e().w3(g0VarG);
            boolean zM5 = h0VarA0.M(function02);
            Object objR08 = h0VarA0.r0();
            if (zM5 || objR08 == androidx.compose.runtime.h0.f30440a.a()) {
                objR08 = new Function1() { // from class: androidx.compose.material3.wc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return bd.p(function02, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR08);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.q.b(g0VarW3, (Function1) objR08);
            Object objR09 = h0VarA0.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR09 == aVar2.a()) {
                objR09 = new xc();
                h0VarA0.h0(objR09);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR09, 1, null);
            Unit unit = Unit.f107790a;
            Object objR010 = h0VarA0.r0();
            if (objR010 == aVar2.a()) {
                objR010 = a.f20551a;
                h0VarA0.h0(objR010);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.input.pointer.a1.e(g0VarF, unit, (PointerInputEventHandler) objR010);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE);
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar4.g());
            g0.a aVar5 = androidx.compose.ui.g0.O;
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(tVar.y(), aVar3.u(), h0VarA0, 0);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, aVar5);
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar4, h0VarA0, f1VarB, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar4.g());
            androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.draw.l.b(androidx.compose.foundation.layout.nb.e(aVar5, ja0Var.r()));
            Object objR011 = h0VarA0.r0();
            if (objR011 == aVar2.a()) {
                objR011 = new yc();
                h0VarA0.h0(objR011);
            }
            p1.A0(g0VarB2, (androidx.compose.material3.internal.o2) objR011, ja0Var.c().f(), ja0Var.c().i(), ja0Var.c().h(), ja0Var.c().d(), ja0Var.j(), ja0Var.k(), ja0Var.h(), ja0Var.i(), function03, tVar.m(), ja0Var.p(), 0, ((Boolean) d9Var.getValue()).booleanValue(), ja0Var.f(), gVarE, ja0Var.b(), h0VarA0, 0, 1575984);
            androidx.compose.foundation.layout.qa qaVarR = ja0Var.r();
            androidx.compose.foundation.layout.cc.f9823b.getClass();
            androidx.compose.ui.g0 g0VarU0 = p1.U0(androidx.compose.ui.draw.l.b(androidx.compose.foundation.layout.nb.e(aVar5, androidx.compose.foundation.layout.ya.k(qaVarR, androidx.compose.foundation.layout.cc.g()))), ja0Var.g());
            boolean z14 = i12 == 4;
            Object objR012 = h0VarA0.r0();
            if (z14 || objR012 == aVar2.a()) {
                objR012 = new androidx.compose.material3.internal.o2() { // from class: androidx.compose.material3.zc
                    @Override // androidx.compose.material3.internal.o2
                    public final float invoke() {
                        return bd.s(ja0Var);
                    }
                };
                h0VarA0.h0(objR012);
            }
            androidx.compose.material3.internal.o2 o2Var = (androidx.compose.material3.internal.o2) objR012;
            long jF = ja0Var.c().f();
            long jI = ja0Var.c().i();
            long jD = ja0Var.c().d();
            long jH = ja0Var.c().h();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2N = ja0Var.n();
            androidx.compose.ui.text.v4 v4VarQ = ja0Var.q();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2L = ja0Var.l();
            androidx.compose.ui.text.v4 v4VarM = ja0Var.m();
            t.n nVarK = tVar.k();
            e.b bVarP = ja0Var.p();
            float fD = ja0Var.d() - ja0Var.b();
            s6 s6Var = s6.f27009a;
            h0Var2 = h0VarA0;
            p1.A0(g0VarU0, o2Var, jF, jI, jH, jD, function2N, v4VarQ, function2L, v4VarM, function04, nVarK, bVarP, iF8, z11, s6Var.k(), s6Var.A(), fD, h0Var2, 0, 1769520);
            if (h.a(h0Var2)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ad
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bd.t(this.f20243a, ja0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}