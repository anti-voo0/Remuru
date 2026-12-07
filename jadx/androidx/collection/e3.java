package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OrderedScatterSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e\"\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e\"\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001e¨\u0006 "}, d2 = {"E", "Landroidx/collection/d3;", "a", "()Landroidx/collection/d3;", "g", "element1", "h", "(Ljava/lang/Object;)Landroidx/collection/d3;", "element2", "i", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/d3;", "element3", "j", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/d3;", "", "elements", "k", "([Ljava/lang/Object;)Landroidx/collection/d3;", "Landroidx/collection/p2;", "b", "()Landroidx/collection/p2;", "c", "(Ljava/lang/Object;)Landroidx/collection/p2;", "d", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/p2;", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/p2;", "f", "([Ljava/lang/Object;)Landroidx/collection/p2;", "", "Landroidx/collection/p2;", "EmptyOrderedScatterSet", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1511:1\n1#2:1512\n*E\n"})
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final p2<Object> f5963a = new p2<>(0);

    @qd.l
    public static final <E> d3<E> a() {
        p2<Object> p2Var = f5963a;
        Intrinsics.n(p2Var, "null cannot be cast to non-null type androidx.collection.OrderedScatterSet<E of androidx.collection.OrderedScatterSetKt.emptyOrderedScatterSet>");
        return p2Var;
    }

    @qd.l
    public static final <E> p2<E> b() {
        return new p2<>(0, 1, null);
    }

    @qd.l
    public static final <E> p2<E> c(E e10) {
        p2<E> p2Var = new p2<>(1);
        p2Var.q0(e10);
        return p2Var;
    }

    @qd.l
    public static final <E> p2<E> d(E e10, E e11) {
        p2<E> p2Var = new p2<>(2);
        p2Var.q0(e10);
        p2Var.q0(e11);
        return p2Var;
    }

    @qd.l
    public static final <E> p2<E> e(E e10, E e11, E e12) {
        p2<E> p2Var = new p2<>(3);
        p2Var.q0(e10);
        p2Var.q0(e11);
        p2Var.q0(e12);
        return p2Var;
    }

    @qd.l
    public static final <E> p2<E> f(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        p2<E> p2Var = new p2<>(elements.length);
        p2Var.s0(elements);
        return p2Var;
    }

    @qd.l
    public static final <E> d3<E> g() {
        p2<Object> p2Var = f5963a;
        Intrinsics.n(p2Var, "null cannot be cast to non-null type androidx.collection.OrderedScatterSet<E of androidx.collection.OrderedScatterSetKt.orderedScatterSetOf>");
        return p2Var;
    }

    @qd.l
    public static final <E> d3<E> h(E e10) {
        return c(e10);
    }

    @qd.l
    public static final <E> d3<E> i(E e10, E e11) {
        return d(e10, e11);
    }

    @qd.l
    public static final <E> d3<E> j(E e10, E e11, E e12) {
        return e(e10, e11, e12);
    }

    @qd.l
    public static final <E> d3<E> k(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        p2 p2Var = new p2(elements.length);
        p2Var.s0(elements);
        return p2Var;
    }
}