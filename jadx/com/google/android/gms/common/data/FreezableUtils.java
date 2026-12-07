package com.google.android.gms.common.data;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.select.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class FreezableUtils {
    @o0
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@o0 ArrayList<E> arrayList) {
        h hVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            hVar.add(arrayList.get(i10).freeze());
        }
        return hVar;
    }

    @o0
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@o0 Iterable<E> iterable) {
        h hVar = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            hVar.add(it.next().freeze());
        }
        return hVar;
    }

    @o0
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@o0 E[] eArr) {
        h hVar = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e10 : eArr) {
            hVar.add(e10.freeze());
        }
        return hVar;
    }
}