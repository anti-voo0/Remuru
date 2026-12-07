package com.google.common.collect;

import com.google.common.collect.b7;
import com.google.common.collect.e6;
import com.google.common.collect.i7;
import com.google.common.collect.k8;
import com.google.common.collect.l6;
import com.google.common.collect.m6;
import com.google.common.collect.w6;
import com.google.common.collect.y2;
import com.google.common.collect.z6;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: CollectCollectors.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@c6
@com.google.common.annotations.b
final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collector<Object, ?, k6<Object>> f83565a = Collector.of(new j0(), new n0(), new o0(), new p0(), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Collector<Object, ?, y6<Object>> f83566b = Collector.of(new q0(), new r0(), new s0(), new t0(), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.common.annotations.c
    private static final Collector<e9<Comparable<?>>, ?, x6<Comparable<?>>> f83567c = Collector.of(new u0(), new v0(), new k0(), new l0(), new Collector.Characteristics[0]);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CollectCollectors.java */
    @c6
    static class b<K extends Enum<K>, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BinaryOperator<V> f83568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        private EnumMap<K, V> f83569b = null;

        b(BinaryOperator<V> mergeFunction) {
            this.f83568a = mergeFunction;
        }

        b<K, V> a(b<K, V> other) {
            if (this.f83569b == null) {
                return other;
            }
            EnumMap<K, V> enumMap = other.f83569b;
            if (enumMap == null) {
                return this;
            }
            enumMap.forEach(new BiConsumer() { // from class: com.google.common.collect.z2
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f83652a.b((Enum) obj, obj2);
                }
            });
            return this;
        }

        void b(K key, V value) {
            EnumMap<K, V> enumMap = this.f83569b;
            if (enumMap == null) {
                this.f83569b = new EnumMap<>(Collections.singletonMap(key, value));
            } else {
                enumMap.merge(key, value, this.f83568a);
            }
        }

        m6<K, V> c() {
            EnumMap<K, V> enumMap = this.f83569b;
            return enumMap == null ? (m6<K, V>) m9.f82982o : i6.J(enumMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CollectCollectors.java */
    @c6
    static final class c<E extends Enum<E>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Collector<Enum<?>, ?, y6<? extends Enum<?>>> f83570b = y2.K();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private EnumSet<E> f83571a;

        private c() {
        }

        void a(E e10) {
            EnumSet<E> enumSet = this.f83571a;
            if (enumSet == null) {
                this.f83571a = EnumSet.of((Enum) e10);
            } else {
                enumSet.add(e10);
            }
        }

        c<E> b(c<E> other) {
            EnumSet<E> enumSet = this.f83571a;
            if (enumSet == null) {
                return other;
            }
            EnumSet<E> enumSet2 = other.f83571a;
            if (enumSet2 == null) {
                return this;
            }
            enumSet.addAll(enumSet2);
            return this;
        }

        y6<E> c() {
            EnumSet<E> enumSet = this.f83571a;
            if (enumSet == null) {
                return y6.J();
            }
            y6<E> y6VarA0 = j6.a0(enumSet);
            this.f83571a = null;
            return y6VarA0;
        }
    }

    private y2() {
    }

    public static /* synthetic */ b A(BinaryOperator binaryOperator) {
        return new b(binaryOperator);
    }

    public static /* synthetic */ j8 B(j8 j8Var, j8 j8Var2) {
        j8Var.S0(j8Var2);
        return j8Var;
    }

    static <T, K, V> Collector<T, ?, l6<K, V>> D(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        keyFunction.getClass();
        valuesFunction.getClass();
        Function function = new Function() { // from class: com.google.common.collect.z0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y2.j(keyFunction, obj);
            }
        };
        Function function2 = new Function() { // from class: com.google.common.collect.a1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) valuesFunction.apply(obj)).peek(new o1());
            }
        };
        final k8.j<Object, Object> jVarB = k8.g(8).b(2);
        return Collectors.collectingAndThen(F(function, function2, new Supplier() { // from class: com.google.common.collect.b1
            @Override // java.util.function.Supplier
            public final Object get() {
                return jVarB.a();
            }
        }), new c1());
    }

    static <T, K, V> Collector<T, ?, z6<K, V>> E(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        keyFunction.getClass();
        valuesFunction.getClass();
        Function function = new Function() { // from class: com.google.common.collect.h1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y2.e(keyFunction, obj);
            }
        };
        Function function2 = new Function() { // from class: com.google.common.collect.j1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) valuesFunction.apply(obj)).peek(new o1());
            }
        };
        final k8.l<Object, Object> lVarH = k8.g(8).h(2);
        return Collectors.collectingAndThen(F(function, function2, new Supplier() { // from class: com.google.common.collect.k1
            @Override // java.util.function.Supplier
            public final Object get() {
                return lVarH.a();
            }
        }), new l1());
    }

    static <T, K, V, M extends j8<K, V>> Collector<T, ?, M> F(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends Stream<? extends V>> valueFunction, Supplier<M> multimapSupplier) {
        keyFunction.getClass();
        valueFunction.getClass();
        multimapSupplier.getClass();
        return Collector.of(multimapSupplier, new BiConsumer() { // from class: com.google.common.collect.w0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y2.t(keyFunction, valueFunction, (j8) obj, obj2);
            }
        }, new y0(), new Collector.Characteristics[0]);
    }

    static <T, K, V> Collector<T, ?, e6<K, V>> G(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        return Collector.of(new x2(), new BiConsumer() { // from class: com.google.common.collect.c0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((e6.a) obj).s(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new d0(), new e0(), new Collector.Characteristics[0]);
    }

    static <T, K extends Enum<K>, V> Collector<T, ?, m6<K, V>> H(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        return Collector.of(new p1(), new BiConsumer() { // from class: com.google.common.collect.q1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y2.n(keyFunction, valueFunction, (y2.b) obj, obj2);
            }
        }, new r1(), new s1(), Collector.Characteristics.UNORDERED);
    }

    static <T, K extends Enum<K>, V> Collector<T, ?, m6<K, V>> I(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        mergeFunction.getClass();
        return Collector.of(new Supplier() { // from class: com.google.common.collect.r2
            @Override // java.util.function.Supplier
            public final Object get() {
                return y2.A(mergeFunction);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.s2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y2.z(keyFunction, valueFunction, (y2.b) obj, obj2);
            }
        }, new r1(), new s1(), new Collector.Characteristics[0]);
    }

    static <E extends Enum<E>> Collector<E, ?, y6<E>> J() {
        return (Collector<E, ?, y6<E>>) c.f83570b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E extends Enum<E>> Collector<E, c<E>, y6<E>> K() {
        return Collector.of(new f0(), new g0(), new h0(), new i0(), Collector.Characteristics.UNORDERED);
    }

    static <E> Collector<E, ?, k6<E>> L() {
        return (Collector<E, ?, k6<E>>) f83565a;
    }

    static <T, K, V> Collector<T, ?, l6<K, V>> M(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        com.google.common.base.j0.F(keyFunction, "keyFunction");
        com.google.common.base.j0.F(valueFunction, "valueFunction");
        return Collector.of(new c2(), new BiConsumer() { // from class: com.google.common.collect.d2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((l6.a) obj).t(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new f2(), new g2(), new Collector.Characteristics[0]);
    }

    static <T, K, V> Collector<T, ?, m6<K, V>> N(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        return Collector.of(new u1(), new BiConsumer() { // from class: com.google.common.collect.v1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((m6.b) obj).i(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new w1(), new x1(), new Collector.Characteristics[0]);
    }

    static <T, K, V> Collector<T, ?, m6<K, V>> O(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        mergeFunction.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(keyFunction, valueFunction, mergeFunction, new l2()), new m2());
    }

    static <T, E> Collector<T, ?, s6<E>> P(final Function<? super T, ? extends E> elementFunction, final ToIntFunction<? super T> countFunction) {
        elementFunction.getClass();
        countFunction.getClass();
        return Collector.of(new d1(), new BiConsumer() { // from class: com.google.common.collect.e1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                y2.c(elementFunction, countFunction, (p8) obj, obj2);
            }
        }, new f1(), new g1(), new Collector.Characteristics[0]);
    }

    @com.google.common.annotations.c
    static <T, K extends Comparable<? super K>, V> Collector<T, ?, w6<K, V>> Q(final Function<? super T, e9<K>> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        keyFunction.getClass();
        valueFunction.getClass();
        return Collector.of(new m0(), new BiConsumer() { // from class: com.google.common.collect.x0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((w6.c) obj).c((e9) keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new i1(), new t1(), new Collector.Characteristics[0]);
    }

    @com.google.common.annotations.c
    static <E extends Comparable<? super E>> Collector<e9<E>, ?, x6<E>> R() {
        return (Collector<e9<E>, ?, x6<E>>) f83567c;
    }

    static <E> Collector<E, ?, y6<E>> S() {
        return (Collector<E, ?, y6<E>>) f83566b;
    }

    static <T, K, V> Collector<T, ?, z6<K, V>> T(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        com.google.common.base.j0.F(keyFunction, "keyFunction");
        com.google.common.base.j0.F(valueFunction, "valueFunction");
        return Collector.of(new h2(), new BiConsumer() { // from class: com.google.common.collect.i2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((z6.a) obj).t(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new j2(), new k2(), new Collector.Characteristics[0]);
    }

    static <T, K, V> Collector<T, ?, b7<K, V>> U(final Comparator<? super K> comparator, final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        comparator.getClass();
        keyFunction.getClass();
        valueFunction.getClass();
        return Collector.of(new Supplier() { // from class: com.google.common.collect.e2
            @Override // java.util.function.Supplier
            public final Object get() {
                return y2.b(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.p2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((b7.b) obj).i(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new v2(), new w2(), Collector.Characteristics.UNORDERED);
    }

    static <T, K, V> Collector<T, ?, b7<K, V>> V(final Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        comparator.getClass();
        keyFunction.getClass();
        valueFunction.getClass();
        mergeFunction.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(keyFunction, valueFunction, mergeFunction, new Supplier() { // from class: com.google.common.collect.m1
            @Override // java.util.function.Supplier
            public final Object get() {
                return y2.p(comparator);
            }
        }), new n1());
    }

    static <E> Collector<E, ?, i7<E>> W(final Comparator<? super E> comparator) {
        comparator.getClass();
        return Collector.of(new Supplier() { // from class: com.google.common.collect.y1
            @Override // java.util.function.Supplier
            public final Object get() {
                return y2.g(comparator);
            }
        }, new z1(), new a2(), new b2(), new Collector.Characteristics[0]);
    }

    static <T, K, V, M extends j8<K, V>> Collector<T, ?, M> X(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction, Supplier<M> multimapSupplier) {
        keyFunction.getClass();
        valueFunction.getClass();
        multimapSupplier.getClass();
        return Collector.of(multimapSupplier, new BiConsumer() { // from class: com.google.common.collect.t2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((j8) obj).put(keyFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new u2(), new Collector.Characteristics[0]);
    }

    static <T, E, M extends p8<E>> Collector<T, ?, M> Y(final Function<? super T, E> elementFunction, final ToIntFunction<? super T> countFunction, Supplier<M> multisetSupplier) {
        elementFunction.getClass();
        countFunction.getClass();
        multisetSupplier.getClass();
        return Collector.of(multisetSupplier, new BiConsumer() { // from class: com.google.common.collect.o2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((p8) obj).F1(elementFunction.apply(obj2), countFunction.applyAsInt(obj2));
            }
        }, new q2(), new Collector.Characteristics[0]);
    }

    public static /* synthetic */ b7.b b(Comparator comparator) {
        return new b7.b(comparator);
    }

    public static void c(Function function, ToIntFunction toIntFunction, p8 p8Var, Object obj) {
        Object objApply = function.apply(obj);
        objApply.getClass();
        p8Var.F1(objApply, toIntFunction.applyAsInt(obj));
    }

    public static /* synthetic */ b d() {
        return new b(new b0());
    }

    public static Object e(Function function, Object obj) {
        Object objApply = function.apply(obj);
        objApply.getClass();
        return objApply;
    }

    public static /* synthetic */ i7.a g(Comparator comparator) {
        return new i7.a(comparator);
    }

    public static /* synthetic */ j8 h(j8 j8Var, j8 j8Var2) {
        j8Var.S0(j8Var2);
        return j8Var;
    }

    public static Object j(Function function, Object obj) {
        Object objApply = function.apply(obj);
        objApply.getClass();
        return objApply;
    }

    public static /* synthetic */ p8 m(p8 p8Var, p8 p8Var2) {
        p8Var.addAll(p8Var2);
        return p8Var;
    }

    public static /* synthetic */ void n(Function function, Function function2, b bVar, Object obj) {
        Enum r12 = (Enum) function.apply(obj);
        Object objApply = function2.apply(obj);
        com.google.common.base.j0.V(r12, "Null key for input %s", obj);
        com.google.common.base.j0.V(objApply, "Null value for input %s", obj);
        bVar.b(r12, objApply);
    }

    public static /* synthetic */ p8 o(p8 p8Var, p8 p8Var2) {
        p8Var.addAll(p8Var2);
        return p8Var;
    }

    public static /* synthetic */ TreeMap p(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static /* synthetic */ c q() {
        return new c();
    }

    public static /* synthetic */ void t(Function function, Function function2, j8 j8Var, Object obj) {
        final Collection collectionV = j8Var.v(function.apply(obj));
        Stream stream = (Stream) function2.apply(obj);
        Objects.requireNonNull(collectionV);
        stream.forEachOrdered(new Consumer() { // from class: com.google.common.collect.n2
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                collectionV.add(obj2);
            }
        });
    }

    public static /* synthetic */ Object y(Object obj, Object obj2) {
        throw new IllegalArgumentException("Multiple values for key: " + obj + ", " + obj2);
    }

    public static /* synthetic */ void z(Function function, Function function2, b bVar, Object obj) {
        Enum r12 = (Enum) function.apply(obj);
        Object objApply = function2.apply(obj);
        com.google.common.base.j0.V(r12, "Null key for input %s", obj);
        com.google.common.base.j0.V(objApply, "Null value for input %s", obj);
        bVar.b(r12, objApply);
    }
}