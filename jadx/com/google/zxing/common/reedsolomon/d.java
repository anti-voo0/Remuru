package com.google.zxing.common.reedsolomon;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReedSolomonEncoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f90677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f90678b;

    public d(a aVar) {
        this.f90677a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f90678b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i10) {
        if (i10 >= this.f90678b.size()) {
            b bVarI = (b) androidx.appcompat.view.menu.d.a(this.f90678b, 1);
            for (int size = this.f90678b.size(); size <= i10; size++) {
                a aVar = this.f90677a;
                bVarI = bVarI.i(new b(aVar, new int[]{1, aVar.c(aVar.d() + (size - 1))}));
                this.f90678b.add(bVarI);
            }
        }
        return this.f90678b.get(i10);
    }

    public void b(int[] iArr, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i10;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i10);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new b(this.f90677a, iArr2).j(i10, 1).b(bVarA)[1].e();
        int length2 = i10 - iArrE.length;
        for (int i11 = 0; i11 < length2; i11++) {
            iArr[length + i11] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }
}