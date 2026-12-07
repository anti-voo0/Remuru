package androidx.compose.foundation.text;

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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.channels.t;

/* JADX INFO: compiled from: BasicSecureTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/g6;", "", "Landroidx/compose/runtime/d9;", "", "obfuscationMaskState", "<init>", "(Landroidx/compose/runtime/d9;)V", "", "j", "()V", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/text/c6;", "b", "Landroidx/compose/foundation/text/c6;", "h", "()Landroidx/compose/foundation/text/c6;", "passwordInputTransformation", "Landroidx/compose/foundation/text/input/internal/s;", "c", "Landroidx/compose/foundation/text/input/internal/s;", "f", "()Landroidx/compose/foundation/text/input/internal/s;", "codepointTransformation", "Landroidx/compose/ui/g0;", "d", "Landroidx/compose/ui/g0;", "g", "()Landroidx/compose/ui/g0;", "focusChangeModifier", "Lkotlinx/coroutines/channels/p;", "e", "Lkotlinx/coroutines/channels/p;", "resetTimerSignal", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class g6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13627f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Character> f13628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c6 f13629b = new c6(new b(this));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.internal.s f13630c = new androidx.compose.foundation.text.input.internal.s() { // from class: androidx.compose.foundation.text.e6
        @Override // androidx.compose.foundation.text.input.internal.s
        public final int a(int i10, int i11) {
            return g6.d(this.f13531b, i10, i11);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f13631d = androidx.compose.ui.focus.f.a(androidx.compose.ui.g0.O, new Function1() { // from class: androidx.compose.foundation.text.f6
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return g6.e(this.f13595a, (androidx.compose.ui.focus.v0) obj);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Unit> f13632e = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2", f = "BasicSecureTextField.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13633a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g6.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13633a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f13633a = 1;
                if (kotlinx.coroutines.c1.b(1500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            g6.this.h().c();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((a) create(unit, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        b(Object obj) {
            super(0, obj, g6.class, "scheduleHide", "scheduleHide()V", 0);
        }

        public final void i() {
            ((g6) this.receiver).j();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    public g6(@qd.l androidx.compose.runtime.d9<Character> d9Var) {
        this.f13628a = d9Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(g6 g6Var, int i10, int i11) {
        return i10 == g6Var.f13629b.a() ? i11 : g6Var.f13628a.getValue().charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(g6 g6Var, androidx.compose.ui.focus.v0 v0Var) {
        if (!v0Var.a()) {
            g6Var.f13629b.c();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (this.f13632e.n(Unit.f107790a) instanceof t.c) {
            this.f13629b.c();
        }
    }

    @qd.l
    public final androidx.compose.foundation.text.input.internal.s f() {
        return this.f13630c;
    }

    @qd.l
    public final androidx.compose.ui.g0 g() {
        return this.f13631d;
    }

    @qd.l
    public final c6 h() {
        return this.f13629b;
    }

    @qd.m
    public final Object i(@qd.l Continuation<? super Unit> continuation) {
        Object objA = kotlinx.coroutines.flow.k.A(kotlinx.coroutines.flow.k.X(this.f13632e), new a(null), continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }
}