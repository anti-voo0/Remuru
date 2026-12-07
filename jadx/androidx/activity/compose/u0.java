package androidx.activity.compose;

import androidx.activity.x0;
import androidx.activity.z0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ReportDrawn.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\f\u001a\u00020\u00032\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/Function0;", "", "predicate", "", "n", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "h", "(Landroidx/compose/runtime/h0;I)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "k", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,153:1\n1282#2,6:154\n1282#2,6:160\n1282#2,6:166\n66#3,5:172\n66#3,5:177\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt\n*L\n119#1:154,6\n136#1:160,6\n151#1:166,6\n121#1:172,5\n124#1:177,5\n*E\n"})
public final class u0 {

    /* JADX INFO: compiled from: ReportDrawn.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1", f = "ReportDrawn.kt", i = {0}, l = {org.objectweb.asm.w.T2}, m = "invokeSuspend", n = {"$this$reportWhenComplete$iv"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnAfter$1$1\n+ 2 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt\n*L\n1#1,153:1\n168#2,10:154\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnAfter$1$1\n*L\n151#1:154,10\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x0 f1349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f1350d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(x0 x0Var, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1349c = x0Var;
            this.f1350d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1349c, this.f1350d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            x0 x0Var;
            Throwable th;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f1348b;
            if (i10 == 0) {
                ResultKt.n(obj);
                x0 x0Var2 = this.f1349c;
                Function1<Continuation<? super Unit>, Object> function1 = this.f1350d;
                x0Var2.c();
                if (!x0Var2.e()) {
                    try {
                        this.f1347a = x0Var2;
                        this.f1348b = 1;
                        if (function1.invoke(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        x0Var = x0Var2;
                        x0Var.h();
                    } catch (Throwable th2) {
                        x0Var = x0Var2;
                        th = th2;
                        x0Var.h();
                        throw th;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x0Var = (x0) this.f1347a;
                try {
                    ResultKt.n(obj);
                    x0Var.h();
                } catch (Throwable th3) {
                    th = th3;
                    x0Var.h();
                    throw th;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt\n*L\n1#1,69:1\n121#2:70\n*E\n"})
    public static final class b implements r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt\n*L\n1#1,69:1\n124#2:70\n*E\n"})
    public static final class c implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f1351a;

        public c(m0 m0Var) {
            this.f1351a = m0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f1351a.n();
        }
    }

    public static /* synthetic */ boolean e() {
        return true;
    }

    @androidx.compose.runtime.q
    public static final void h(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1357012904);
        if (h0VarA0.r(i10 != 0, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1357012904, i10, -1, "androidx.activity.compose.ReportDrawn (ReportDrawn.kt:135)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new q0();
                h0VarA0.h0(objR0);
            }
            n((Function0) objR0, h0VarA0, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.activity.compose.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u0.j(i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean i() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    public static final void k(@qd.l final Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2;
        x0 fullyDrawnReporter;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(945311272);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(945311272, i11, -1, "androidx.activity.compose.ReportDrawnAfter (ReportDrawn.kt:148)");
            }
            z0 z0VarC = x.f1355a.c(h0VarA0, 6);
            if (z0VarC == null || (fullyDrawnReporter = z0VarC.getFullyDrawnReporter()) == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    function2 = new Function2() { // from class: androidx.activity.compose.s0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return u0.l(function1, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    };
                    ((m6) o7VarC0).a(function2);
                }
                return;
            }
            boolean zT0 = h0VarA0.t0(fullyDrawnReporter) | h0VarA0.t0(function1);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(fullyDrawnReporter, function1, null);
                h0VarA0.h0(objR0);
            }
            y1.h(function1, fullyDrawnReporter, (Function2) objR0, h0VarA0, i11 & 14);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            function2 = new Function2() { // from class: androidx.activity.compose.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u0.m(function1, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            };
            ((m6) o7VarC0).a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(function1, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function1 function1, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(function1, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    public static final void n(@qd.l final Function0<Boolean> function0, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2;
        final x0 fullyDrawnReporter;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2047119994);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2047119994, i11, -1, "androidx.activity.compose.ReportDrawnWhen (ReportDrawn.kt:116)");
            }
            z0 z0VarC = x.f1355a.c(h0VarA0, 6);
            if (z0VarC == null || (fullyDrawnReporter = z0VarC.getFullyDrawnReporter()) == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    function2 = new Function2() { // from class: androidx.activity.compose.n0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return u0.o(function0, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    };
                    ((m6) o7VarC0).a(function2);
                }
                return;
            }
            boolean zT0 = h0VarA0.t0(fullyDrawnReporter) | ((i11 & 14) == 4);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.activity.compose.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return u0.p(fullyDrawnReporter, function0, (s1) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            y1.c(fullyDrawnReporter, function0, (Function1) objR0, h0VarA0, (i11 << 3) & org.objectweb.asm.w.Y1);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            function2 = new Function2() { // from class: androidx.activity.compose.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u0.q(function0, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            };
            ((m6) o7VarC0).a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function0 function0, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        n(function0, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 p(x0 x0Var, Function0 function0, s1 s1Var) {
        return x0Var.e() ? new b() : new c(new m0(x0Var, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        n(function0, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}