package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: GapWorker.java */
/* JADX INFO: loaded from: classes3.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ThreadLocal<n> f61842e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static Comparator<c> f61843f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f61845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f61846c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<RecyclerView> f61844a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<c> f61847d = new ArrayList<>();

    /* JADX INFO: compiled from: GapWorker.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f61855d;
            if ((recyclerView == null) != (cVar2.f61855d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f61852a;
            if (z10 != cVar2.f61852a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f61853b - cVar.f61853b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f61854c - cVar2.f61854c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.LayoutManager.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f61850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61851d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f61851d;
            int i13 = i12 * 2;
            int[] iArr = this.f61850c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f61850c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f61850c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f61850c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f61851d++;
        }

        void b() {
            int[] iArr = this.f61850c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f61851d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f61851d = 0;
            int[] iArr = this.f61850c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f61346n;
            if (recyclerView.f61345m == null || layoutManager == null || !layoutManager.M0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f61335e.q()) {
                    layoutManager.x(recyclerView.f61345m.getItemCount(), this);
                }
            } else if (!recyclerView.Y0()) {
                layoutManager.w(this.f61848a, this.f61849b, recyclerView.M2, this);
            }
            int i10 = this.f61851d;
            if (i10 > layoutManager.f61378m) {
                layoutManager.f61378m = i10;
                layoutManager.f61379n = z10;
                recyclerView.f61331c.Q();
            }
        }

        boolean d(int i10) {
            if (this.f61850c != null) {
                int i11 = this.f61851d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f61850c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f61848a = i10;
            this.f61849b = i11;
        }
    }

    /* JADX INFO: compiled from: GapWorker.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f61855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61856e;

        c() {
        }

        public void a() {
            this.f61852a = false;
            this.f61853b = 0;
            this.f61854c = 0;
            this.f61855d = null;
            this.f61856e = 0;
        }
    }

    n() {
    }

    private void b() {
        c cVar;
        int size = this.f61844a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f61844a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.L2.c(recyclerView, false);
                i10 += recyclerView.L2.f61851d;
            }
        }
        this.f61847d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f61844a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.L2;
                int iAbs = Math.abs(bVar.f61849b) + Math.abs(bVar.f61848a);
                for (int i14 = 0; i14 < bVar.f61851d * 2; i14 += 2) {
                    if (i12 >= this.f61847d.size()) {
                        cVar = new c();
                        this.f61847d.add(cVar);
                    } else {
                        cVar = this.f61847d.get(i12);
                    }
                    int[] iArr = bVar.f61850c;
                    int i15 = iArr[i14 + 1];
                    cVar.f61852a = i15 <= iAbs;
                    cVar.f61853b = iAbs;
                    cVar.f61854c = i15;
                    cVar.f61855d = recyclerView2;
                    cVar.f61856e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f61847d, f61843f);
    }

    private void c(c cVar, long j10) {
        RecyclerView.e0 e0VarI = i(cVar.f61855d, cVar.f61856e, cVar.f61852a ? Long.MAX_VALUE : j10);
        if (e0VarI == null || e0VarI.mNestedRecyclerView == null || !e0VarI.isBound() || e0VarI.isInvalid()) {
            return;
        }
        h(e0VarI.mNestedRecyclerView.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f61847d.size(); i10++) {
            c cVar = this.f61847d.get(i10);
            if (cVar.f61855d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.f61337f.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.e0 e0VarB0 = RecyclerView.B0(recyclerView.f61337f.i(i11));
            if (e0VarB0.mPosition == i10 && !e0VarB0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(@q0 RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.F && recyclerView.f61337f.j() != 0) {
            recyclerView.N1();
        }
        b bVar = recyclerView.L2;
        bVar.c(recyclerView, true);
        if (bVar.f61851d != 0) {
            try {
                androidx.core.os.q0.b("RV Nested Prefetch");
                recyclerView.M2.k(recyclerView.f61345m);
                for (int i10 = 0; i10 < bVar.f61851d * 2; i10 += 2) {
                    i(recyclerView, bVar.f61850c[i10], j10);
                }
                Trace.endSection();
            } catch (Throwable th) {
                androidx.core.os.q0.d();
                throw th;
            }
        }
    }

    private RecyclerView.e0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.f61331c;
        try {
            recyclerView.x1();
            RecyclerView.e0 e0VarO = vVar.O(i10, false, j10);
            if (e0VarO != null) {
                if (!e0VarO.isBound() || e0VarO.isInvalid()) {
                    vVar.a(e0VarO, false);
                } else {
                    vVar.H(e0VarO.itemView);
                }
            }
            recyclerView.z1(false);
            return e0VarO;
        } catch (Throwable th) {
            recyclerView.z1(false);
            throw th;
        }
    }

    public void a(RecyclerView recyclerView) {
        if (RecyclerView.f61308h3 && this.f61844a.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f61844a.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.f61308h3 && !this.f61844a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f61845b == 0) {
                this.f61845b = recyclerView.P0();
                recyclerView.post(this);
            }
        }
        recyclerView.L2.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        boolean zRemove = this.f61844a.remove(recyclerView);
        if (RecyclerView.f61308h3 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.q0.b("RV Prefetch");
            if (this.f61844a.isEmpty()) {
                this.f61845b = 0L;
                Trace.endSection();
                return;
            }
            int size = this.f61844a.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                RecyclerView recyclerView = this.f61844a.get(i10);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f61845b = 0L;
                Trace.endSection();
            } else {
                g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f61846c);
                this.f61845b = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f61845b = 0L;
            androidx.core.os.q0.d();
            throw th;
        }
    }
}