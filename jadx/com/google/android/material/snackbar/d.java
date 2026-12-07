package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f80965e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f80966f = 1500;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f80967g = 2750;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static d f80968h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Object f80969a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Handler f80970b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private c f80971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private c f80972d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@o0 Message message) {
            if (message.what != 0) {
                return false;
            }
            d.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    interface b {
        void a();

        void b(int i10);
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final WeakReference<b> f80974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f80975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f80976c;

        c(int i10, b bVar) {
            this.f80974a = new WeakReference<>(bVar);
            this.f80975b = i10;
        }

        boolean a(@q0 b bVar) {
            return bVar != null && this.f80974a.get() == bVar;
        }
    }

    private d() {
    }

    private boolean a(@o0 c cVar, int i10) {
        b bVar = cVar.f80974a.get();
        if (bVar == null) {
            return false;
        }
        this.f80970b.removeCallbacksAndMessages(cVar);
        bVar.b(i10);
        return true;
    }

    static d c() {
        if (f80968h == null) {
            f80968h = new d();
        }
        return f80968h;
    }

    private boolean g(b bVar) {
        c cVar = this.f80971c;
        return cVar != null && cVar.a(bVar);
    }

    private boolean h(b bVar) {
        c cVar = this.f80972d;
        return cVar != null && cVar.a(bVar);
    }

    private void m(@o0 c cVar) {
        int i10 = cVar.f80975b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : f80967g;
        }
        this.f80970b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f80970b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    private void o() {
        c cVar = this.f80972d;
        if (cVar != null) {
            this.f80971c = cVar;
            this.f80972d = null;
            b bVar = cVar.f80974a.get();
            if (bVar != null) {
                bVar.a();
            } else {
                this.f80971c = null;
            }
        }
    }

    public void b(b bVar, int i10) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    a(this.f80971c, i10);
                } else if (h(bVar)) {
                    a(this.f80972d, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(@o0 c cVar) {
        synchronized (this.f80969a) {
            try {
                if (this.f80971c == cVar || this.f80972d == cVar) {
                    a(cVar, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean zG;
        synchronized (this.f80969a) {
            zG = g(bVar);
        }
        return zG;
    }

    public boolean f(b bVar) {
        boolean z10;
        synchronized (this.f80969a) {
            try {
                z10 = g(bVar) || h(bVar);
            } finally {
            }
        }
        return z10;
    }

    public void i(b bVar) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    this.f80971c = null;
                    if (this.f80972d != null) {
                        o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    m(this.f80971c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    c cVar = this.f80971c;
                    if (!cVar.f80976c) {
                        cVar.f80976c = true;
                        this.f80970b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(b bVar) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    c cVar = this.f80971c;
                    if (cVar.f80976c) {
                        cVar.f80976c = false;
                        m(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(int i10, b bVar) {
        synchronized (this.f80969a) {
            try {
                if (g(bVar)) {
                    c cVar = this.f80971c;
                    cVar.f80975b = i10;
                    this.f80970b.removeCallbacksAndMessages(cVar);
                    m(this.f80971c);
                    return;
                }
                if (h(bVar)) {
                    this.f80972d.f80975b = i10;
                } else {
                    this.f80972d = new c(i10, bVar);
                }
                c cVar2 = this.f80971c;
                if (cVar2 == null || !a(cVar2, 4)) {
                    this.f80971c = null;
                    o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}