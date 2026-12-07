package kotlinx.coroutines.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002\u0018\u001bB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010$\"\u0004\b\u0001\u0010!2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010*\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u0011\u0010/\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0019\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000008\u0002X\u0082\u0004R\u000b\u00103\u001a\u0002028\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001048\u0002X\u0082\u0004¨\u00066"}, d2 = {"Lkotlinx/coroutines/internal/f0;", "", "E", "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", "index", "element", "Lkotlinx/coroutines/internal/Core;", "e", "(ILjava/lang/Object;)Lkotlinx/coroutines/internal/f0;", "oldHead", "newHead", "t", "(II)Lkotlinx/coroutines/internal/f0;", "", "q", "()J", "state", "c", "(J)Lkotlinx/coroutines/internal/f0;", "b", "d", "()Z", "a", "(Ljava/lang/Object;)I", "s", "()Ljava/lang/Object;", "r", "()Lkotlinx/coroutines/internal/f0;", "R", "Lkotlin/Function1;", "transform", "", "p", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "l", "I", "Z", "mask", "m", "isEmpty", "g", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "_next", "Lkotlinx/atomicfu/AtomicLong;", "_state", "Lkotlinx/atomicfu/AtomicArray;", "array", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLockFreeTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n+ 2 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n295#2,3:305\n295#2,3:308\n295#2,3:311\n295#2,3:314\n295#2,3:317\n295#2,3:321\n295#2,3:324\n1#3:320\n*S KotlinDebug\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n*L\n87#1:305,3\n88#1:308,3\n103#1:311,3\n163#1:314,3\n196#1:317,3\n227#1:321,3\n243#1:324,3\n*E\n"})
public final class f0<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f110417h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f110418i = 30;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f110419j = 1073741823;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f110420k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f110421l = 1073741823;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f110422m = 30;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f110423n = 1152921503533105152L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f110424o = 60;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f110425p = 1152921504606846976L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f110426q = 61;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f110427r = 2305843009213693952L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f110428s = 1024;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f110430u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f110431v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f110432w = 2;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f110433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f110434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f110435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f110436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f110414e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110415f = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f110416g = AtomicLongFieldUpdater.newUpdater(f0.class, "_state$volatile");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x0 f110429t = new x0("REMOVE_FROZEN");

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJR\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u000e*\u00020\u000426\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00028\u00010\u000fH\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010(\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u001aR\u0014\u0010+\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u001aR\u0014\u0010,\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u001a¨\u0006-"}, d2 = {"Lkotlinx/coroutines/internal/f0$a;", "", "<init>", "()V", "", "other", "e", "(JJ)J", "", "newHead", "b", "(JI)J", "newTail", "c", "T", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "head", "tail", "block", "d", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "a", "(J)I", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "MIN_ADD_SPIN_CAPACITY", "Lkotlinx/coroutines/internal/x0;", "REMOVE_FROZEN", "Lkotlinx/coroutines/internal/x0;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a(long j10) {
            return (j10 & f0.f110427r) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return (j10 & (-1073741824)) | ((long) i10);
        }

        public final long c(long j10, int i10) {
            return (j10 & (-1152921503533105153L)) | (((long) i10) << 30);
        }

        public final <T> T d(long j10, @qd.l Function2<? super Integer, ? super Integer, ? extends T> function2) {
            return (T) function2.invoke(Integer.valueOf((int) (f0.f110421l & j10)), Integer.valueOf((int) ((j10 & f0.f110423n) >> 30)));
        }

        public final long e(long j10, long j11) {
            return j10 & (~j11);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LockFreeTaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/internal/f0$b;", "", "", "index", "<init>", "(I)V", "a", "I", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f110437a;

        public b(int i10) {
            this.f110437a = i10;
        }
    }

    public f0(int i10, boolean z10) {
        this.f110433a = i10;
        this.f110434b = z10;
        int i11 = i10 - 1;
        this.f110435c = i11;
        this.f110436d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final f0<E> b(long j10) {
        f0<E> f0Var = new f0<>(this.f110433a * 2, this.f110434b);
        int i10 = (int) (f110421l & j10);
        int i11 = (int) ((f110423n & j10) >> 30);
        while (true) {
            int i12 = this.f110435c;
            if ((i10 & i12) == (i11 & i12)) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
                f110414e.getClass();
                atomicLongFieldUpdater.set(f0Var, j10 & (-1152921504606846977L));
                return f0Var;
            }
            Object bVar = this.f110436d.get(i12 & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            f0Var.f110436d.set(f0Var.f110435c & i10, bVar);
            i10++;
        }
    }

    private final f0<E> c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110415f;
        while (true) {
            f0<E> f0Var = (f0) atomicReferenceFieldUpdater.get(this);
            if (f0Var != null) {
                return f0Var;
            }
            androidx.concurrent.futures.c.a(f110415f, this, null, b(j10));
        }
    }

    private final f0<E> e(int i10, E e10) {
        Object obj = this.f110436d.get(this.f110435c & i10);
        if (!(obj instanceof b) || ((b) obj).f110437a != i10) {
            return null;
        }
        this.f110436d.set(i10 & this.f110435c, e10);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f110436d;
    }

    private final /* synthetic */ Object h() {
        return this._next$volatile;
    }

    private final /* synthetic */ long j() {
        return this._state$volatile;
    }

    private final /* synthetic */ void n(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Unit> function1) {
        while (true) {
            function1.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void o(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final long q() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final f0<E> t(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (f110421l & j10);
            if ((1152921504606846976L & j10) != 0) {
                return r();
            }
        } while (!f110416g.compareAndSet(this, j10, f110414e.b(j10, i11)));
        this.f110436d.set(this.f110435c & i12, null);
        return null;
    }

    private final /* synthetic */ void u(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void v(long j10) {
        this._state$volatile = j10;
    }

    private final /* synthetic */ void w(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Long> function1) {
        while (true) {
            long j10 = atomicLongFieldUpdater.get(obj);
            Object obj2 = obj;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            if (atomicLongFieldUpdater2.compareAndSet(obj2, j10, ((Number) function1.invoke(Long.valueOf(j10))).longValue())) {
                return;
            }
            atomicLongFieldUpdater = atomicLongFieldUpdater2;
            obj = obj2;
        }
    }

    private final /* synthetic */ long x(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Long> function1) {
        while (true) {
            long j10 = atomicLongFieldUpdater.get(obj);
            Number number = (Number) function1.invoke(Long.valueOf(j10));
            Object obj2 = obj;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            if (atomicLongFieldUpdater2.compareAndSet(obj2, j10, number.longValue())) {
                return number.longValue();
            }
            atomicLongFieldUpdater = atomicLongFieldUpdater2;
            obj = obj2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(@qd.l E e10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f110414e.a(j10);
            }
            int i10 = (int) (f110421l & j10);
            int i11 = (int) ((f110423n & j10) >> 30);
            int i12 = this.f110435c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f110434b && this.f110436d.get(i11 & i12) != null) {
                int i13 = this.f110433a;
                if (i13 < 1024 || ((i11 - i10) & f110419j) > (i13 >> 1)) {
                    break;
                }
            } else if (f110416g.compareAndSet(this, j10, f110414e.c(j10, (i11 + 1) & f110419j))) {
                this.f110436d.set(i11 & i12, e10);
                f0<E> f0VarE = this;
                while ((f110416g.get(f0VarE) & 1152921504606846976L) != 0 && (f0VarE = f0VarE.r().e(i11, e10)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & f110427r) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, f110427r | j10));
        return true;
    }

    public final int g() {
        long j10 = f110416g.get(this);
        return (((int) ((j10 & f110423n) >> 30)) - ((int) (f110421l & j10))) & f110419j;
    }

    public final boolean l() {
        return (f110416g.get(this) & f110427r) != 0;
    }

    public final boolean m() {
        long j10 = f110416g.get(this);
        return ((int) (f110421l & j10)) == ((int) ((j10 & f110423n) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final <R> List<R> p(@qd.l Function1<? super E, ? extends R> function1) {
        ArrayList arrayList = new ArrayList(this.f110433a);
        long j10 = f110416g.get(this);
        int i10 = (int) (f110421l & j10);
        int i11 = (int) ((j10 & f110423n) >> 30);
        while (true) {
            int i12 = this.f110435c;
            if ((i10 & i12) == (i11 & i12)) {
                return arrayList;
            }
            Object obj = this.f110436d.get(i12 & i10);
            if (obj != null && !(obj instanceof b)) {
                arrayList.add(function1.invoke(obj));
            }
            i10++;
        }
    }

    @qd.l
    public final f0<E> r() {
        return c(q());
    }

    @qd.m
    public final Object s() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f110416g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f110429t;
            }
            int i10 = (int) (f110421l & j10);
            int i11 = (int) ((f110423n & j10) >> 30);
            int i12 = this.f110435c;
            if ((i11 & i12) == (i10 & i12)) {
                return null;
            }
            Object obj = this.f110436d.get(i12 & i10);
            if (obj == null) {
                if (this.f110434b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i13 = (i10 + 1) & f110419j;
                if (f110416g.compareAndSet(this, j10, f110414e.b(j10, i13))) {
                    this.f110436d.set(this.f110435c & i10, null);
                    return obj;
                }
                if (this.f110434b) {
                    f0<E> f0VarT = this;
                    do {
                        f0VarT = f0VarT.t(i10, i13);
                    } while (f0VarT != null);
                    return obj;
                }
            }
        }
    }
}