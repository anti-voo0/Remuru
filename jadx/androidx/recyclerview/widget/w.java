package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.j0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MessageThreadUtil.java */
/* JADX INFO: loaded from: classes3.dex */
class w<T> implements i0<T> {

    /* JADX INFO: compiled from: MessageThreadUtil.java */
    class a implements i0.b<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f61953f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f61954g = 2;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f61955h = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f61956a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f61957b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f61958c = new RunnableC0576a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0.b f61959d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MessageThreadUtil.java */
        class RunnableC0576a implements Runnable {
            RunnableC0576a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVarA = a.this.f61956a.a();
                while (dVarA != null) {
                    int i10 = dVarA.f61978b;
                    if (i10 == 1) {
                        a.this.f61959d.a(dVarA.f61979c, dVarA.f61980d);
                    } else if (i10 == 2) {
                        a.this.f61959d.c(dVarA.f61979c, (j0.a) dVarA.f61984h);
                    } else if (i10 == 3) {
                        a.this.f61959d.b(dVarA.f61979c, dVarA.f61980d);
                    }
                    dVarA = a.this.f61956a.a();
                }
            }
        }

        a(i0.b bVar) {
            this.f61959d = bVar;
        }

        private void d(d dVar) {
            this.f61956a.c(dVar);
            this.f61957b.post(this.f61958c);
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void a(int i10, int i11) {
            d(d.a(1, i10, i11));
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void b(int i10, int i11) {
            d(d.a(3, i10, i11));
        }

        @Override // androidx.recyclerview.widget.i0.b
        public void c(int i10, j0.a<T> aVar) {
            d(d.c(2, i10, aVar));
        }
    }

    /* JADX INFO: compiled from: MessageThreadUtil.java */
    class b implements i0.a<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f61962g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f61963h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f61964i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f61965j = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f61966a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f61967b = AsyncTask.THREAD_POOL_EXECUTOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AtomicBoolean f61968c = new AtomicBoolean(false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Runnable f61969d = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ i0.a f61970e;

        /* JADX INFO: compiled from: MessageThreadUtil.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    d dVarA = b.this.f61966a.a();
                    if (dVarA == null) {
                        b.this.f61968c.set(false);
                        return;
                    }
                    int i10 = dVarA.f61978b;
                    if (i10 == 1) {
                        b.this.f61966a.b(1);
                        b.this.f61970e.c(dVarA.f61979c);
                    } else if (i10 == 2) {
                        b.this.f61966a.b(2);
                        b.this.f61966a.b(3);
                        b.this.f61970e.a(dVarA.f61979c, dVarA.f61980d, dVarA.f61981e, dVarA.f61982f, dVarA.f61983g);
                    } else if (i10 == 3) {
                        b.this.f61970e.b(dVarA.f61979c, dVarA.f61980d);
                    } else if (i10 == 4) {
                        b.this.f61970e.d((j0.a) dVarA.f61984h);
                    }
                }
            }
        }

        b(i0.a aVar) {
            this.f61970e = aVar;
        }

        private void e() {
            if (this.f61968c.compareAndSet(false, true)) {
                this.f61967b.execute(this.f61969d);
            }
        }

        private void f(d dVar) {
            this.f61966a.c(dVar);
            e();
        }

        private void g(d dVar) {
            this.f61966a.d(dVar);
            e();
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void a(int i10, int i11, int i12, int i13, int i14) {
            g(d.b(2, i10, i11, i12, i13, i14, null));
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void b(int i10, int i11) {
            f(d.a(3, i10, i11));
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void c(int i10) {
            g(d.c(1, i10, null));
        }

        @Override // androidx.recyclerview.widget.i0.a
        public void d(j0.a<T> aVar) {
            f(d.c(4, 0, aVar));
        }
    }

    /* JADX INFO: compiled from: MessageThreadUtil.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f61973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f61974b = new Object();

        c() {
        }

        d a() {
            synchronized (this.f61974b) {
                try {
                    d dVar = this.f61973a;
                    if (dVar == null) {
                        return null;
                    }
                    this.f61973a = dVar.f61977a;
                    return dVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i10) {
            d dVar;
            synchronized (this.f61974b) {
                while (true) {
                    try {
                        dVar = this.f61973a;
                        if (dVar == null || dVar.f61978b != i10) {
                            break;
                        }
                        this.f61973a = dVar.f61977a;
                        dVar.d();
                    } finally {
                    }
                }
                if (dVar != null) {
                    d dVar2 = dVar.f61977a;
                    while (dVar2 != null) {
                        d dVar3 = dVar2.f61977a;
                        if (dVar2.f61978b == i10) {
                            dVar.f61977a = dVar3;
                            dVar2.d();
                        } else {
                            dVar = dVar2;
                        }
                        dVar2 = dVar3;
                    }
                }
            }
        }

        void c(d dVar) {
            synchronized (this.f61974b) {
                try {
                    d dVar2 = this.f61973a;
                    if (dVar2 == null) {
                        this.f61973a = dVar;
                        return;
                    }
                    while (true) {
                        d dVar3 = dVar2.f61977a;
                        if (dVar3 == null) {
                            dVar2.f61977a = dVar;
                            return;
                        }
                        dVar2 = dVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void d(d dVar) {
            synchronized (this.f61974b) {
                dVar.f61977a = this.f61973a;
                this.f61973a = dVar;
            }
        }
    }

    /* JADX INFO: compiled from: MessageThreadUtil.java */
    static class d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static d f61975i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f61976j = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f61977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f61982f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f61983g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f61984h;

        d() {
        }

        static d a(int i10, int i11, int i12) {
            return b(i10, i11, i12, 0, 0, 0, null);
        }

        static d b(int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
            d dVar;
            synchronized (f61976j) {
                try {
                    dVar = f61975i;
                    if (dVar == null) {
                        dVar = new d();
                    } else {
                        f61975i = dVar.f61977a;
                        dVar.f61977a = null;
                    }
                    dVar.f61978b = i10;
                    dVar.f61979c = i11;
                    dVar.f61980d = i12;
                    dVar.f61981e = i13;
                    dVar.f61982f = i14;
                    dVar.f61983g = i15;
                    dVar.f61984h = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dVar;
        }

        static d c(int i10, int i11, Object obj) {
            return b(i10, i11, 0, 0, 0, 0, obj);
        }

        void d() {
            this.f61977a = null;
            this.f61983g = 0;
            this.f61982f = 0;
            this.f61981e = 0;
            this.f61980d = 0;
            this.f61979c = 0;
            this.f61978b = 0;
            this.f61984h = null;
            synchronized (f61976j) {
                try {
                    d dVar = f61975i;
                    if (dVar != null) {
                        this.f61977a = dVar;
                    }
                    f61975i = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    w() {
    }

    @Override // androidx.recyclerview.widget.i0
    public i0.b<T> a(i0.b<T> bVar) {
        return new a(bVar);
    }

    @Override // androidx.recyclerview.widget.i0
    public i0.a<T> b(i0.a<T> aVar) {
        return new b(aVar);
    }
}