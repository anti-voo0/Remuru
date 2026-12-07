package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes3.dex */
class k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f61754c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f61755d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f61756e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f61757f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f61758g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f61759h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f61760i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f61761j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f61762k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f61763l = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f61764m = 64;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f61765n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f61766o = 256;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f61767p = 512;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f61768q = 1024;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f61769r = 12;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f61770s = 4096;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f61771t = 8192;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f61772u = 16384;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f61773v = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f61774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f61775b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61776a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61779d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f61780e;

        a() {
        }

        void a(int i10) {
            this.f61776a = i10 | this.f61776a;
        }

        boolean b() {
            int i10 = this.f61776a;
            if ((i10 & 7) != 0 && (i10 & c(this.f61779d, this.f61777b)) == 0) {
                return false;
            }
            int i11 = this.f61776a;
            if ((i11 & org.objectweb.asm.w.Y1) != 0 && (i11 & (c(this.f61779d, this.f61778c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f61776a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f61780e, this.f61777b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f61776a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f61780e, this.f61778c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f61776a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f61777b = i10;
            this.f61778c = i11;
            this.f61779d = i12;
            this.f61780e = i13;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        View a(int i10);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    k0(b bVar) {
        this.f61774a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iB = this.f61774a.b();
        int iC = this.f61774a.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewA = this.f61774a.a(i10);
            this.f61775b.e(iB, iC, this.f61774a.d(viewA), this.f61774a.e(viewA));
            if (i12 != 0) {
                this.f61775b.d();
                this.f61775b.a(i12);
                if (this.f61775b.b()) {
                    return viewA;
                }
            }
            if (i13 != 0) {
                this.f61775b.d();
                this.f61775b.a(i13);
                if (this.f61775b.b()) {
                    view = viewA;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f61775b.e(this.f61774a.b(), this.f61774a.c(), this.f61774a.d(view), this.f61774a.e(view));
        if (i10 == 0) {
            return false;
        }
        this.f61775b.d();
        this.f61775b.a(i10);
        return this.f61775b.b();
    }
}