package com.google.common.collect;

import com.google.common.collect.o7;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: compiled from: TreeTraverser.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@Deprecated
@com.google.common.annotations.a
@com.google.common.annotations.b
public abstract class lb<T> {

    /* JADX INFO: compiled from: TreeTraverser.java */
    class a extends lb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f82892a;

        a(final com.google.common.base.t val$nodeToChildrenFunction) {
            this.f82892a = val$nodeToChildrenFunction;
        }

        @Override // com.google.common.collect.lb
        public Iterable<T> b(T root) {
            return (Iterable) this.f82892a.apply(root);
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    class b extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f82893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ lb f82894c;

        b(final lb this$0, final Object val$root) {
            this.f82893b = val$root;
            this.f82894c = this$0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public mb<T> iterator() {
            return this.f82894c.e(this.f82893b);
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    class c extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f82895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ lb f82896c;

        c(final lb this$0, final Object val$root) {
            this.f82895b = val$root;
            this.f82896c = this$0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public mb<T> iterator() {
            return this.f82896c.c(this.f82895b);
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    class d extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f82897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ lb f82898c;

        d(final lb this$0, final Object val$root) {
            this.f82897b = val$root;
            this.f82898c = this$0;
        }

        @Override // java.lang.Iterable
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public mb<T> iterator() {
            return new e(this.f82897b);
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    private final class e extends mb<T> implements b9<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<T> f82899a;

        e(T root) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f82899a = arrayDeque;
            arrayDeque.add(root);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f82899a.isEmpty();
        }

        @Override // java.util.Iterator, com.google.common.collect.b9
        public T next() {
            T tRemove = this.f82899a.remove();
            n7.a(this.f82899a, lb.this.b(tRemove));
            return tRemove;
        }

        @Override // com.google.common.collect.b9
        public T peek() {
            return this.f82899a.element();
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    private final class f extends com.google.common.collect.c<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayDeque<g<T>> f82901c;

        f(T root) {
            ArrayDeque<g<T>> arrayDeque = new ArrayDeque<>();
            this.f82901c = arrayDeque;
            arrayDeque.addLast(d(root));
        }

        private g<T> d(T t10) {
            return new g<>(t10, lb.this.b(t10).iterator());
        }

        @Override // com.google.common.collect.c
        @tb.a
        protected T a() {
            while (!this.f82901c.isEmpty()) {
                g<T> last = this.f82901c.getLast();
                if (!last.f82904b.hasNext()) {
                    this.f82901c.removeLast();
                    return last.f82903a;
                }
                this.f82901c.addLast(d(last.f82904b.next()));
            }
            b();
            return null;
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    private static final class g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f82903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<T> f82904b;

        g(T root, Iterator<T> childIterator) {
            root.getClass();
            this.f82903a = root;
            childIterator.getClass();
            this.f82904b = childIterator;
        }
    }

    /* JADX INFO: compiled from: TreeTraverser.java */
    private final class h extends mb<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Deque<Iterator<T>> f82905a;

        h(T root) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f82905a = arrayDeque;
            root.getClass();
            arrayDeque.addLast(new o7.p(root));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f82905a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            Iterator<T> last = this.f82905a.getLast();
            T next = last.next();
            next.getClass();
            if (!last.hasNext()) {
                this.f82905a.removeLast();
            }
            Iterator<T> it = lb.this.b(next).iterator();
            if (it.hasNext()) {
                this.f82905a.addLast(it);
            }
            return next;
        }
    }

    @Deprecated
    public static <T> lb<T> g(final com.google.common.base.t<T, ? extends Iterable<T>> nodeToChildrenFunction) {
        nodeToChildrenFunction.getClass();
        return new a(nodeToChildrenFunction);
    }

    @Deprecated
    public final r4<T> a(final T root) {
        root.getClass();
        return new d(this, root);
    }

    public abstract Iterable<T> b(T root);

    mb<T> c(T root) {
        return new f(root);
    }

    @Deprecated
    public final r4<T> d(final T root) {
        root.getClass();
        return new c(this, root);
    }

    mb<T> e(T root) {
        return new h(root);
    }

    @Deprecated
    public final r4<T> f(final T root) {
        root.getClass();
        return new b(this, root);
    }
}