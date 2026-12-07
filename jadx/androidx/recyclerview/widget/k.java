package androidx.recyclerview.widget;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.o3;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DiffUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<d> f61721a = new a();

    /* JADX INFO: compiled from: DiffUtil.java */
    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f61724a - dVar2.f61724a;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class b {
        public abstract boolean a(int i10, int i11);

        public abstract boolean b(int i10, int i11);

        @q0
        public Object c(int i10, int i11) {
            return null;
        }

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f61722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f61723b;

        c(int i10) {
            int[] iArr = new int[i10];
            this.f61722a = iArr;
            this.f61723b = iArr.length / 2;
        }

        int[] a() {
            return this.f61722a;
        }

        public void b(int i10) {
            Arrays.fill(this.f61722a, i10);
        }

        int c(int i10) {
            return this.f61722a[i10 + this.f61723b];
        }

        void d(int i10, int i11) {
            this.f61722a[i10 + this.f61723b] = i11;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61726c;

        d(int i10, int i11, int i12) {
            this.f61724a = i10;
            this.f61725b = i11;
            this.f61726c = i12;
        }

        int a() {
            return this.f61724a + this.f61726c;
        }

        int b() {
            return this.f61725b + this.f61726c;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static class e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f61727h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f61728i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f61729j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f61730k = 4;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f61731l = 8;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f61732m = 12;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f61733n = 4;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f61734o = 15;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f61735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f61736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f61737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f61738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f61739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f61740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f61741g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f61735a = list;
            this.f61736b = iArr;
            this.f61737c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f61738d = bVar;
            this.f61739e = bVar.e();
            this.f61740f = bVar.d();
            this.f61741g = z10;
            a();
            g();
        }

        private void a() {
            d dVar = this.f61735a.isEmpty() ? null : this.f61735a.get(0);
            if (dVar == null || dVar.f61724a != 0 || dVar.f61725b != 0) {
                this.f61735a.add(0, new d(0, 0, 0));
            }
            this.f61735a.add(new d(this.f61739e, this.f61740f, 0));
        }

        private void f(int i10) {
            int size = this.f61735a.size();
            int iB = 0;
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = this.f61735a.get(i11);
                while (iB < dVar.f61725b) {
                    if (this.f61737c[iB] == 0 && this.f61738d.b(i10, iB)) {
                        int i12 = this.f61738d.a(i10, iB) ? 8 : 4;
                        this.f61736b[i10] = (iB << 4) | i12;
                        this.f61737c[iB] = (i10 << 4) | i12;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        private void g() {
            for (d dVar : this.f61735a) {
                for (int i10 = 0; i10 < dVar.f61726c; i10++) {
                    int i11 = dVar.f61724a + i10;
                    int i12 = dVar.f61725b + i10;
                    int i13 = this.f61738d.a(i11, i12) ? 1 : 2;
                    this.f61736b[i11] = (i12 << 4) | i13;
                    this.f61737c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f61741g) {
                h();
            }
        }

        private void h() {
            int iA = 0;
            for (d dVar : this.f61735a) {
                while (iA < dVar.f61724a) {
                    if (this.f61736b[iA] == 0) {
                        f(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        @q0
        private static g i(Collection<g> collection, int i10, boolean z10) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f61742a == i10 && next.f61744c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z10) {
                    next2.f61743b--;
                } else {
                    next2.f61743b++;
                }
            }
            return next;
        }

        public int b(@androidx.annotation.g0(from = 0) int i10) {
            if (i10 < 0 || i10 >= this.f61740f) {
                StringBuilder sbA = o3.a("Index out of bounds - passed position = ", i10, ", new list size = ");
                sbA.append(this.f61740f);
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            int i11 = this.f61737c[i10];
            if ((i11 & 15) == 0) {
                return -1;
            }
            return i11 >> 4;
        }

        public int c(@androidx.annotation.g0(from = 0) int i10) {
            if (i10 < 0 || i10 >= this.f61739e) {
                StringBuilder sbA = o3.a("Index out of bounds - passed position = ", i10, ", old list size = ");
                sbA.append(this.f61739e);
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            int i11 = this.f61736b[i10];
            if ((i11 & 15) == 0) {
                return -1;
            }
            return i11 >> 4;
        }

        public void d(@o0 v vVar) {
            int i10;
            androidx.recyclerview.widget.f fVar = vVar instanceof androidx.recyclerview.widget.f ? (androidx.recyclerview.widget.f) vVar : new androidx.recyclerview.widget.f(vVar);
            int i11 = this.f61739e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f61739e;
            int i13 = this.f61740f;
            for (int size = this.f61735a.size() - 1; size >= 0; size--) {
                d dVar = this.f61735a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i12 <= iA) {
                        break;
                    }
                    i12--;
                    int i14 = this.f61736b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g gVarI = i(arrayDeque, i15, false);
                        if (gVarI != null) {
                            int i16 = (i11 - gVarI.f61743b) - 1;
                            fVar.h(i12, i16);
                            if ((i14 & 4) != 0) {
                                fVar.a(i16, 1, this.f61738d.c(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        fVar.g(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iB) {
                    i13--;
                    int i17 = this.f61737c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g gVarI2 = i(arrayDeque, i18, true);
                        if (gVarI2 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            fVar.h((i11 - gVarI2.f61743b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                fVar.a(i12, 1, this.f61738d.c(i18, i13));
                            }
                        }
                    } else {
                        fVar.d(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f61724a;
                int i20 = dVar.f61725b;
                for (i10 = 0; i10 < dVar.f61726c; i10++) {
                    if ((this.f61736b[i19] & 15) == 2) {
                        fVar.a(i19, 1, this.f61738d.c(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f61724a;
                i13 = dVar.f61725b;
            }
            fVar.b();
        }

        public void e(@o0 RecyclerView.h hVar) {
            d(new androidx.recyclerview.widget.b(hVar));
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class f<T> {
        public abstract boolean areContentsTheSame(@o0 T t10, @o0 T t11);

        public abstract boolean areItemsTheSame(@o0 T t10, @o0 T t11);

        @q0
        public Object getChangePayload(@o0 T t10, @o0 T t11) {
            return null;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f61744c;

        g(int i10, int i11, boolean z10) {
            this.f61742a = i10;
            this.f61743b = i11;
            this.f61744c = z10;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61748d;

        public h() {
        }

        int a() {
            return this.f61748d - this.f61747c;
        }

        int b() {
            return this.f61746b - this.f61745a;
        }

        public h(int i10, int i11, int i12, int i13) {
            this.f61745a = i10;
            this.f61746b = i11;
            this.f61747c = i12;
            this.f61748d = i13;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f61753e;

        i() {
        }

        int a() {
            return Math.min(this.f61751c - this.f61749a, this.f61752d - this.f61750b);
        }

        boolean b() {
            return this.f61752d - this.f61750b != this.f61751c - this.f61749a;
        }

        boolean c() {
            return this.f61752d - this.f61750b > this.f61751c - this.f61749a;
        }

        @o0
        d d() {
            if (b()) {
                return this.f61753e ? new d(this.f61749a, this.f61750b, a()) : c() ? new d(this.f61749a, this.f61750b + 1, a()) : new d(this.f61749a + 1, this.f61750b, a());
            }
            int i10 = this.f61749a;
            return new d(i10, this.f61750b, this.f61751c - i10);
        }
    }

    private k() {
    }

    @q0
    private static i a(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iC;
        int i11;
        int i12;
        boolean z10 = (hVar.b() - hVar.a()) % 2 == 0;
        int iB = hVar.b() - hVar.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar2.c(i14 + 1) < cVar2.c(i14 - 1))) {
                iC = cVar2.c(i14 + 1);
                i11 = iC;
            } else {
                iC = cVar2.c(i14 - 1);
                i11 = iC - 1;
            }
            int i15 = hVar.f61748d - ((hVar.f61746b - i11) - i14);
            int i16 = (i10 == 0 || i11 != iC) ? i15 : i15 + 1;
            while (i11 > hVar.f61745a && i15 > hVar.f61747c && bVar.b(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            cVar2.d(i14, i11);
            if (z10 && (i12 = iB - i14) >= i13 && i12 <= i10 && cVar.c(i12) >= i11) {
                i iVar = new i();
                iVar.f61749a = i11;
                iVar.f61750b = i15;
                iVar.f61751c = iC;
                iVar.f61752d = i16;
                iVar.f61753e = true;
                return iVar;
            }
        }
        return null;
    }

    @o0
    public static e b(@o0 b bVar) {
        return c(bVar, true);
    }

    @o0
    public static e c(@o0 b bVar, boolean z10) {
        int iE = bVar.e();
        int iD = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, iE, 0, iD));
        int i10 = ((((iE + iD) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i iVarE = e(hVar, bVar, cVar, cVar2);
            if (iVarE != null) {
                if (iVarE.a() > 0) {
                    arrayList.add(iVarE.d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f61745a = hVar.f61745a;
                hVar2.f61747c = hVar.f61747c;
                hVar2.f61746b = iVarE.f61749a;
                hVar2.f61748d = iVarE.f61750b;
                arrayList2.add(hVar2);
                hVar.f61746b = hVar.f61746b;
                hVar.f61748d = hVar.f61748d;
                hVar.f61745a = iVarE.f61751c;
                hVar.f61747c = iVarE.f61752d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f61721a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }

    @q0
    private static i d(h hVar, b bVar, c cVar, c cVar2, int i10) {
        int iC;
        int i11;
        int i12;
        boolean z10 = Math.abs(hVar.b() - hVar.a()) % 2 == 1;
        int iB = hVar.b() - hVar.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar.c(i14 + 1) > cVar.c(i14 - 1))) {
                iC = cVar.c(i14 + 1);
                i11 = iC;
            } else {
                iC = cVar.c(i14 - 1);
                i11 = iC + 1;
            }
            int i15 = ((i11 - hVar.f61745a) + hVar.f61747c) - i14;
            int i16 = (i10 == 0 || i11 != iC) ? i15 : i15 - 1;
            while (i11 < hVar.f61746b && i15 < hVar.f61748d && bVar.b(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.d(i14, i11);
            if (z10 && (i12 = iB - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.c(i12) <= i11) {
                i iVar = new i();
                iVar.f61749a = iC;
                iVar.f61750b = i16;
                iVar.f61751c = i11;
                iVar.f61752d = i15;
                iVar.f61753e = false;
                return iVar;
            }
        }
        return null;
    }

    @q0
    private static i e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.b() < 1 || hVar.a() < 1) {
            return null;
        }
        int iB = ((hVar.b() + hVar.a()) + 1) / 2;
        cVar.d(1, hVar.f61745a);
        cVar2.d(1, hVar.f61746b);
        for (int i10 = 0; i10 < iB; i10++) {
            i iVarD = d(hVar, bVar, cVar, cVar2, i10);
            if (iVarD != null) {
                return iVarD;
            }
            i iVarA = a(hVar, bVar, cVar, cVar2, i10);
            if (iVarA != null) {
                return iVarA;
            }
        }
        return null;
    }
}