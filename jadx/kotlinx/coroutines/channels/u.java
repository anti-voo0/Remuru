package kotlinx.coroutines.channels;

import androidx.compose.runtime.c6;
import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.internal.u0;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0001\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0015J!\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u0011J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r038\u0002X\u0082\u0004¨\u00065"}, d2 = {"Lkotlinx/coroutines/channels/u;", "E", "Lkotlinx/coroutines/internal/u0;", "", "id", "prev", "Lkotlinx/coroutines/channels/n;", "channel", "", "pointers", "<init>", "(JLkotlinx/coroutines/channels/u;Lkotlinx/coroutines/channels/n;I)V", "index", "", "value", "", "M", "(ILjava/lang/Object;)V", "element", "O", "I", "(I)Ljava/lang/Object;", "L", "(I)V", "J", "N", "from", "to", "", "D", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "F", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "z", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "receiver", "K", "(IZ)V", "e", "Lkotlinx/coroutines/channels/n;", "_channel", "G", "()Lkotlinx/coroutines/channels/n;", "y", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/ChannelSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n1#2:3117\n*E\n"})
public final class u<E> extends u0<u<E>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final n<E> f109298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f109299f;

    public u(long j10, @qd.m u<E> uVar, @qd.m n<E> nVar, int i10) {
        super(j10, uVar, i10);
        this.f109298e = nVar;
        this.f109299f = new AtomicReferenceArray(o.f109248b * 2);
    }

    private final /* synthetic */ AtomicReferenceArray H() {
        return this.f109299f;
    }

    private final void M(int i10, Object obj) {
        this.f109299f.set(i10 * 2, obj);
    }

    public final boolean D(int i10, @qd.m Object obj, @qd.m Object obj2) {
        return x2.a(this.f109299f, (i10 * 2) + 1, obj, obj2);
    }

    public final void E(int i10) {
        M(i10, null);
    }

    @qd.m
    public final Object F(int i10, @qd.m Object obj) {
        return this.f109299f.getAndSet((i10 * 2) + 1, obj);
    }

    @qd.l
    public final n<E> G() {
        n<E> nVar = this.f109298e;
        Intrinsics.m(nVar);
        return nVar;
    }

    public final E I(int i10) {
        return (E) this.f109299f.get(i10 * 2);
    }

    @qd.m
    public final Object J(int i10) {
        return this.f109299f.get((i10 * 2) + 1);
    }

    public final void K(int i10, boolean z10) {
        if (z10) {
            n<E> nVar = this.f109298e;
            Intrinsics.m(nVar);
            nVar.A2((this.f110494c * ((long) o.f109248b)) + ((long) i10));
        }
        A();
    }

    public final E L(int i10) {
        E eI = I(i10);
        M(i10, null);
        return eI;
    }

    public final void N(int i10, @qd.m Object obj) {
        this.f109299f.set((i10 * 2) + 1, obj);
    }

    public final void O(int i10, E e10) {
        M(i10, e10);
    }

    @Override // kotlinx.coroutines.internal.u0
    public int y() {
        return o.f109248b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        M(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r5 = r4.f109298e;
        kotlin.jvm.internal.Intrinsics.m(r5);
        r5 = r5.f109205b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        if (r5 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0062, code lost:
    
        kotlinx.coroutines.internal.p0.a(r5, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0065, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z(int i10, @qd.m Throwable th, @qd.l CoroutineContext coroutineContext) {
        int i11 = o.f109248b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        E eI = I(i10);
        while (true) {
            Object objJ = J(i10);
            if ((objJ instanceof a4) || (objJ instanceof p0)) {
                if (D(i10, objJ, z10 ? o.f109258l : o.f109259m)) {
                    M(i10, null);
                    K(i10, !z10);
                    if (z10) {
                        n<E> nVar = this.f109298e;
                        Intrinsics.m(nVar);
                        Function1<E, Unit> function1 = nVar.f109205b;
                        if (function1 != null) {
                            kotlinx.coroutines.internal.p0.a(function1, eI, coroutineContext);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objJ == o.f109258l || objJ == o.f109259m) {
                    break;
                }
                if (objJ != o.f109255i && objJ != o.f109254h) {
                    if (objJ != o.f109257k && objJ != o.f109252f && objJ != o.z()) {
                        throw new IllegalStateException(c6.a("unexpected state: ", objJ));
                    }
                    return;
                }
            }
        }
    }
}