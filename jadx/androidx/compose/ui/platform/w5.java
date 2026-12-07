package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.w6;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.ui.x
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/platform/w5;", "", "<init>", "()V", "Landroidx/compose/ui/platform/v5;", "factory", "c", "(Landroidx/compose/ui/platform/v5;)Landroidx/compose/ui/platform/v5;", "expected", "", "a", "(Landroidx/compose/ui/platform/v5;Landroidx/compose/ui/platform/v5;)Z", "", "d", "(Landroidx/compose/ui/platform/v5;)V", "R", "Lkotlin/Function0;", "block", "e", "(Landroidx/compose/ui/platform/v5;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroid/view/View;", "rootView", "Landroidx/compose/runtime/w6;", "b", "(Landroid/view/View;)Landroidx/compose/runtime/w6;", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w5 f35746a = new w5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final AtomicReference<v5> f35747b = new AtomicReference<>(v5.f35737a.c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35748c = 8;

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/w5$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m2 f35749a;

        a(kotlinx.coroutines.m2 m2Var) {
            this.f35749a = m2Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            m2.a.b(this.f35749a, null, 1, null);
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w6 f35751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f35752c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(w6 w6Var, View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f35751b = w6Var;
            this.f35752c = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f35751b, this.f35752c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35750a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    w6 w6Var = this.f35751b;
                    this.f35750a = 1;
                    if (w6Var.S0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                if (x5.g(view) == this.f35751b) {
                    x5.l(this.f35752c, null);
                }
                return Unit.f107790a;
            } finally {
                if (x5.g(this.f35752c) == this.f35751b) {
                    x5.l(this.f35752c, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private w5() {
    }

    @PublishedApi
    public final boolean a(@qd.l v5 v5Var, @qd.l v5 v5Var2) {
        return androidx.compose.animation.core.a2.a(f35747b, v5Var, v5Var2);
    }

    @qd.l
    public final w6 b(@qd.l View view) {
        w6 w6VarA = f35747b.get().a(view);
        x5.l(view, w6VarA);
        view.addOnAttachStateChangeListener(new a(kotlinx.coroutines.k.f(kotlinx.coroutines.d2.f109322a, kotlinx.coroutines.android.h.i(view.getHandler(), "windowRecomposer cleanup").W0(), null, new b(w6VarA, view, null), 2, null)));
        return w6VarA;
    }

    @qd.l
    @PublishedApi
    public final v5 c(@qd.l v5 v5Var) {
        return f35747b.getAndSet(v5Var);
    }

    public final void d(@qd.l v5 v5Var) {
        f35747b.set(v5Var);
    }

    public final <R> R e(@qd.l v5 v5Var, @qd.l Function0<? extends R> function0) {
        v5 v5VarC = c(v5Var);
        try {
            R rInvoke = function0.invoke();
            if (androidx.compose.animation.core.a2.a(f35747b, v5Var, v5VarC)) {
                return rInvoke;
            }
            throw new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (androidx.compose.animation.core.a2.a(f35747b, v5Var, v5VarC)) {
                    throw th2;
                }
                ExceptionsKt.a(th, new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state"));
                throw th;
            }
        }
    }
}