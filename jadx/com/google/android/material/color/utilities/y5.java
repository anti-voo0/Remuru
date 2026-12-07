package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: QuantizerCelebi.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class y5 {
    private y5() {
    }

    public static Map<Integer, Integer> a(int[] iArr, int i10) {
        Set<Integer> setKeySet = new c6().a(iArr, i10).f78786a.keySet();
        int[] iArr2 = new int[setKeySet.size()];
        Iterator<Integer> it = setKeySet.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr2[i11] = it.next().intValue();
            i11++;
        }
        return b6.a(iArr, iArr2, i10);
    }
}