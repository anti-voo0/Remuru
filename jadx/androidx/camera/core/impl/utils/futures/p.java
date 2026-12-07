package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.concurrent.futures.d;
import androidx.core.util.t;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListFuture.java */
/* JADX INFO: loaded from: classes.dex */
class p<V> implements t1<List<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    List<? extends t1<? extends V>> f4804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    List<V> f4805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final AtomicInteger f4807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final t1<List<V>> f4808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d.a<List<V>> f4809f;

    /* JADX INFO: compiled from: ListFuture.java */
    class a implements d.c<List<V>> {
        a() {
        }

        @Override // androidx.concurrent.futures.d.c
        public Object a(@o0 d.a<List<V>> aVar) {
            t.o(p.this.f4809f == null, "The result can only set once!");
            p.this.f4809f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            pVar.f4805b = null;
            pVar.f4804a = null;
        }
    }

    /* JADX INFO: compiled from: ListFuture.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t1 f4813b;

        c(int i10, t1 t1Var) {
            this.f4812a = i10;
            this.f4813b = t1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.e(this.f4812a, this.f4813b);
        }
    }

    p(@o0 List<? extends t1<? extends V>> list, boolean z10, @o0 Executor executor) {
        list.getClass();
        this.f4804a = list;
        this.f4805b = new ArrayList(list.size());
        this.f4806c = z10;
        this.f4807d = new AtomicInteger(list.size());
        this.f4808e = androidx.concurrent.futures.d.a(new a());
        d(executor);
    }

    private void a() throws InterruptedException {
        List<? extends t1<? extends V>> list = this.f4804a;
        if (list == null || isDone()) {
            return;
        }
        for (t1<? extends V> t1Var : list) {
            while (!t1Var.isDone()) {
                try {
                    t1Var.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f4806c) {
                        return;
                    }
                }
            }
        }
    }

    private void d(@o0 Executor executor) {
        addListener(new b(), androidx.camera.core.impl.utils.executor.c.b());
        if (this.f4804a.isEmpty()) {
            this.f4809f.c(new ArrayList(this.f4805b));
            return;
        }
        for (int i10 = 0; i10 < this.f4804a.size(); i10++) {
            this.f4805b.add(null);
        }
        List<? extends t1<? extends V>> list = this.f4804a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            t1<? extends V> t1Var = list.get(i11);
            t1Var.addListener(new c(i11, t1Var), executor);
        }
    }

    @Override // com.google.common.util.concurrent.t1
    public void addListener(@o0 Runnable runnable, @o0 Executor executor) {
        this.f4808e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    @q0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws ExecutionException, InterruptedException {
        a();
        return this.f4808e.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f4808e.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends t1<? extends V>> list = this.f4804a;
        if (list != null) {
            Iterator<? extends t1<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f4808e.cancel(z10);
    }

    void e(int i10, @o0 Future<? extends V> future) {
        d.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.f4805b;
        if (isDone() || list == null) {
            t.o(this.f4806c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        t.o(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i10, (V) n.m(future));
                        int iDecrementAndGet = this.f4807d.decrementAndGet();
                        t.o(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet == 0) {
                            List<V> list2 = this.f4805b;
                            if (list2 != null) {
                                this.f4809f.c(new ArrayList(list2));
                            } else {
                                t.o(isDone(), null);
                            }
                        }
                    } catch (ExecutionException e10) {
                        if (this.f4806c) {
                            this.f4809f.f(e10.getCause());
                        }
                        int iDecrementAndGet2 = this.f4807d.decrementAndGet();
                        t.o(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List<V> list3 = this.f4805b;
                            if (list3 != null) {
                                aVar = this.f4809f;
                                arrayList = new ArrayList(list3);
                                aVar.c(arrayList);
                                return;
                            }
                            t.o(isDone(), null);
                        }
                    }
                } catch (RuntimeException e11) {
                    if (this.f4806c) {
                        this.f4809f.f(e11);
                    }
                    int iDecrementAndGet3 = this.f4807d.decrementAndGet();
                    t.o(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet3 == 0) {
                        List<V> list4 = this.f4805b;
                        if (list4 != null) {
                            aVar = this.f4809f;
                            arrayList = new ArrayList(list4);
                            aVar.c(arrayList);
                            return;
                        }
                        t.o(isDone(), null);
                    }
                }
            } catch (Error e12) {
                this.f4809f.f(e12);
                int iDecrementAndGet4 = this.f4807d.decrementAndGet();
                t.o(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet4 == 0) {
                    List<V> list5 = this.f4805b;
                    if (list5 != null) {
                        aVar = this.f4809f;
                        arrayList = new ArrayList(list5);
                        aVar.c(arrayList);
                        return;
                    }
                    t.o(isDone(), null);
                }
            } catch (CancellationException unused) {
                if (this.f4806c) {
                    cancel(false);
                }
                int iDecrementAndGet5 = this.f4807d.decrementAndGet();
                t.o(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.f4805b;
                    if (list6 != null) {
                        aVar = this.f4809f;
                        arrayList = new ArrayList(list6);
                        aVar.c(arrayList);
                        return;
                    }
                    t.o(isDone(), null);
                }
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.f4807d.decrementAndGet();
            t.o(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f4805b;
                if (list7 != null) {
                    this.f4809f.c(new ArrayList(list7));
                } else {
                    t.o(isDone(), null);
                }
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f4808e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f4808e.isDone();
    }
}