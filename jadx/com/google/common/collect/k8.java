package com.google.common.collect;

import com.google.common.collect.m8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: MultimapBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class k8<K0, V0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f82781a = 8;

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class a extends k<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f82782b;

        a(final int val$expectedKeys) {
            this.f82782b = val$expectedKeys;
        }

        @Override // com.google.common.collect.k8.k
        <K, V> Map<K, Collection<V>> c() {
            return c3.x(this.f82782b);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class b extends k<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f82783b;

        b(final int val$expectedKeys) {
            this.f82783b = val$expectedKeys;
        }

        @Override // com.google.common.collect.k8.k
        <K, V> Map<K, Collection<V>> c() {
            return f3.i0(this.f82783b);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class c extends k<K0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f82784b;

        c(final Comparator val$comparator) {
            this.f82784b = val$comparator;
        }

        @Override // com.google.common.collect.k8.k
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f82784b);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    class d extends k<K0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f82785b;

        d(final Class val$keyClass) {
            this.f82785b = val$keyClass;
        }

        @Override // com.google.common.collect.k8.k
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new EnumMap(this.f82785b);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class e<V> implements com.google.common.base.s0<List<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82786a;

        e(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            this.f82786a = expectedValuesPerKey;
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f82786a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class f<V extends Enum<V>> implements com.google.common.base.s0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<V> f82787a;

        f(Class<V> clazz) {
            clazz.getClass();
            this.f82787a = clazz;
        }

        public Set<V> c() {
            return EnumSet.noneOf(this.f82787a);
        }

        @Override // com.google.common.base.s0
        public Object get() {
            return EnumSet.noneOf(this.f82787a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class g<V> implements com.google.common.base.s0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82788a;

        g(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            this.f82788a = expectedValuesPerKey;
        }

        public Set<V> c() {
            return d3.o(this.f82788a);
        }

        @Override // com.google.common.base.s0
        public Object get() {
            return d3.o(this.f82788a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class h<V> implements com.google.common.base.s0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f82789a;

        h(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            this.f82789a = expectedValuesPerKey;
        }

        public Set<V> c() {
            return g3.l0(this.f82789a);
        }

        @Override // com.google.common.base.s0
        public Object get() {
            return g3.l0(this.f82789a);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private enum i implements com.google.common.base.s0<List<?>> {
        INSTANCE;

        private static /* synthetic */ i[] c() {
            return new i[]{INSTANCE};
        }

        public static <V> com.google.common.base.s0<List<V>> e() {
            return INSTANCE;
        }

        public List<?> d() {
            return new LinkedList();
        }

        @Override // com.google.common.base.s0
        public List<?> get() {
            return new LinkedList();
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class j<K0, V0> extends k8<K0, V0> {
        j() {
        }

        @Override // com.google.common.collect.k8
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public abstract <K extends K0, V extends V0> v7<K, V> a();

        @Override // com.google.common.collect.k8
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public <K extends K0, V extends V0> v7<K, V> b(j8<? extends K, ? extends V> multimap) {
            return (v7) super.b(multimap);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class k<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f82790a = 2;

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class a extends j<K0, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f82791b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f82792c;

            a(final k this$0, final int val$expectedValuesPerKey) {
                this.f82791b = val$expectedValuesPerKey;
                this.f82792c = this$0;
            }

            @Override // com.google.common.collect.k8.j, com.google.common.collect.k8
            /* JADX INFO: renamed from: j */
            public <K extends K0, V> v7<K, V> a() {
                Map<K, Collection<V>> mapC = this.f82792c.c();
                e eVar = new e(this.f82791b);
                m8.b bVar = new m8.b(mapC);
                bVar.f82947j = eVar;
                return bVar;
            }
        }

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class b extends j<K0, Object> {
            b() {
            }

            @Override // com.google.common.collect.k8.j, com.google.common.collect.k8
            /* JADX INFO: renamed from: j */
            public <K extends K0, V> v7<K, V> a() {
                Map<K, Collection<V>> mapC = k.this.c();
                i iVar = i.INSTANCE;
                m8.b bVar = new m8.b(mapC);
                iVar.getClass();
                bVar.f82947j = iVar;
                return bVar;
            }
        }

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class c extends l<K0, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f82794b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f82795c;

            c(final k this$0, final int val$expectedValuesPerKey) {
                this.f82794b = val$expectedValuesPerKey;
                this.f82795c = this$0;
            }

            @Override // com.google.common.collect.k8.l, com.google.common.collect.k8
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public <K extends K0, V> x9<K, V> a() {
                Map<K, Collection<V>> mapC = this.f82795c.c();
                g gVar = new g(this.f82794b);
                m8.d dVar = new m8.d(mapC);
                dVar.f82951j = gVar;
                return dVar;
            }
        }

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class d extends l<K0, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f82796b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f82797c;

            d(final k this$0, final int val$expectedValuesPerKey) {
                this.f82796b = val$expectedValuesPerKey;
                this.f82797c = this$0;
            }

            @Override // com.google.common.collect.k8.l, com.google.common.collect.k8
            /* JADX INFO: renamed from: j */
            public <K extends K0, V> x9<K, V> a() {
                Map<K, Collection<V>> mapC = this.f82797c.c();
                h hVar = new h(this.f82796b);
                m8.d dVar = new m8.d(mapC);
                dVar.f82951j = hVar;
                return dVar;
            }
        }

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class e extends m<K0, V0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Comparator f82798b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f82799c;

            e(final k this$0, final Comparator val$comparator) {
                this.f82798b = val$comparator;
                this.f82799c = this$0;
            }

            @Override // com.google.common.collect.k8.m, com.google.common.collect.k8.l
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public <K extends K0, V extends V0> ia<K, V> a() {
                return new m8.e(this.f82799c.c(), new n(this.f82798b));
            }
        }

        /* JADX INFO: compiled from: MultimapBuilder.java */
        class f extends l<K0, V0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Class f82800b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k f82801c;

            f(final k this$0, final Class val$valueClass) {
                this.f82800b = val$valueClass;
                this.f82801c = this$0;
            }

            @Override // com.google.common.collect.k8.l, com.google.common.collect.k8
            /* JADX INFO: renamed from: j */
            public <K extends K0, V extends V0> x9<K, V> a() {
                f fVar = new f(this.f82800b);
                m8.d dVar = new m8.d(this.f82801c.c());
                dVar.f82951j = fVar;
                return dVar;
            }
        }

        k() {
        }

        public j<K0, Object> a() {
            return b(2);
        }

        public j<K0, Object> b(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new a(this, expectedValuesPerKey);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();

        public <V0 extends Enum<V0>> l<K0, V0> d(Class<V0> valueClass) {
            com.google.common.base.j0.F(valueClass, "valueClass");
            return new f(this, valueClass);
        }

        public l<K0, Object> e() {
            return f(2);
        }

        public l<K0, Object> f(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new c(this, expectedValuesPerKey);
        }

        public l<K0, Object> g() {
            return h(2);
        }

        public l<K0, Object> h(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new d(this, expectedValuesPerKey);
        }

        public j<K0, Object> i() {
            return new b();
        }

        public m<K0, Comparable> j() {
            return k(s8.f83305e);
        }

        public <V0> m<K0, V0> k(Comparator<V0> comparator) {
            com.google.common.base.j0.F(comparator, "comparator");
            return new e(this, comparator);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class l<K0, V0> extends k8<K0, V0> {
        l() {
        }

        @Override // com.google.common.collect.k8
        /* JADX INFO: renamed from: j */
        public abstract <K extends K0, V extends V0> x9<K, V> a();

        @Override // com.google.common.collect.k8
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public <K extends K0, V extends V0> x9<K, V> b(j8<? extends K, ? extends V> multimap) {
            return (x9) super.b(multimap);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    public static abstract class m<K0, V0> extends l<K0, V0> {
        m() {
        }

        @Override // com.google.common.collect.k8.l
        /* JADX INFO: renamed from: l */
        public abstract <K extends K0, V extends V0> ia<K, V> a();

        @Override // com.google.common.collect.k8.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public <K extends K0, V extends V0> ia<K, V> b(j8<? extends K, ? extends V> multimap) {
            return (ia) super.b(multimap);
        }
    }

    /* JADX INFO: compiled from: MultimapBuilder.java */
    private static final class n<V> implements com.google.common.base.s0<SortedSet<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparator<? super V> f82802a;

        n(Comparator<? super V> comparator) {
            comparator.getClass();
            this.f82802a = comparator;
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedSet<V> get() {
            return new TreeSet(this.f82802a);
        }
    }

    private k8() {
    }

    public static <K0 extends Enum<K0>> k<K0> c(Class<K0> keyClass) {
        keyClass.getClass();
        return new d(keyClass);
    }

    public static k<Object> d() {
        return e(8);
    }

    public static k<Object> e(int expectedKeys) {
        a3.b(expectedKeys, "expectedKeys");
        return new a(expectedKeys);
    }

    public static k<Object> f() {
        return g(8);
    }

    public static k<Object> g(int expectedKeys) {
        a3.b(expectedKeys, "expectedKeys");
        return new b(expectedKeys);
    }

    public static k<Comparable> h() {
        return i(s8.f83305e);
    }

    public static <K0> k<K0> i(Comparator<K0> comparator) {
        comparator.getClass();
        return new c(comparator);
    }

    public abstract <K extends K0, V extends V0> j8<K, V> a();

    public <K extends K0, V extends V0> j8<K, V> b(j8<? extends K, ? extends V> multimap) {
        j8<K, V> j8VarA = a();
        j8VarA.S0(multimap);
        return j8VarA;
    }

    k8(a aVar) {
    }
}