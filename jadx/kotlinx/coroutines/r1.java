package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b1;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006D"}, d2 = {"Lkotlinx/coroutines/r1;", "Lkotlinx/coroutines/s1;", "Lkotlinx/coroutines/b1;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "p2", "(Ljava/lang/Runnable;)Z", "U1", "()Ljava/lang/Runnable;", "", "k2", "T1", "Lkotlinx/coroutines/r1$c;", "N3", "(Lkotlinx/coroutines/r1$c;)Z", "", "now", "delayedTask", "", "s3", "(JLkotlinx/coroutines/r1$c;)I", "Y2", "shutdown", "timeMillis", "Lkotlinx/coroutines/n;", "continuation", "c0", "(JLkotlinx/coroutines/n;)V", "block", "Lkotlinx/coroutines/m1;", "A3", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/m1;", "F1", "()J", "Lkotlin/coroutines/CoroutineContext;", "context", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "a2", "(Ljava/lang/Runnable;)V", "p3", "(JLkotlinx/coroutines/r1$c;)V", "Z2", "value", "o", "()Z", "D3", "(Z)V", "isCompleted", "u1", "isEmpty", "h1", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "Lkotlinx/coroutines/r1$d;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "c", "a", "b", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 3 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n53#2:548\n51#3:549\n52#3,7:552\n27#4:550\n16#5:551\n1#6:559\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n263#1:548\n336#1:549\n336#1:552,7\n336#1:550\n336#1:551\n*E\n"})
public abstract class r1 extends s1 implements b1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110564f = AtomicReferenceFieldUpdater.newUpdater(r1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110565g = AtomicReferenceFieldUpdater.newUpdater(r1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110566h = AtomicIntegerFieldUpdater.newUpdater(r1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/r1$a;", "Lkotlinx/coroutines/r1$c;", "", "nanoTime", "Lkotlinx/coroutines/n;", "", "cont", "<init>", "(Lkotlinx/coroutines/r1;JLkotlinx/coroutines/n;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Lkotlinx/coroutines/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final n<Unit> f110567c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, @qd.l n<? super Unit> nVar) {
            super(j10);
            this.f110567c = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f110567c.h0(r1.this, Unit.f107790a);
        }

        @Override // kotlinx.coroutines.r1.c
        @qd.l
        public String toString() {
            return super.toString() + this.f110567c;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/r1$b;", "Lkotlinx/coroutines/r1$c;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Runnable f110569c;

        public b(long j10, @qd.l Runnable runnable) {
            super(j10);
            this.f110569c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f110569c.run();
        }

        @Override // kotlinx.coroutines.r1.c
        @qd.l
        public String toString() {
            return super.toString() + this.f110569c;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b \u0010/¨\u00061"}, d2 = {"Lkotlinx/coroutines/r1$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/internal/l1;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "d", "(Lkotlinx/coroutines/r1$c;)I", "now", "", "f", "(J)Z", "Lkotlinx/coroutines/r1$d;", "delayed", "Lkotlinx/coroutines/r1;", "eventLoop", "e", "(JLkotlinx/coroutines/r1$d;Lkotlinx/coroutines/r1;)I", "", "dispose", "()V", "", "toString", "()Ljava/lang/String;", "a", "J", "_heap", "Ljava/lang/Object;", "b", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "Lkotlinx/coroutines/internal/k1;", "value", "c", "()Lkotlinx/coroutines/internal/k1;", "(Lkotlinx/coroutines/internal/k1;)V", "heap", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n1#1,547:1\n27#2:548\n27#2:551\n27#2:560\n16#3:549\n16#3:552\n16#3:561\n63#4:550\n64#4,7:553\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n*L\n441#1:548\n443#1:551\n483#1:560\n441#1:549\n443#1:552\n483#1:561\n443#1:550\n443#1:553,7\n*E\n"})
    public static abstract class c implements Runnable, Comparable<c>, m1, kotlinx.coroutines.internal.l1 {

        @qd.m
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public long f110570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f110571b = -1;

        public c(long j10) {
            this.f110570a = j10;
        }

        @Override // kotlinx.coroutines.internal.l1
        public void a(@qd.m kotlinx.coroutines.internal.k1<?> k1Var) {
            if (this._heap == u1.f110812a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = k1Var;
        }

        @Override // kotlinx.coroutines.internal.l1
        @qd.m
        public kotlinx.coroutines.internal.k1<?> c() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.k1) {
                return (kotlinx.coroutines.internal.k1) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(@qd.l c cVar) {
            long j10 = this.f110570a - cVar.f110570a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.m1
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == u1.f110812a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.l(this);
                    }
                    this._heap = u1.f110812a;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final int e(long j10, @qd.l d dVar, @qd.l r1 r1Var) {
            synchronized (this) {
                if (this._heap == u1.f110812a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVarE = dVar.e();
                        if (r1Var.o()) {
                            return 1;
                        }
                        if (cVarE == null) {
                            dVar.f110572c = j10;
                        } else {
                            long j11 = cVarE.f110570a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f110572c > 0) {
                                dVar.f110572c = j10;
                            }
                        }
                        long j12 = this.f110570a;
                        long j13 = dVar.f110572c;
                        if (j12 - j13 < 0) {
                            this.f110570a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean f(long j10) {
            return j10 - this.f110570a >= 0;
        }

        @Override // kotlinx.coroutines.internal.l1
        public int getIndex() {
            return this.f110571b;
        }

        @Override // kotlinx.coroutines.internal.l1
        public void setIndex(int i10) {
            this.f110571b = i10;
        }

        @qd.l
        public String toString() {
            return androidx.activity.l.a(new StringBuilder("Delayed[nanos="), this.f110570a, ']');
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/r1$d;", "Lkotlinx/coroutines/internal/k1;", "Lkotlinx/coroutines/r1$c;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends kotlinx.coroutines.internal.k1<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JvmField
        public long f110572c;

        public d(long j10) {
            this.f110572c = j10;
        }
    }

    private final void D3(boolean z10) {
        f110566h.set(this, z10 ? 1 : 0);
    }

    private final /* synthetic */ int E2() {
        return this._isCompleted$volatile;
    }

    private final /* synthetic */ void G3(Object obj) {
        this._delayed$volatile = obj;
    }

    private final /* synthetic */ void K3(int i10) {
        this._isCompleted$volatile = i10;
    }

    private final /* synthetic */ void L3(Object obj) {
        this._queue$volatile = obj;
    }

    private final boolean N3(c cVar) {
        d dVar = (d) f110565g.get(this);
        return (dVar != null ? dVar.j() : null) == cVar;
    }

    private final /* synthetic */ Object O2() {
        return this._queue$volatile;
    }

    private final void T1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110564f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.c.a(f110564f, this, null, u1.f110819h)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.f0) {
                ((kotlinx.coroutines.internal.f0) obj).d();
                return;
            } else {
                if (obj == u1.f110819h) {
                    return;
                }
                kotlinx.coroutines.internal.f0 f0Var = new kotlinx.coroutines.internal.f0(8, true);
                f0Var.a((Runnable) obj);
                if (androidx.concurrent.futures.c.a(f110564f, this, obj, f0Var)) {
                    return;
                }
            }
        }
    }

    private final Runnable U1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110564f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.f0) {
                kotlinx.coroutines.internal.f0 f0Var = (kotlinx.coroutines.internal.f0) obj;
                Object objS = f0Var.s();
                if (objS != kotlinx.coroutines.internal.f0.f110429t) {
                    return (Runnable) objS;
                }
                androidx.concurrent.futures.c.a(f110564f, this, obj, f0Var.r());
            } else {
                if (obj == u1.f110819h) {
                    return null;
                }
                if (androidx.concurrent.futures.c.a(f110564f, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final /* synthetic */ void V2(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final void Y2() {
        c cVarO;
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        long jB = bVarA != null ? bVarA.b() : System.nanoTime();
        while (true) {
            d dVar = (d) f110565g.get(this);
            if (dVar == null || (cVarO = dVar.o()) == null) {
                return;
            } else {
                N1(jB, cVarO);
            }
        }
    }

    private final void k2() {
        c cVarM;
        d dVar = (d) f110565g.get(this);
        if (dVar == null || dVar.i()) {
            return;
        }
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        long jB = bVarA != null ? bVarA.b() : System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarE = dVar.e();
                    if (cVarE != null) {
                        c cVar = cVarE;
                        cVarM = cVar.f(jB) ? p2(cVar) : false ? dVar.m(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (cVarM != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        return f110566h.get(this) != 0;
    }

    private final boolean p2(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110564f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (o()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.c.a(f110564f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.f0) {
                kotlinx.coroutines.internal.f0 f0Var = (kotlinx.coroutines.internal.f0) obj;
                int iA = f0Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.c.a(f110564f, this, obj, f0Var.r());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == u1.f110819h) {
                    return false;
                }
                kotlinx.coroutines.internal.f0 f0Var2 = new kotlinx.coroutines.internal.f0(8, true);
                f0Var2.a((Runnable) obj);
                f0Var2.a(runnable);
                if (androidx.concurrent.futures.c.a(f110564f, this, obj, f0Var2)) {
                    return true;
                }
            }
        }
    }

    private final int s3(long j10, c cVar) {
        if (o()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110565g;
        d dVar = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, null, new d(j10));
            Object obj = atomicReferenceFieldUpdater.get(this);
            Intrinsics.m(obj);
            dVar = (d) obj;
        }
        return cVar.e(j10, dVar, this);
    }

    private final /* synthetic */ Object u2() {
        return this._delayed$volatile;
    }

    @qd.l
    protected final m1 A3(long j10, @qd.l Runnable runnable) {
        long jD = u1.d(j10);
        if (jD >= 4611686018427387903L) {
            return z2.f110858a;
        }
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        long jB = bVarA != null ? bVarA.b() : System.nanoTime();
        b bVar = new b(jD + jB, runnable);
        p3(jB, bVar);
        return bVar;
    }

    @Override // kotlinx.coroutines.q1
    public long F1() {
        if (I1()) {
            return 0L;
        }
        k2();
        Runnable runnableU1 = U1();
        if (runnableU1 == null) {
            return h1();
        }
        runnableU1.run();
        return 0L;
    }

    protected final void Z2() {
        f110564f.set(this, null);
        f110565g.set(this, null);
    }

    public void a2(@qd.l Runnable runnable) {
        k2();
        if (p2(runnable)) {
            Q1();
        } else {
            x0.f110841i.a2(runnable);
        }
    }

    @Override // kotlinx.coroutines.b1
    public void c0(long j10, @qd.l n<? super Unit> nVar) {
        long jD = u1.d(j10);
        if (jD < 4611686018427387903L) {
            kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
            long jB = bVarA != null ? bVarA.b() : System.nanoTime();
            a aVar = new a(jD + jB, nVar);
            p3(jB, aVar);
            r.a(nVar, aVar);
        }
    }

    @Override // kotlinx.coroutines.q1
    protected long h1() {
        c cVarJ;
        if (super.h1() == 0) {
            return 0L;
        }
        Object obj = f110564f.get(this);
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.f0)) {
                return obj == u1.f110819h ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.f0) obj).m()) {
                return 0L;
            }
        }
        d dVar = (d) f110565g.get(this);
        if (dVar == null || (cVarJ = dVar.j()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVarJ.f110570a;
        kotlinx.coroutines.b bVarA = kotlinx.coroutines.c.a();
        long jB = j10 - (bVarA != null ? bVarA.b() : System.nanoTime());
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    @Override // kotlinx.coroutines.b1
    @qd.l
    public m1 l0(long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
        return b1.a.b(this, j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.b1
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @qd.m
    public Object p0(long j10, @qd.l Continuation<? super Unit> continuation) {
        return b1.a.a(this, j10, continuation);
    }

    public final void p3(long j10, @qd.l c cVar) {
        int iS3 = s3(j10, cVar);
        if (iS3 == 0) {
            if (N3(cVar)) {
                Q1();
            }
        } else if (iS3 == 1) {
            N1(j10, cVar);
        } else if (iS3 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // kotlinx.coroutines.m0
    public final void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        a2(runnable);
    }

    @Override // kotlinx.coroutines.q1
    public void shutdown() {
        p3.f110550a.c();
        D3(true);
        T1();
        while (F1() <= 0) {
        }
        Y2();
    }

    @Override // kotlinx.coroutines.q1
    protected boolean u1() {
        if (!B1()) {
            return false;
        }
        d dVar = (d) f110565g.get(this);
        if (dVar != null && !dVar.i()) {
            return false;
        }
        Object obj = f110564f.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof kotlinx.coroutines.internal.f0 ? ((kotlinx.coroutines.internal.f0) obj).m() : obj == u1.f110819h;
    }
}