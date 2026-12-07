package androidx.compose.runtime;

import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.k;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BroadcastFrameClock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00032\f\b\u0002\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/runtime/k;", "Landroidx/compose/runtime/a4;", "Lkotlin/Function0;", "", "onNewAwaiters", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "timeNanos", "q", "(J)V", "R", "Lkotlin/Function1;", "onFrame", "z", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancellationException", "d", "(Ljava/util/concurrent/CancellationException;)V", "a", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/internal/f;", "Landroidx/compose/runtime/k$a;", "b", "Landroidx/compose/runtime/internal/f;", "queue", "", "n", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,90:1\n351#2,11:91\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n*L\n75#1:91,11\n*E\n"})
public final class k implements a4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30814c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function0<Unit> f30815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.f<a<?>> f30816b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BroadcastFrameClock.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/k$a;", "R", "Landroidx/compose/runtime/internal/f$a;", "Lkotlin/Function1;", "", "onFrame", "Lkotlinx/coroutines/n;", "continuation", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/n;)V", "", "a", "()V", "", "exception", "b", "(Ljava/lang/Throwable;)V", "timeNanos", "c", "(J)V", "Lkotlinx/coroutines/n;", "Lkotlin/jvm/functions/Function1;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
    static final class a<R> extends f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.n<? super R> f30817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private Function1<? super Long, ? extends R> f30818c;

        public a(@qd.l Function1<? super Long, ? extends R> function1, @qd.l kotlinx.coroutines.n<? super R> nVar) {
            this.f30817b = nVar;
            this.f30818c = function1;
        }

        @Override // androidx.compose.runtime.internal.f.a
        public void a() {
            this.f30818c = null;
            this.f30817b = null;
        }

        @Override // androidx.compose.runtime.internal.f.a
        public void b(@qd.l Throwable th) {
            kotlinx.coroutines.n<? super R> nVar = this.f30817b;
            if (nVar != null) {
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(ResultKt.a(th));
            }
        }

        public final void c(long j10) {
            kotlinx.coroutines.n<? super R> nVar;
            Object objA;
            Function1<? super Long, ? extends R> function1 = this.f30818c;
            if (function1 == null || (nVar = this.f30817b) == null) {
                return;
            }
            try {
                Result.Companion companion = Result.f107742b;
                objA = function1.invoke(Long.valueOf(j10));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.f107742b;
                objA = ResultKt.a(th);
            }
            nVar.resumeWith(objA);
        }
    }

    /* JADX INFO: compiled from: BroadcastFrameClock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f30819a;

        b(m mVar) {
            this.f30819a = mVar;
        }

        public final void d(Throwable th) {
            this.f30819a.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static Unit c(long j10, a aVar) {
        aVar.c(j10);
        return Unit.f107790a;
    }

    public static /* synthetic */ void m(k kVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = new CancellationException("clock cancelled");
        }
        kVar.d(cancellationException);
    }

    private static final Unit s(long j10, a aVar) {
        aVar.c(j10);
        return Unit.f107790a;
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

    public final void d(@qd.l CancellationException cancellationException) {
        this.f30816b.d(cancellationException);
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

    public final boolean n() {
        return this.f30816b.f();
    }

    public final void q(final long j10) {
        this.f30816b.e(new Function1() { // from class: androidx.compose.runtime.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.c(j10, (k.a) obj);
            }
        });
    }

    @Override // androidx.compose.runtime.a4
    @qd.m
    public <R> Object z(@qd.l Function1<? super Long, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        pVar.Y(new b(this.f30816b.b(new a(function1, pVar), this.f30815a)));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public k(@qd.m Function0<Unit> function0) {
        this.f30815a = function0;
        this.f30816b = new androidx.compose.runtime.internal.f<>();
    }

    public /* synthetic */ k(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0);
    }
}