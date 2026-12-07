package androidx.core.os;

import android.content.Context;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import androidx.annotation.x0;
import androidx.core.os.l0;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Profiling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0014\"\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014\"\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/i;", "Landroid/os/ProfilingResult;", "a", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/function/Consumer;", "listener", "", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V", "d", "(Landroid/content/Context;Ljava/util/function/Consumer;)V", "Landroidx/core/os/m0;", "profilingRequest", "c", "(Landroid/content/Context;Landroidx/core/os/m0;Ljava/util/concurrent/Executor;Ljava/util/function/Consumer;)V", "", "Ljava/lang/String;", "KEY_DURATION_MS", "KEY_SAMPLING_INTERVAL_BYTES", "KEY_TRACK_JAVA_ALLOCATIONS", "KEY_FREQUENCY_HZ", "e", "KEY_SIZE_KB", "f", "KEY_BUFFER_FILL_POLICY", "", "g", "I", "VALUE_BUFFER_FILL_POLICY_DISCARD", "h", "VALUE_BUFFER_FILL_POLICY_RING_BUFFER", "core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Profiling")
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f43232a = "KEY_DURATION_MS";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f43233b = "KEY_SAMPLING_INTERVAL_BYTES";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f43234c = "KEY_TRACK_JAVA_ALLOCATIONS";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f43235d = "KEY_FREQUENCY_HZ";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f43236e = "KEY_SIZE_KB";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f43237f = "KEY_BUFFER_FILL_POLICY";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f43238g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f43239h = 2;

    /* JADX INFO: compiled from: Profiling.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroid/os/ProfilingResult;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.core.os.Profiling$registerForAllProfilingResults$1", f = "Profiling.kt", i = {}, l = {org.objectweb.asm.w.f117724r1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super ProfilingResult>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f43240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f43241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f43242c;

        /* JADX INFO: renamed from: androidx.core.os.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Profiling.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0349a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ProfilingManager f43243b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Consumer<ProfilingResult> f43244c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0349a(ProfilingManager profilingManager, Consumer<ProfilingResult> consumer) {
                super(0);
                this.f43243b = profilingManager;
                this.f43244c = consumer;
            }

            public final void d() {
                g0.a(this.f43243b, this.f43244c);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f43242c = context;
        }

        public static void j(Runnable runnable) {
            runnable.run();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(kotlinx.coroutines.channels.j0 j0Var, ProfilingResult result) {
            Intrinsics.o(result, "result");
            j0Var.n(result);
        }

        private static final void z(Runnable runnable) {
            runnable.run();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f43242c, continuation);
            aVar.f43241b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f43240a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f43241b;
                Consumer consumer = new Consumer() { // from class: androidx.core.os.j0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        l0.a.q(j0Var, (ProfilingResult) obj2);
                    }
                };
                ProfilingManager profilingManagerA = f0.a(this.f43242c.getSystemService(e0.a()));
                i0.a(profilingManagerA, new k0(), consumer);
                C0349a c0349a = new C0349a(profilingManagerA, consumer);
                this.f43240a = 1;
                if (kotlinx.coroutines.channels.h0.b(j0Var, c0349a, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.channels.j0<? super ProfilingResult> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    @x0(api = 35)
    public static final kotlinx.coroutines.flow.i<ProfilingResult> a(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return kotlinx.coroutines.flow.k.r(new a(context, null));
    }

    @x0(api = 35)
    public static final void b(@qd.l Context context, @qd.l Executor executor, @qd.l Consumer<ProfilingResult> listener) {
        Intrinsics.p(context, "context");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(listener, "listener");
        i0.a(f0.a(context.getSystemService(e0.a())), executor, listener);
    }

    @x0(api = 35)
    public static final void c(@qd.l Context context, @qd.l m0 profilingRequest, @qd.m Executor executor, @qd.m Consumer<ProfilingResult> consumer) {
        Intrinsics.p(context, "context");
        Intrinsics.p(profilingRequest, "profilingRequest");
        h0.a(f0.a(context.getSystemService(e0.a())), profilingRequest.c(), profilingRequest.b(), profilingRequest.d(), profilingRequest.a(), executor, consumer);
    }

    @x0(api = 35)
    public static final void d(@qd.l Context context, @qd.l Consumer<ProfilingResult> listener) {
        Intrinsics.p(context, "context");
        Intrinsics.p(listener, "listener");
        g0.a(f0.a(context.getSystemService(e0.a())), listener);
    }
}