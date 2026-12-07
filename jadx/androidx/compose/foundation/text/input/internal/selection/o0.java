package androidx.compose.foundation.text.input.internal.selection;

import android.content.Context;
import androidx.compose.foundation.text.h3;
import androidx.compose.foundation.text.o6;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.s0;
import androidx.compose.ui.text.t4;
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
import kotlinx.coroutines.t0;

/* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aB\u0010\u000f\u001a\u00020\f*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010\u001a,\u0010\u0015\u001a\u00020\f*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "state", "Lkotlinx/coroutines/r0;", "coroutineScope", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/n0;", "pointerInputScope", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function0;", "", "requestFocus", "showKeyboard", "s", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/selection/v;", "mouseSelectionObserver", "Landroidx/compose/foundation/text/r6;", "textDragObserver", "t", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o0 {

    /* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$1", f = "TextFieldSelectionState.android.kt", i = {}, l = {androidx.media3.container.b.f49507r}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f14418b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0 a0Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f14418b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f14418b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14417a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a0 a0Var = this.f14418b;
                this.f14417a = 1;
                if (a0Var.N(this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$2", f = "TextFieldSelectionState.android.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f14420b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0 a0Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f14420b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f14420b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14419a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a0 a0Var = this.f14420b;
                boolean zG0 = a0Var.G0();
                this.f14419a = 1;
                if (a0Var.I(zG0, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$3", f = "TextFieldSelectionState.android.kt", i = {}, l = {org.objectweb.asm.w.f117739u1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f14422b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a0 a0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f14422b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f14422b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14421a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a0 a0Var = this.f14422b;
                this.f14421a = 1;
                if (a0Var.X0(this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$textFieldSuspendItem$1$1", f = "TextFieldSelectionState.android.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f14424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f14424b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f14424b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14423a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.f14424b;
                this.f14423a = 1;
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

    public static Unit c(a0 a0Var) {
        a0Var.a1();
        return Unit.f107790a;
    }

    public static Unit e(a0 a0Var) {
        a0Var.z();
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final a0 a0Var, @qd.l final kotlinx.coroutines.r0 r0Var) {
        return androidx.compose.foundation.text.contextmenu.modifier.o.a(g0Var, new Function2() { // from class: androidx.compose.foundation.text.input.internal.selection.k0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return o0.i(a0Var, r0Var, (z.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(final a0 a0Var, final kotlinx.coroutines.r0 r0Var, z.a aVar, final Context context) {
        s0.f(aVar, context, a0Var.n0(), a0Var.D0().w().i(), t4.b(a0Var.D0().w().h()), a0Var.t0(), new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o0.j(a0Var, r0Var, context, (z.a) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final a0 a0Var, kotlinx.coroutines.r0 r0Var, Context context, z.a aVar) {
        aVar.d();
        q(aVar, r0Var, context, a0Var, o6.Cut, a0Var.E(), new a(a0Var, null));
        q(aVar, r0Var, context, a0Var, o6.Copy, a0Var.D(), new b(a0Var, null));
        q(aVar, r0Var, context, a0Var, o6.Paste, a0Var.F(), new c(a0Var, null));
        n(aVar, context, a0Var, o6.SelectAll, a0Var.G(), r0.Selection, new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(o0.k(a0Var));
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a0Var.a1();
                return Unit.f107790a;
            }
        });
        p(aVar, context, a0Var, o6.Autofill, a0Var.C(), null, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a0Var.z();
                return Unit.f107790a;
            }
        }, 48, null);
        aVar.d();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(a0 a0Var) {
        return !a0Var.G0();
    }

    private static final Unit l(a0 a0Var) {
        a0Var.a1();
        return Unit.f107790a;
    }

    private static final Unit m(a0 a0Var) {
        a0Var.z();
        return Unit.f107790a;
    }

    private static final void n(z.a aVar, Context context, final a0 a0Var, o6 o6Var, boolean z10, final r0 r0Var, final Function0<Boolean> function0, final Function0<Unit> function02) {
        h3.j(aVar, context.getResources(), o6Var, z10, new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o0.o(function02, function0, a0Var, r0Var, (a0.h) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function0 function0, Function0 function02, a0 a0Var, r0 r0Var, a0.h hVar) {
        function0.invoke();
        if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
            hVar.close();
        }
        a0Var.x1(r0Var);
        return Unit.f107790a;
    }

    static /* synthetic */ void p(z.a aVar, Context context, a0 a0Var, o6 o6Var, boolean z10, r0 r0Var, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            r0Var = r0.None;
        }
        r0 r0Var2 = r0Var;
        if ((i10 & 32) != 0) {
            function0 = null;
        }
        n(aVar, context, a0Var, o6Var, z10, r0Var2, function0, function02);
    }

    private static final void q(z.a aVar, final kotlinx.coroutines.r0 r0Var, Context context, a0 a0Var, o6 o6Var, boolean z10, final Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        p(aVar, context, a0Var, o6Var, z10, null, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return o0.r(r0Var, function1);
            }
        }, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(kotlinx.coroutines.r0 r0Var, Function1 function1) {
        kotlinx.coroutines.k.f(r0Var, null, t0.UNDISPATCHED, new d(function1, null), 1, null);
        return Unit.f107790a;
    }

    @qd.m
    public static final Object s(@qd.l a0 a0Var, @qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Continuation<? super Unit> continuation) {
        Object objG = g0.g(a0Var, n0Var, jVar, function0, function02, continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.m
    public static final Object t(@qd.l a0 a0Var, @qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l androidx.compose.foundation.text.selection.v vVar, @qd.l r6 r6Var, @qd.l Continuation<? super Unit> continuation) {
        Object objI = g0.i(n0Var, vVar, r6Var, continuation);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }
}