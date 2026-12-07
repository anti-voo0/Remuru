package androidx.collection;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArraySet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\t\u001a\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000b\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000f\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0017\u001a\u00020\u0014\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a(\u0010\u001a\u001a\u00020\u0014\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0019\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\u001a\u0010\u0016\u001a(\u0010\u001d\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a*\u0010\u001f\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a(\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010!\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\"\u0010#\u001a \u0010$\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b$\u0010%\u001a(\u0010&\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b&\u0010\u001e\u001a0\u0010(\u001a\u00020\u0014\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b(\u0010)\u001a(\u0010*\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b*\u0010\u001e\u001a(\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010!\u001a\u00020\tH\u0080\b¢\u0006\u0004\b+\u0010#\u001a0\u0010,\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a*\u0010/\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010.\u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\b/\u0010\u001e\u001a \u00100\u001a\u00020\t\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b0\u0010\u0012\u001a \u00102\u001a\u000201\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b2\u00103\u001a.\u00106\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0080\b¢\u0006\u0004\b6\u00107\u001a.\u00108\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0080\b¢\u0006\u0004\b8\u00107\u001a.\u00109\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0080\b¢\u0006\u0004\b9\u00107\u001a.\u0010:\u001a\u00020\u001c\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000004H\u0080\b¢\u0006\u0004\b:\u00107\"\u0014\u0010<\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010;¨\u0006="}, d2 = {"T", "Landroidx/collection/d;", "e", "()Landroidx/collection/d;", "", "values", "f", "([Ljava/lang/Object;)Landroidx/collection/d;", "E", "", "hash", "g", "(Landroidx/collection/d;I)I", "", "key", "n", "(Landroidx/collection/d;Ljava/lang/Object;I)I", "p", "(Landroidx/collection/d;)I", "size", "", "d", "(Landroidx/collection/d;I)V", "h", "(Landroidx/collection/d;)V", "minimumCapacity", "k", "element", "", "j", "(Landroidx/collection/d;Ljava/lang/Object;)Z", "o", "(Landroidx/collection/d;Ljava/lang/Object;)I", "index", "x", "(Landroidx/collection/d;I)Ljava/lang/Object;", "q", "(Landroidx/collection/d;)Z", "c", "array", "a", "(Landroidx/collection/d;Landroidx/collection/d;)V", "u", "t", "r", "(Landroidx/collection/d;Landroidx/collection/d;)Z", "other", "l", "m", "", "w", "(Landroidx/collection/d;)Ljava/lang/String;", "", "elements", "i", "(Landroidx/collection/d;Ljava/util/Collection;)Z", "b", "s", "v", "I", "ARRAY_SET_BASE_SIZE", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5964a = 4;

    public static final <E> void a(@qd.l d<E> dVar, @qd.l d<? extends E> array) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(array, "array");
        int iL = array.l();
        dVar.c(dVar.l() + iL);
        if (dVar.l() != 0) {
            for (int i10 = 0; i10 < iL; i10++) {
                dVar.add(array.t(i10));
            }
            return;
        }
        if (iL > 0) {
            ArraysKt.I0(array.i(), dVar.i(), 0, 0, iL, 6, null);
            ArraysKt.K0(array.e(), dVar.e(), 0, 0, iL, 6, null);
            if (dVar.l() != 0) {
                throw new ConcurrentModificationException();
            }
            dVar.s(iL);
        }
    }

    public static final <E> boolean b(@qd.l d<E> dVar, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(elements, "elements");
        dVar.c(elements.size() + dVar.l());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= dVar.add(it.next());
        }
        return zAdd;
    }

    public static final <E> boolean c(@qd.l d<E> dVar, E e10) {
        int i10;
        int iN;
        Intrinsics.p(dVar, "<this>");
        int iL = dVar.l();
        if (e10 == null) {
            iN = p(dVar);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iN = n(dVar, e10, iHashCode);
        }
        if (iN >= 0) {
            return false;
        }
        int i11 = ~iN;
        if (iL >= dVar.i().length) {
            int i12 = 8;
            if (iL >= 8) {
                i12 = (iL >> 1) + iL;
            } else if (iL < 4) {
                i12 = 4;
            }
            int[] iArrI = dVar.i();
            Object[] objArrE = dVar.e();
            d(dVar, i12);
            if (iL != dVar.l()) {
                throw new ConcurrentModificationException();
            }
            if (!(dVar.i().length == 0)) {
                ArraysKt.I0(iArrI, dVar.i(), 0, 0, iArrI.length, 6, null);
                ArraysKt.K0(objArrE, dVar.e(), 0, 0, objArrE.length, 6, null);
            }
        }
        if (i11 < iL) {
            int i13 = i11 + 1;
            ArraysKt.z0(dVar.i(), dVar.i(), i13, i11, iL);
            ArraysKt.B0(dVar.e(), dVar.e(), i13, i11, iL);
        }
        if (iL != dVar.l() || i11 >= dVar.i().length) {
            throw new ConcurrentModificationException();
        }
        dVar.i()[i11] = i10;
        dVar.e()[i11] = e10;
        dVar.s(dVar.l() + 1);
        return true;
    }

    public static final <E> void d(@qd.l d<E> dVar, int i10) {
        Intrinsics.p(dVar, "<this>");
        dVar.q(new int[i10]);
        dVar.o(new Object[i10]);
    }

    @qd.l
    public static final <T> d<T> e() {
        return new d<>(0, 1, null);
    }

    @qd.l
    public static final <T> d<T> f(@qd.l T... values) {
        Intrinsics.p(values, "values");
        d<T> dVar = new d<>(values.length);
        for (T t10 : values) {
            dVar.add(t10);
        }
        return dVar;
    }

    public static final <E> int g(@qd.l d<E> dVar, int i10) {
        Intrinsics.p(dVar, "<this>");
        try {
            return r.a.a(dVar.i(), dVar.l(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> void h(@qd.l d<E> dVar) {
        Intrinsics.p(dVar, "<this>");
        if (dVar.l() != 0) {
            dVar.q(r.a.f118242a);
            dVar.o(r.a.f118244c);
            dVar.s(0);
        }
        if (dVar.l() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean i(@qd.l d<E> dVar, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            if (!dVar.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final <E> boolean j(@qd.l d<E> dVar, E e10) {
        Intrinsics.p(dVar, "<this>");
        return dVar.indexOf(e10) >= 0;
    }

    public static final <E> void k(@qd.l d<E> dVar, int i10) {
        Intrinsics.p(dVar, "<this>");
        int iL = dVar.l();
        if (dVar.i().length < i10) {
            int[] iArrI = dVar.i();
            Object[] objArrE = dVar.e();
            d(dVar, i10);
            if (dVar.l() > 0) {
                ArraysKt.I0(iArrI, dVar.i(), 0, 0, dVar.l(), 6, null);
                ArraysKt.K0(objArrE, dVar.e(), 0, 0, dVar.l(), 6, null);
            }
        }
        if (dVar.l() != iL) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> boolean l(@qd.l d<E> dVar, @qd.m Object obj) {
        Intrinsics.p(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof Set) || dVar.size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iL = dVar.l();
            for (int i10 = 0; i10 < iL; i10++) {
                if (!((Set) obj).contains(dVar.t(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final <E> int m(@qd.l d<E> dVar) {
        Intrinsics.p(dVar, "<this>");
        int[] iArrI = dVar.i();
        int iL = dVar.l();
        int i10 = 0;
        for (int i11 = 0; i11 < iL; i11++) {
            i10 += iArrI[i11];
        }
        return i10;
    }

    public static final <E> int n(@qd.l d<E> dVar, @qd.m Object obj, int i10) {
        Intrinsics.p(dVar, "<this>");
        int iL = dVar.l();
        if (iL == 0) {
            return -1;
        }
        int iG = g(dVar, i10);
        if (iG < 0 || Intrinsics.g(obj, dVar.e()[iG])) {
            return iG;
        }
        int i11 = iG + 1;
        while (i11 < iL && dVar.i()[i11] == i10) {
            if (Intrinsics.g(obj, dVar.e()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iG - 1; i12 >= 0 && dVar.i()[i12] == i10; i12--) {
            if (Intrinsics.g(obj, dVar.e()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    public static final <E> int o(@qd.l d<E> dVar, @qd.m Object obj) {
        Intrinsics.p(dVar, "<this>");
        return obj == null ? p(dVar) : n(dVar, obj, obj.hashCode());
    }

    public static final <E> int p(@qd.l d<E> dVar) {
        Intrinsics.p(dVar, "<this>");
        return n(dVar, null, 0);
    }

    public static final <E> boolean q(@qd.l d<E> dVar) {
        Intrinsics.p(dVar, "<this>");
        return dVar.l() <= 0;
    }

    public static final <E> boolean r(@qd.l d<E> dVar, @qd.l d<? extends E> array) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(array, "array");
        int iL = array.l();
        int iL2 = dVar.l();
        for (int i10 = 0; i10 < iL; i10++) {
            dVar.remove(array.t(i10));
        }
        return iL2 != dVar.l();
    }

    public static final <E> boolean s(@qd.l d<E> dVar, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= dVar.remove(it.next());
        }
        return zRemove;
    }

    public static final <E> E t(@qd.l d<E> dVar, int i10) {
        int i11;
        Object[] objArr;
        Intrinsics.p(dVar, "<this>");
        int iL = dVar.l();
        E e10 = (E) dVar.e()[i10];
        if (iL <= 1) {
            dVar.clear();
            return e10;
        }
        int i12 = iL - 1;
        if (dVar.i().length <= 8 || dVar.l() >= dVar.i().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                ArraysKt.z0(dVar.i(), dVar.i(), i10, i13, iL);
                ArraysKt.B0(dVar.e(), dVar.e(), i10, i13, iL);
            }
            dVar.e()[i12] = null;
        } else {
            int iL2 = dVar.l() > 8 ? dVar.l() + (dVar.l() >> 1) : 8;
            int[] iArrI = dVar.i();
            Object[] objArrE = dVar.e();
            d(dVar, iL2);
            if (i10 > 0) {
                ArraysKt.I0(iArrI, dVar.i(), 0, 0, i10, 6, null);
                objArr = objArrE;
                ArraysKt.K0(objArr, dVar.e(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrE;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                ArraysKt.z0(iArrI, dVar.i(), i11, i14, iL);
                ArraysKt.B0(objArr, dVar.e(), i11, i14, iL);
            }
        }
        if (iL != dVar.l()) {
            throw new ConcurrentModificationException();
        }
        dVar.s(i12);
        return e10;
    }

    public static final <E> boolean u(@qd.l d<E> dVar, E e10) {
        Intrinsics.p(dVar, "<this>");
        int iIndexOf = dVar.indexOf(e10);
        if (iIndexOf < 0) {
            return false;
        }
        dVar.n(iIndexOf);
        return true;
    }

    public static final <E> boolean v(@qd.l d<E> dVar, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(elements, "elements");
        boolean z10 = false;
        for (int iL = dVar.l() - 1; -1 < iL; iL--) {
            if (!CollectionsKt.a2(elements, dVar.e()[iL])) {
                dVar.n(iL);
                z10 = true;
            }
        }
        return z10;
    }

    @qd.l
    public static final <E> String w(@qd.l d<E> dVar) {
        Intrinsics.p(dVar, "<this>");
        if (dVar.isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(dVar.l() * 14);
        sb2.append('{');
        int iL = dVar.l();
        for (int i10 = 0; i10 < iL; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objT = dVar.t(i10);
            if (objT != dVar) {
                sb2.append(objT);
            } else {
                sb2.append("(this Set)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    public static final <E> E x(@qd.l d<E> dVar, int i10) {
        Intrinsics.p(dVar, "<this>");
        return (E) dVar.e()[i10];
    }
}