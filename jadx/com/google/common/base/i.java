package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public abstract class i<A, B> implements t<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f81892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient i<B, A> f81893b;

    /* JADX INFO: compiled from: Converter.java */
    class a implements Iterable<B> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f81894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f81895b;

        /* JADX INFO: renamed from: com.google.common.base.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Converter.java */
        class C0852a implements Iterator<B> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<? extends A> f81896a;

            C0852a() {
                this.f81896a = a.this.f81894a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f81896a.hasNext();
            }

            @Override // java.util.Iterator
            public B next() {
                return (B) a.this.f81895b.f(this.f81896a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f81896a.remove();
            }
        }

        a(final i this$0, final Iterable val$fromIterable) {
            this.f81894a = val$fromIterable;
            this.f81895b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new C0852a();
        }
    }

    /* JADX INFO: compiled from: Converter.java */
    private static final class b<A, B, C> extends i<A, C> implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f81898e = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i<A, B> f81899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i<B, C> f81900d;

        b(i<A, B> first, i<B, C> second) {
            this.f81899c = first;
            this.f81900d = second;
        }

        @Override // com.google.common.base.i
        @tb.a
        A d(@tb.a C c10) {
            return (A) this.f81899c.d(this.f81900d.d(c10));
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof b) {
                b bVar = (b) object;
                if (this.f81899c.equals(bVar.f81899c) && this.f81900d.equals(bVar.f81900d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.i
        @tb.a
        C f(@tb.a A a10) {
            return (C) this.f81900d.f(this.f81899c.f(a10));
        }

        @Override // com.google.common.base.i
        protected A h(C c10) {
            throw new AssertionError();
        }

        public int hashCode() {
            return this.f81900d.hashCode() + (this.f81899c.hashCode() * 31);
        }

        @Override // com.google.common.base.i
        protected C i(A a10) {
            throw new AssertionError();
        }

        public String toString() {
            return this.f81899c + ".andThen(" + this.f81900d + ")";
        }
    }

    /* JADX INFO: compiled from: Converter.java */
    private static final class c<A, B> extends i<A, B> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t<? super A, ? extends B> f81901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t<? super B, ? extends A> f81902d;

        /* synthetic */ c(t tVar, t tVar2, a aVar) {
            this(tVar, tVar2);
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof c) {
                c cVar = (c) object;
                if (this.f81901c.equals(cVar.f81901c) && this.f81902d.equals(cVar.f81902d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.i
        protected A h(B b10) {
            return this.f81902d.apply(b10);
        }

        public int hashCode() {
            return this.f81902d.hashCode() + (this.f81901c.hashCode() * 31);
        }

        @Override // com.google.common.base.i
        protected B i(A a10) {
            return this.f81901c.apply(a10);
        }

        public String toString() {
            return "Converter.from(" + this.f81901c + ", " + this.f81902d + ")";
        }

        private c(t<? super A, ? extends B> forwardFunction, t<? super B, ? extends A> backwardFunction) {
            forwardFunction.getClass();
            this.f81901c = forwardFunction;
            backwardFunction.getClass();
            this.f81902d = backwardFunction;
        }
    }

    /* JADX INFO: compiled from: Converter.java */
    private static final class d<T> extends i<T, T> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i<?, ?> f81903c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f81904d = 0;

        private d() {
        }

        private Object o() {
            return f81903c;
        }

        @Override // com.google.common.base.i
        <S> i<T, S> g(i<T, S> otherConverter) {
            j0.F(otherConverter, "otherConverter");
            return otherConverter;
        }

        @Override // com.google.common.base.i
        protected T h(T t10) {
            return t10;
        }

        @Override // com.google.common.base.i
        protected T i(T t10) {
            return t10;
        }

        @Override // com.google.common.base.i
        public i l() {
            return this;
        }

        public d<T> p() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    /* JADX INFO: compiled from: Converter.java */
    private static final class e<A, B> extends i<B, A> implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f81905d = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i<A, B> f81906c;

        e(i<A, B> original) {
            this.f81906c = original;
        }

        @Override // com.google.common.base.i
        @tb.a
        B d(@tb.a A a10) {
            return this.f81906c.f(a10);
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof e) {
                return this.f81906c.equals(((e) object).f81906c);
            }
            return false;
        }

        @Override // com.google.common.base.i
        @tb.a
        A f(@tb.a B b10) {
            return this.f81906c.d(b10);
        }

        @Override // com.google.common.base.i
        protected B h(A a10) {
            throw new AssertionError();
        }

        public int hashCode() {
            return ~this.f81906c.hashCode();
        }

        @Override // com.google.common.base.i
        protected A i(B b10) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.i
        public i<A, B> l() {
            return this.f81906c;
        }

        public String toString() {
            return this.f81906c + ".reverse()";
        }
    }

    protected i() {
        this(true);
    }

    public static <A, B> i<A, B> j(t<? super A, ? extends B> forwardFunction, t<? super B, ? extends A> backwardFunction) {
        return new c(forwardFunction, backwardFunction, null);
    }

    public static <T> i<T, T> k() {
        return (d) d.f81903c;
    }

    @tb.a
    private A m(@tb.a B b10) {
        return h(b10);
    }

    @tb.a
    private B n(@tb.a A a10) {
        return i(a10);
    }

    public final <C> i<A, C> a(i<B, C> secondConverter) {
        return g(secondConverter);
    }

    @Override // com.google.common.base.t
    @y5.l(replacement = "this.convert(a)")
    @Deprecated
    public final B apply(A a10) {
        return f(a10);
    }

    @tb.a
    public final B b(@tb.a A a10) {
        return f(a10);
    }

    public Iterable<B> c(Iterable<? extends A> fromIterable) {
        j0.F(fromIterable, "fromIterable");
        return new a(this, fromIterable);
    }

    @tb.a
    A d(@tb.a B b10) {
        if (!this.f81892a) {
            return h(b10);
        }
        if (b10 == null) {
            return null;
        }
        A aH = h(b10);
        aH.getClass();
        return aH;
    }

    @Override // com.google.common.base.t
    public boolean equals(@tb.a Object object) {
        return super.equals(object);
    }

    @tb.a
    B f(@tb.a A a10) {
        if (!this.f81892a) {
            return i(a10);
        }
        if (a10 == null) {
            return null;
        }
        B bI = i(a10);
        bI.getClass();
        return bI;
    }

    <C> i<A, C> g(i<B, C> secondConverter) {
        secondConverter.getClass();
        return new b(this, secondConverter);
    }

    @y5.g
    protected abstract A h(B b10);

    @y5.g
    protected abstract B i(A a10);

    @y5.b
    public i<B, A> l() {
        i<B, A> iVar = this.f81893b;
        if (iVar != null) {
            return iVar;
        }
        e eVar = new e(this);
        this.f81893b = eVar;
        return eVar;
    }

    i(boolean handleNullAutomatically) {
        this.f81892a = handleNullAutomatically;
    }
}