package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* JADX INFO: compiled from: OpReorderer.java */
/* JADX INFO: loaded from: classes3.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f61992a;

    /* JADX INFO: compiled from: OpReorderer.java */
    interface a {
        a.b a(int i10, int i11, int i12, Object obj);

        void b(a.b bVar);
    }

    y(a aVar) {
        this.f61992a = aVar;
    }

    private int a(List<a.b> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f61533a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        int i12 = bVar.f61536d;
        int i13 = bVar2.f61534b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f61534b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f61534b = i15 + bVar2.f61536d;
        }
        int i16 = bVar2.f61534b;
        if (i16 <= i12) {
            bVar.f61536d = i12 + bVar2.f61536d;
        }
        bVar2.f61534b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List<a.b> list, int i10, int i11) {
        a.b bVar = list.get(i10);
        a.b bVar2 = list.get(i11);
        int i12 = bVar2.f61533a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            f(list, i10, bVar, i11, bVar2);
        }
    }

    void b(List<a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        boolean z10;
        int i12 = bVar.f61534b;
        int i13 = bVar.f61536d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f61534b == i12 && bVar2.f61536d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f61534b == i13 + 1 && bVar2.f61536d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f61534b;
        if (i13 < i14) {
            bVar2.f61534b = i14 - 1;
        } else {
            int i15 = bVar2.f61536d;
            if (i13 < i14 + i15) {
                bVar2.f61536d = i15 - 1;
                bVar.f61533a = 2;
                bVar.f61536d = 1;
                if (bVar2.f61536d == 0) {
                    list.remove(i11);
                    this.f61992a.b(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f61534b;
        int i17 = bVar2.f61534b;
        a.b bVarA = null;
        if (i16 <= i17) {
            bVar2.f61534b = i17 + 1;
        } else {
            int i18 = i17 + bVar2.f61536d;
            if (i16 < i18) {
                bVarA = this.f61992a.a(2, i16 + 1, i18 - i16, null);
                bVar2.f61536d = bVar.f61534b - bVar2.f61534b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f61992a.b(bVar);
            return;
        }
        if (z10) {
            if (bVarA != null) {
                int i19 = bVar.f61534b;
                if (i19 > bVarA.f61534b) {
                    bVar.f61534b = i19 - bVarA.f61536d;
                }
                int i20 = bVar.f61536d;
                if (i20 > bVarA.f61534b) {
                    bVar.f61536d = i20 - bVarA.f61536d;
                }
            }
            int i21 = bVar.f61534b;
            if (i21 > bVar2.f61534b) {
                bVar.f61534b = i21 - bVar2.f61536d;
            }
            int i22 = bVar.f61536d;
            if (i22 > bVar2.f61534b) {
                bVar.f61536d = i22 - bVar2.f61536d;
            }
        } else {
            if (bVarA != null) {
                int i23 = bVar.f61534b;
                if (i23 >= bVarA.f61534b) {
                    bVar.f61534b = i23 - bVarA.f61536d;
                }
                int i24 = bVar.f61536d;
                if (i24 >= bVarA.f61534b) {
                    bVar.f61536d = i24 - bVarA.f61536d;
                }
            }
            int i25 = bVar.f61534b;
            if (i25 >= bVar2.f61534b) {
                bVar.f61534b = i25 - bVar2.f61536d;
            }
            int i26 = bVar.f61536d;
            if (i26 >= bVar2.f61534b) {
                bVar.f61536d = i26 - bVar2.f61536d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f61534b != bVar.f61536d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarA != null) {
            list.add(i10, bVarA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(List<a.b> list, int i10, a.b bVar, int i11, a.b bVar2) {
        a.b bVarA;
        int i12;
        int i13;
        int i14 = bVar.f61536d;
        int i15 = bVar2.f61534b;
        a.b bVarA2 = null;
        if (i14 >= i15) {
            int i16 = bVar2.f61536d;
            if (i14 < i15 + i16) {
                bVar2.f61536d = i16 - 1;
                bVarA = this.f61992a.a(4, bVar.f61534b, 1, bVar2.f61535c);
            }
            i12 = bVar.f61534b;
            i13 = bVar2.f61534b;
            if (i12 > i13) {
                bVar2.f61534b = i13 + 1;
            } else {
                int i17 = i13 + bVar2.f61536d;
                if (i12 < i17) {
                    int i18 = i17 - i12;
                    bVarA2 = this.f61992a.a(4, i12 + 1, i18, bVar2.f61535c);
                    bVar2.f61536d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f61536d <= 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f61992a.b(bVar2);
            }
            if (bVarA != null) {
                list.add(i10, bVarA);
            }
            if (bVarA2 == null) {
                list.add(i10, bVarA2);
                return;
            }
            return;
        }
        bVar2.f61534b = i15 - 1;
        bVarA = null;
        i12 = bVar.f61534b;
        i13 = bVar2.f61534b;
        if (i12 > i13) {
        }
        list.set(i11, bVar);
        if (bVar2.f61536d <= 0) {
        }
        if (bVarA != null) {
        }
        if (bVarA2 == null) {
        }
    }
}