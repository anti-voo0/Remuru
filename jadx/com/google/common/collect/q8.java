package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.y9;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Multisets.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class q8 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Multisets.java */
    class a<E> extends n<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p8 f83199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p8 f83200d;

        /* JADX INFO: renamed from: com.google.common.collect.q8$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Multisets.java */
        class C0881a extends com.google.common.collect.c<p8.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83201c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Iterator f83202d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f83203e;

            C0881a(final a this$0, final Iterator val$iterator1, final Iterator val$iterator2) {
                this.f83201c = val$iterator1;
                this.f83202d = val$iterator2;
                this.f83203e = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public p8.a<E> a() {
                if (this.f83201c.hasNext()) {
                    p8.a aVar = (p8.a) this.f83201c.next();
                    Object objA = aVar.a();
                    return new k(objA, Math.max(aVar.getCount(), this.f83203e.f83200d.o4(objA)));
                }
                while (this.f83202d.hasNext()) {
                    p8.a aVar2 = (p8.a) this.f83202d.next();
                    Object objA2 = aVar2.a();
                    if (!this.f83203e.f83199c.contains(objA2)) {
                        return new k(objA2, aVar2.getCount());
                    }
                }
                b();
                return null;
            }
        }

        a(final p8 val$multiset1, final p8 val$multiset2) {
            this.f83199c = val$multiset1;
            this.f83200d = val$multiset2;
        }

        @Override // com.google.common.collect.i
        Set<E> b() {
            return y9.O(this.f83199c.d(), this.f83200d.d());
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public boolean contains(@tb.a Object element) {
            return this.f83199c.contains(element) || this.f83200d.contains(element);
        }

        @Override // com.google.common.collect.i
        Iterator<E> f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<E>> i() {
            return new C0881a(this, this.f83199c.entrySet().iterator(), this.f83200d.entrySet().iterator());
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f83199c.isEmpty() && this.f83200d.isEmpty();
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            return Math.max(this.f83199c.o4(element), this.f83200d.o4(element));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Multisets.java */
    class b<E> extends n<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p8 f83204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p8 f83205d;

        /* JADX INFO: compiled from: Multisets.java */
        class a extends com.google.common.collect.c<p8.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83206c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ b f83207d;

            a(final b this$0, final Iterator val$iterator1) {
                this.f83206c = val$iterator1;
                this.f83207d = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public p8.a<E> a() {
                while (this.f83206c.hasNext()) {
                    p8.a aVar = (p8.a) this.f83206c.next();
                    Object objA = aVar.a();
                    int iMin = Math.min(aVar.getCount(), this.f83207d.f83205d.o4(objA));
                    if (iMin > 0) {
                        return new k(objA, iMin);
                    }
                }
                b();
                return null;
            }
        }

        b(final p8 val$multiset1, final p8 val$multiset2) {
            this.f83204c = val$multiset1;
            this.f83205d = val$multiset2;
        }

        @Override // com.google.common.collect.i
        Set<E> b() {
            return y9.n(this.f83204c.d(), this.f83205d.d());
        }

        @Override // com.google.common.collect.i
        Iterator<E> f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<E>> i() {
            return new a(this, this.f83204c.entrySet().iterator());
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            int iO4 = this.f83204c.o4(element);
            if (iO4 == 0) {
                return 0;
            }
            return Math.min(iO4, this.f83205d.o4(element));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Multisets.java */
    class c<E> extends n<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p8 f83208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p8 f83209d;

        /* JADX INFO: compiled from: Multisets.java */
        class a extends com.google.common.collect.c<p8.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83210c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Iterator f83211d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f83212e;

            a(final c this$0, final Iterator val$iterator1, final Iterator val$iterator2) {
                this.f83210c = val$iterator1;
                this.f83211d = val$iterator2;
                this.f83212e = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public p8.a<E> a() {
                if (this.f83210c.hasNext()) {
                    p8.a aVar = (p8.a) this.f83210c.next();
                    Object objA = aVar.a();
                    return new k(objA, this.f83212e.f83209d.o4(objA) + aVar.getCount());
                }
                while (this.f83211d.hasNext()) {
                    p8.a aVar2 = (p8.a) this.f83211d.next();
                    Object objA2 = aVar2.a();
                    if (!this.f83212e.f83208c.contains(objA2)) {
                        return new k(objA2, aVar2.getCount());
                    }
                }
                b();
                return null;
            }
        }

        c(final p8 val$multiset1, final p8 val$multiset2) {
            this.f83208c = val$multiset1;
            this.f83209d = val$multiset2;
        }

        @Override // com.google.common.collect.i
        Set<E> b() {
            return y9.O(this.f83208c.d(), this.f83209d.d());
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public boolean contains(@tb.a Object element) {
            return this.f83208c.contains(element) || this.f83209d.contains(element);
        }

        @Override // com.google.common.collect.i
        Iterator<E> f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<E>> i() {
            return new a(this, this.f83208c.entrySet().iterator(), this.f83209d.entrySet().iterator());
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f83208c.isEmpty() && this.f83209d.isEmpty();
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            return this.f83209d.o4(element) + this.f83208c.o4(element);
        }

        @Override // com.google.common.collect.q8.n, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public int size() {
            return com.google.common.math.f.t(this.f83208c.size(), this.f83209d.size());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Multisets.java */
    class d<E> extends n<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p8 f83213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p8 f83214d;

        /* JADX INFO: compiled from: Multisets.java */
        class a extends com.google.common.collect.c<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83215c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d f83216d;

            a(final d this$0, final Iterator val$iterator1) {
                this.f83215c = val$iterator1;
                this.f83216d = this$0;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.c
            @tb.a
            protected E a() {
                while (this.f83215c.hasNext()) {
                    p8.a aVar = (p8.a) this.f83215c.next();
                    E e10 = (E) aVar.a();
                    if (aVar.getCount() > this.f83216d.f83214d.o4(e10)) {
                        return e10;
                    }
                }
                b();
                return null;
            }
        }

        /* JADX INFO: compiled from: Multisets.java */
        class b extends com.google.common.collect.c<p8.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f83217c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d f83218d;

            b(final d this$0, final Iterator val$iterator1) {
                this.f83217c = val$iterator1;
                this.f83218d = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public p8.a<E> a() {
                while (this.f83217c.hasNext()) {
                    p8.a aVar = (p8.a) this.f83217c.next();
                    Object objA = aVar.a();
                    int count = aVar.getCount() - this.f83218d.f83214d.o4(objA);
                    if (count > 0) {
                        return new k(objA, count);
                    }
                }
                b();
                return null;
            }
        }

        d(final p8 val$multiset1, final p8 val$multiset2) {
            this.f83213c = val$multiset1;
            this.f83214d = val$multiset2;
        }

        @Override // com.google.common.collect.q8.n, com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.q8.n, com.google.common.collect.i
        int e() {
            return o7.Y(i());
        }

        @Override // com.google.common.collect.i
        Iterator<E> f() {
            return new a(this, this.f83213c.entrySet().iterator());
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<E>> i() {
            return new b(this, this.f83213c.entrySet().iterator());
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            int iO4 = this.f83213c.o4(element);
            if (iO4 == 0) {
                return 0;
            }
            return Math.max(0, iO4 - this.f83214d.o4(element));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Multisets.java */
    class e<E> extends db<p8.a<E>, E> {
        e(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.db
        @a9
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(p8.a<E> entry) {
            return entry.a();
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static abstract class f<E> implements p8.a<E> {
        f() {
        }

        @Override // com.google.common.collect.p8.a
        public boolean equals(@tb.a Object object) {
            if (object instanceof p8.a) {
                p8.a aVar = (p8.a) object;
                if (getCount() == aVar.getCount() && com.google.common.base.d0.a(a(), aVar.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.p8.a
        public int hashCode() {
            E eA = a();
            return (eA == null ? 0 : eA.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.p8.a
        public String toString() {
            String strValueOf = String.valueOf(a());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    private static final class g implements Comparator<p8.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Comparator<p8.a<?>> f83219a = new g();

        private g() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(p8.a<?> entry1, p8.a<?> entry2) {
            return entry2.getCount() - entry1.getCount();
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static abstract class h<E> extends y9.k<E> {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return i().contains(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c10) {
            return i().containsAll(c10);
        }

        abstract p8<E> i();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return i().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract Iterator<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            return i().P3(o10, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i().entrySet().size();
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static abstract class i<E> extends y9.k<p8.a<E>> {
        i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (!(o10 instanceof p8.a)) {
                return false;
            }
            p8.a aVar = (p8.a) o10;
            return aVar.getCount() > 0 && i().o4(aVar.a()) == aVar.getCount();
        }

        abstract p8<E> i();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object obj) {
            if (obj instanceof p8.a) {
                p8.a aVar = (p8.a) obj;
                Object objA = aVar.a();
                int count = aVar.getCount();
                if (count != 0) {
                    return i().U1(objA, count, 0);
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    private static final class j<E> extends n<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p8<E> f83220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.k0<? super E> f83221d;

        /* JADX INFO: compiled from: Multisets.java */
        class a implements com.google.common.base.k0<p8.a<E>> {
            a() {
            }

            @Override // com.google.common.base.k0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean apply(p8.a<E> entry) {
                return j.this.f83221d.apply(entry.a());
            }
        }

        j(p8<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
            unfiltered.getClass();
            this.f83220c = unfiltered;
            predicate.getClass();
            this.f83221d = predicate;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.p8
        public int F1(@a9 E element, int occurrences) {
            com.google.common.base.j0.y(this.f83221d.apply(element), "Element %s does not match predicate %s", element, this.f83221d);
            return this.f83220c.F1(element, occurrences);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.p8
        public int P3(@tb.a Object element, int occurrences) {
            a3.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return o4(element);
            }
            if (contains(element)) {
                return this.f83220c.P3(element, occurrences);
            }
            return 0;
        }

        @Override // com.google.common.collect.i
        Set<E> b() {
            return y9.i(this.f83220c.d(), this.f83221d);
        }

        @Override // com.google.common.collect.i
        Set<p8.a<E>> c() {
            return y9.i(this.f83220c.entrySet(), new a());
        }

        @Override // com.google.common.collect.i
        Iterator<E> f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<E>> i() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.q8.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public mb<E> iterator() {
            return o7.w(this.f83220c.iterator(), this.f83221d);
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            int iO4 = this.f83220c.o4(element);
            if (iO4 <= 0 || !this.f83221d.apply(element)) {
                return 0;
            }
            return iO4;
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static class k<E> extends f<E> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83223c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final E f83224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f83225b;

        k(@a9 E element, int count) {
            this.f83224a = element;
            this.f83225b = count;
            a3.b(count, "count");
        }

        @Override // com.google.common.collect.p8.a
        @a9
        public final E a() {
            return this.f83224a;
        }

        @tb.a
        public k<E> b() {
            return null;
        }

        @Override // com.google.common.collect.p8.a
        public final int getCount() {
            return this.f83225b;
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static final class l<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p8<E> f83226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<p8.a<E>> f83227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private p8.a<E> f83228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f83229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f83230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f83231f;

        l(p8<E> multiset, Iterator<p8.a<E>> entryIterator) {
            this.f83226a = multiset;
            this.f83227b = entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83229d > 0 || this.f83227b.hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f83229d == 0) {
                p8.a<E> next = this.f83227b.next();
                this.f83228c = next;
                int count = next.getCount();
                this.f83229d = count;
                this.f83230e = count;
            }
            this.f83229d--;
            this.f83231f = true;
            p8.a<E> aVar = this.f83228c;
            Objects.requireNonNull(aVar);
            return aVar.a();
        }

        @Override // java.util.Iterator
        public void remove() {
            a3.e(this.f83231f);
            if (this.f83230e == 1) {
                this.f83227b.remove();
            } else {
                p8<E> p8Var = this.f83226a;
                p8.a<E> aVar = this.f83228c;
                Objects.requireNonNull(aVar);
                p8Var.remove(aVar.a());
            }
            this.f83230e--;
            this.f83231f = false;
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    static class m<E> extends i5<E> implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f83232d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p8<? extends E> f83233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Set<E> f83234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Set<p8.a<E>> f83235c;

        m(p8<? extends E> delegate) {
            this.f83233a = delegate;
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public int F1(@a9 E element, int occurrences) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public int P2(@a9 E element, int count) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public int P3(@tb.a Object element, int occurrences) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public boolean U1(@a9 E element, int oldCount, int newCount) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 E element) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends E> elementsToAdd) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.i5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5, reason: merged with bridge method [inline-methods] */
        public p8<E> P4() {
            return this.f83233a;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public Set<E> d() {
            Set<E> set = this.f83234b;
            if (set != null) {
                return set;
            }
            Set<E> setK5 = k5();
            this.f83234b = setK5;
            return setK5;
        }

        @Override // com.google.common.collect.i5, com.google.common.collect.p8
        public Set<p8.a<E>> entrySet() {
            Set<p8.a<E>> set = this.f83235c;
            if (set != null) {
                return set;
            }
            Set<p8.a<E>> setUnmodifiableSet = Collections.unmodifiableSet(this.f83233a.entrySet());
            this.f83235c = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return o7.e0(this.f83233a.iterator());
        }

        Set<E> k5() {
            return Collections.unmodifiableSet(this.f83233a.d());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object element) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> elementsToRemove) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> elementsToRetain) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Multisets.java */
    private static abstract class n<E> extends com.google.common.collect.i<E> {
        private n() {
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            d().clear();
        }

        @Override // com.google.common.collect.i
        int e() {
            return d().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
        public Iterator<E> iterator() {
            return q8.n(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public int size() {
            return q8.o(this);
        }

        n(a aVar) {
        }
    }

    private q8() {
    }

    @Deprecated
    public static <E> p8<E> A(s6<E> multiset) {
        multiset.getClass();
        return multiset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> p8<E> B(p8<? extends E> multiset) {
        if ((multiset instanceof m) || (multiset instanceof s6)) {
            return multiset;
        }
        multiset.getClass();
        return new m(multiset);
    }

    public static <E> fa<E> C(fa<E> sortedMultiset) {
        sortedMultiset.getClass();
        return new ob((p8) sortedMultiset);
    }

    private static <E> boolean a(p8<E> self, com.google.common.collect.f<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        elements.j(self);
        return true;
    }

    private static <E> boolean b(p8<E> self, p8<? extends E> elements) {
        if (elements instanceof com.google.common.collect.f) {
            return a(self, (com.google.common.collect.f) elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        for (p8.a<? extends E> aVar : elements.entrySet()) {
            self.F1(aVar.a(), aVar.getCount());
        }
        return true;
    }

    static <E> boolean c(p8<E> self, Collection<? extends E> elements) {
        self.getClass();
        elements.getClass();
        if (elements instanceof p8) {
            return b(self, (p8) elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        return o7.a(self, elements.iterator());
    }

    static <T> p8<T> d(Iterable<T> iterable) {
        return (p8) iterable;
    }

    @y5.a
    public static boolean e(p8<?> superMultiset, p8<?> subMultiset) {
        superMultiset.getClass();
        subMultiset.getClass();
        for (p8.a<?> aVar : subMultiset.entrySet()) {
            if (superMultiset.o4(aVar.a()) < aVar.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static <E> s6<E> f(p8<E> multiset) {
        p8.a[] aVarArr = (p8.a[]) multiset.entrySet().toArray(new p8.a[0]);
        Arrays.sort(aVarArr, g.f83219a);
        return s6.t(Arrays.asList(aVarArr));
    }

    public static <E> p8<E> g(final p8<E> multiset1, final p8<?> multiset2) {
        multiset1.getClass();
        multiset2.getClass();
        return new d(multiset1, multiset2);
    }

    static <E> Iterator<E> h(Iterator<p8.a<E>> entryIterator) {
        return new e(entryIterator);
    }

    static boolean i(p8<?> multiset, @tb.a Object object) {
        if (object == multiset) {
            return true;
        }
        if (!(object instanceof p8)) {
            return false;
        }
        p8 p8Var = (p8) object;
        if (multiset.size() != p8Var.size() || multiset.entrySet().size() != p8Var.entrySet().size()) {
            return false;
        }
        for (p8.a aVar : p8Var.entrySet()) {
            if (multiset.o4(aVar.a()) != aVar.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static <E> p8<E> j(p8<E> unfiltered, com.google.common.base.k0<? super E> predicate) {
        if (!(unfiltered instanceof j)) {
            return new j(unfiltered, predicate);
        }
        j jVar = (j) unfiltered;
        return new j(jVar.f83220c, com.google.common.base.l0.d(jVar.f83221d, predicate));
    }

    public static <E> p8.a<E> k(@a9 E e10, int n10) {
        return new k(e10, n10);
    }

    static int l(Iterable<?> elements) {
        if (elements instanceof p8) {
            return ((p8) elements).d().size();
        }
        return 11;
    }

    public static <E> p8<E> m(final p8<E> multiset1, final p8<?> multiset2) {
        multiset1.getClass();
        multiset2.getClass();
        return new b(multiset1, multiset2);
    }

    static <E> Iterator<E> n(p8<E> multiset) {
        return new l(multiset, multiset.entrySet().iterator());
    }

    static int o(p8<?> multiset) {
        Iterator<p8.a<?>> it = multiset.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) it.next().getCount();
        }
        return com.google.common.primitives.l.A(count);
    }

    static boolean p(p8<?> self, Collection<?> elementsToRemove) {
        if (elementsToRemove instanceof p8) {
            elementsToRemove = ((p8) elementsToRemove).d();
        }
        return self.d().removeAll(elementsToRemove);
    }

    @y5.a
    public static boolean q(p8<?> multisetToModify, p8<?> occurrencesToRemove) {
        multisetToModify.getClass();
        occurrencesToRemove.getClass();
        Iterator<p8.a<?>> it = multisetToModify.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            p8.a<?> next = it.next();
            int iO4 = occurrencesToRemove.o4(next.a());
            if (iO4 >= next.getCount()) {
                it.remove();
            } else if (iO4 > 0) {
                multisetToModify.P3(next.a(), iO4);
            }
            z10 = true;
        }
        return z10;
    }

    @y5.a
    public static boolean r(p8<?> multisetToModify, Iterable<?> occurrencesToRemove) {
        if (occurrencesToRemove instanceof p8) {
            return q(multisetToModify, (p8) occurrencesToRemove);
        }
        multisetToModify.getClass();
        occurrencesToRemove.getClass();
        Iterator<?> it = occurrencesToRemove.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= multisetToModify.remove(it.next());
        }
        return zRemove;
    }

    static boolean s(p8<?> self, Collection<?> elementsToRetain) {
        elementsToRetain.getClass();
        if (elementsToRetain instanceof p8) {
            elementsToRetain = ((p8) elementsToRetain).d();
        }
        return self.d().retainAll(elementsToRetain);
    }

    @y5.a
    public static boolean t(p8<?> multisetToModify, p8<?> multisetToRetain) {
        return u(multisetToModify, multisetToRetain);
    }

    private static <E> boolean u(p8<E> multisetToModify, p8<?> occurrencesToRetain) {
        multisetToModify.getClass();
        occurrencesToRetain.getClass();
        Iterator<p8.a<E>> it = multisetToModify.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            p8.a<E> next = it.next();
            int iO4 = occurrencesToRetain.o4(next.a());
            if (iO4 == 0) {
                it.remove();
            } else if (iO4 < next.getCount()) {
                multisetToModify.P2(next.a(), iO4);
            }
            z10 = true;
        }
        return z10;
    }

    static <E> int v(p8<E> self, @a9 E element, int count) {
        a3.b(count, "count");
        int iO4 = self.o4(element);
        int i10 = count - iO4;
        if (i10 > 0) {
            self.F1(element, i10);
            return iO4;
        }
        if (i10 < 0) {
            self.P3(element, -i10);
        }
        return iO4;
    }

    static <E> boolean w(p8<E> self, @a9 E element, int oldCount, int newCount) {
        a3.b(oldCount, "oldCount");
        a3.b(newCount, "newCount");
        if (self.o4(element) != oldCount) {
            return false;
        }
        self.P2(element, newCount);
        return true;
    }

    public static <E> p8<E> x(final p8<? extends E> multiset1, final p8<? extends E> multiset2) {
        multiset1.getClass();
        multiset2.getClass();
        return new c(multiset1, multiset2);
    }

    @c6
    public static <T, E, M extends p8<E>> Collector<T, ?, M> y(Function<? super T, E> elementFunction, ToIntFunction<? super T> countFunction, Supplier<M> multisetSupplier) {
        return y2.Y(elementFunction, countFunction, multisetSupplier);
    }

    public static <E> p8<E> z(final p8<? extends E> multiset1, final p8<? extends E> multiset2) {
        multiset1.getClass();
        multiset2.getClass();
        return new a(multiset1, multiset2);
    }
}