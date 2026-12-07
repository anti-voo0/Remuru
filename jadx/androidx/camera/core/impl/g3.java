package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h3> f4524a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    b(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(@androidx.annotation.o0 h3 h3Var) {
        return this.f4524a.add(h3Var);
    }

    @androidx.annotation.q0
    public List<h3> d(@androidx.annotation.o0 List<h3> list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f4524a.size()) {
            return null;
        }
        List<int[]> listC = c(this.f4524a.size());
        h3[] h3VarArr = new h3[list.size()];
        ArrayList arrayList = (ArrayList) listC;
        int size = arrayList.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            int[] iArr = (int[]) obj;
            boolean zG = true;
            for (int i11 = 0; i11 < this.f4524a.size(); i11++) {
                if (iArr[i11] < list.size()) {
                    zG &= this.f4524a.get(i11).g(list.get(iArr[i11]));
                    if (!zG) {
                        break;
                    }
                    h3VarArr[iArr[i11]] = this.f4524a.get(i11);
                }
            }
            if (zG) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            return Arrays.asList(h3VarArr);
        }
        return null;
    }

    @androidx.annotation.o0
    public List<h3> e() {
        return this.f4524a;
    }

    public boolean f(@androidx.annotation.o0 h3 h3Var) {
        return this.f4524a.remove(h3Var);
    }
}