package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: QuantizerMap.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class z5 implements x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<Integer, Integer> f78990a;

    @Override // com.google.android.material.color.utilities.x5
    public a6 a(int[] iArr, int i10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i11));
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(Integer.valueOf(i11), Integer.valueOf(iIntValue));
        }
        this.f78990a = linkedHashMap;
        return new a6(linkedHashMap);
    }

    public Map<Integer, Integer> b() {
        return this.f78990a;
    }
}