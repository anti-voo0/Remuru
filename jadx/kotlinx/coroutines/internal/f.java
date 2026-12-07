package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.f;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u0004\u0018\u00018\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u001e\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\u0019R\u0014\u0010#\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0013R\u0013\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020$8\u0002X\u0082\u0004R\u0013\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000$8\u0002X\u0082\u0004¨\u0006'"}, d2 = {"Lkotlinx/coroutines/internal/f;", "N", "", "prev", "<init>", "(Lkotlinx/coroutines/internal/f;)V", "Lkotlin/Function0;", "", "onClosedAction", "p", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/f;", "value", "", "t", "(Lkotlinx/coroutines/internal/f;)Z", "", "b", "()V", "o", "()Z", "q", "g", "()Ljava/lang/Object;", "nextOrClosed", "c", "()Lkotlinx/coroutines/internal/f;", "aliveSegmentLeft", "d", "aliveSegmentRight", "f", "next", "n", "isTail", "h", "m", "isRemoved", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n103#1,7:266\n1#2:273\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n111#1:266,7\n*E\n"})
public abstract class f<N extends f<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110412a = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110413b = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public f(@qd.m N n10) {
        this._prev$volatile = n10;
    }

    public static final Object a(f fVar) {
        fVar.getClass();
        return f110412a.get(fVar);
    }

    private final N c() {
        N n10 = (N) h();
        while (n10 != null && n10.m()) {
            n10 = (N) f110413b.get(n10);
        }
        return n10;
    }

    private final N d() {
        f fVarF;
        N n10 = (N) f();
        Intrinsics.m(n10);
        while (n10.m() && (fVarF = n10.f()) != null) {
            n10 = (N) fVarF;
        }
        return n10;
    }

    private final Object g() {
        return f110412a.get(this);
    }

    private final /* synthetic */ Object i() {
        return this._next$volatile;
    }

    private final /* synthetic */ Object k() {
        return this._prev$volatile;
    }

    private final /* synthetic */ void r(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void s(Object obj) {
        this._prev$volatile = obj;
    }

    private final /* synthetic */ void u(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, ? extends Object> function1) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, obj2, function1.invoke(obj2)));
    }

    public final void b() {
        f110413b.set(this, null);
    }

    @qd.m
    public final N f() {
        Object obj = f110412a.get(this);
        if (obj == e.f110410b) {
            return null;
        }
        return (N) obj;
    }

    @qd.m
    public final N h() {
        return (N) f110413b.get(this);
    }

    public abstract boolean m();

    public final boolean n() {
        return f() == null;
    }

    public final boolean o() {
        return androidx.concurrent.futures.c.a(f110412a, this, null, e.f110410b);
    }

    @qd.m
    public final N p(@qd.l Function0 function0) {
        Object obj = f110412a.get(this);
        if (obj != e.f110410b) {
            return (N) obj;
        }
        function0.invoke();
        throw new KotlinNothingValueException();
    }

    public final void q() {
        Object obj;
        if (n()) {
            return;
        }
        while (true) {
            f fVarC = c();
            f fVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110413b;
            do {
                obj = atomicReferenceFieldUpdater.get(fVarD);
            } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, fVarD, obj, ((f) obj) == null ? null : fVarC));
            if (fVarC != null) {
                f110412a.set(fVarC, fVarD);
            }
            if (!fVarD.m() || fVarD.n()) {
                if (fVarC == null || !fVarC.m()) {
                    return;
                }
            }
        }
    }

    public final boolean t(@qd.l N n10) {
        return androidx.concurrent.futures.c.a(f110412a, this, null, n10);
    }
}