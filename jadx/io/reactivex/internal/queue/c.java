package io.reactivex.internal.queue;

import io.reactivex.internal.util.t;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pb.g;
import rb.n;

/* JADX INFO: compiled from: SpscLinkedArrayQueue.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> implements n<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f103050i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f103051j = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f103053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f103054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f103055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicReferenceArray<Object> f103056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f103057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    AtomicReferenceArray<Object> f103058g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicLong f103052a = new AtomicLong();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicLong f103059h = new AtomicLong();

    public c(int i10) {
        int iB = t.b(Math.max(8, i10));
        int i11 = iB - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iB + 1);
        this.f103056e = atomicReferenceArray;
        this.f103055d = i11;
        a(iB);
        this.f103058g = atomicReferenceArray;
        this.f103057f = i11;
        this.f103054c = iB - 2;
        v(0L);
    }

    private void a(int i10) {
        this.f103053b = Math.min(i10 / 4, f103050i);
    }

    private static int b(int i10) {
        return i10;
    }

    private static int d(long j10, int i10) {
        return ((int) j10) & i10;
    }

    private long g() {
        return this.f103059h.get();
    }

    private long h() {
        return this.f103052a.get();
    }

    private long k() {
        return this.f103059h.get();
    }

    private static <E> Object l(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    private AtomicReferenceArray<Object> m(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i10);
        atomicReferenceArray.lazySet(i10, null);
        return atomicReferenceArray2;
    }

    private long n() {
        return this.f103052a.get();
    }

    private T o(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f103058g = atomicReferenceArray;
        return (T) atomicReferenceArray.get(((int) j10) & i10);
    }

    private T p(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f103058g = atomicReferenceArray;
        int i11 = i10 & ((int) j10);
        T t10 = (T) atomicReferenceArray.get(i11);
        if (t10 != null) {
            atomicReferenceArray.lazySet(i11, null);
            s(j10 + 1);
        }
        return t10;
    }

    private void q(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10, T t10, long j11) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f103056e = atomicReferenceArray2;
        this.f103054c = (j11 + j10) - 1;
        atomicReferenceArray2.lazySet(i10, t10);
        u(atomicReferenceArray, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i10, f103051j);
        v(j10 + 1);
    }

    private void s(long j10) {
        this.f103059h.lazySet(j10);
    }

    private static void t(AtomicReferenceArray<Object> atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    private void u(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
    }

    private void v(long j10) {
        this.f103052a.lazySet(j10);
    }

    private boolean w(AtomicReferenceArray<Object> atomicReferenceArray, T t10, long j10, int i10) {
        atomicReferenceArray.lazySet(i10, t10);
        v(j10 + 1);
        return true;
    }

    @Override // rb.o
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // rb.o
    public boolean f(T t10, T t11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f103056e;
        long j10 = this.f103052a.get();
        int i10 = this.f103055d;
        long j11 = 2 + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            int i11 = ((int) j10) & i10;
            atomicReferenceArray.lazySet(i11 + 1, t11);
            atomicReferenceArray.lazySet(i11, t10);
            v(j11);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f103056e = atomicReferenceArray2;
        int i12 = ((int) j10) & i10;
        atomicReferenceArray2.lazySet(i12 + 1, t11);
        atomicReferenceArray2.lazySet(i12, t10);
        u(atomicReferenceArray, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i12, f103051j);
        v(j11);
        return true;
    }

    @Override // rb.o
    public boolean isEmpty() {
        return this.f103052a.get() == this.f103059h.get();
    }

    @Override // rb.o
    public boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f103056e;
        long j10 = this.f103052a.get();
        int i10 = this.f103055d;
        int i11 = ((int) j10) & i10;
        if (j10 < this.f103054c) {
            w(atomicReferenceArray, t10, j10, i11);
            return true;
        }
        long j11 = ((long) this.f103053b) + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.f103054c = j11 - 1;
            w(atomicReferenceArray, t10, j10, i11);
            return true;
        }
        if (atomicReferenceArray.get(((int) (j10 + 1)) & i10) == null) {
            w(atomicReferenceArray, t10, j10, i11);
            return true;
        }
        q(atomicReferenceArray, j10, i11, t10, i10);
        return true;
    }

    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f103058g;
        long j10 = this.f103059h.get();
        int i10 = this.f103057f;
        T t10 = (T) atomicReferenceArray.get(((int) j10) & i10);
        if (t10 != f103051j) {
            return t10;
        }
        int i11 = i10 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i11);
        atomicReferenceArray.lazySet(i11, null);
        return o(atomicReferenceArray2, j10, i10);
    }

    @Override // rb.n, rb.o
    @g
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f103058g;
        long j10 = this.f103059h.get();
        int i10 = this.f103057f;
        int i11 = ((int) j10) & i10;
        T t10 = (T) atomicReferenceArray.get(i11);
        boolean z10 = t10 == f103051j;
        if (t10 != null && !z10) {
            atomicReferenceArray.lazySet(i11, null);
            s(j10 + 1);
            return t10;
        }
        if (!z10) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        return p(atomicReferenceArray2, j10, i10);
    }

    public int r() {
        long j10 = this.f103059h.get();
        while (true) {
            long j11 = this.f103052a.get();
            long j12 = this.f103059h.get();
            if (j10 == j12) {
                return (int) (j11 - j12);
            }
            j10 = j12;
        }
    }
}