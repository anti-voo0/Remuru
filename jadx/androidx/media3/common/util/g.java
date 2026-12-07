package androidx.media3.common.util;

import android.os.Looper;

/* JADX INFO: compiled from: BackgroundThreadStateHandler.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f48887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f48888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a<T> f48889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f48890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private T f48891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f48892f;

    /* JADX INFO: compiled from: BackgroundThreadStateHandler.java */
    public interface a<T> {
        void a(T t10, T t11);
    }

    public g(T t10, Looper looper, Looper looper2, k kVar, a<T> aVar) {
        this.f48887a = kVar.c(looper, null);
        this.f48888b = kVar.c(looper2, null);
        this.f48890d = t10;
        this.f48891e = t10;
        this.f48889c = aVar;
    }

    public static /* synthetic */ void a(final g gVar, com.google.common.base.t tVar) {
        final T t10 = (T) tVar.apply(gVar.f48891e);
        gVar.f48891e = t10;
        gVar.f(new Runnable() { // from class: androidx.media3.common.util.f
            @Override // java.lang.Runnable
            public final void run() {
                g.c(this.f48885a, t10);
            }
        });
    }

    public static /* synthetic */ void b(g gVar, Object obj) {
        if (gVar.f48892f == 0) {
            gVar.i(obj);
        }
    }

    public static /* synthetic */ void c(g gVar, Object obj) {
        int i10 = gVar.f48892f - 1;
        gVar.f48892f = i10;
        if (i10 == 0) {
            gVar.i(obj);
        }
    }

    private void f(Runnable runnable) {
        if (this.f48888b.k().getThread().isAlive()) {
            this.f48888b.l(runnable);
        }
    }

    private void i(T t10) {
        T t11 = this.f48890d;
        this.f48890d = t10;
        if (t11.equals(t10)) {
            return;
        }
        this.f48889c.a(t11, t10);
    }

    public T d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f48888b.k()) {
            return this.f48890d;
        }
        com.google.common.base.j0.g0(looperMyLooper == this.f48887a.k());
        return this.f48891e;
    }

    public void e(Runnable runnable) {
        if (this.f48887a.k().getThread().isAlive()) {
            this.f48887a.l(runnable);
        }
    }

    public void g(final T t10) {
        this.f48891e = t10;
        f(new Runnable() { // from class: androidx.media3.common.util.e
            @Override // java.lang.Runnable
            public final void run() {
                g.b(this.f48877a, t10);
            }
        });
    }

    public void h(com.google.common.base.t<T, T> tVar, final com.google.common.base.t<T, T> tVar2) {
        com.google.common.base.j0.g0(Looper.myLooper() == this.f48888b.k());
        this.f48892f++;
        e(new Runnable() { // from class: androidx.media3.common.util.d
            @Override // java.lang.Runnable
            public final void run() {
                g.a(this.f48872a, tVar2);
            }
        });
        i(tVar.apply(this.f48890d));
    }
}