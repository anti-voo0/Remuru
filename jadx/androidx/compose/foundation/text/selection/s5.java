package androidx.compose.foundation.text.selection;

import android.content.Context;
import androidx.compose.foundation.text.o6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.y8;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0001H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\u00012\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/selection/s4;", "manager", "z", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;", "Lkotlinx/coroutines/r0;", "coroutineScope", "m", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "", "x", "(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStartHandle", "y", "(Landroidx/compose/foundation/text/selection/s4;Z)Z", "Landroidx/compose/ui/unit/v;", "magnifierSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,144:1\n1#2:145\n30#3:146\n80#4:147\n85#5:148\n117#5,2:149\n75#6:151\n1047#7,6:152\n1047#7,6:158\n1047#7,6:164\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.android.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager_androidKt\n*L\n65#1:146\n65#1:147\n56#1:148\n56#1:149,2\n55#1:151\n56#1:152,6\n58#1:158,6\n59#1:164,6\n*E\n"})
public final class s5 {

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s4 f15685b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s4 s4Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f15685b = s4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f15685b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f15684a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f15685b.I();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s4 f15687b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s4 s4Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f15687b = s4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f15687b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f15686a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            s4 s4Var = this.f15687b;
            s4Var.C(s4Var.n0());
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3", f = "TextFieldSelectionManager.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s4 f15689b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s4 s4Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f15689b = s4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f15689b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f15688a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f15689b.G0();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1", f = "TextFieldSelectionManager.android.kt", i = {}, l = {org.objectweb.asm.w.K1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f15691b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15691b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f15691b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15690a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f15691b;
                this.f15690a = 1;
                if (function1.invoke(this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3327, key = 1980580247, startOffset = 2486)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 A(final s4 s4Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(1980580247);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1980580247, i10, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:54)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            androidx.compose.ui.unit.v.f37266b.getClass();
            objR0 = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
            h0Var.h0(objR0);
        }
        final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
        boolean zT0 = h0Var.t0(s4Var);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            objR02 = new Function0() { // from class: androidx.compose.foundation.text.selection.m5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return s5.D(s4Var, e5Var);
                }
            };
            h0Var.h0(objR02);
        }
        Function0 function0 = (Function0) objR02;
        boolean zM = h0Var.M(eVar);
        Object objR03 = h0Var.r0();
        if (zM || objR03 == aVar.a()) {
            objR03 = new Function1() { // from class: androidx.compose.foundation.text.selection.n5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s5.E(eVar, e5Var, (Function0) obj);
                }
            };
            h0Var.h0(objR03);
        }
        androidx.compose.ui.g0 g0VarH = o2.h(g0Var, function0, (Function1) objR03);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarH;
    }

    private static final long B(androidx.compose.runtime.e5<androidx.compose.ui.unit.v> e5Var) {
        return e5Var.getValue().q();
    }

    private static final void C(androidx.compose.runtime.e5<androidx.compose.ui.unit.v> e5Var, long j10) {
        e5Var.setValue(androidx.compose.ui.unit.v.b(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g D(s4 s4Var, androidx.compose.runtime.e5 e5Var) {
        return o0.g.d(f5.j(s4Var, B(e5Var)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 E(final androidx.compose.ui.unit.e eVar, final androidx.compose.runtime.e5 e5Var, final Function0 function0) {
        return androidx.compose.foundation.o4.h(androidx.compose.ui.g0.O, new Function1() { // from class: androidx.compose.foundation.text.selection.q5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return (o0.g) function0.invoke();
            }
        }, null, new Function1() { // from class: androidx.compose.foundation.text.selection.r5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s5.G(eVar, e5Var, (androidx.compose.ui.unit.m) obj);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, androidx.compose.foundation.m5.f12218a.a(), 490, null);
    }

    private static final o0.g F(Function0 function0, androidx.compose.ui.unit.e eVar) {
        return (o0.g) function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(androidx.compose.ui.unit.e eVar, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.m mVar) {
        C(e5Var, (((long) eVar.f8(androidx.compose.ui.unit.m.p(mVar.x()))) << 32) | (((long) eVar.f8(androidx.compose.ui.unit.m.m(mVar.x()))) & 4294967295L));
        return Unit.f107790a;
    }

    public static Unit b(s4 s4Var) {
        s4Var.v();
        return Unit.f107790a;
    }

    public static o0.g d(Function0 function0, androidx.compose.ui.unit.e eVar) {
        return (o0.g) function0.invoke();
    }

    public static Unit e(s4 s4Var) {
        s4Var.I0();
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 m(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final s4 s4Var, @qd.l final kotlinx.coroutines.r0 r0Var) {
        return androidx.compose.foundation.text.contextmenu.modifier.o.a(g0Var, new Function2() { // from class: androidx.compose.foundation.text.selection.h5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return s5.n(s4Var, r0Var, (z.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(final s4 s4Var, final kotlinx.coroutines.r0 r0Var, z.a aVar, final Context context) {
        boolean zX = s4Var.X();
        androidx.compose.ui.text.f fVarT0 = s4Var.t0();
        androidx.compose.ui.text.t4 t4VarB = null;
        String strM = fVarT0 != null ? fVarT0.m() : null;
        androidx.compose.ui.text.t4 t4VarF0 = s4Var.f0();
        if (t4VarF0 != null) {
            long jR = t4VarF0.r();
            androidx.compose.ui.text.input.m0 m0VarH0 = s4Var.h0();
            t4VarB = androidx.compose.ui.text.t4.b(androidx.compose.ui.text.u4.b(m0VarH0.b((int) (jR >> 32)), m0VarH0.b((int) (jR & 4294967295L))));
        }
        s0.f(aVar, context, zX, strM, t4VarB, s4Var.j0(), new Function1() { // from class: androidx.compose.foundation.text.selection.l5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s5.o(s4Var, r0Var, context, (z.a) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(final s4 s4Var, kotlinx.coroutines.r0 r0Var, Context context, z.a aVar) {
        aVar.d();
        v(aVar, r0Var, context, o6.Cut, s4Var.y(), new a(s4Var, null));
        v(aVar, r0Var, context, o6.Copy, s4Var.x(), new b(s4Var, null));
        v(aVar, r0Var, context, o6.Paste, s4Var.z(), new c(s4Var, null));
        s(aVar, context, o6.SelectAll, s4Var.A(), new Function0() { // from class: androidx.compose.foundation.text.selection.g5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(s5.p(s4Var));
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.selection.j5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.I0();
                return Unit.f107790a;
            }
        });
        u(aVar, context, o6.Autofill, s4Var.w(), null, new Function0() { // from class: androidx.compose.foundation.text.selection.k5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                s4Var.v();
                return Unit.f107790a;
            }
        }, 8, null);
        aVar.d();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(s4 s4Var) {
        return !s4Var.n0();
    }

    private static final Unit q(s4 s4Var) {
        s4Var.I0();
        return Unit.f107790a;
    }

    private static final Unit r(s4 s4Var) {
        s4Var.v();
        return Unit.f107790a;
    }

    private static final void s(z.a aVar, Context context, o6 o6Var, boolean z10, final Function0<Boolean> function0, final Function0<Unit> function02) {
        androidx.compose.foundation.text.h3.j(aVar, context.getResources(), o6Var, z10, new Function1() { // from class: androidx.compose.foundation.text.selection.o5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s5.t(function02, function0, (a0.h) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function0 function0, Function0 function02, a0.h hVar) {
        function0.invoke();
        if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
            hVar.close();
        }
        return Unit.f107790a;
    }

    static /* synthetic */ void u(z.a aVar, Context context, o6 o6Var, boolean z10, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        s(aVar, context, o6Var, z10, function0, function02);
    }

    private static final void v(z.a aVar, final kotlinx.coroutines.r0 r0Var, Context context, o6 o6Var, boolean z10, final Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        u(aVar, context, o6Var, z10, null, new Function0() { // from class: androidx.compose.foundation.text.selection.i5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return s5.w(r0Var, function1);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(kotlinx.coroutines.r0 r0Var, Function1 function1) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new d(function1, null), 1, null);
        return Unit.f107790a;
    }

    @qd.m
    public static final Object x(@qd.l s4 s4Var, @qd.l Continuation<? super Boolean> continuation) {
        androidx.compose.ui.platform.h1 h1VarP = s4Var.P();
        return Boolean.valueOf(h1VarP != null ? androidx.compose.foundation.internal.a.b(h1VarP) : false);
    }

    public static final boolean y(@qd.l s4 s4Var, boolean z10) {
        return f5.s(s4Var, z10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final s4 s4Var) {
        return !androidx.compose.foundation.o4.d(0, 1, null) ? g0Var : androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.selection.p5
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return s5.A(s4Var, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }
}