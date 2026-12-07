package androidx.recyclerview.widget;

import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.l1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.w;

/* JADX INFO: compiled from: AsyncListUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class e<T> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f61571s = "AsyncListUtil";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final boolean f61572t = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<T> f61573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f61574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final c<T> f61575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final d f61576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final j0<T> f61577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final i0.b<T> f61578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final i0.a<T> f61579g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f61583k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i0.b<T> f61589q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i0.a<T> f61590r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int[] f61580h = new int[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int[] f61581i = new int[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f61582j = new int[2];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f61584l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f61585m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f61586n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f61587o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final SparseIntArray f61588p = new SparseIntArray();

    /* JADX INFO: compiled from: AsyncListUtil.java */
    class a implements i0.b<T> {
        a() {
        }

        private boolean d(int i10) {
            return i10 == e.this.f61587o;
        }

        private void e() {
            for (int i10 = 0; i10 < e.this.f61577e.f(); i10++) {
                e eVar = e.this;
                eVar.f61579g.d(eVar.f61577e.c(i10));
            }
            e.this.f61577e.b();
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void a(int i10, int i11) {
            if (d(i10)) {
                e eVar = e.this;
                eVar.f61585m = i11;
                eVar.f61576d.c();
                e eVar2 = e.this;
                eVar2.f61586n = eVar2.f61587o;
                e();
                e eVar3 = e.this;
                eVar3.f61583k = false;
                eVar3.g();
            }
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void b(int i10, int i11) {
            j0.a<T> aVarE;
            if (d(i10) && (aVarE = e.this.f61577e.e(i11)) != null) {
                e.this.f61579g.d(aVarE);
            }
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void c(int i10, j0.a<T> aVar) {
            if (!d(i10)) {
                e.this.f61579g.d(aVar);
                return;
            }
            j0.a<T> aVarA = e.this.f61577e.a(aVar);
            if (aVarA != null) {
                e.this.f61579g.d(aVarA);
            }
            int i11 = aVar.f61718b + aVar.f61719c;
            int i12 = 0;
            while (i12 < e.this.f61588p.size()) {
                int iKeyAt = e.this.f61588p.keyAt(i12);
                if (aVar.f61718b > iKeyAt || iKeyAt >= i11) {
                    i12++;
                } else {
                    e.this.f61588p.removeAt(i12);
                    e.this.f61576d.d(iKeyAt);
                }
            }
        }
    }

    /* JADX INFO: compiled from: AsyncListUtil.java */
    class b implements i0.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0.a<T> f61592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseBooleanArray f61593b = new SparseBooleanArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f61594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f61595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f61596e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f61597f;

        b() {
        }

        private j0.a<T> e() {
            j0.a<T> aVar = this.f61592a;
            if (aVar != null) {
                this.f61592a = aVar.f61720d;
                return aVar;
            }
            e eVar = e.this;
            return new j0.a<>(eVar.f61573a, eVar.f61574b);
        }

        private void f(j0.a<T> aVar) {
            this.f61593b.put(aVar.f61718b, true);
            e.this.f61578f.c(this.f61594c, aVar);
        }

        private void g(int i10) {
            e.this.f61575c.getClass();
            while (this.f61593b.size() >= 10) {
                int iKeyAt = this.f61593b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f61593b;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i11 = this.f61596e - iKeyAt;
                int i12 = iKeyAt2 - this.f61597f;
                if (i11 > 0 && (i11 >= i12 || i10 == 2)) {
                    k(iKeyAt);
                } else {
                    if (i12 <= 0) {
                        return;
                    }
                    if (i11 >= i12 && i10 != 1) {
                        return;
                    } else {
                        k(iKeyAt2);
                    }
                }
            }
        }

        private int h(int i10) {
            return i10 - (i10 % e.this.f61574b);
        }

        private boolean i(int i10) {
            return this.f61593b.get(i10);
        }

        private void j(String str, Object... objArr) {
            String.format(str, objArr);
        }

        private void k(int i10) {
            this.f61593b.delete(i10);
            e.this.f61578f.b(this.f61594c, i10);
        }

        private void l(int i10, int i11, int i12, boolean z10) {
            int i13 = i10;
            while (i13 <= i11) {
                e.this.f61579g.b(z10 ? (i11 + i10) - i13 : i13, i12);
                i13 += e.this.f61574b;
            }
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void a(int i10, int i11, int i12, int i13, int i14) {
            if (i10 > i11) {
                return;
            }
            int iH = h(i10);
            int iH2 = h(i11);
            this.f61596e = h(i12);
            int iH3 = h(i13);
            this.f61597f = iH3;
            if (i14 == 1) {
                l(this.f61596e, iH2, i14, true);
                l(iH2 + e.this.f61574b, this.f61597f, i14, false);
            } else {
                l(iH, iH3, i14, false);
                l(this.f61596e, iH - e.this.f61574b, i14, true);
            }
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void b(int i10, int i11) {
            if (this.f61593b.get(i10)) {
                return;
            }
            j0.a<T> aVarE = e();
            aVarE.f61718b = i10;
            int iMin = Math.min(e.this.f61574b, this.f61595d - i10);
            aVarE.f61719c = iMin;
            e.this.f61575c.a(aVarE.f61717a, aVarE.f61718b, iMin);
            g(i11);
            f(aVarE);
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void c(int i10) {
            this.f61594c = i10;
            this.f61593b.clear();
            int iD = e.this.f61575c.d();
            this.f61595d = iD;
            e.this.f61578f.a(this.f61594c, iD);
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void d(j0.a<T> aVar) {
            c<T> cVar = e.this.f61575c;
            T[] tArr = aVar.f61717a;
            cVar.getClass();
            aVar.f61720d = this.f61592a;
            this.f61592a = aVar;
        }
    }

    /* JADX INFO: compiled from: AsyncListUtil.java */
    public static abstract class c<T> {
        @n1
        public abstract void a(@o0 T[] tArr, int i10, int i11);

        @n1
        public int b() {
            return 10;
        }

        @n1
        public void c(@o0 T[] tArr, int i10) {
        }

        @n1
        public abstract int d();
    }

    /* JADX INFO: compiled from: AsyncListUtil.java */
    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f61599a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f61600b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f61601c = 2;

        @l1
        public void a(@o0 int[] iArr, @o0 int[] iArr2, int i10) {
            int i11 = iArr[1];
            int i12 = iArr[0];
            int i13 = (i11 - i12) + 1;
            int i14 = i13 / 2;
            iArr2[0] = i12 - (i10 == 1 ? i13 : i14);
            if (i10 != 2) {
                i13 = i14;
            }
            iArr2[1] = i11 + i13;
        }

        @l1
        public abstract void b(@o0 int[] iArr);

        @l1
        public abstract void c();

        @l1
        public abstract void d(int i10);
    }

    public e(@o0 Class<T> cls, int i10, @o0 c<T> cVar, @o0 d dVar) {
        a aVar = new a();
        this.f61589q = aVar;
        b bVar = new b();
        this.f61590r = bVar;
        this.f61573a = cls;
        this.f61574b = i10;
        this.f61575c = cVar;
        this.f61576d = dVar;
        this.f61577e = new j0<>(i10);
        w wVar = new w();
        this.f61578f = new w.a(aVar);
        this.f61579g = new w.b(bVar);
        f();
    }

    private boolean c() {
        return this.f61587o != this.f61586n;
    }

    @q0
    public T a(int i10) {
        if (i10 < 0 || i10 >= this.f61585m) {
            throw new IndexOutOfBoundsException(i10 + " is not within 0 and " + this.f61585m);
        }
        T tD = this.f61577e.d(i10);
        if (tD == null && !c()) {
            this.f61588p.put(i10, 0);
        }
        return tD;
    }

    public int b() {
        return this.f61585m;
    }

    void d(String str, Object... objArr) {
        String.format(str, objArr);
    }

    public void e() {
        if (c()) {
            return;
        }
        g();
        this.f61583k = true;
    }

    public void f() {
        this.f61588p.clear();
        i0.a<T> aVar = this.f61579g;
        int i10 = this.f61587o + 1;
        this.f61587o = i10;
        aVar.c(i10);
    }

    void g() {
        int i10;
        this.f61576d.b(this.f61580h);
        int[] iArr = this.f61580h;
        int i11 = iArr[0];
        int i12 = iArr[1];
        if (i11 > i12 || i11 < 0 || i12 >= this.f61585m) {
            return;
        }
        if (this.f61583k) {
            int[] iArr2 = this.f61581i;
            if (i11 > iArr2[1] || (i10 = iArr2[0]) > i12) {
                this.f61584l = 0;
            } else if (i11 < i10) {
                this.f61584l = 1;
            } else if (i11 > i10) {
                this.f61584l = 2;
            }
        } else {
            this.f61584l = 0;
        }
        int[] iArr3 = this.f61581i;
        iArr3[0] = i11;
        iArr3[1] = i12;
        this.f61576d.a(iArr, this.f61582j, this.f61584l);
        int[] iArr4 = this.f61582j;
        iArr4[0] = Math.min(this.f61580h[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.f61582j;
        iArr5[1] = Math.max(this.f61580h[1], Math.min(iArr5[1], this.f61585m - 1));
        i0.a<T> aVar = this.f61579g;
        int[] iArr6 = this.f61580h;
        int i13 = iArr6[0];
        int i14 = iArr6[1];
        int[] iArr7 = this.f61582j;
        aVar.a(i13, i14, iArr7[0], iArr7[1], this.f61584l);
    }
}