package androidx.collection;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ObjectList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n¢\u0006\u0004\b\u000e\u0010\r\u001a!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n2\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0018\"\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\nH\u0086\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"\u001a1\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$\u001a0\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\n2\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0018\"\u00028\u0000H\u0086\b¢\u0006\u0004\b%\u0010&\"\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"", "", "index", "", "d", "(Ljava/util/List;I)V", "fromIndex", "toIndex", "e", "(Ljava/util/List;II)V", "E", "Landroidx/collection/z2;", "f", "()Landroidx/collection/z2;", "l", "element1", "m", "(Ljava/lang/Object;)Landroidx/collection/z2;", "element2", "n", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/z2;", "element3", "o", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/z2;", "", "elements", "p", "([Ljava/lang/Object;)Landroidx/collection/z2;", "Landroidx/collection/n2;", "g", "()Landroidx/collection/n2;", "h", "(Ljava/lang/Object;)Landroidx/collection/n2;", "i", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/n2;", "j", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/n2;", "k", "([Ljava/lang/Object;)Landroidx/collection/n2;", "", "a", "[Ljava/lang/Object;", "EmptyArray", "b", "Landroidx/collection/z2;", "EmptyObjectList", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,1548:1\n1#2:1549\n919#3,2:1550\n919#3,2:1552\n919#3,2:1554\n919#3,2:1556\n919#3,2:1558\n919#3,2:1560\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n*L\n1521#1:1550,2\n1528#1:1552,2\n1529#1:1554,2\n1539#1:1556,2\n1540#1:1558,2\n1541#1:1560,2\n*E\n"})
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object[] f5904a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final z2<Object> f5905b = new n2(0, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(List<?> list, int i10) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            r.f.e("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(List<?> list, int i10, int i11) {
        int size = list.size();
        if (i10 > i11) {
            r.f.c("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
            throw null;
        }
        if (i10 < 0) {
            r.f.e("fromIndex (" + i10 + ") is less than 0.");
            throw null;
        }
        if (i11 <= size) {
            return;
        }
        r.f.e("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
        throw null;
    }

    @qd.l
    public static final <E> z2<E> f() {
        z2<E> z2Var = (z2<E>) f5905b;
        Intrinsics.n(z2Var, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return z2Var;
    }

    @qd.l
    public static final <E> n2<E> g() {
        return new n2<>(0, 1, null);
    }

    @qd.l
    public static final <E> n2<E> h(E e10) {
        n2<E> n2Var = new n2<>(1, null);
        n2Var.a0(e10);
        return n2Var;
    }

    @qd.l
    public static final <E> n2<E> i(E e10, E e11) {
        n2<E> n2Var = new n2<>(2, null);
        n2Var.a0(e10);
        n2Var.a0(e11);
        return n2Var;
    }

    @qd.l
    public static final <E> n2<E> j(E e10, E e11, E e12) {
        n2<E> n2Var = new n2<>(3, null);
        n2Var.a0(e10);
        n2Var.a0(e11);
        n2Var.a0(e12);
        return n2Var;
    }

    @qd.l
    public static final <E> n2<E> k(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        n2<E> n2Var = new n2<>(elements.length, null);
        n2Var.B0(elements);
        return n2Var;
    }

    @qd.l
    public static final <E> z2<E> l() {
        z2<E> z2Var = (z2<E>) f5905b;
        Intrinsics.n(z2Var, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return z2Var;
    }

    @qd.l
    public static final <E> z2<E> m(E e10) {
        return h(e10);
    }

    @qd.l
    public static final <E> z2<E> n(E e10, E e11) {
        return i(e10, e11);
    }

    @qd.l
    public static final <E> z2<E> o(E e10, E e11, E e12) {
        return j(e10, e11, e12);
    }

    @qd.l
    public static final <E> z2<E> p(@qd.l E... elements) {
        Intrinsics.p(elements, "elements");
        n2 n2Var = new n2(elements.length, null);
        n2Var.B0(elements);
        return n2Var;
    }
}