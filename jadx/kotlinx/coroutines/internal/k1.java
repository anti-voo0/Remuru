package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.l1;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082\u0010¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u001a\u001a\u0004\u0018\u00018\u00002!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ&\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u0014H\u0086\b¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J.\u0010#\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00028\u00002\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00180\u0014H\u0086\b¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010)\u001a\u00028\u00002\u0006\u0010(\u001a\u00020\bH\u0001¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00028\u0000H\u0001¢\u0006\u0004\b+\u0010!R \u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u00100\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\fR\u0011\u00102\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\t\u00101R\u000b\u00104\u001a\u0002038\u0002X\u0082\u0004¨\u00065"}, d2 = {"Lkotlinx/coroutines/internal/k1;", "Lkotlinx/coroutines/internal/l1;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "", "i", "", "s", "(I)V", "r", "", "k", "()[Lkotlinx/coroutines/internal/l1;", "j", "t", "(II)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "predicate", "d", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/l1;", "()Lkotlinx/coroutines/internal/l1;", "o", "n", "node", "b", "(Lkotlinx/coroutines/internal/l1;)V", "cond", "c", "(Lkotlinx/coroutines/internal/l1;Lkotlin/jvm/functions/Function1;)Z", "l", "(Lkotlinx/coroutines/internal/l1;)Z", "e", "index", "m", "(I)Lkotlinx/coroutines/internal/l1;", "a", "[Lkotlinx/coroutines/internal/l1;", "f", "()I", "p", "size", "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@h2
@SourceDebugExtension({"SMAP\nThreadSafeHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n27#2:160\n27#2:162\n27#2:164\n27#2:166\n27#2:168\n27#2:170\n27#2:172\n16#3:161\n16#3:163\n16#3:165\n16#3:167\n16#3:169\n16#3:171\n16#3:173\n1#4:174\n*S KotlinDebug\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n33#1:160\n41#1:162\n43#1:164\n51#1:166\n60#1:168\n63#1:170\n72#1:172\n33#1:161\n41#1:163\n43#1:165\n51#1:167\n60#1:169\n63#1:171\n72#1:173\n*E\n"})
public class k1<T extends l1 & Comparable<? super T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110455b = AtomicIntegerFieldUpdater.newUpdater(k1.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private T[] f110456a;

    private final /* synthetic */ int g() {
        return this._size$volatile;
    }

    private final T[] k() {
        T[] tArr = this.f110456a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new l1[4];
            this.f110456a = tArr2;
            return tArr2;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110455b;
        if (atomicIntegerFieldUpdater.get(this) < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((l1[]) objArrCopyOf);
        this.f110456a = tArr3;
        return tArr3;
    }

    private final void p(int i10) {
        f110455b.set(this, i10);
    }

    private final /* synthetic */ void q(int i10) {
        this._size$volatile = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void r(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110455b;
            if (i12 >= atomicIntegerFieldUpdater.get(this)) {
                return;
            }
            T[] tArr = this.f110456a;
            Intrinsics.m(tArr);
            int i13 = i11 + 2;
            if (i13 < atomicIntegerFieldUpdater.get(this)) {
                T t10 = tArr[i13];
                Intrinsics.m(t10);
                T t11 = tArr[i12];
                Intrinsics.m(t11);
                if (((Comparable) t10).compareTo(t11) >= 0) {
                    i13 = i12;
                }
            }
            T t12 = tArr[i10];
            Intrinsics.m(t12);
            T t13 = tArr[i13];
            Intrinsics.m(t13);
            if (((Comparable) t12).compareTo(t13) <= 0) {
                return;
            }
            t(i10, i13);
            i10 = i13;
        }
    }

    private final void s(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f110456a;
            Intrinsics.m(tArr);
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            Intrinsics.m(t10);
            T t11 = tArr[i10];
            Intrinsics.m(t11);
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            t(i10, i11);
            i10 = i11;
        }
    }

    private final void t(int i10, int i11) {
        T[] tArr = this.f110456a;
        Intrinsics.m(tArr);
        T t10 = tArr[i11];
        Intrinsics.m(t10);
        T t11 = tArr[i10];
        Intrinsics.m(t11);
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.setIndex(i10);
        t11.setIndex(i11);
    }

    @PublishedApi
    public final void a(@qd.l T t10) {
        t10.a(this);
        l1[] l1VarArrK = k();
        int i10 = f110455b.get(this);
        p(i10 + 1);
        l1VarArrK[i10] = t10;
        t10.setIndex(i10);
        s(i10);
    }

    public final void b(@qd.l T t10) {
        synchronized (this) {
            a(t10);
            Unit unit = Unit.f107790a;
        }
    }

    public final boolean c(@qd.l T t10, @qd.l Function1<? super T, Boolean> function1) {
        boolean z10;
        synchronized (this) {
            if (((Boolean) function1.invoke(e())).booleanValue()) {
                a(t10);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @qd.m
    public final T d(@qd.l Function1<? super T, Boolean> function1) {
        T t10;
        synchronized (this) {
            try {
                int i10 = f110455b.get(this);
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        break;
                    }
                    T[] tArr = this.f110456a;
                    t10 = tArr != null ? tArr[i11] : null;
                    Intrinsics.m(t10);
                    if (((Boolean) function1.invoke(t10)).booleanValue()) {
                        break;
                    }
                    i11++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    @qd.m
    @PublishedApi
    public final T e() {
        T[] tArr = this.f110456a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int f() {
        return f110455b.get(this);
    }

    public final boolean i() {
        return f110455b.get(this) == 0;
    }

    @qd.m
    public final T j() {
        T t10;
        synchronized (this) {
            t10 = (T) e();
        }
        return t10;
    }

    public final boolean l(@qd.l T t10) {
        boolean z10;
        synchronized (this) {
            if (t10.c() == null) {
                z10 = false;
            } else {
                m(t10.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    @qd.l
    @PublishedApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T m(int i10) {
        T[] tArr = this.f110456a;
        Intrinsics.m(tArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110455b;
        p(atomicIntegerFieldUpdater.get(this) - 1);
        if (i10 < atomicIntegerFieldUpdater.get(this)) {
            t(i10, atomicIntegerFieldUpdater.get(this));
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t10 = tArr[i10];
                Intrinsics.m(t10);
                T t11 = tArr[i11];
                Intrinsics.m(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    t(i10, i11);
                    s(i11);
                } else {
                    r(i10);
                }
            }
        }
        T t12 = tArr[atomicIntegerFieldUpdater.get(this)];
        Intrinsics.m(t12);
        t12.a(null);
        t12.setIndex(-1);
        tArr[atomicIntegerFieldUpdater.get(this)] = null;
        return t12;
    }

    @qd.m
    public final T n(@qd.l Function1<? super T, Boolean> function1) {
        synchronized (this) {
            l1 l1VarE = e();
            T t10 = null;
            if (l1VarE == null) {
                return null;
            }
            if (((Boolean) function1.invoke(l1VarE)).booleanValue()) {
                t10 = (T) m(0);
            }
            return t10;
        }
    }

    @qd.m
    public final T o() {
        T t10;
        synchronized (this) {
            t10 = f110455b.get(this) > 0 ? (T) m(0) : null;
        }
        return t10;
    }
}