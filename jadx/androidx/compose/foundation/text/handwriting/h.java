package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.c0;
import androidx.compose.foundation.text.input.internal.u;
import androidx.compose.ui.focus.v0;
import androidx.compose.ui.g0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: HandwritingHandler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/handwriting/h;", "Landroidx/compose/ui/focus/m;", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "Landroidx/compose/ui/focus/v0;", "focusState", "", "e0", "(Landroidx/compose/ui/focus/v0;)V", "p", "Landroidx/compose/ui/focus/v0;", "Landroidx/compose/foundation/text/input/internal/u;", "q", "Lkotlin/Lazy;", "jc", "()Landroidx/compose/foundation/text/input/internal/u;", "composeImm", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h extends g0.d implements androidx.compose.ui.focus.m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private v0 f13671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Lazy f13672q = LazyKt.b(LazyThreadSafetyMode.NONE, new Function0() { // from class: androidx.compose.foundation.text.handwriting.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return h.ic(this.f13670a);
        }
    });

    /* JADX INFO: compiled from: HandwritingHandler.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1", f = "HandwritingHandler.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13673a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f13673a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            h.this.jc().h();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u ic(h hVar) {
        return c0.b(androidx.compose.ui.node.l.a(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u jc() {
        return (u) this.f13672q.getValue();
    }

    @Override // androidx.compose.ui.focus.m
    public void e0(@qd.l v0 v0Var) {
        if (Intrinsics.g(this.f13671p, v0Var)) {
            return;
        }
        this.f13671p = v0Var;
        if (v0Var.c()) {
            kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
        }
    }
}