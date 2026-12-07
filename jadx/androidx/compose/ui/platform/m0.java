package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ*\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/platform/m0;", "Landroidx/compose/runtime/a4;", "Landroid/view/Choreographer;", "choreographer", "Landroidx/compose/ui/platform/k0;", "dispatcher", "<init>", "(Landroid/view/Choreographer;Landroidx/compose/ui/platform/k0;)V", "(Landroid/view/Choreographer;)V", "R", "Lkotlin/Function1;", "", "onFrame", "z", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/view/Choreographer;", "c", "()Landroid/view/Choreographer;", "b", "Landroidx/compose/ui/platform/k0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidUiFrameClock.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,59:1\n351#2,11:60\n*S KotlinDebug\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock\n*L\n35#1:60,11\n*E\n"})
public final class m0 implements androidx.compose.runtime.a4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35472c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Choreographer f35473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final k0 f35474b;

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k0 f35475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f35476c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k0 k0Var, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f35475b = k0Var;
            this.f35476c = frameCallback;
        }

        public final void d(Throwable th) {
            this.f35475b.N1(this.f35476c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f35478c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f35478c = frameCallback;
        }

        public final void d(Throwable th) {
            m0.this.c().removeFrameCallback(this.f35478c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "frameTimeNanos", "", "doFrame"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidUiFrameClock.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock$withFrameNanos$2$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<R> f35479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f35480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, R> f35481c;

        /* JADX WARN: Multi-variable type inference failed */
        c(kotlinx.coroutines.n<? super R> nVar, m0 m0Var, Function1<? super Long, ? extends R> function1) {
            this.f35479a = nVar;
            this.f35480b = m0Var;
            this.f35481c = function1;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objA;
            Continuation continuation = this.f35479a;
            Function1<Long, R> function1 = this.f35481c;
            try {
                Result.Companion companion = Result.f107742b;
                objA = function1.invoke(Long.valueOf(j10));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.f107742b;
                objA = ResultKt.a(th);
            }
            continuation.resumeWith(objA);
        }
    }

    public m0(@qd.l Choreographer choreographer, @qd.m k0 k0Var) {
        this.f35473a = choreographer;
        this.f35474b = k0Var;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @qd.l
    public final Choreographer c() {
        return this.f35473a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }

    @Override // androidx.compose.runtime.a4
    @qd.m
    public <R> Object z(@qd.l Function1<? super Long, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        k0 k0Var = this.f35474b;
        if (k0Var == null) {
            CoroutineContext.Element elementE = continuation.getContext().e(ContinuationInterceptor.X1);
            k0Var = elementE instanceof k0 ? (k0) elementE : null;
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        c cVar = new c(pVar, this, function1);
        if (k0Var == null || !Intrinsics.g(k0Var.y1(), this.f35473a)) {
            this.f35473a.postFrameCallback(cVar);
            pVar.Y(new b(cVar));
        } else {
            k0Var.K1(cVar);
            pVar.Y(new a(k0Var, cVar));
        }
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public m0(@qd.l Choreographer choreographer) {
        this(choreographer, null);
    }
}