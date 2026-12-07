package kotlinx.coroutines.sync;

import androidx.compose.runtime.c6;
import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.internal.u0;
import kotlinx.coroutines.internal.v0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.r;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJd\u0010\u0012\u001a\u00020\u0007\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00028\u00002!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000f0\f2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\fH\u0083\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u000f*\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u0007H\u0086@¢\u0006\u0004\b \u0010\tJ\u001d\u0010\"\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070!H\u0005¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u00020\u00072\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R,\u00100\u001a\u001a\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0015R\u0011\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004R\u000b\u00107\u001a\u0002068\u0002X\u0082\u0004R\u0011\u00108\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004R\u000b\u00109\u001a\u0002068\u0002X\u0082\u0004R\u000b\u0010;\u001a\u00020:8\u0002X\u0082\u0004¨\u0006<"}, d2 = {"Lkotlinx/coroutines/sync/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "waiter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "suspend", "onAcquired", "m", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "r", "()I", "q", "()V", "Lkotlinx/coroutines/a4;", "p", "(Lkotlinx/coroutines/a4;)Z", "K", "()Z", "J", "(Ljava/lang/Object;)Z", "a", "g", "Lkotlinx/coroutines/n;", "n", "(Lkotlinx/coroutines/n;)V", "Lkotlinx/coroutines/selects/m;", "select", "ignoredParam", "C", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "release", "I", "Lkotlin/Function3;", "", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/jvm/functions/Function3;", "onCancellationRelease", "f", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreAndMutexImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 5 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,396:1\n200#1,10:410\n200#1,10:420\n1#2:397\n369#3,12:398\n68#4,3:430\n42#4,8:433\n68#4,3:444\n42#4,8:447\n374#5:441\n374#5:442\n366#5:443\n377#5:455\n366#5:456\n374#5:457\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreAndMutexImpl\n*L\n192#1:410,10\n216#1:420,10\n182#1:398,12\n284#1:430,3\n284#1:433,8\n317#1:444,3\n317#1:447,8\n288#1:441\n294#1:442\n308#1:443\n323#1:455\n329#1:456\n332#1:457\n*E\n"})
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110768c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f110769d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110770e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f110771f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110772g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f110773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function3<Throwable, Unit, CoroutineContext, Unit> f110774b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Long, m, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f110775a = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m i(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public m invoke(Long l10, m mVar) {
            return l.j(l10.longValue(), mVar);
        }
    }

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Long, m, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f110776a = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m i(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public m invoke(Long l10, m mVar) {
            return l.j(l10.longValue(), mVar);
        }
    }

    public j(int i10, int i11) {
        this.f110773a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Semaphore should have at least 1 permit, but had ", i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("The number of acquired permits should be in 0..", i10).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i10 - i11;
        this.f110774b = new Function3() { // from class: kotlinx.coroutines.sync.i
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return j.j(this.f110767a, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    private final /* synthetic */ int A() {
        return this._availablePermits$volatile;
    }

    private static final Unit D(j jVar, Throwable th, Unit unit, CoroutineContext coroutineContext) {
        jVar.release();
        return Unit.f107790a;
    }

    private final /* synthetic */ void E(long j10) {
        this.deqIdx$volatile = j10;
    }

    private final /* synthetic */ void F(long j10) {
        this.enqIdx$volatile = j10;
    }

    private final /* synthetic */ void G(Object obj) {
        this.head$volatile = obj;
    }

    private final /* synthetic */ void H(Object obj) {
        this.tail$volatile = obj;
    }

    private final /* synthetic */ void I(int i10) {
        this._availablePermits$volatile = i10;
    }

    private final boolean J(Object obj) {
        if (!(obj instanceof n)) {
            if (obj instanceof kotlinx.coroutines.selects.m) {
                return ((kotlinx.coroutines.selects.m) obj).i(this, Unit.f107790a);
            }
            throw new IllegalStateException(c6.a("unexpected: ", obj));
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        n nVar = (n) obj;
        Object objQ0 = nVar.q0(Unit.f107790a, null, this.f110774b);
        if (objQ0 == null) {
            return false;
        }
        nVar.O(objQ0);
        return true;
    }

    private final boolean K() {
        Object objG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110768c;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f110769d.getAndIncrement(this);
        long j10 = andIncrement / ((long) l.f110782f);
        b bVar = b.f110776a;
        loop0: while (true) {
            objG = kotlinx.coroutines.internal.e.g(mVar, j10, bVar);
            if (v0.h(objG)) {
                break;
            }
            u0 u0VarF = v0.f(objG);
            while (true) {
                u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                if (u0Var.f110494c >= u0VarF.f110494c) {
                    break loop0;
                }
                if (!u0VarF.C()) {
                    break;
                }
                if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, u0VarF)) {
                    if (u0Var.v()) {
                        u0Var.q();
                    }
                } else if (u0VarF.v()) {
                    u0VarF.q();
                }
            }
        }
        m mVar2 = (m) v0.f(objG);
        mVar2.b();
        if (mVar2.f110494c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) l.f110782f));
        Object andSet = mVar2.F().getAndSet(i10, l.f110778b);
        if (andSet != null) {
            if (andSet == l.f110781e) {
                return false;
            }
            return J(andSet);
        }
        int i11 = l.f110777a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (mVar2.F().get(i10) == l.f110779c) {
                return true;
            }
        }
        return !x2.a(mVar2.F(), i10, l.f110778b, l.f110780d);
    }

    public static Unit j(j jVar, Throwable th, Unit unit, CoroutineContext coroutineContext) {
        jVar.release();
        return Unit.f107790a;
    }

    private final <W> void m(W w10, Function1<? super W, Boolean> function1, Function1<? super W, Unit> function12) {
        while (r() <= 0) {
            if (((Boolean) function1.invoke(w10)).booleanValue()) {
                return;
            }
        }
        function12.invoke(w10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(Continuation<? super Unit> continuation) throws Throwable {
        p pVarB = r.b(IntrinsicsKt.e(continuation));
        try {
            if (!p(pVarB)) {
                n(pVarB);
            }
            Object objX = pVarB.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(a4 a4Var) {
        Object objG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110770e;
        m mVar = (m) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f110771f.getAndIncrement(this);
        a aVar = a.f110775a;
        long j10 = andIncrement / ((long) l.f110782f);
        loop0: while (true) {
            objG = kotlinx.coroutines.internal.e.g(mVar, j10, aVar);
            if (!v0.h(objG)) {
                u0 u0VarF = v0.f(objG);
                while (true) {
                    u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                    if (u0Var.f110494c >= u0VarF.f110494c) {
                        break loop0;
                    }
                    if (!u0VarF.C()) {
                        break;
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, u0VarF)) {
                        if (u0Var.v()) {
                            u0Var.q();
                        }
                    } else if (u0VarF.v()) {
                        u0VarF.q();
                    }
                }
            } else {
                break;
            }
        }
        m mVar2 = (m) v0.f(objG);
        int i10 = (int) (andIncrement % ((long) l.f110782f));
        if (x2.a(mVar2.F(), i10, null, a4Var)) {
            a4Var.b(mVar2, i10);
            return true;
        }
        if (!x2.a(mVar2.F(), i10, l.f110778b, l.f110779c)) {
            return false;
        }
        if (a4Var instanceof n) {
            Intrinsics.n(a4Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((n) a4Var).M(Unit.f107790a, this.f110774b);
        } else {
            if (!(a4Var instanceof kotlinx.coroutines.selects.m)) {
                throw new IllegalStateException(("unexpected: " + a4Var).toString());
            }
            ((kotlinx.coroutines.selects.m) a4Var).f(Unit.f107790a);
        }
        return true;
    }

    private final void q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        int i11;
        do {
            atomicIntegerFieldUpdater = f110772g;
            i10 = atomicIntegerFieldUpdater.get(this);
            i11 = this.f110773a;
            if (i10 <= i11) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
    }

    private final int r() {
        int andDecrement;
        do {
            andDecrement = f110772g.getAndDecrement(this);
        } while (andDecrement > this.f110773a);
        return andDecrement;
    }

    private final /* synthetic */ long s() {
        return this.deqIdx$volatile;
    }

    private final /* synthetic */ long u() {
        return this.enqIdx$volatile;
    }

    private final /* synthetic */ Object w() {
        return this.head$volatile;
    }

    private final /* synthetic */ Object y() {
        return this.tail$volatile;
    }

    protected final void C(@qd.l kotlinx.coroutines.selects.m<?> mVar, @qd.m Object obj) {
        while (r() <= 0) {
            Intrinsics.n(mVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (p((a4) mVar)) {
                return;
            }
        }
        mVar.f(Unit.f107790a);
    }

    public final boolean a() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110772g;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 > this.f110773a) {
                q();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    public final int f() {
        return Math.max(f110772g.get(this), 0);
    }

    @qd.m
    public final Object g(@qd.l Continuation<? super Unit> continuation) throws Throwable {
        if (r() > 0) {
            return Unit.f107790a;
        }
        Object objO = o(continuation);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    protected final void n(@qd.l n<? super Unit> nVar) {
        while (r() <= 0) {
            Intrinsics.n(nVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (p((a4) nVar)) {
                return;
            }
        }
        nVar.M(Unit.f107790a, this.f110774b);
    }

    public final void release() {
        do {
            int andIncrement = f110772g.getAndIncrement(this);
            if (andIncrement >= this.f110773a) {
                q();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f110773a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!K());
    }
}