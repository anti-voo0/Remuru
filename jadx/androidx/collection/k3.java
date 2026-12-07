package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ScatterSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e\"\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e\"\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001e¨\u0006 "}, d2 = {"E", "Landroidx/collection/j3;", "a", "()Landroidx/collection/j3;", "g", "element1", "h", "(Ljava/lang/Object;)Landroidx/collection/j3;", "element2", "i", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/j3;", "element3", "j", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/j3;", "", "elements", "k", "([Ljava/lang/Object;)Landroidx/collection/j3;", "Landroidx/collection/s2;", "b", "()Landroidx/collection/s2;", "c", "(Ljava/lang/Object;)Landroidx/collection/s2;", "d", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/s2;", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/s2;", "f", "([Ljava/lang/Object;)Landroidx/collection/s2;", "", "Landroidx/collection/s2;", "EmptyScatterSet", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1210:1\n1#2:1211\n*E\n"})
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final s2<Object> f6042a = new s2<>(0);

    @qd.l
    public static final <E> j3<E> a() {
        s2<Object> s2Var = f6042a;
        Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        return s2Var;
    }

    @qd.l
    public static final <E> s2<E> b() {
        return new s2<>(0, 1, null);
    }

    @qd.l
    public static final <E> s2<E> c(E e10) {
        s2<E> s2Var = new s2<>(1);
        s2Var.d0(e10);
        return s2Var;
    }

    @qd.l
    public static final <E> s2<E> d(E e10, E e11) {
        s2<E> s2Var = new s2<>(2);
        s2Var.d0(e10);
        s2Var.d0(e11);
        return s2Var;
    }

    @qd.l
    public static final <E> s2<E> e(E e10, E e11, E e12) {
        s2<E> s2Var = new s2<>(3);
        s2Var.d0(e10);
        s2Var.d0(e11);
        s2Var.d0(e12);
        return s2Var;
    }

    @qd.l
    public static final <E> s2<E> f(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        s2<E> s2Var = new s2<>(elements.length);
        s2Var.f0(elements);
        return s2Var;
    }

    @qd.l
    public static final <E> j3<E> g() {
        s2<Object> s2Var = f6042a;
        Intrinsics.n(s2Var, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.scatterSetOf>");
        return s2Var;
    }

    @qd.l
    public static final <E> j3<E> h(E e10) {
        return c(e10);
    }

    @qd.l
    public static final <E> j3<E> i(E e10, E e11) {
        return d(e10, e11);
    }

    @qd.l
    public static final <E> j3<E> j(E e10, E e11, E e12) {
        return e(e10, e11, e12);
    }

    @qd.l
    public static final <E> j3<E> k(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        s2 s2Var = new s2(elements.length);
        s2Var.f0(elements);
        return s2Var;
    }
}