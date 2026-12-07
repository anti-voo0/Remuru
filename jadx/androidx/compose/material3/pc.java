package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.ULong;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/pc;", "Landroidx/compose/material3/hy;", "<init>", "()V", "Landroidx/compose/material3/iy;", "", "a", "(Landroidx/compose/material3/iy;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/h2;", "targetColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3517:1\n97#2:3518\n166#2:3519\n139#3:3520\n1282#4,6:3521\n1282#4,6:3527\n1282#4,6:3533\n1282#4,6:3539\n1282#4,6:3545\n1282#4,6:3551\n1282#4,6:3594\n1282#4,6:3600\n70#5:3557\n67#5,9:3558\n77#5:3609\n79#6,6:3567\n86#6,3:3582\n89#6,2:3591\n93#6:3608\n347#7,9:3573\n356#7:3593\n357#7,2:3606\n4206#8,6:3585\n85#9:3610\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride\n*L\n2512#1:3518\n2512#1:3519\n2512#1:3520\n2521#1:3521,6\n2551#1:3527,6\n2554#1:3533,6\n2575#1:3539,6\n2581#1:3545,6\n2582#1:3551,6\n2590#1:3594,6\n2599#1:3600,6\n2571#1:3557\n2571#1:3558,9\n2571#1:3609\n2571#1:3567,6\n2571#1:3582,3\n2571#1:3591,2\n2571#1:3608\n2571#1:3573,9\n2571#1:3593\n2571#1:3606,2\n2571#1:3585,6\n2521#1:3610\n*E\n"})
public final class pc implements hy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final pc f25905a = new pc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25906b = 0;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25907a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2:3518\n95#2,10:3519\n106#2:3559\n79#3,6:3529\n86#3,3:3544\n89#3,2:3553\n93#3:3558\n347#4,9:3535\n356#4,3:3555\n4206#5,6:3547\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$actionsRow$1\n*L\n2538#1:3518\n2538#1:3519,10\n2538#1:3559\n2538#1:3529,6\n2538#1:3544,3\n2538#1:3553,2\n2538#1:3558\n2538#1:3535,9\n2538#1:3555,3\n2538#1:3547,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ iy f25908a;

        b(iy iyVar) {
            this.f25908a = iyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1658896622, i10, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar.<anonymous> (AppBar.kt:2537)");
            }
            t.e eVarO = androidx.compose.foundation.layout.t.f10416a.o();
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function3 function3A = this.f25908a.a();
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
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$appBarDragModifier$2$1", f = "AppBar.kt", i = {}, l = {2555}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f25910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ iy f25911c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(iy iyVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f25911c = iyVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25909a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f25910b;
                ga0 state = this.f25911c.f().getState();
                androidx.compose.animation.core.g0 g0VarD = this.f25911c.f().d();
                androidx.compose.animation.core.n nVarC = this.f25911c.f().c();
                this.f25909a = 1;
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
            c cVar = new c(this.f25911c, continuation);
            cVar.f25910b = f10;
            return cVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function0<androidx.compose.ui.graphics.h2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ iy f25912a;

        d(iy iyVar) {
            this.f25912a = iyVar;
        }

        public final long d() {
            ga0 state;
            da0 da0VarF = this.f25912a.f();
            return this.f25912a.b().a(((da0VarF == null || (state = da0VarF.getState()) == null) ? 0.0f : state.j()) > 0.01f ? 1.0f : 0.0f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.h2 invoke() {
            return androidx.compose.ui.graphics.h2.n(d());
        }
    }

    private pc() {
    }

    public static /* synthetic */ float d() {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(iy iyVar) {
        ga0 state;
        da0 da0VarF = iyVar.f();
        if (da0VarF == null || (state = da0VarF.getState()) == null) {
            return 0.0f;
        }
        return state.h();
    }

    private static final float i() {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(pc pcVar, iy iyVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        pcVar.a(iyVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final long k(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(iy iyVar, float f10) {
        ga0 state = iyVar.f().getState();
        state.l(state.h() + f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        long jM = ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        if (!ULong.o(jM, androidx.compose.ui.graphics.h2.f32507o)) {
            androidx.compose.ui.graphics.drawscope.f.e5(fVar, jM, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.hy
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final iy iyVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarG;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2137486921);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(iyVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2137486921, i11, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar (AppBar.kt:2510)");
            }
            if (Float.isNaN(iyVar.c()) || (Float.floatToRawIntBits(iyVar.c()) & Integer.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            boolean zM = h0VarA0.M(iyVar.b()) | h0VarA0.M(iyVar.f());
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.runtime.t8.e(new d(iyVar));
                h0VarA0.h0(objR0);
            }
            final androidx.compose.runtime.d9 d9VarC = androidx.compose.animation.i2.c(k((androidx.compose.runtime.d9) objR0), jm.b(c0.h1.DefaultEffects, h0VarA0, 6), null, null, h0VarA0, 0, 12);
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1658896622, true, new b(iyVar), h0VarA0, 54);
            if (iyVar.f() == null || iyVar.f().b()) {
                h0VarA0.N(690108113);
                h0VarA0.J();
                g0VarG = androidx.compose.ui.g0.O;
            } else {
                h0VarA0.N(689467622);
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                int i12 = i11 & 14;
                boolean z10 = i12 == 4;
                Object objR02 = h0VarA0.r0();
                if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.jc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return pc.l(iyVar, ((Float) obj).floatValue());
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.foundation.gestures.x2 x2VarH = androidx.compose.foundation.gestures.u2.h((Function1) objR02, h0VarA0, 0);
                boolean z11 = i12 == 4;
                Object objR03 = h0VarA0.r0();
                if (z11 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new c(iyVar, null);
                    h0VarA0.h0(objR03);
                }
                g0VarG = androidx.compose.foundation.gestures.u2.g(aVar, x2VarH, u3Var, false, null, false, null, (Function3) objR03, false, 188, null);
                h0VarA0.J();
            }
            androidx.compose.ui.g0 g0VarW3 = iyVar.d().w3(g0VarG);
            boolean zM2 = h0VarA0.M(d9VarC);
            Object objR04 = h0VarA0.r0();
            if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material3.kc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pc.m(d9VarC, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.q.b(g0VarW3, (Function1) objR04);
            Object objR05 = h0VarA0.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR05 == aVar2.a()) {
                objR05 = new lc();
                h0VarA0.h0(objR05);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR05, 1, null);
            Unit unit = Unit.f107790a;
            Object objR06 = h0VarA0.r0();
            if (objR06 == aVar2.a()) {
                objR06 = a.f25907a;
                h0VarA0.h0(objR06);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.input.pointer.a1.e(g0VarF, unit, (PointerInputEventHandler) objR06);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE);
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            androidx.compose.ui.g0 g0VarU0 = p1.U0(androidx.compose.ui.draw.l.b(androidx.compose.foundation.layout.nb.e(androidx.compose.ui.g0.O, iyVar.l())), iyVar.f());
            boolean z12 = (i11 & 14) == 4;
            Object objR07 = h0VarA0.r0();
            if (z12 || objR07 == aVar2.a()) {
                objR07 = new androidx.compose.material3.internal.o2() { // from class: androidx.compose.material3.mc
                    @Override // androidx.compose.material3.internal.o2
                    public final float invoke() {
                        return pc.h(iyVar);
                    }
                };
                h0VarA0.h0(objR07);
            }
            androidx.compose.material3.internal.o2 o2Var = (androidx.compose.material3.internal.o2) objR07;
            long jF = iyVar.b().f();
            long jI = iyVar.b().i();
            long jD = iyVar.b().d();
            long jH = iyVar.b().h();
            Function2 function2I = iyVar.i();
            androidx.compose.ui.text.v4 v4VarK = iyVar.k();
            Function2 function2G = iyVar.g();
            androidx.compose.ui.text.v4 v4VarH = iyVar.h();
            t.f fVarM = androidx.compose.foundation.layout.t.f10416a.m();
            e.b bVarJ = iyVar.j();
            Function2 function2E = iyVar.e();
            float fC = iyVar.c();
            Object objR08 = h0VarA0.r0();
            if (objR08 == aVar2.a()) {
                objR08 = new nc();
                h0VarA0.h0(objR08);
            }
            p1.A0(g0VarU0, o2Var, jF, jI, jH, jD, function2I, v4VarK, function2G, v4VarH, (Function0) objR08, fVarM, bVarJ, 0, false, function2E, gVarE, fC, h0VarA0, 0, 1600566);
            h0VarA0 = h0VarA0;
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.oc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pc.j(this.f25619a, iyVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}