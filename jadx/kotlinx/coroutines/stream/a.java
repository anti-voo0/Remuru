package kotlinx.coroutines.stream;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Stream.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u000b\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/stream/a;", "T", "Lkotlinx/coroutines/flow/i;", "Ljava/util/stream/Stream;", "stream", "<init>", "(Ljava/util/stream/Stream;)V", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/stream/Stream;", "Lkotlinx/atomicfu/AtomicBoolean;", "consumed", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a<T> implements i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110729b = AtomicIntegerFieldUpdater.newUpdater(a.class, "consumed$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Stream<T> f110730a;
    private volatile /* synthetic */ int consumed$volatile = 0;

    /* JADX INFO: renamed from: kotlinx.coroutines.stream.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Stream.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.stream.StreamFlow", f = "Stream.kt", i = {0, 0}, l = {22}, m = "collect", n = {"this", "collector"}, s = {"L$0", "L$1"})
    static final class C1203a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f110734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a<T> f110735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f110736f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1203a(a<T> aVar, Continuation<? super C1203a> continuation) {
            super(continuation);
            this.f110735e = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f110734d = obj;
            this.f110736f |= Integer.MIN_VALUE;
            return this.f110735e.collect(null, this);
        }
    }

    public a(@l Stream<T> stream) {
        this.f110730a = stream;
    }

    private final /* synthetic */ int c() {
        return this.consumed$volatile;
    }

    private final /* synthetic */ void g(int i10) {
        this.consumed$volatile = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.i
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@l j<? super T> jVar, @l Continuation<? super Unit> continuation) throws Throwable {
        C1203a c1203a;
        a<T> aVar;
        j<? super T> jVar2;
        Iterator<T> it;
        if (continuation instanceof C1203a) {
            c1203a = (C1203a) continuation;
            int i10 = c1203a.f110736f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1203a.f110736f = i10 - Integer.MIN_VALUE;
            } else {
                c1203a = new C1203a(this, continuation);
            }
        }
        Object obj = c1203a.f110734d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1203a.f110736f;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (!f110729b.compareAndSet(this, 0, 1)) {
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            try {
                jVar2 = jVar;
                it = this.f110730a.iterator();
                aVar = this;
            } catch (Throwable th) {
                th = th;
                aVar = this;
                aVar.f110730a.close();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c1203a.f110733c;
            j<? super T> jVar3 = (j) c1203a.f110732b;
            aVar = (a) c1203a.f110731a;
            try {
                ResultKt.n(obj);
                jVar2 = jVar3;
            } catch (Throwable th2) {
                th = th2;
                aVar.f110730a.close();
                throw th;
            }
        }
        while (it.hasNext()) {
            T next = it.next();
            c1203a.f110731a = aVar;
            c1203a.f110732b = jVar2;
            c1203a.f110733c = it;
            c1203a.f110736f = 1;
            if (jVar2.emit(next, c1203a) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        aVar.f110730a.close();
        return Unit.f107790a;
    }
}