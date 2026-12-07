package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J'\u0010\"\u001a\u00020\f2\n\u0010!\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0015\u0010,\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b+\u0010\u0010R\u0015\u0010.\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b-\u0010\u0010R\u0011\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010/8\u0002X\u0082\u0004R\u0011\u00101\u001a\b\u0012\u0004\u0012\u00020\u00000/8\u0002X\u0082\u0004R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040/8\u0002X\u0082\u0004¨\u00063"}, d2 = {"Lkotlinx/coroutines/internal/d0;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/r0;", "w", "()Lkotlinx/coroutines/internal/r0;", "Lkotlinx/coroutines/internal/Node;", "current", "h", "(Lkotlinx/coroutines/internal/d0;)Lkotlinx/coroutines/internal/d0;", "next", "", "i", "(Lkotlinx/coroutines/internal/d0;)V", "g", "()Lkotlinx/coroutines/internal/d0;", "node", "", "e", "(Lkotlinx/coroutines/internal/d0;)Z", "", "permissionsBitmask", "c", "(Lkotlinx/coroutines/internal/d0;I)Z", "forbiddenElementsBit", "f", "(I)V", "d", "(Lkotlinx/coroutines/internal/d0;Lkotlinx/coroutines/internal/d0;)Z", "u", "()Z", "v", "prev", "A", "(Lkotlinx/coroutines/internal/d0;Lkotlinx/coroutines/internal/d0;)V", "", "toString", "()Ljava/lang/String;", "s", "isRemoved", "j", "()Ljava/lang/Object;", "k", "nextNode", "l", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110406a = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110407b = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110408c = AtomicReferenceFieldUpdater.newUpdater(d0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        if (androidx.concurrent.futures.c.a(r4, r3, r2, ((kotlinx.coroutines.internal.r0) r5).f110485a) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final d0 g() {
        while (true) {
            d0 d0Var = (d0) f110407b.get(this);
            d0 d0Var2 = d0Var;
            while (true) {
                d0 d0Var3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110406a;
                    Object obj = atomicReferenceFieldUpdater.get(d0Var2);
                    if (obj == this) {
                        if (d0Var == d0Var2 || androidx.concurrent.futures.c.a(f110407b, this, d0Var, d0Var2)) {
                            break;
                        }
                    } else {
                        if (s()) {
                            return null;
                        }
                        if (!(obj instanceof r0)) {
                            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                            d0Var3 = d0Var2;
                            d0Var2 = (d0) obj;
                        } else {
                            if (d0Var3 != null) {
                                break;
                            }
                            d0Var2 = (d0) f110407b.get(d0Var2);
                        }
                    }
                }
                d0Var2 = d0Var3;
            }
        }
    }

    private final d0 h(d0 d0Var) {
        while (d0Var.s()) {
            d0Var = (d0) f110407b.get(d0Var);
        }
        return d0Var;
    }

    private final void i(d0 d0Var) {
        d0 d0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110407b;
        do {
            d0Var2 = (d0) atomicReferenceFieldUpdater.get(d0Var);
            if (f110406a.get(this) != d0Var) {
                return;
            }
        } while (!androidx.concurrent.futures.c.a(f110407b, d0Var, d0Var2, this));
        if (s()) {
            d0Var.g();
        }
    }

    private final /* synthetic */ Object m() {
        return this._next$volatile;
    }

    private final /* synthetic */ Object o() {
        return this._prev$volatile;
    }

    private final /* synthetic */ Object q() {
        return this._removedRef$volatile;
    }

    private final /* synthetic */ void t(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final r0 w() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110408c;
        r0 r0Var = (r0) atomicReferenceFieldUpdater.get(this);
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0(this);
        atomicReferenceFieldUpdater.set(this, r0Var2);
        return r0Var2;
    }

    private final /* synthetic */ void x(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void y(Object obj) {
        this._prev$volatile = obj;
    }

    private final /* synthetic */ void z(Object obj) {
        this._removedRef$volatile = obj;
    }

    public final void A(@qd.l d0 d0Var, @qd.l d0 d0Var2) {
    }

    public final boolean c(@qd.l d0 d0Var, int i10) {
        d0 d0VarL;
        do {
            d0VarL = l();
            if (d0VarL instanceof z) {
                return (((z) d0VarL).f110512d & i10) == 0 && d0VarL.c(d0Var, i10);
            }
        } while (!d0VarL.d(d0Var, this));
        return true;
    }

    @PublishedApi
    public final boolean d(@qd.l d0 d0Var, @qd.l d0 d0Var2) {
        f110407b.set(d0Var, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110406a;
        atomicReferenceFieldUpdater.set(d0Var, d0Var2);
        if (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, d0Var2, d0Var)) {
            return false;
        }
        d0Var.i(d0Var2);
        return true;
    }

    public final boolean e(@qd.l d0 d0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        f110407b.set(d0Var, this);
        f110406a.set(d0Var, this);
        do {
            atomicReferenceFieldUpdater = f110406a;
            if (atomicReferenceFieldUpdater.get(this) != this) {
                return false;
            }
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, this, d0Var));
        d0Var.i(this);
        return true;
    }

    public final void f(int i10) {
        c(new z(i10), i10);
    }

    @qd.l
    public final Object j() {
        return f110406a.get(this);
    }

    @qd.l
    public final d0 k() {
        d0 d0Var;
        Object obj = f110406a.get(this);
        r0 r0Var = obj instanceof r0 ? (r0) obj : null;
        if (r0Var != null && (d0Var = r0Var.f110485a) != null) {
            return d0Var;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (d0) obj;
    }

    @qd.l
    public final d0 l() {
        d0 d0VarG = g();
        return d0VarG == null ? h((d0) f110407b.get(this)) : d0VarG;
    }

    public boolean s() {
        return f110406a.get(this) instanceof r0;
    }

    @qd.l
    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.d0.a
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return kotlinx.coroutines.w0.a(this.receiver);
            }
        } + '@' + kotlinx.coroutines.w0.b(this);
    }

    public boolean u() {
        return v() == null;
    }

    @qd.m
    @PublishedApi
    public final d0 v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        d0 d0Var;
        do {
            atomicReferenceFieldUpdater = f110406a;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof r0) {
                return ((r0) obj).f110485a;
            }
            if (obj == this) {
                return (d0) obj;
            }
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            d0Var = (d0) obj;
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, d0Var.w()));
        d0Var.g();
        return null;
    }
}