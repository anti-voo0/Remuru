package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.i0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ListenerSet.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b0<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f48822k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final k f48823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f48824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final x f48825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final b<T> f48826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f48827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f48828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<Runnable> f48829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f48830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("releasedLock")
    private boolean f48831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f48832j;

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface a<T> {
        void invoke(T t10);
    }

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface b<T> {
        void a(T t10, androidx.media3.common.i0 i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ListenerSet.java */
    static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f48833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i0.b f48834b = new i0.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f48835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f48836d;

        public c(T t10) {
            this.f48833a = t10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(@androidx.annotation.q0 b<T> bVar) {
            this.f48836d = true;
            if (bVar == null || !this.f48835c) {
                return;
            }
            this.f48835c = false;
            bVar.a(this.f48833a, this.f48834b.e());
        }

        public void b(int i10, a<T> aVar) {
            if (this.f48836d) {
                return;
            }
            if (i10 != -1) {
                this.f48834b.a(i10);
            }
            this.f48835c = true;
            aVar.invoke(this.f48833a);
        }

        public void c(b<T> bVar) {
            if (this.f48836d || !this.f48835c) {
                return;
            }
            androidx.media3.common.i0 i0VarE = this.f48834b.e();
            this.f48834b = new i0.b();
            this.f48835c = false;
            bVar.a(this.f48833a, i0VarE);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f48833a.equals(((c) obj).f48833a);
        }

        public int hashCode() {
            return this.f48833a.hashCode();
        }
    }

    public b0(Looper looper) {
        this(looper.getThread());
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(i10, aVar);
        }
    }

    public static /* synthetic */ boolean b(b0 b0Var, Message message) {
        b0Var.j(message);
        return true;
    }

    private boolean j(Message message) {
        b<T> bVar = this.f48826d;
        bVar.getClass();
        Iterator<c<T>> it = this.f48827e.iterator();
        while (it.hasNext()) {
            it.next().c(bVar);
            x xVar = this.f48825c;
            xVar.getClass();
            if (xVar.d(1)) {
                break;
            }
        }
        return true;
    }

    private void t() {
        if (this.f48832j) {
            com.google.common.base.j0.g0(k());
        }
    }

    public void c(T t10) {
        t10.getClass();
        synchronized (this.f48830h) {
            try {
                if (this.f48831i) {
                    return;
                }
                this.f48827e.add(new c<>(t10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        t();
        Iterator<c<T>> it = this.f48827e.iterator();
        while (it.hasNext()) {
            it.next().d(this.f48826d);
        }
        this.f48827e.clear();
    }

    @androidx.annotation.j
    public b0<T> e(Looper looper) {
        return f(looper, this.f48823a, this.f48826d);
    }

    @androidx.annotation.j
    public b0<T> f(Looper looper, @androidx.annotation.q0 k kVar, @androidx.annotation.q0 b<T> bVar) {
        com.google.common.base.j0.g0(kVar != null || bVar == null);
        return new b0<>(this.f48827e, looper, looper.getThread(), kVar, bVar, this.f48832j);
    }

    @androidx.annotation.j
    public b0<T> g(Looper looper, @androidx.annotation.q0 b<T> bVar) {
        return f(looper, this.f48823a, bVar);
    }

    @androidx.annotation.j
    public b0<T> h(k kVar) {
        x xVar = this.f48825c;
        return xVar != null ? f(xVar.k(), kVar, this.f48826d) : new b0<>(this.f48827e, null, this.f48824b, kVar, null, this.f48832j);
    }

    public void i() {
        t();
        if (this.f48829g.isEmpty()) {
            return;
        }
        if (this.f48826d != null) {
            x xVar = this.f48825c;
            xVar.getClass();
            if (!xVar.d(1)) {
                x xVar2 = this.f48825c;
                xVar2.h(xVar2.c(1));
            }
        }
        boolean zIsEmpty = this.f48828f.isEmpty();
        this.f48828f.addAll(this.f48829g);
        this.f48829g.clear();
        if (zIsEmpty) {
            while (!this.f48828f.isEmpty()) {
                this.f48828f.peekFirst().run();
                this.f48828f.removeFirst();
            }
        }
    }

    public boolean k() {
        return Thread.currentThread() == this.f48824b;
    }

    public void l(final int i10, final a<T> aVar) {
        t();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f48827e);
        this.f48829g.add(new Runnable() { // from class: androidx.media3.common.util.a0
            @Override // java.lang.Runnable
            public final void run() {
                b0.a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void m(a<T> aVar) {
        l(-1, aVar);
    }

    public void n() {
        t();
        synchronized (this.f48830h) {
            this.f48831i = true;
        }
        Iterator<c<T>> it = this.f48827e.iterator();
        while (it.hasNext()) {
            it.next().d(this.f48826d);
        }
        this.f48827e.clear();
    }

    public void o(T t10) {
        t();
        for (c<T> cVar : this.f48827e) {
            if (cVar.f48833a.equals(t10)) {
                cVar.d(this.f48826d);
                this.f48827e.remove(cVar);
            }
        }
    }

    public void p(int i10, a<T> aVar) {
        l(i10, aVar);
        i();
    }

    public void q(a<T> aVar) {
        p(-1, aVar);
    }

    @Deprecated
    public void r(boolean z10) {
        this.f48832j = z10;
    }

    public int s() {
        t();
        return this.f48827e.size();
    }

    public b0(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public b0(Looper looper, k kVar, @androidx.annotation.q0 b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), kVar, bVar, true);
    }

    private b0(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, @androidx.annotation.q0 Looper looper, Thread thread, @androidx.annotation.q0 k kVar, @androidx.annotation.q0 b<T> bVar, boolean z10) {
        this.f48823a = kVar;
        this.f48824b = thread;
        this.f48827e = copyOnWriteArraySet;
        this.f48826d = bVar;
        this.f48830h = new Object();
        this.f48828f = new ArrayDeque<>();
        this.f48829g = new ArrayDeque<>();
        if (looper != null && kVar != null && bVar != null) {
            this.f48825c = kVar.c(looper, new Handler.Callback() { // from class: androidx.media3.common.util.z
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    b0.b(this.f49145a, message);
                    return true;
                }
            });
        } else {
            this.f48825c = null;
        }
        this.f48832j = z10;
    }
}