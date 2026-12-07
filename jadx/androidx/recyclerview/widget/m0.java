package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.o3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ViewTypeStorage.java */
/* JADX INFO: loaded from: classes3.dex */
interface m0 {

    /* JADX INFO: compiled from: ViewTypeStorage.java */
    public static class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<x> f61833a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61834b = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTypeStorage.java */
        class C0575a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private SparseIntArray f61835a = new SparseIntArray(1);

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private SparseIntArray f61836b = new SparseIntArray(1);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final x f61837c;

            C0575a(x xVar) {
                this.f61837c = xVar;
            }

            @Override // androidx.recyclerview.widget.m0.c
            public int a(int i10) {
                int iIndexOfKey = this.f61835a.indexOfKey(i10);
                if (iIndexOfKey > -1) {
                    return this.f61835a.valueAt(iIndexOfKey);
                }
                int iC = a.this.c(this.f61837c);
                this.f61835a.put(i10, iC);
                this.f61836b.put(iC, i10);
                return iC;
            }

            @Override // androidx.recyclerview.widget.m0.c
            public int b(int i10) {
                int iIndexOfKey = this.f61836b.indexOfKey(i10);
                if (iIndexOfKey >= 0) {
                    return this.f61836b.valueAt(iIndexOfKey);
                }
                StringBuilder sbA = o3.a("requested global type ", i10, " does not belong to the adapter:");
                sbA.append(this.f61837c.f61987c);
                throw new IllegalStateException(sbA.toString());
            }

            @Override // androidx.recyclerview.widget.m0.c
            public void dispose() {
                a.this.d(this.f61837c);
            }
        }

        @Override // androidx.recyclerview.widget.m0
        @o0
        public x a(int i10) {
            x xVar = this.f61833a.get(i10);
            if (xVar != null) {
                return xVar;
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot find the wrapper for global view type ", i10));
        }

        @Override // androidx.recyclerview.widget.m0
        @o0
        public c b(@o0 x xVar) {
            return new C0575a(xVar);
        }

        int c(x xVar) {
            int i10 = this.f61834b;
            this.f61834b = i10 + 1;
            this.f61833a.put(i10, xVar);
            return i10;
        }

        void d(@o0 x xVar) {
            for (int size = this.f61833a.size() - 1; size >= 0; size--) {
                if (this.f61833a.valueAt(size) == xVar) {
                    this.f61833a.removeAt(size);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ViewTypeStorage.java */
    public static class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<List<x>> f61839a = new SparseArray<>();

        /* JADX INFO: compiled from: ViewTypeStorage.java */
        class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final x f61840a;

            a(x xVar) {
                this.f61840a = xVar;
            }

            @Override // androidx.recyclerview.widget.m0.c
            public int a(int i10) {
                List<x> arrayList = b.this.f61839a.get(i10);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    b.this.f61839a.put(i10, arrayList);
                }
                if (!arrayList.contains(this.f61840a)) {
                    arrayList.add(this.f61840a);
                }
                return i10;
            }

            @Override // androidx.recyclerview.widget.m0.c
            public int b(int i10) {
                return i10;
            }

            @Override // androidx.recyclerview.widget.m0.c
            public void dispose() {
                b.this.c(this.f61840a);
            }
        }

        @Override // androidx.recyclerview.widget.m0
        @o0
        public x a(int i10) {
            List<x> list = this.f61839a.get(i10);
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot find the wrapper for global view type ", i10));
            }
            return list.get(0);
        }

        @Override // androidx.recyclerview.widget.m0
        @o0
        public c b(@o0 x xVar) {
            return new a(xVar);
        }

        void c(@o0 x xVar) {
            for (int size = this.f61839a.size() - 1; size >= 0; size--) {
                List<x> listValueAt = this.f61839a.valueAt(size);
                if (listValueAt.remove(xVar) && listValueAt.isEmpty()) {
                    this.f61839a.removeAt(size);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ViewTypeStorage.java */
    public interface c {
        int a(int i10);

        int b(int i10);

        void dispose();
    }

    @o0
    x a(int i10);

    @o0
    c b(@o0 x xVar);
}