package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.o3;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: compiled from: SortedList.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f61618j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f61619k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f61620l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f61621m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f61622n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f61623o = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T[] f61624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T[] f61625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f61628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f61629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f61630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f61631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class<T> f61632i;

    /* JADX INFO: compiled from: SortedList.java */
    public static class a<T2> extends b<T2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T2> f61633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f61634b;

        @SuppressLint({"UnknownNullness"})
        public a(b<T2> bVar) {
            this.f61633a = bVar;
            this.f61634b = new f(bVar);
        }

        @Override // androidx.recyclerview.widget.f0.b, androidx.recyclerview.widget.v
        @SuppressLint({"UnknownNullness"})
        public void a(int i10, int i11, Object obj) {
            this.f61634b.a(i10, i11, obj);
        }

        @Override // androidx.recyclerview.widget.f0.b, java.util.Comparator
        public int compare(T2 t22, T2 t23) {
            return this.f61633a.compare(t22, t23);
        }

        @Override // androidx.recyclerview.widget.v
        public void d(int i10, int i11) {
            this.f61634b.d(i10, i11);
        }

        @Override // androidx.recyclerview.widget.v
        public void g(int i10, int i11) {
            this.f61634b.g(i10, i11);
        }

        @Override // androidx.recyclerview.widget.v
        public void h(int i10, int i11) {
            this.f61634b.h(i10, i11);
        }

        @Override // androidx.recyclerview.widget.f0.b
        public boolean k(T2 t22, T2 t23) {
            return this.f61633a.k(t22, t23);
        }

        @Override // androidx.recyclerview.widget.f0.b
        public boolean p(T2 t22, T2 t23) {
            return this.f61633a.p(t22, t23);
        }

        @Override // androidx.recyclerview.widget.f0.b
        @q0
        public Object r(T2 t22, T2 t23) {
            return this.f61633a.r(t22, t23);
        }

        @Override // androidx.recyclerview.widget.f0.b
        public void u(int i10, int i11) {
            this.f61634b.a(i10, i11, null);
        }

        public void v() {
            this.f61634b.b();
        }
    }

    /* JADX INFO: compiled from: SortedList.java */
    public static abstract class b<T2> implements Comparator<T2>, v {
        @SuppressLint({"UnknownNullness"})
        public void a(int i10, int i11, Object obj) {
            u(i10, i11);
        }

        @Override // java.util.Comparator
        public abstract int compare(T2 t22, T2 t23);

        public abstract boolean k(T2 t22, T2 t23);

        public abstract boolean p(T2 t22, T2 t23);

        @q0
        public Object r(T2 t22, T2 t23) {
            return null;
        }

        public abstract void u(int i10, int i11);
    }

    public f0(@o0 Class<T> cls, @o0 b<T> bVar) {
        this(cls, bVar, 10);
    }

    private void A(@o0 T[] tArr) {
        boolean z10 = this.f61629f instanceof a;
        if (!z10) {
            h();
        }
        this.f61626c = 0;
        this.f61627d = this.f61631h;
        this.f61625b = this.f61624a;
        this.f61628e = 0;
        int iD = D(tArr);
        this.f61624a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f61632i, iD));
        while (true) {
            int i10 = this.f61628e;
            if (i10 >= iD && this.f61626c >= this.f61627d) {
                break;
            }
            int i11 = this.f61626c;
            int i12 = this.f61627d;
            if (i11 >= i12) {
                int i13 = iD - i10;
                System.arraycopy(tArr, i10, this.f61624a, i10, i13);
                this.f61628e += i13;
                this.f61631h += i13;
                this.f61629f.d(i10, i13);
                break;
            }
            if (i10 >= iD) {
                int i14 = i12 - i11;
                this.f61631h -= i14;
                this.f61629f.g(i10, i14);
                break;
            }
            T t10 = this.f61625b[i11];
            T t11 = tArr[i10];
            int iCompare = this.f61629f.compare(t10, t11);
            if (iCompare < 0) {
                B();
            } else if (iCompare > 0) {
                z(t11);
            } else if (this.f61629f.p(t10, t11)) {
                T[] tArr2 = this.f61624a;
                int i15 = this.f61628e;
                tArr2[i15] = t11;
                this.f61626c++;
                this.f61628e = i15 + 1;
                if (!this.f61629f.k(t10, t11)) {
                    b bVar = this.f61629f;
                    bVar.a(this.f61628e - 1, 1, bVar.r(t10, t11));
                }
            } else {
                B();
                z(t11);
            }
        }
        this.f61625b = null;
        if (z10) {
            return;
        }
        k();
    }

    private void B() {
        this.f61631h--;
        this.f61626c++;
        this.f61629f.g(this.f61628e, 1);
    }

    private int D(@o0 T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.f61629f);
        int i10 = 0;
        int i11 = 1;
        for (int i12 = 1; i12 < tArr.length; i12++) {
            T t10 = tArr[i12];
            if (this.f61629f.compare(tArr[i10], t10) == 0) {
                int iM = m(t10, tArr, i10, i11);
                if (iM != -1) {
                    tArr[iM] = t10;
                } else {
                    if (i11 != i12) {
                        tArr[i11] = t10;
                    }
                    i11++;
                }
            } else {
                if (i11 != i12) {
                    tArr[i11] = t10;
                }
                i10 = i11;
                i11++;
            }
        }
        return i11;
    }

    private void E() {
        if (this.f61625b != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    private int b(T t10, boolean z10) {
        int iL = l(t10, this.f61624a, 0, this.f61631h, 1);
        if (iL == -1) {
            iL = 0;
        } else if (iL < this.f61631h) {
            T t11 = this.f61624a[iL];
            if (this.f61629f.p(t11, t10)) {
                if (this.f61629f.k(t11, t10)) {
                    this.f61624a[iL] = t10;
                    return iL;
                }
                this.f61624a[iL] = t10;
                b bVar = this.f61629f;
                bVar.a(iL, 1, bVar.r(t11, t10));
                return iL;
            }
        }
        g(iL, t10);
        if (z10) {
            this.f61629f.d(iL, 1);
        }
        return iL;
    }

    private void f(T[] tArr) {
        if (tArr.length < 1) {
            return;
        }
        int iD = D(tArr);
        if (this.f61631h != 0) {
            q(tArr, iD);
            return;
        }
        this.f61624a = tArr;
        this.f61631h = iD;
        this.f61629f.d(0, iD);
    }

    private void g(int i10, T t10) {
        int i11 = this.f61631h;
        if (i10 > i11) {
            StringBuilder sbA = o3.a("cannot add item to ", i10, " because size is ");
            sbA.append(this.f61631h);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        T[] tArr = this.f61624a;
        if (i11 == tArr.length) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f61632i, tArr.length + 10));
            System.arraycopy(this.f61624a, 0, tArr2, 0, i10);
            tArr2[i10] = t10;
            System.arraycopy(this.f61624a, i10, tArr2, i10 + 1, this.f61631h - i10);
            this.f61624a = tArr2;
        } else {
            System.arraycopy(tArr, i10, tArr, i10 + 1, i11 - i10);
            this.f61624a[i10] = t10;
        }
        this.f61631h++;
    }

    private T[] j(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f61632i, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    private int l(T t10, T[] tArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            int i13 = (i10 + i11) / 2;
            T t11 = tArr[i13];
            int iCompare = this.f61629f.compare(t11, t10);
            if (iCompare < 0) {
                i10 = i13 + 1;
            } else {
                if (iCompare == 0) {
                    if (!this.f61629f.p(t11, t10)) {
                        int iP = p(t10, i13, i10, i11);
                        if (i12 != 1 || iP != -1) {
                            return iP;
                        }
                    }
                    return i13;
                }
                i11 = i13;
            }
        }
        if (i12 == 1) {
            return i10;
        }
        return -1;
    }

    private int m(T t10, T[] tArr, int i10, int i11) {
        while (i10 < i11) {
            if (this.f61629f.p(tArr[i10], t10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private int p(T t10, int i10, int i11, int i12) {
        T t11;
        for (int i13 = i10 - 1; i13 >= i11; i13--) {
            T t12 = this.f61624a[i13];
            if (this.f61629f.compare(t12, t10) != 0) {
                break;
            }
            if (this.f61629f.p(t12, t10)) {
                return i13;
            }
        }
        do {
            i10++;
            if (i10 >= i12) {
                return -1;
            }
            t11 = this.f61624a[i10];
            if (this.f61629f.compare(t11, t10) != 0) {
                return -1;
            }
        } while (!this.f61629f.p(t11, t10));
        return i10;
    }

    private void q(T[] tArr, int i10) {
        boolean z10 = this.f61629f instanceof a;
        if (!z10) {
            h();
        }
        this.f61625b = this.f61624a;
        int i11 = 0;
        this.f61626c = 0;
        int i12 = this.f61631h;
        this.f61627d = i12;
        this.f61624a = (T[]) ((Object[]) Array.newInstance((Class<?>) this.f61632i, i12 + i10 + 10));
        this.f61628e = 0;
        while (true) {
            int i13 = this.f61626c;
            int i14 = this.f61627d;
            if (i13 >= i14 && i11 >= i10) {
                break;
            }
            if (i13 == i14) {
                int i15 = i10 - i11;
                System.arraycopy(tArr, i11, this.f61624a, this.f61628e, i15);
                int i16 = this.f61628e + i15;
                this.f61628e = i16;
                this.f61631h += i15;
                this.f61629f.d(i16 - i15, i15);
                break;
            }
            if (i11 == i10) {
                int i17 = i14 - i13;
                System.arraycopy(this.f61625b, i13, this.f61624a, this.f61628e, i17);
                this.f61628e += i17;
                break;
            }
            T t10 = this.f61625b[i13];
            T t11 = tArr[i11];
            int iCompare = this.f61629f.compare(t10, t11);
            if (iCompare > 0) {
                T[] tArr2 = this.f61624a;
                int i18 = this.f61628e;
                this.f61628e = i18 + 1;
                tArr2[i18] = t11;
                this.f61631h++;
                i11++;
                this.f61629f.d(i18, 1);
            } else if (iCompare == 0 && this.f61629f.p(t10, t11)) {
                T[] tArr3 = this.f61624a;
                int i19 = this.f61628e;
                this.f61628e = i19 + 1;
                tArr3[i19] = t11;
                i11++;
                this.f61626c++;
                if (!this.f61629f.k(t10, t11)) {
                    b bVar = this.f61629f;
                    bVar.a(this.f61628e - 1, 1, bVar.r(t10, t11));
                }
            } else {
                T[] tArr4 = this.f61624a;
                int i20 = this.f61628e;
                this.f61628e = i20 + 1;
                tArr4[i20] = t10;
                this.f61626c++;
            }
        }
        this.f61625b = null;
        if (z10) {
            return;
        }
        k();
    }

    private boolean t(T t10, boolean z10) {
        int iL = l(t10, this.f61624a, 0, this.f61631h, 2);
        if (iL == -1) {
            return false;
        }
        v(iL, z10);
        return true;
    }

    private void v(int i10, boolean z10) {
        T[] tArr = this.f61624a;
        System.arraycopy(tArr, i10 + 1, tArr, i10, (this.f61631h - i10) - 1);
        int i11 = this.f61631h - 1;
        this.f61631h = i11;
        this.f61624a[i11] = null;
        if (z10) {
            this.f61629f.g(i10, 1);
        }
    }

    private void z(T t10) {
        T[] tArr = this.f61624a;
        int i10 = this.f61628e;
        tArr[i10] = t10;
        this.f61628e = i10 + 1;
        this.f61631h++;
        this.f61629f.d(i10, 1);
    }

    public int C() {
        return this.f61631h;
    }

    public void F(int i10, T t10) {
        E();
        T tN = n(i10);
        boolean z10 = tN == t10 || !this.f61629f.k(tN, t10);
        if (tN != t10 && this.f61629f.compare(tN, t10) == 0) {
            this.f61624a[i10] = t10;
            if (z10) {
                b bVar = this.f61629f;
                bVar.a(i10, 1, bVar.r(tN, t10));
                return;
            }
            return;
        }
        if (z10) {
            b bVar2 = this.f61629f;
            bVar2.a(i10, 1, bVar2.r(tN, t10));
        }
        v(i10, false);
        int iB = b(t10, false);
        if (i10 != iB) {
            this.f61629f.h(i10, iB);
        }
    }

    public int a(T t10) {
        E();
        return b(t10, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(@o0 Collection<T> collection) {
        e(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f61632i, collection.size())), true);
    }

    public void d(@o0 T... tArr) {
        e(tArr, false);
    }

    public void e(@o0 T[] tArr, boolean z10) {
        E();
        if (tArr.length == 0) {
            return;
        }
        if (z10) {
            f(tArr);
        } else {
            f(j(tArr));
        }
    }

    public void h() {
        E();
        b bVar = this.f61629f;
        if (bVar instanceof a) {
            return;
        }
        if (this.f61630g == null) {
            this.f61630g = new a(bVar);
        }
        this.f61629f = this.f61630g;
    }

    public void i() {
        E();
        int i10 = this.f61631h;
        if (i10 == 0) {
            return;
        }
        Arrays.fill(this.f61624a, 0, i10, (Object) null);
        this.f61631h = 0;
        this.f61629f.g(0, i10);
    }

    public void k() {
        E();
        b bVar = this.f61629f;
        if (bVar instanceof a) {
            ((a) bVar).v();
        }
        b bVar2 = this.f61629f;
        a aVar = this.f61630g;
        if (bVar2 == aVar) {
            this.f61629f = aVar.f61633a;
        }
    }

    public T n(int i10) throws IndexOutOfBoundsException {
        int i11;
        if (i10 < this.f61631h && i10 >= 0) {
            T[] tArr = this.f61625b;
            return (tArr == null || i10 < (i11 = this.f61628e)) ? this.f61624a[i10] : tArr[(i10 - i11) + this.f61626c];
        }
        StringBuilder sbA = o3.a("Asked to get item at ", i10, " but size is ");
        sbA.append(this.f61631h);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public int o(T t10) {
        if (this.f61625b == null) {
            return l(t10, this.f61624a, 0, this.f61631h, 4);
        }
        int iL = l(t10, this.f61624a, 0, this.f61628e, 4);
        if (iL != -1) {
            return iL;
        }
        int iL2 = l(t10, this.f61625b, this.f61626c, this.f61627d, 4);
        if (iL2 != -1) {
            return (iL2 - this.f61626c) + this.f61628e;
        }
        return -1;
    }

    public void r(int i10) {
        E();
        T tN = n(i10);
        v(i10, false);
        int iB = b(tN, false);
        if (i10 != iB) {
            this.f61629f.h(i10, iB);
        }
    }

    public boolean s(T t10) {
        E();
        return t(t10, true);
    }

    public T u(int i10) {
        E();
        T tN = n(i10);
        v(i10, true);
        return tN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void w(@o0 Collection<T> collection) {
        y(collection.toArray((Object[]) Array.newInstance((Class<?>) this.f61632i, collection.size())), true);
    }

    public void x(@o0 T... tArr) {
        y(tArr, false);
    }

    public void y(@o0 T[] tArr, boolean z10) {
        E();
        if (z10) {
            A(tArr);
        } else {
            A(j(tArr));
        }
    }

    public f0(@o0 Class<T> cls, @o0 b<T> bVar, int i10) {
        this.f61632i = cls;
        this.f61624a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i10));
        this.f61629f = bVar;
        this.f61631h = 0;
    }
}