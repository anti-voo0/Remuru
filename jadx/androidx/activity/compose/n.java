package androidx.activity.compose;

import androidx.activity.l1;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "enabled", "Lkotlin/Function0;", "", "onBack", "g", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,176:1\n1282#2,6:177\n1282#2,6:183\n1282#2,6:189\n1282#2,6:195\n1282#2,6:201\n1282#2,6:207\n1282#2,6:213\n390#3,5:219\n390#3,5:229\n66#4,5:224\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n120#1:177,6\n131#1:183,6\n137#1:189,6\n141#1:195,6\n146#1:201,6\n152#1:207,6\n159#1:213,6\n143#1:219,5\n161#1:229,5\n148#1:224,5\n*E\n"})
public final class n {

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/lifecycle/compose/a0$a", "Landroidx/lifecycle/compose/b0;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,393:1\n143#2:394\n*E\n"})
    public static final class a implements androidx.lifecycle.compose.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.compose.a0 f1315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f1316b;

        public a(androidx.lifecycle.compose.a0 a0Var, q qVar) {
            this.f1315a = a0Var;
            this.f1316b = qVar;
        }

        @Override // androidx.lifecycle.compose.b0
        public void a() {
            this.f1316b.i(false);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,69:1\n148#2:70\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.compose.internal.b f1317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f1318b;

        public b(androidx.activity.compose.internal.b bVar, q qVar) {
            this.f1317a = bVar;
            this.f1318b = qVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f1317a.b(this.f1318b);
        }
    }

    /* JADX INFO: compiled from: LifecycleEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/lifecycle/compose/a0$a", "Landroidx/lifecycle/compose/b0;", "", "a", "()V", "lifecycle-runtime-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n1#1,393:1\n161#2:394\n*E\n"})
    public static final class c implements androidx.lifecycle.compose.b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.compose.a0 f1319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.activity.compose.internal.b f1320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f1321c;

        public c(androidx.lifecycle.compose.a0 a0Var, androidx.activity.compose.internal.b bVar, q qVar) {
            this.f1319a = a0Var;
            this.f1320b = bVar;
            this.f1321c = qVar;
        }

        @Override // androidx.lifecycle.compose.b0
        public void a() {
            this.f1320b.b(this.f1321c);
        }
    }

    public static Unit f(q qVar, Function0 function0) {
        qVar.m(function0);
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
    public static final void g(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-361453782);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                z10 = true;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-361453782, i12, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:107)");
            }
            Object objC = androidx.navigationevent.compose.i.f59493a.c(h0VarA0, androidx.navigationevent.compose.i.f59495c);
            if (objC == null) {
                h0VarA0.N(535274673);
                objC = z.f1358a.c(h0VarA0, 6);
                h0VarA0.J();
            } else {
                h0VarA0.N(535271790);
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
            long jL = androidx.compose.runtime.a0.l(h0VarA0, 0);
            boolean zM2 = h0VarA0.M(bVar) | h0VarA0.U(jL);
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new q(new g(objC, jL));
                h0VarA0.h0(objR02);
            }
            final q qVar = (q) objR02;
            if (androidx.activity.a.f1226b) {
                h0VarA0.N(-585307852);
                boolean zT0 = h0VarA0.t0(qVar) | ((i12 & org.objectweb.asm.w.Y1) == 32);
                Object objR03 = h0VarA0.r0();
                if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new Function0() { // from class: androidx.activity.compose.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            qVar.m(function0);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                y1.m((Function0) objR03, h0VarA0, 0);
                Boolean boolValueOf = Boolean.valueOf(z10);
                boolean zT02 = h0VarA0.t0(qVar);
                boolean z11 = true;
                int i14 = i12 & 14;
                if (i14 != 4) {
                    z11 = false;
                }
                boolean z12 = zT02 | z11;
                Object objR04 = h0VarA0.r0();
                if (z12 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR04 = new Function1() { // from class: androidx.activity.compose.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return n.i(qVar, z10, (androidx.lifecycle.compose.a0) obj);
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                androidx.lifecycle.compose.w.O(boolValueOf, qVar, null, (Function1) objR04, h0VarA0, i14, 4);
                boolean zT03 = h0VarA0.t0(bVar) | h0VarA0.t0(qVar);
                Object objR05 = h0VarA0.r0();
                if (zT03 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR05 = new Function1() { // from class: androidx.activity.compose.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return n.j(bVar, qVar, (s1) obj);
                        }
                    };
                    h0VarA0.h0(objR05);
                }
                y1.c(bVar, qVar, (Function1) objR05, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-584634160);
                boolean zT04 = ((i12 & 14) == 4) | h0VarA0.t0(qVar) | ((i12 & org.objectweb.asm.w.Y1) == 32);
                Object objR06 = h0VarA0.r0();
                if (zT04 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR06 = new Function0() { // from class: androidx.activity.compose.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return n.k(qVar, z10, function0);
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                y1.m((Function0) objR06, h0VarA0, 0);
                boolean zT05 = h0VarA0.t0(bVar) | h0VarA0.t0(qVar);
                Object objR07 = h0VarA0.r0();
                if (zT05 || objR07 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR07 = new Function1() { // from class: androidx.activity.compose.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return n.l(bVar, qVar, (androidx.lifecycle.compose.a0) obj);
                        }
                    };
                    h0VarA0.h0(objR07);
                }
                androidx.lifecycle.compose.w.O(bVar, qVar, null, (Function1) objR07, h0VarA0, 0, 4);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.activity.compose.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return n.m(z10, function0, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit h(q qVar, Function0 function0) {
        qVar.m(function0);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.compose.b0 i(q qVar, boolean z10, androidx.lifecycle.compose.a0 a0Var) {
        qVar.i(z10);
        return new a(a0Var, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 j(androidx.activity.compose.internal.b bVar, q qVar, s1 s1Var) {
        bVar.a(qVar);
        return new b(bVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(q qVar, boolean z10, Function0 function0) {
        qVar.i(z10);
        qVar.m(function0);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.compose.b0 l(androidx.activity.compose.internal.b bVar, q qVar, androidx.lifecycle.compose.a0 a0Var) {
        bVar.a(qVar);
        return new c(a0Var, bVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z10, Function0 function0, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(z10, function0, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}