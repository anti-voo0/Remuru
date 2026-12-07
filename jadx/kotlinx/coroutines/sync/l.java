package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.internal.c1;
import kotlinx.coroutines.internal.x0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\"\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015\"\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015\"\u0014\u0010\u001e\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, d2 = {"", "permits", "acquiredPermits", "Lkotlinx/coroutines/sync/h;", "a", "(II)Lkotlinx/coroutines/sync/h;", "T", "Lkotlin/Function0;", "action", "k", "(Lkotlinx/coroutines/sync/h;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "Lkotlinx/coroutines/sync/m;", "prev", "j", "(JLkotlinx/coroutines/sync/m;)Lkotlinx/coroutines/sync/m;", "I", "MAX_SPIN_CYCLES", "Lkotlinx/coroutines/internal/x0;", "b", "Lkotlinx/coroutines/internal/x0;", "PERMIT", "c", "TAKEN", "d", "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f110777a = c1.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final x0 f110778b = new x0("PERMIT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final x0 f110779c = new x0("TAKEN");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final x0 f110780d = new x0("BROKEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final x0 f110781e = new x0("CANCELLED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f110782f = c1.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.sync.SemaphoreKt", f = "Semaphore.kt", i = {0, 0}, l = {w.f117734t1}, m = "withPermit", n = {"$this$withPermit", "action"}, s = {"L$0", "L$1"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f110785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f110786d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110785c = obj;
            this.f110786d |= Integer.MIN_VALUE;
            return l.k(null, null, this);
        }
    }

    @qd.l
    public static final h a(int i10, int i11) {
        return new k(i10, i11);
    }

    public static h b(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return new k(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m j(long j10, m mVar) {
        return new m(j10, mVar, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object k(@qd.l h hVar, @qd.l Function0<? extends T> function0, @qd.l Continuation<? super T> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110786d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110786d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110785c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110786d;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar.f110783a = hVar;
            aVar.f110784b = function0;
            aVar.f110786d = 1;
            if (hVar.g(aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) aVar.f110784b;
            hVar = (h) aVar.f110783a;
            ResultKt.n(obj);
        }
        try {
            return function0.invoke();
        } finally {
            hVar.release();
        }
    }

    private static final <T> Object l(h hVar, Function0<? extends T> function0, Continuation<? super T> continuation) {
        hVar.g(continuation);
        try {
            return function0.invoke();
        } finally {
            hVar.release();
        }
    }
}