package androidx.recyclerview.widget;

import android.util.SparseArray;
import androidx.annotation.o0;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: TileList.java */
/* JADX INFO: loaded from: classes3.dex */
class j0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f61714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a<T>> f61715b = new SparseArray<>(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a<T> f61716c;

    /* JADX INFO: compiled from: TileList.java */
    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f61717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<T> f61720d;

        a(@o0 Class<T> cls, int i10) {
            this.f61717a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i10));
        }

        boolean a(int i10) {
            int i11 = this.f61718b;
            return i11 <= i10 && i10 < i11 + this.f61719c;
        }

        T b(int i10) {
            return this.f61717a[i10 - this.f61718b];
        }
    }

    public j0(int i10) {
        this.f61714a = i10;
    }

    public a<T> a(a<T> aVar) {
        int iIndexOfKey = this.f61715b.indexOfKey(aVar.f61718b);
        if (iIndexOfKey < 0) {
            this.f61715b.put(aVar.f61718b, aVar);
            return null;
        }
        a<T> aVarValueAt = this.f61715b.valueAt(iIndexOfKey);
        this.f61715b.setValueAt(iIndexOfKey, aVar);
        if (this.f61716c == aVarValueAt) {
            this.f61716c = aVar;
        }
        return aVarValueAt;
    }

    public void b() {
        this.f61715b.clear();
    }

    public a<T> c(int i10) {
        if (i10 < 0 || i10 >= this.f61715b.size()) {
            return null;
        }
        return this.f61715b.valueAt(i10);
    }

    public T d(int i10) {
        a<T> aVar = this.f61716c;
        if (aVar == null || !aVar.a(i10)) {
            int iIndexOfKey = this.f61715b.indexOfKey(i10 - (i10 % this.f61714a));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.f61716c = this.f61715b.valueAt(iIndexOfKey);
        }
        return this.f61716c.b(i10);
    }

    public a<T> e(int i10) {
        a<T> aVar = this.f61715b.get(i10);
        if (this.f61716c == aVar) {
            this.f61716c = null;
        }
        this.f61715b.delete(i10);
        return aVar;
    }

    public int f() {
        return this.f61715b.size();
    }
}