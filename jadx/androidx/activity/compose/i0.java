package androidx.activity.compose;

import android.annotation.SuppressLint;
import androidx.activity.l1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\\\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002A\u0010\f\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u00050\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "enabled", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "", "onBack", "g", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,281:1\n1282#2,6:282\n1282#2,3:295\n1285#2,3:299\n1282#2,6:302\n1282#2,6:308\n1282#2,6:314\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n607#3:288\n604#3,6:289\n605#4:298\n390#5,5:338\n390#5,5:348\n66#6,5:343\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n131#1:282,6\n140#1:295,3\n140#1:299,3\n143#1:302,6\n152#1:308,6\n156#1:314,6\n161#1:320,6\n167#1:326,6\n174#1:332,6\n140#1:288\n140#1:289,6\n140#1:298\n158#1:338,5\n176#1:348,5\n163#1:343,5\n*E\n"})
public final class i0 {

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/lifecycle/compose/a0$a", "Landroidx/lifecycle/compose/b0;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n158#2:394\n*E\n"})
    public static final class a implements androidx.lifecycle.compose.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.compose.a0 f1282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f1283b;

        public a(androidx.lifecycle.compose.a0 a0Var, r rVar) {
            this.f1282a = a0Var;
            this.f1283b = rVar;
        }

        @Override // androidx.lifecycle.compose.b0
        public void a() {
            this.f1283b.i(false);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,69:1\n163#2:70\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.compose.internal.b f1284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f1285b;

        public b(androidx.activity.compose.internal.b bVar, r rVar) {
            this.f1284a = bVar;
            this.f1285b = rVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f1284a.b(this.f1285b);
        }
    }

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/lifecycle/compose/a0$a", "Landroidx/lifecycle/compose/b0;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n1#1,393:1\n176#2:394\n*E\n"})
    public static final class c implements androidx.lifecycle.compose.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.compose.a0 f1286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.activity.compose.internal.b f1287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f1288c;

        public c(androidx.lifecycle.compose.a0 a0Var, androidx.activity.compose.internal.b bVar, r rVar) {
            this.f1286a = a0Var;
            this.f1287b = bVar;
            this.f1288c = rVar;
        }

        @Override // androidx.lifecycle.compose.b0
        public void a() {
            this.f1287b.b(this.f1288c);
        }
    }

    public static Unit a(r rVar, Function2 function2) {
        rVar.n(function2);
        return Unit.f107790a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.q
    @SuppressLint({"RememberReturnType"})
    public static final void g(boolean z10, @qd.l final Function2<kotlinx.coroutines.flow.i<androidx.activity.m>, ? super Continuation<Unit>, ? extends Object> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final boolean z11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-642000585);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            boolean z12 = i13 != 0 ? true : z10;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-642000585, i12, -1, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:118)");
            }
            Object objC = androidx.navigationevent.compose.i.f59493a.c(h0VarA0, androidx.navigationevent.compose.i.f59495c);
            if (objC == null) {
                h0VarA0.N(1512740606);
                objC = z.f1358a.c(h0VarA0, 6);
                h0VarA0.J();
            } else {
                h0VarA0.N(1512737723);
                h0VarA0.J();
            }
            if (objC == null) {
                throw new IllegalStateException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
            }
            boolean zM = h0VarA0.M(objC);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                androidx.navigationevent.d dVar = objC instanceof androidx.navigationevent.d ? (androidx.navigationevent.d) objC : null;
                androidx.navigationevent.c navigationEventDispatcher = dVar != null ? dVar.getNavigationEventDispatcher() : null;
                l1 l1Var = objC instanceof l1 ? (l1) objC : null;
                objR0 = new androidx.activity.compose.internal.b(navigationEventDispatcher, l1Var != null ? l1Var.getOnBackPressedDispatcher() : null);
                h0VarA0.h0(objR0);
            }
            final androidx.activity.compose.internal.b bVar = (androidx.activity.compose.internal.b) objR0;
            Object objR02 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR02 == aVar.a()) {
                objR02 = y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR02);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
            boolean z13 = z12;
            long jL = androidx.compose.runtime.a0.l(h0VarA0, 0);
            boolean zM2 = h0VarA0.M(bVar) | h0VarA0.U(jL);
            Object objR03 = h0VarA0.r0();
            if (zM2 || objR03 == aVar.a()) {
                objR03 = new r(r0Var, new b0(objC, jL));
                h0VarA0.h0(objR03);
            }
            final r rVar = (r) objR03;
            if (androidx.activity.a.f1226b) {
                h0VarA0.N(-348514256);
                boolean zT0 = h0VarA0.t0(rVar) | h0VarA0.t0(function2);
                Object objR04 = h0VarA0.r0();
                if (zT0 || objR04 == aVar.a()) {
                    objR04 = new Function0() { // from class: androidx.activity.compose.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            rVar.n(function2);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                y1.m((Function0) objR04, h0VarA0, 0);
                Boolean boolValueOf = Boolean.valueOf(z13);
                int i14 = i12 & 14;
                boolean zT02 = h0VarA0.t0(rVar) | (i14 == 4);
                Object objR05 = h0VarA0.r0();
                if (zT02 || objR05 == aVar.a()) {
                    z11 = z13;
                    objR05 = new Function1() { // from class: androidx.activity.compose.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return i0.i(rVar, z11, (androidx.lifecycle.compose.a0) obj);
                        }
                    };
                    h0VarA0.h0(objR05);
                } else {
                    z11 = z13;
                }
                androidx.lifecycle.compose.w.O(boolValueOf, rVar, null, (Function1) objR05, h0VarA0, i14, 4);
                boolean zT03 = h0VarA0.t0(bVar) | h0VarA0.t0(rVar);
                Object objR06 = h0VarA0.r0();
                if (zT03 || objR06 == aVar.a()) {
                    objR06 = new Function1() { // from class: androidx.activity.compose.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return i0.j(bVar, rVar, (s1) obj);
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                y1.c(bVar, rVar, (Function1) objR06, h0VarA0, 0);
                h0VarA0.J();
            } else {
                z11 = z13;
                h0VarA0.N(-347849492);
                boolean zT04 = h0VarA0.t0(rVar) | ((i12 & 14) == 4) | h0VarA0.t0(function2);
                Object objR07 = h0VarA0.r0();
                if (zT04 || objR07 == aVar.a()) {
                    objR07 = new Function0() { // from class: androidx.activity.compose.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return i0.k(rVar, z11, function2);
                        }
                    };
                    h0VarA0.h0(objR07);
                }
                y1.m((Function0) objR07, h0VarA0, 0);
                boolean zT05 = h0VarA0.t0(bVar) | h0VarA0.t0(rVar);
                Object objR08 = h0VarA0.r0();
                if (zT05 || objR08 == aVar.a()) {
                    objR08 = new Function1() { // from class: androidx.activity.compose.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return i0.l(bVar, rVar, (androidx.lifecycle.compose.a0) obj);
                        }
                    };
                    h0VarA0.h0(objR08);
                }
                androidx.lifecycle.compose.w.O(bVar, rVar, null, (Function1) objR08, h0VarA0, 0, 4);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
            z11 = z10;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.activity.compose.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i0.m(z11, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit h(r rVar, Function2 function2) {
        rVar.n(function2);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.compose.b0 i(r rVar, boolean z10, androidx.lifecycle.compose.a0 a0Var) {
        rVar.i(z10);
        return new a(a0Var, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 j(androidx.activity.compose.internal.b bVar, r rVar, s1 s1Var) {
        bVar.a(rVar);
        return new b(bVar, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(r rVar, boolean z10, Function2 function2) {
        rVar.i(z10);
        rVar.n(function2);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.compose.b0 l(androidx.activity.compose.internal.b bVar, r rVar, androidx.lifecycle.compose.a0 a0Var) {
        bVar.a(rVar);
        return new c(a0Var, bVar, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(z10, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}