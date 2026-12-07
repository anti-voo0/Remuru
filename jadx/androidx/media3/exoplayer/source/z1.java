package androidx.media3.exoplayer.source;

import android.util.SparseArray;

/* JADX INFO: compiled from: SpannedData.java */
/* JADX INFO: loaded from: classes3.dex */
final class z1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<V> f53858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.r<V> f53859c;

    public z1() {
        this(new y1());
    }

    public static /* synthetic */ void a(Object obj) {
    }

    private static /* synthetic */ void i(Object obj) {
    }

    public void b(int i10, V v10) {
        if (this.f53857a == -1) {
            com.google.common.base.j0.g0(this.f53858b.size() == 0);
            this.f53857a = 0;
        }
        if (this.f53858b.size() > 0) {
            SparseArray<V> sparseArray = this.f53858b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            com.google.common.base.j0.d(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                androidx.media3.common.util.r<V> rVar = this.f53859c;
                SparseArray<V> sparseArray2 = this.f53858b;
                rVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f53858b.append(i10, v10);
    }

    public void c() {
        for (int i10 = 0; i10 < this.f53858b.size(); i10++) {
            this.f53859c.accept(this.f53858b.valueAt(i10));
        }
        this.f53857a = -1;
        this.f53858b.clear();
    }

    public void d(int i10) {
        for (int size = this.f53858b.size() - 1; size >= 0 && i10 < this.f53858b.keyAt(size); size--) {
            this.f53859c.accept(this.f53858b.valueAt(size));
            this.f53858b.removeAt(size);
        }
        this.f53857a = this.f53858b.size() > 0 ? Math.min(this.f53857a, this.f53858b.size() - 1) : -1;
    }

    public void e(int i10) {
        int i11 = 0;
        while (i11 < this.f53858b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f53858b.keyAt(i12)) {
                return;
            }
            this.f53859c.accept(this.f53858b.valueAt(i11));
            this.f53858b.removeAt(i11);
            int i13 = this.f53857a;
            if (i13 > 0) {
                this.f53857a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public V f(int i10) {
        if (this.f53857a == -1) {
            this.f53857a = 0;
        }
        while (true) {
            int i11 = this.f53857a;
            if (i11 <= 0 || i10 >= this.f53858b.keyAt(i11)) {
                break;
            }
            this.f53857a--;
        }
        while (this.f53857a < this.f53858b.size() - 1 && i10 >= this.f53858b.keyAt(this.f53857a + 1)) {
            this.f53857a++;
        }
        return this.f53858b.valueAt(this.f53857a);
    }

    public V g() {
        return this.f53858b.valueAt(r0.size() - 1);
    }

    public boolean h() {
        return this.f53858b.size() == 0;
    }

    public z1(androidx.media3.common.util.r<V> rVar) {
        this.f53858b = new SparseArray<>();
        this.f53859c = rVar;
        this.f53857a = -1;
    }
}