package com.google.zxing.pdf417.decoder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BarcodeValue.java */
/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Integer> f91019a = new HashMap();

    b() {
    }

    Integer a(int i10) {
        return this.f91019a.get(Integer.valueOf(i10));
    }

    int[] b() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f91019a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return l7.a.c(arrayList);
    }

    void c(int i10) {
        Integer num = this.f91019a.get(Integer.valueOf(i10));
        if (num == null) {
            num = 0;
        }
        this.f91019a.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() + 1));
    }
}