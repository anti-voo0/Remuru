package kotlinx.coroutines.scheduling;

import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkQueue.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\u001eJ\u000f\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010\u001eJ\u0015\u0010*\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u0019¢\u0006\u0004\b*\u0010+R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010-R\u0014\u00101\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004048\u0002X\u0082\u0004R\u000b\u00107\u001a\u0002068\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002068\u0002X\u0082\u0004R\u000b\u00109\u001a\u0002068\u0002X\u0082\u0004¨\u0006:"}, d2 = {"Lkotlinx/coroutines/scheduling/m;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/i;", "task", "c", "(Lkotlinx/coroutines/scheduling/i;)Lkotlinx/coroutines/scheduling/i;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "z", "(I)Lkotlinx/coroutines/scheduling/i;", "", "onlyBlocking", "u", "(Z)Lkotlinx/coroutines/scheduling/i;", "index", "A", "(IZ)Lkotlinx/coroutines/scheduling/i;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTaskRef", "", "C", "(ILkotlin/jvm/internal/Ref$ObjectRef;)J", "Lkotlinx/coroutines/scheduling/e;", "queue", "t", "(Lkotlinx/coroutines/scheduling/e;)Z", "r", "()Lkotlinx/coroutines/scheduling/i;", "", "d", "(Lkotlinx/coroutines/scheduling/i;)V", "p", "fair", "a", "(Lkotlinx/coroutines/scheduling/i;Z)Lkotlinx/coroutines/scheduling/i;", "B", "q", "s", "globalQueue", "o", "(Lkotlinx/coroutines/scheduling/e;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "g", "()I", "bufferSize", "n", "size", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicInt;", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorkQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueueKt\n*L\n1#1,251:1\n77#2:252\n77#2:253\n77#2:254\n77#2:257\n77#2:258\n1#3:255\n21#4:256\n*S KotlinDebug\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n*L\n91#1:252\n158#1:253\n181#1:254\n201#1:257\n245#1:258\n201#1:256\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110657b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110658c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110659d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110660e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReferenceArray<i> f110661a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final i A(int i10, boolean z10) {
        int i11 = i10 & 127;
        i iVar = this.f110661a.get(i11);
        if (iVar == null || iVar.f110646b != z10 || !x2.a(this.f110661a, i11, iVar, null)) {
            return null;
        }
        if (z10) {
            f110660e.decrementAndGet(this);
        }
        return iVar;
    }

    private final long C(int i10, Ref.ObjectRef<i> objectRef) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i iVar;
        do {
            atomicReferenceFieldUpdater = f110657b;
            iVar = (i) atomicReferenceFieldUpdater.get(this);
            if (iVar == null) {
                return -2L;
            }
            if (((iVar.f110646b ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jA = k.f110653f.a() - iVar.f110645a;
            long j10 = k.f110649b;
            if (jA < j10) {
                return j10 - jA;
            }
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, iVar, null));
        objectRef.f108336a = iVar;
        return -1L;
    }

    public static /* synthetic */ i b(m mVar, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mVar.a(iVar, z10);
    }

    private final i c(i iVar) {
        if (g() == 127) {
            return iVar;
        }
        if (iVar.f110646b) {
            f110660e.incrementAndGet(this);
        }
        int i10 = f110658c.get(this) & 127;
        while (this.f110661a.get(i10) != null) {
            Thread.yield();
        }
        this.f110661a.lazySet(i10, iVar);
        f110658c.incrementAndGet(this);
        return null;
    }

    private final void d(i iVar) {
        if (iVar == null || !iVar.f110646b) {
            return;
        }
        f110660e.decrementAndGet(this);
    }

    private final /* synthetic */ int e() {
        return this.blockingTasksInBuffer$volatile;
    }

    private final int g() {
        return f110658c.get(this) - f110659d.get(this);
    }

    private final /* synthetic */ int h() {
        return this.consumerIndex$volatile;
    }

    private final /* synthetic */ Object j() {
        return this.lastScheduledTask$volatile;
    }

    private final /* synthetic */ int l() {
        return this.producerIndex$volatile;
    }

    private final i r() {
        i andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110659d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f110658c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (andSet = this.f110661a.getAndSet(i11, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final boolean t(e eVar) {
        i iVarR = r();
        if (iVarR == null) {
            return false;
        }
        eVar.a(iVarR);
        return true;
    }

    private final i u(boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i iVar;
        do {
            atomicReferenceFieldUpdater = f110657b;
            iVar = (i) atomicReferenceFieldUpdater.get(this);
            if (iVar == null || iVar.f110646b != z10) {
                int i10 = f110659d.get(this);
                int i11 = f110658c.get(this);
                while (i10 != i11) {
                    if (z10 && f110660e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    i iVarA = A(i11, z10);
                    if (iVarA != null) {
                        return iVarA;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, iVar, null));
        return iVar;
    }

    private final /* synthetic */ void v(int i10) {
        this.blockingTasksInBuffer$volatile = i10;
    }

    private final /* synthetic */ void w(int i10) {
        this.consumerIndex$volatile = i10;
    }

    private final /* synthetic */ void x(Object obj) {
        this.lastScheduledTask$volatile = obj;
    }

    private final /* synthetic */ void y(int i10) {
        this.producerIndex$volatile = i10;
    }

    private final i z(int i10) {
        int i11 = f110659d.get(this);
        int i12 = f110658c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f110660e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            i iVarA = A(i11, z10);
            if (iVarA != null) {
                return iVarA;
            }
            i11 = i13;
        }
        return null;
    }

    public final long B(int i10, @qd.l Ref.ObjectRef<i> objectRef) {
        i iVarR = i10 == 3 ? r() : z(i10);
        if (iVarR == null) {
            return C(i10, objectRef);
        }
        objectRef.f108336a = iVarR;
        return -1L;
    }

    @qd.m
    public final i a(@qd.l i iVar, boolean z10) {
        if (z10) {
            return c(iVar);
        }
        i iVar2 = (i) f110657b.getAndSet(this, iVar);
        if (iVar2 == null) {
            return null;
        }
        return c(iVar2);
    }

    public final int n() {
        return f110657b.get(this) != null ? g() + 1 : g();
    }

    public final void o(@qd.l e eVar) {
        i iVar = (i) f110657b.getAndSet(this, null);
        if (iVar != null) {
            eVar.a(iVar);
        }
        while (t(eVar)) {
        }
    }

    @qd.m
    public final i p() {
        i iVar = (i) f110657b.getAndSet(this, null);
        return iVar == null ? r() : iVar;
    }

    @qd.m
    public final i q() {
        return u(true);
    }

    @qd.m
    public final i s() {
        return u(false);
    }
}