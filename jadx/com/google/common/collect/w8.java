package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjectArrays.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class w8 {
    private w8() {
    }

    @y5.a
    static Object a(@tb.a Object element, int index) {
        if (element != null) {
            return element;
        }
        throw new NullPointerException(android.support.v4.media.a.a("at index ", index));
    }

    @y5.a
    static Object[] b(Object... array) {
        c(array, array.length);
        return array;
    }

    @y5.a
    static Object[] c(Object[] array, int length) {
        for (int i10 = 0; i10 < length; i10++) {
            a(array[i10], i10);
        }
        return array;
    }

    public static <T> T[] d(@a9 T t10, T[] tArr) {
        T[] tArr2 = (T[]) c9.c(tArr, tArr.length + 1);
        tArr2[0] = t10;
        System.arraycopy(tArr, 0, tArr2, 1, tArr.length);
        return tArr2;
    }

    public static <T> T[] e(T[] tArr, @a9 T t10) {
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length + 1);
        tArr2[tArr.length] = t10;
        return tArr2;
    }

    @com.google.common.annotations.c
    public static <T> T[] f(T[] tArr, T[] tArr2, Class<T> cls) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    static Object[] g(Object[] elements, int offset, int length) {
        com.google.common.base.j0.f0(offset, offset + length, elements.length);
        if (length == 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[length];
        System.arraycopy(elements, offset, objArr, 0, length);
        return objArr;
    }

    @y5.a
    private static Object[] h(Iterable<?> elements, Object[] array) {
        Iterator<?> it = elements.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            array[i10] = it.next();
            i10++;
        }
        return array;
    }

    @com.google.common.annotations.c
    public static <T> T[] i(Class<T> cls, int i10) {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i10));
    }

    public static <T> T[] j(T[] tArr, int i10) {
        return (T[]) c9.c(tArr, i10);
    }

    static void k(Object[] array, int i10, int j10) {
        Object obj = array[i10];
        array[i10] = array[j10];
        array[j10] = obj;
    }

    static Object[] l(Collection<?> c10) {
        Object[] objArr = new Object[c10.size()];
        h(c10, objArr);
        return objArr;
    }

    static <T> T[] m(Collection<?> collection, T[] tArr) {
        int size = collection.size();
        if (tArr.length < size) {
            tArr = (T[]) c9.c(tArr, size);
        }
        h(collection, tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    static <T> T[] n(Object[] objArr, int i10, int i11, T[] tArr) {
        com.google.common.base.j0.f0(i10, i10 + i11, objArr.length);
        if (tArr.length < i11) {
            tArr = (T[]) c9.c(tArr, i11);
        } else if (tArr.length > i11) {
            tArr[i11] = null;
        }
        System.arraycopy(objArr, i10, tArr, 0, i11);
        return tArr;
    }
}