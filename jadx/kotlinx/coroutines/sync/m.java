package kotlinx.coroutines.sync;

import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.u0;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0005H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0#8\u0006¨\u0006%"}, d2 = {"Lkotlinx/coroutines/sync/m;", "Lkotlinx/coroutines/internal/u0;", "", "id", "prev", "", "pointers", "<init>", "(JLkotlinx/coroutines/sync/m;I)V", "index", "", "E", "(I)Ljava/lang/Object;", "value", "", "H", "(ILjava/lang/Object;)V", "expected", "", "D", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "G", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "z", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "", "toString", "()Ljava/lang/String;", "y", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "acquirers", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,396:1\n370#1,2:397\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n383#1:397,2\n*E\n"})
final class m extends u0<m> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f110787e;

    public m(long j10, @qd.m m mVar, int i10) {
        super(j10, mVar, i10);
        this.f110787e = new AtomicReferenceArray(l.f110782f);
    }

    public final boolean D(int i10, @qd.m Object obj, @qd.m Object obj2) {
        return x2.a(this.f110787e, i10, obj, obj2);
    }

    @qd.m
    public final Object E(int i10) {
        return this.f110787e.get(i10);
    }

    public final /* synthetic */ AtomicReferenceArray F() {
        return this.f110787e;
    }

    @qd.m
    public final Object G(int i10, @qd.m Object obj) {
        return this.f110787e.getAndSet(i10, obj);
    }

    public final void H(int i10, @qd.m Object obj) {
        this.f110787e.set(i10, obj);
    }

    @qd.l
    public String toString() {
        return "SemaphoreSegment[id=" + this.f110494c + ", hashCode=" + hashCode() + ']';
    }

    @Override // kotlinx.coroutines.internal.u0
    public int y() {
        return l.f110782f;
    }

    @Override // kotlinx.coroutines.internal.u0
    public void z(int i10, @qd.m Throwable th, @qd.l CoroutineContext coroutineContext) {
        this.f110787e.set(i10, l.f110781e);
        A();
    }
}