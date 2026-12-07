package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.a6;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.e3;
import androidx.compose.foundation.text.selection.t1;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a,\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\b\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aL\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "q", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "n", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/selection/w0;", "selection", "Lkotlin/Function1;", "onSelectionChange", "children", "p", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 ClipboardEventsHandler.jvmAndAndroid.kt\nandroidx/compose/foundation/text/ClipboardEventsHandler_jvmAndAndroidKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,199:1\n1047#2,6:200\n1047#2,6:206\n1047#2,6:212\n1047#2,6:218\n1047#2,3:232\n1050#2,3:236\n1047#2,6:240\n1047#2,6:252\n1047#2,6:264\n1047#2,6:270\n1047#2,6:276\n75#3:224\n75#3:239\n75#3:246\n615#4:225\n612#4,6:226\n613#5:235\n29#6,5:247\n85#7:258\n117#7,2:259\n35#8,3:261\n39#8:282\n68#9,5:283\n*S KotlinDebug\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt\n*L\n58#1:200,6\n62#1:206,6\n96#1:212,6\n98#1:218,6\n101#1:232,3\n101#1:236,3\n104#1:240,6\n192#1:252,6\n148#1:264,6\n153#1:270,6\n181#1:276,6\n100#1:224\n102#1:239\n113#1:246\n101#1:225\n101#1:226,6\n101#1:235\n124#1:247,5\n58#1:258\n58#1:259,2\n146#1:261,3\n146#1:282\n193#1:283,5\n*E\n"})
public final class t1 {

    /* JADX INFO: compiled from: SelectionContainer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1", f = "SelectionContainer.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.h1 f15697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.f f15698c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.platform.h1 h1Var, androidx.compose.ui.text.f fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15697b = h1Var;
            this.f15698c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15697b, this.f15698c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15696a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.platform.h1 h1Var = this.f15697b;
                androidx.compose.ui.platform.f1 f1VarE = androidx.compose.foundation.internal.a.e(this.f15698c);
                this.f15696a = 1;
                if (h1Var.c(f1VarE, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SelectionContainer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r6 f15699a;

        b(r6 r6Var) {
            this.f15699a = r6Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = a6.g(n0Var, this.f15699a, continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt\n*L\n1#1,629:1\n194#2,3:630\n*E\n"})
    public static final class c implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e3 f15700a;

        public c(e3 e3Var) {
            this.f15700a = e3Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f15700a.E0();
            this.f15700a.U0(false);
        }
    }

    /* JADX INFO: compiled from: SelectionContainer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements a0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f15701a;

        d(Function0 function0) {
            this.f15701a = function0;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final /* synthetic */ long a() {
            return ((o0.g) this.f15701a.invoke()).B();
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof a0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f15701a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7943, key = -1799563674, startOffset = 5475)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit A(final e3 e3Var, final b4 b4Var, final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1799563674, i10, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous> (SelectionContainer.kt:136)");
            }
            androidx.compose.foundation.text.h3.e(e3Var, androidx.compose.runtime.internal.a0.e(-284825865, true, new Function2() { // from class: androidx.compose.foundation.text.selection.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.B(b4Var, function2, e3Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7937, key = -284825865, startOffset = 5510)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit B(b4 b4Var, final Function2 function2, final e3 e3Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-284825865, i10, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous> (SelectionContainer.kt:137)");
            }
            androidx.compose.runtime.y0.f(e4.c().e(b4Var), androidx.compose.runtime.internal.a0.e(610483127, true, new Function2() { // from class: androidx.compose.foundation.text.selection.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.C(function2, e3Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7927, key = 610483127, startOffset = 5597)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit C(Function2 function2, final e3 e3Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(610483127, i10, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous>.<anonymous> (SelectionContainer.kt:138)");
            }
            function2.invoke(h0Var, 0);
            if (e3Var.A0() && e3Var.e0() && !e3Var.C0()) {
                h0Var.N(-1736224054);
                w0 w0VarN0 = e3Var.n0();
                if (w0VarN0 == null) {
                    h0Var.N(2011629175);
                    h0Var.J();
                } else {
                    h0Var.N(2011629176);
                    h0Var.N(-1736222526);
                    List listQ = CollectionsKt.Q(Boolean.TRUE, Boolean.FALSE);
                    int size = listQ.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        boolean zBooleanValue = ((Boolean) listQ.get(i11)).booleanValue();
                        boolean zP = h0Var.P(zBooleanValue);
                        Object objR0 = h0Var.r0();
                        if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new e3.d(zBooleanValue, e3Var);
                            h0Var.h0(objR0);
                        }
                        r6 r6Var = (r6) objR0;
                        boolean zP2 = h0Var.P(zBooleanValue);
                        Object objR02 = h0Var.r0();
                        if (zP2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR02 = zBooleanValue ? new Function0() { // from class: androidx.compose.foundation.text.selection.h1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return t1.D(e3Var);
                                }
                            } : new Function0() { // from class: androidx.compose.foundation.text.selection.i1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return t1.E(e3Var);
                                }
                            };
                            h0Var.h0(objR02);
                        }
                        Function0 function0 = (Function0) objR02;
                        androidx.compose.ui.text.style.k kVarF = zBooleanValue ? w0VarN0.h().f() : w0VarN0.f().f();
                        float fS0 = zBooleanValue ? e3Var.s0() : e3Var.a0();
                        androidx.compose.ui.text.style.k kVar = kVarF;
                        d dVar = new d(function0);
                        boolean zG = w0VarN0.g();
                        g0.a aVar = androidx.compose.ui.g0.O;
                        boolean zT0 = h0Var.t0(r6Var);
                        Object objR03 = h0Var.r0();
                        if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR03 = new b(r6Var);
                            h0Var.h0(objR03);
                        }
                        l.n(dVar, zBooleanValue, kVar, zG, 0L, fS0, androidx.compose.ui.input.pointer.a1.e(aVar, r6Var, (PointerInputEventHandler) objR03), h0Var, 0, 16);
                    }
                    h0Var.J();
                    h0Var.J();
                }
                h0Var.J();
            } else {
                h0Var.N(2013602667);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g D(e3 e3Var) {
        long jB;
        o0.g gVarT0 = e3Var.t0();
        if (gVarT0 != null) {
            jB = gVarT0.B();
        } else {
            o0.g.f114490b.getClass();
            jB = o0.g.f114493e;
        }
        return o0.g.d(jB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g E(e3 e3Var) {
        long jB;
        o0.g gVarB0 = e3Var.b0();
        if (gVarB0 != null) {
            jB = gVarB0.B();
        } else {
            o0.g.f114490b.getClass();
            jB = o0.g.f114493e;
        }
        return o0.g.d(jB);
    }

    public static androidx.compose.runtime.r1 a(e3 e3Var, androidx.compose.runtime.s1 s1Var) {
        return new c(e3Var);
    }

    public static b4 e() {
        return new b4();
    }

    public static androidx.compose.ui.text.f f(e3 e3Var) {
        return e3Var.m0();
    }

    public static Unit g(androidx.compose.runtime.e5 e5Var, w0 w0Var) {
        e5Var.setValue(w0Var);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3192, key = -1162635549, startOffset = 3048)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void n(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1162635549);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1162635549, i11, -1, "androidx.compose.foundation.text.selection.DisableSelection (SelectionContainer.kt:73)");
            }
            androidx.compose.runtime.y0.f(e4.c().e(null), function2, h0VarA0, ((i11 << 3) & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.o(function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        n(function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8083, key = -917932944, startOffset = 3433)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void p(@qd.m androidx.compose.ui.g0 g0Var, @qd.m final w0 w0Var, @qd.l final Function1<? super w0, Unit> function1, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-917932944);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(w0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-917932944, i12, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:93)");
            }
            Object[] objArr = new Object[0];
            b4.f15295o.getClass();
            androidx.compose.runtime.saveable.d0 d0VarQ = b4.q();
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new k1();
                h0VarA0.h0(objR0);
            }
            final b4 b4Var = (b4) androidx.compose.runtime.saveable.j.l(objArr, d0VarQ, (Function0) objR0, h0VarA0, androidx.media3.exoplayer.i5.R0);
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new e3(b4Var);
                h0VarA0.h0(objR02);
            }
            final e3 e3Var = (e3) objR02;
            final androidx.compose.ui.platform.h1 h1Var = (androidx.compose.ui.platform.h1) h0VarA0.f0(androidx.compose.ui.platform.o1.i());
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR03);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR03;
            e3Var.T0((q0.a) h0VarA0.f0(androidx.compose.ui.platform.o1.s()));
            boolean zM = h0VarA0.M(r0Var) | h0VarA0.M(h1Var);
            Object objR04 = h0VarA0.r0();
            if (zM || objR04 == aVar.a()) {
                objR04 = new Function1() { // from class: androidx.compose.foundation.text.selection.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return t1.y(r0Var, h1Var, (androidx.compose.ui.text.f) obj);
                    }
                };
                h0VarA0.h0(objR04);
            }
            e3Var.W0((Function1) objR04);
            e3Var.f1((androidx.compose.ui.platform.b5) h0VarA0.f0(androidx.compose.ui.platform.o1.E()));
            e3Var.X0(function1);
            e3Var.b1(w0Var);
            if (androidx.compose.foundation.k2.f9691c) {
                h0VarA0.N(-82280708);
                e3Var.Y0(s0.k(v0.StaticText, null, h0VarA0, 54));
                e3Var.M0(r0Var);
                h0VarA0.J();
            } else {
                h0VarA0.N(-82105806);
                h0VarA0.J();
            }
            e3Var.B0();
            e3Var.c1(false);
            h4.b(g0Var.w3(e3Var.f0()), androidx.compose.runtime.internal.a0.e(-1799563674, true, new Function2() { // from class: androidx.compose.foundation.text.selection.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.A(e3Var, b4Var, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 48, 0);
            boolean zT0 = h0VarA0.t0(e3Var);
            Object objR05 = h0VarA0.r0();
            if (zT0 || objR05 == aVar.a()) {
                objR05 = new Function1() { // from class: androidx.compose.foundation.text.selection.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return new t1.c(e3Var);
                    }
                };
                h0VarA0.h0(objR05);
            }
            androidx.compose.runtime.y1.d(e3Var, (Function1) objR05, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.t(g0Var2, w0Var, function1, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 2819, key = 1949207773, startOffset = 2496)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void q(@qd.m final androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1949207773);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1949207773, i12, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:56)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = y8.g(null, null, 2, null);
                h0VarA0.h0(objR0);
            }
            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
            w0 w0Var = (w0) e5Var.getValue();
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new Function1() { // from class: androidx.compose.foundation.text.selection.q1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        e5Var.setValue((w0) obj);
                        return Unit.f107790a;
                    }
                };
                h0VarA0.h0(objR02);
            }
            function22 = function2;
            androidx.compose.ui.g0 g0Var2 = g0Var;
            p(g0Var2, w0Var, (Function1) objR02, function22, h0VarA0, (i12 & 14) | androidx.media3.exoplayer.i5.R0 | ((i12 << 6) & 7168), 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var = g0Var2;
        } else {
            function22 = function2;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t1.w(g0Var, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final w0 r(androidx.compose.runtime.e5<w0> e5Var) {
        return e5Var.getValue();
    }

    private static final androidx.compose.runtime.r1 s(e3 e3Var, androidx.compose.runtime.s1 s1Var) {
        return new c(e3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.g0 g0Var, w0 w0Var, Function1 function1, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        p(g0Var, w0Var, function1, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void u(androidx.compose.runtime.e5<w0> e5Var, w0 w0Var) {
        e5Var.setValue(w0Var);
    }

    private static final Unit v(androidx.compose.runtime.e5 e5Var, w0 w0Var) {
        e5Var.setValue(w0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(g0Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final b4 x() {
        return new b4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(kotlinx.coroutines.r0 r0Var, androidx.compose.ui.platform.h1 h1Var, androidx.compose.ui.text.f fVar) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(h1Var, fVar, null), 1, null);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.f z(e3 e3Var) {
        return e3Var.m0();
    }
}