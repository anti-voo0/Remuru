package io.reactivex.internal.queue;

import java.util.concurrent.atomic.AtomicReference;
import pb.g;
import rb.n;

/* JADX INFO: compiled from: MpscLinkedQueue.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> implements n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<C1134a<T>> f103039a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<C1134a<T>> f103040b = new AtomicReference<>();

    /* JADX INFO: renamed from: io.reactivex.internal.queue.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MpscLinkedQueue.java */
    static final class C1134a<E> extends AtomicReference<C1134a<E>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103041b = 2404266111789071508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private E f103042a;

        C1134a() {
        }

        public E a() {
            E e10 = this.f103042a;
            this.f103042a = null;
            return e10;
        }

        public E b() {
            return this.f103042a;
        }

        public C1134a<E> c() {
            return get();
        }

        public void d(C1134a<E> c1134a) {
            lazySet(c1134a);
        }

        public void e(E e10) {
            this.f103042a = e10;
        }

        C1134a(E e10) {
            this.f103042a = e10;
        }
    }

    public a() {
        C1134a<T> c1134a = new C1134a<>();
        g(c1134a);
        h(c1134a);
    }

    C1134a<T> a() {
        return this.f103040b.get();
    }

    C1134a<T> b() {
        return this.f103040b.get();
    }

    @Override // rb.o
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    C1134a<T> d() {
        return this.f103039a.get();
    }

    @Override // rb.o
    public boolean f(T t10, T t11) {
        offer(t10);
        offer(t11);
        return true;
    }

    void g(C1134a<T> c1134a) {
        this.f103040b.lazySet(c1134a);
    }

    C1134a<T> h(C1134a<T> c1134a) {
        return this.f103039a.getAndSet(c1134a);
    }

    @Override // rb.o
    public boolean isEmpty() {
        return b() == d();
    }

    @Override // rb.o
    public boolean offer(T t10) {
        if (t10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C1134a<T> c1134a = new C1134a<>(t10);
        h(c1134a).lazySet(c1134a);
        return true;
    }

    @Override // rb.n, rb.o
    @g
    public T poll() {
        C1134a<T> c1134a;
        C1134a<T> c1134aA = a();
        C1134a<T> c1134a2 = (C1134a) c1134aA.get();
        if (c1134a2 != null) {
            T tA = c1134a2.a();
            g(c1134a2);
            return tA;
        }
        if (c1134aA == d()) {
            return null;
        }
        do {
            c1134a = (C1134a) c1134aA.get();
        } while (c1134a == null);
        T tA2 = c1134a.a();
        g(c1134a);
        return tA2;
    }
}