package com.google.common.collect;

import com.google.common.collect.ab;
import com.google.common.collect.j7;
import com.google.common.collect.na;
import com.google.common.collect.za;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: compiled from: TableCollectors.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@c6
@com.google.common.annotations.b
final class za {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TableCollectors.java */
    static final class b<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<c<R, C, V>> f83740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final na<R, C, c<R, C, V>> f83741b;

        private b() {
            this.f83740a = new ArrayList();
            this.f83741b = w5.n();
        }

        b<R, C, V> a(b<R, C, V> other, BinaryOperator<V> merger) {
            for (c<R, C, V> cVar : other.f83740a) {
                b(cVar.b(), cVar.a(), cVar.getValue(), merger);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(R row, C column, V value, BinaryOperator<V> merger) {
            c<R, C, V> cVar = this.f83741b.get(row, column);
            if (cVar != null) {
                cVar.c(value, merger);
                return;
            }
            c<R, C, V> cVar2 = new c<>(row, column, value);
            this.f83740a.add(cVar2);
            this.f83741b.y1(row, column, cVar2);
        }

        j7<R, C, V> c() {
            return j7.m(this.f83740a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TableCollectors.java */
    @c6
    static final class c<R, C, V> extends ab.b<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final R f83742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f83743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private V f83744c;

        c(R row, C column, V value) {
            com.google.common.base.j0.F(row, "row");
            this.f83742a = row;
            com.google.common.base.j0.F(column, "column");
            this.f83743b = column;
            com.google.common.base.j0.F(value, "value");
            this.f83744c = value;
        }

        @Override // com.google.common.collect.na.a
        public C a() {
            return this.f83743b;
        }

        @Override // com.google.common.collect.na.a
        public R b() {
            return this.f83742a;
        }

        void c(V v10, BinaryOperator<V> binaryOperator) {
            com.google.common.base.j0.F(v10, "value");
            V v11 = (V) binaryOperator.apply(this.f83744c, v10);
            com.google.common.base.j0.F(v11, "mergeFunction.apply");
            this.f83744c = v11;
        }

        @Override // com.google.common.collect.na.a
        public V getValue() {
            return this.f83744c;
        }
    }

    private za() {
    }

    public static /* synthetic */ Object b(Object obj, Object obj2) {
        throw new IllegalStateException("Conflicting values " + obj + " and " + obj2);
    }

    public static j7 d(b bVar) {
        return j7.m(bVar.f83740a);
    }

    public static /* synthetic */ b e(BinaryOperator binaryOperator, b bVar, b bVar2) {
        bVar.a(bVar2, binaryOperator);
        return bVar;
    }

    public static /* synthetic */ b f() {
        return new b();
    }

    public static /* synthetic */ na g(BinaryOperator binaryOperator, na naVar, na naVar2) {
        for (na.a aVar : naVar2.U3()) {
            i(naVar, aVar.b(), aVar.a(), aVar.getValue(), binaryOperator);
        }
        return naVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <R, C, V> void i(na<R, C, V> table, @a9 R row, @a9 C column, V value, BinaryOperator<V> mergeFunction) {
        value.getClass();
        V v10 = table.get(row, column);
        if (v10 == null) {
            table.y1(row, column, value);
            return;
        }
        Object objApply = mergeFunction.apply(v10, value);
        if (objApply == null) {
            table.remove(row, column);
        } else {
            table.y1(row, column, objApply);
        }
    }

    static <T, R, C, V> Collector<T, ?, j7<R, C, V>> j(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction) {
        com.google.common.base.j0.F(rowFunction, "rowFunction");
        com.google.common.base.j0.F(columnFunction, "columnFunction");
        com.google.common.base.j0.F(valueFunction, "valueFunction");
        return Collector.of(new wa(), new BiConsumer() { // from class: com.google.common.collect.xa
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((j7.a) obj).g(rowFunction.apply(obj2), columnFunction.apply(obj2), valueFunction.apply(obj2));
            }
        }, new ya(), new pa(), new Collector.Characteristics[0]);
    }

    static <T, R, C, V> Collector<T, ?, j7<R, C, V>> k(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction) {
        com.google.common.base.j0.F(rowFunction, "rowFunction");
        com.google.common.base.j0.F(columnFunction, "columnFunction");
        com.google.common.base.j0.F(valueFunction, "valueFunction");
        com.google.common.base.j0.F(mergeFunction, "mergeFunction");
        return Collector.of(new sa(), new BiConsumer() { // from class: com.google.common.collect.ta
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                za.b bVar = (za.b) obj;
                bVar.b(rowFunction.apply(obj2), columnFunction.apply(obj2), valueFunction.apply(obj2), mergeFunction);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.ua
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                za.b bVar = (za.b) obj;
                bVar.a((za.b) obj2, mergeFunction);
                return bVar;
            }
        }, new va(), new Collector.Characteristics[0]);
    }

    static <T, R, C, V, I extends na<R, C, V>> Collector<T, ?, I> l(final Function<? super T, ? extends R> rowFunction, final Function<? super T, ? extends C> columnFunction, final Function<? super T, ? extends V> valueFunction, final BinaryOperator<V> mergeFunction, Supplier<I> tableSupplier) {
        rowFunction.getClass();
        columnFunction.getClass();
        valueFunction.getClass();
        mergeFunction.getClass();
        tableSupplier.getClass();
        return Collector.of(tableSupplier, new BiConsumer() { // from class: com.google.common.collect.qa
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                na naVar = (na) obj;
                za.i(naVar, rowFunction.apply(obj2), columnFunction.apply(obj2), valueFunction.apply(obj2), mergeFunction);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.ra
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                na naVar = (na) obj;
                za.g(mergeFunction, naVar, (na) obj2);
                return naVar;
            }
        }, new Collector.Characteristics[0]);
    }

    static <T, R, C, V, I extends na<R, C, V>> Collector<T, ?, I> m(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, Supplier<I> tableSupplier) {
        return l(rowFunction, columnFunction, valueFunction, new oa(), tableSupplier);
    }
}