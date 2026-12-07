package androidx.window.embedding;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.window.embedding.a1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverlayController.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u001eB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/window/embedding/a1;", "", "Landroidx/window/embedding/j0;", "backend", "<init>", "(Landroidx/window/embedding/j0;)V", "Landroid/os/Bundle;", "options", "Landroidx/window/embedding/i1;", "overlayCreateParams", "f", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "Lkotlin/Function1;", "Landroidx/window/embedding/z0;", "Landroidx/window/embedding/y0;", "calculator", "", "e", "(Lkotlin/jvm/functions/Function1;)V", "b", "()V", "", "overlayTag", "overlayAttributes", "g", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Lkotlinx/coroutines/flow/i;", "Landroidx/window/embedding/j1;", "d", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/i;", "a", "Landroidx/window/embedding/j0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f64338b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f64339c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j0 f64340a;

    /* JADX INFO: compiled from: OverlayController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/window/embedding/a1$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/a1;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/a1;", "", "OVERLAY_FEATURE_VERSION", "I", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final a1 a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            return new a1(j0.f64477a.d(context));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: OverlayController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/window/embedding/j1;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.embedding.OverlayController$overlayInfo$1", f = "OverlayController.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super j1>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64342b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f64344d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f64344d = str;
        }

        public static void j(kotlinx.coroutines.channels.j0 j0Var, j1 j1Var) {
            j0Var.n(j1Var);
        }

        private static final void q(kotlinx.coroutines.channels.j0 j0Var, j1 j1Var) {
            j0Var.n(j1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(a1 a1Var, androidx.core.util.e eVar) {
            a1Var.f64340a.e(eVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = a1.this.new b(this.f64344d, continuation);
            bVar.f64342b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64341a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f64342b;
                final androidx.core.util.e<j1> eVar = new androidx.core.util.e() { // from class: androidx.window.embedding.b1
                    @Override // androidx.core.util.e
                    public final void accept(Object obj2) {
                        j0Var.n((j1) obj2);
                    }
                };
                a1.this.f64340a.k(this.f64344d, new androidx.media3.exoplayer.dash.offline.b(), eVar);
                final a1 a1Var = a1.this;
                Function0 function0 = new Function0() { // from class: androidx.window.embedding.c1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a1.b.z(a1Var, eVar);
                    }
                };
                this.f64341a = 1;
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
        public final Object invoke(kotlinx.coroutines.channels.j0<? super j1> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.annotation.m1
    public a1(@qd.l j0 backend) {
        Intrinsics.p(backend, "backend");
        this.f64340a = backend;
    }

    @JvmStatic
    @qd.l
    public static final a1 c(@qd.l Context context) {
        return f64338b.a(context);
    }

    @androidx.window.c(version = 8)
    public final void b() {
        this.f64340a.o();
    }

    @androidx.window.c(version = 8)
    @qd.l
    public final kotlinx.coroutines.flow.i<j1> d(@qd.l String overlayTag) {
        Intrinsics.p(overlayTag, "overlayTag");
        return kotlinx.coroutines.flow.k.r(new b(overlayTag, null));
    }

    @androidx.window.c(version = 8)
    public final void e(@qd.l Function1<? super z0, y0> calculator) {
        Intrinsics.p(calculator, "calculator");
        this.f64340a.b(calculator);
    }

    @androidx.window.c(version = 8)
    @qd.l
    public final Bundle f(@qd.l Bundle options, @qd.l i1 overlayCreateParams) {
        Intrinsics.p(options, "options");
        Intrinsics.p(overlayCreateParams, "overlayCreateParams");
        return this.f64340a.n(options, overlayCreateParams);
    }

    @androidx.window.c(version = 8)
    public final void g(@qd.l String overlayTag, @qd.l y0 overlayAttributes) {
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(overlayAttributes, "overlayAttributes");
        this.f64340a.a(overlayTag, overlayAttributes);
    }
}