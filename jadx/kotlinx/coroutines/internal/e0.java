package kotlinx.coroutines.internal;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¨\u0006 "}, d2 = {"Lkotlinx/coroutines/internal/e0;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "", "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", "j", "()Ljava/lang/Object;", "R", "Lkotlin/Function1;", "transform", "", "i", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "f", "()Z", "g", "isEmpty", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/internal/f0;", "_cur", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class e0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110411a = AtomicReferenceFieldUpdater.newUpdater(e0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public e0(boolean z10) {
        this._cur$volatile = new f0(8, z10);
    }

    private final /* synthetic */ Object d() {
        return this._cur$volatile;
    }

    private final /* synthetic */ void h(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final /* synthetic */ void k(Object obj) {
        this._cur$volatile = obj;
    }

    public final boolean a(@qd.l E e10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110411a;
        while (true) {
            f0 f0Var = (f0) atomicReferenceFieldUpdater.get(this);
            int iA = f0Var.a(e10);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.c.a(f110411a, this, f0Var, f0Var.r());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110411a;
        while (true) {
            f0 f0Var = (f0) atomicReferenceFieldUpdater.get(this);
            if (f0Var.d()) {
                return;
            } else {
                androidx.concurrent.futures.c.a(f110411a, this, f0Var, f0Var.r());
            }
        }
    }

    public final int c() {
        return ((f0) f110411a.get(this)).g();
    }

    public final boolean f() {
        return ((f0) f110411a.get(this)).l();
    }

    public final boolean g() {
        return ((f0) f110411a.get(this)).m();
    }

    @qd.l
    public final <R> List<R> i(@qd.l Function1<? super E, ? extends R> function1) {
        return ((f0) f110411a.get(this)).p(function1);
    }

    @qd.m
    public final E j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110411a;
        while (true) {
            f0 f0Var = (f0) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) f0Var.s();
            if (e10 != f0.f110429t) {
                return e10;
            }
            androidx.concurrent.futures.c.a(f110411a, this, f0Var, f0Var.r());
        }
    }
}