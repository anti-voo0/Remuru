package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes3.dex */
class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f61635f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f61636g = "ChildrenHelper";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f61637h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f61638i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f61639j = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f61640a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f61644e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61643d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f61641b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f61642c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f61645c = 64;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f61646d = Long.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f61647a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f61648b;

        a() {
        }

        private void c() {
            if (this.f61648b == null) {
                this.f61648b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f61647a &= ~(1 << i10);
                return;
            }
            a aVar = this.f61648b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f61648b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f61647a) : Long.bitCount(this.f61647a & ((1 << i10) - 1));
            }
            if (i10 < 64) {
                return Long.bitCount(this.f61647a & ((1 << i10) - 1));
            }
            return Long.bitCount(this.f61647a) + aVar.b(i10 - 64);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f61647a & (1 << i10)) != 0;
            }
            c();
            return this.f61648b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f61648b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f61647a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f61647a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f61648b != null) {
                c();
                this.f61648b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f61648b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f61647a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f61647a = j12;
            long j13 = j10 - 1;
            this.f61647a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f61648b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f61648b.f(0);
            }
            return z10;
        }

        void g() {
            this.f61647a = 0L;
            a aVar = this.f61648b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f61647a |= 1 << i10;
            } else {
                c();
                this.f61648b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f61648b == null) {
                return Long.toBinaryString(this.f61647a);
            }
            return this.f61648b.toString() + "xx" + Long.toBinaryString(this.f61647a);
        }
    }

    /* JADX INFO: compiled from: ChildHelper.java */
    interface b {
        View a(int i10);

        void b(View view);

        int c();

        RecyclerView.e0 d(View view);

        void e(View view, int i10);

        void f();

        void g(View view, int i10, ViewGroup.LayoutParams layoutParams);

        void h(int i10);

        int i(View view);

        void j(View view);

        void k(int i10);
    }

    g(b bVar) {
        this.f61640a = bVar;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iC = this.f61640a.c();
        int i11 = i10;
        while (i11 < iC) {
            int iB = i10 - (i11 - this.f61641b.b(i11));
            if (iB == 0) {
                while (this.f61641b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f61642c.add(view);
        this.f61640a.b(view);
    }

    private boolean t(View view) {
        if (!this.f61642c.remove(view)) {
            return false;
        }
        this.f61640a.j(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int iC = i10 < 0 ? this.f61640a.c() : h(i10);
        this.f61641b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f61640a.e(view, iC);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iC = i10 < 0 ? this.f61640a.c() : h(i10);
        this.f61641b.e(iC, z10);
        if (z10) {
            l(view);
        }
        this.f61640a.g(view, iC, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f61641b.f(iH);
        this.f61640a.h(iH);
    }

    View e(int i10) {
        int size = this.f61642c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f61642c.get(i11);
            RecyclerView.e0 e0VarD = this.f61640a.d(view);
            if (e0VarD.getLayoutPosition() == i10 && !e0VarD.isInvalid() && !e0VarD.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f61640a.a(h(i10));
    }

    int g() {
        return this.f61640a.c() - this.f61642c.size();
    }

    View i(int i10) {
        return this.f61640a.a(i10);
    }

    int j() {
        return this.f61640a.c();
    }

    void k(View view) {
        int i10 = this.f61640a.i(view);
        if (i10 >= 0) {
            this.f61641b.h(i10);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int i10 = this.f61640a.i(view);
        if (i10 == -1 || this.f61641b.d(i10)) {
            return -1;
        }
        return i10 - this.f61641b.b(i10);
    }

    boolean n(View view) {
        return this.f61642c.contains(view);
    }

    void o() {
        this.f61641b.g();
        for (int size = this.f61642c.size() - 1; size >= 0; size--) {
            this.f61640a.j(this.f61642c.get(size));
            this.f61642c.remove(size);
        }
        this.f61640a.f();
    }

    void p(View view) {
        int i10 = this.f61643d;
        if (i10 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f61643d = 1;
            this.f61644e = view;
            int i11 = this.f61640a.i(view);
            if (i11 >= 0) {
                if (this.f61641b.f(i11)) {
                    t(view);
                }
                this.f61640a.k(i11);
            }
            this.f61643d = 0;
            this.f61644e = null;
        } catch (Throwable th) {
            this.f61643d = 0;
            this.f61644e = null;
            throw th;
        }
    }

    void q(int i10) {
        int i11 = this.f61643d;
        if (i11 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iH = h(i10);
            View viewA = this.f61640a.a(iH);
            if (viewA != null) {
                this.f61643d = 1;
                this.f61644e = viewA;
                if (this.f61641b.f(iH)) {
                    t(viewA);
                }
                this.f61640a.k(iH);
            }
            this.f61643d = 0;
            this.f61644e = null;
        } catch (Throwable th) {
            this.f61643d = 0;
            this.f61644e = null;
            throw th;
        }
    }

    boolean r(View view) {
        int i10 = this.f61643d;
        if (i10 == 1) {
            if (this.f61644e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f61643d = 2;
            int i11 = this.f61640a.i(view);
            if (i11 == -1) {
                t(view);
                return true;
            }
            if (!this.f61641b.d(i11)) {
                return false;
            }
            this.f61641b.f(i11);
            t(view);
            this.f61640a.k(i11);
            return true;
        } finally {
            this.f61643d = 0;
        }
    }

    void s(View view) {
        int i10 = this.f61640a.i(view);
        if (i10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f61641b.d(i10)) {
            this.f61641b.a(i10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f61641b.toString() + ", hidden list:" + this.f61642c.size();
    }
}