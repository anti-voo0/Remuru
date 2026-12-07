package com.annimon.stream.internal;

import com.annimon.stream.function.i0;
import com.annimon.stream.internal.e;
import com.annimon.stream.iterator.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Operators.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R> R[] a(Iterator<? extends T> it, i0<R[]> i0Var) {
        ArrayList arrayList = (ArrayList) d(it);
        int size = arrayList.size();
        a.a(size);
        Object[] array = arrayList.toArray(a.b(size, new Object[0]));
        R[] rArrApply = i0Var.apply(size);
        System.arraycopy(array, 0, rArrApply, 0, size);
        return rArrApply;
    }

    public static double[] b(g.a aVar) {
        e.a aVar2 = new e.a();
        while (aVar.hasNext()) {
            aVar2.c(aVar.b());
        }
        return aVar2.f();
    }

    public static int[] c(g.b bVar) {
        e.b bVar2 = new e.b();
        while (bVar.hasNext()) {
            bVar2.accept(bVar.b());
        }
        return bVar2.f();
    }

    public static <T> List<T> d(Iterator<? extends T> it) {
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static long[] e(g.c cVar) {
        e.c cVar2 = new e.c();
        while (cVar.hasNext()) {
            cVar2.b(cVar.b());
        }
        return cVar2.f();
    }
}