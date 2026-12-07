package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.window.embedding.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityEmbeddingController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/window/embedding/a;", "", "Landroidx/window/embedding/j0;", "backend", "<init>", "(Landroidx/window/embedding/j0;)V", "Landroid/app/Activity;", "activity", "", "g", "(Landroid/app/Activity;)Z", "Landroidx/window/embedding/h;", "d", "(Landroid/app/Activity;)Landroidx/window/embedding/h;", "Landroid/os/Bundle;", "options", "activityStack", "i", "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "", "activityStacks", "", "c", "(Ljava/util/Set;)V", "Landroidx/window/embedding/r0;", "embeddingConfiguration", "h", "(Landroidx/window/embedding/r0;)V", "f", "()V", "Lkotlinx/coroutines/flow/i;", "Landroidx/window/embedding/m;", "b", "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;", "a", "Landroidx/window/embedding/j0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final C0628a f64330b = new C0628a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j0 f64331a;

    /* JADX INFO: renamed from: androidx.window.embedding.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityEmbeddingController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/a;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/a;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0628a {
        private C0628a() {
        }

        @JvmStatic
        @qd.l
        public final a a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            return new a(j0.f64477a.d(context));
        }

        public C0628a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ActivityEmbeddingController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/window/embedding/m;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.embedding.ActivityEmbeddingController$embeddedActivityWindowInfo$1", f = "ActivityEmbeddingController.kt", i = {}, l = {org.objectweb.asm.w.f117681i3}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64333b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f64335d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f64335d = activity;
        }

        public static void l(kotlinx.coroutines.channels.j0 j0Var, m mVar) {
            j0Var.n(mVar);
        }

        private static final void q(kotlinx.coroutines.channels.j0 j0Var, m mVar) {
            j0Var.n(mVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(a aVar, androidx.core.util.e eVar) {
            aVar.f64331a.r(eVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = a.this.new b(this.f64335d, continuation);
            bVar.f64333b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64332a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f64333b;
                final androidx.core.util.e<m> eVar = new androidx.core.util.e() { // from class: androidx.window.embedding.b
                    @Override // androidx.core.util.e
                    public final void accept(Object obj2) {
                        j0Var.n((m) obj2);
                    }
                };
                a.this.f64331a.s(this.f64335d, eVar);
                final a aVar = a.this;
                Function0 function0 = new Function0() { // from class: androidx.window.embedding.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a.b.z(aVar, eVar);
                    }
                };
                this.f64332a = 1;
                if (kotlinx.coroutines.channels.h0.b(j0Var, function0, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super m> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a(@qd.l j0 backend) {
        Intrinsics.p(backend, "backend");
        this.f64331a = backend;
    }

    @JvmStatic
    @qd.l
    public static final a e(@qd.l Context context) {
        return f64330b.a(context);
    }

    @androidx.window.c(version = 6)
    @qd.l
    public final kotlinx.coroutines.flow.i<m> b(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return kotlinx.coroutines.flow.k.r(new b(activity, null));
    }

    @androidx.window.c(version = 5)
    public final void c(@qd.l Set<h> activityStacks) {
        Intrinsics.p(activityStacks, "activityStacks");
        this.f64331a.d(activityStacks);
    }

    @qd.m
    public final h d(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return this.f64331a.z(activity);
    }

    @androidx.window.c(version = 3)
    public final void f() {
        this.f64331a.g();
    }

    public final boolean g(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return this.f64331a.m(activity);
    }

    @androidx.window.c(version = 5)
    public final void h(@qd.l r0 embeddingConfiguration) {
        Intrinsics.p(embeddingConfiguration, "embeddingConfiguration");
        this.f64331a.l(embeddingConfiguration);
    }

    @androidx.window.c(version = 5)
    @qd.l
    public final Bundle i(@qd.l Bundle options, @qd.l h activityStack) {
        Intrinsics.p(options, "options");
        Intrinsics.p(activityStack, "activityStack");
        return this.f64331a.j(options, activityStack);
    }
}