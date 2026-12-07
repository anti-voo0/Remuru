package io.reactivex.internal.util;

import java.util.ArrayList;

/* JADX INFO: compiled from: LinkedArrayList.java */
/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f103354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f103355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f103356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile int f103357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f103358e;

    public n(int i10) {
        this.f103354a = i10;
    }

    public void a(Object obj) {
        if (this.f103357d == 0) {
            Object[] objArr = new Object[this.f103354a + 1];
            this.f103355b = objArr;
            this.f103356c = objArr;
            objArr[0] = obj;
            this.f103358e = 1;
            this.f103357d = 1;
            return;
        }
        int i10 = this.f103358e;
        int i11 = this.f103354a;
        if (i10 != i11) {
            this.f103356c[i10] = obj;
            this.f103358e = i10 + 1;
            this.f103357d++;
        } else {
            Object[] objArr2 = new Object[i11 + 1];
            objArr2[0] = obj;
            this.f103356c[i11] = objArr2;
            this.f103356c = objArr2;
            this.f103358e = 1;
            this.f103357d++;
        }
    }

    public Object[] b() {
        return this.f103355b;
    }

    public int c() {
        return this.f103357d;
    }

    public String toString() {
        int i10 = this.f103354a;
        int i11 = this.f103357d;
        ArrayList arrayList = new ArrayList(i11 + 1);
        Object[] objArrB = b();
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            arrayList.add(objArrB[i13]);
            i12++;
            i13++;
            if (i13 == i10) {
                objArrB = (Object[]) objArrB[i10];
                i13 = 0;
            }
        }
        return arrayList.toString();
    }
}