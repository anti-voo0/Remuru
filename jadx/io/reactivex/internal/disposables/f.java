package io.reactivex.internal.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements io.reactivex.disposables.c, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<io.reactivex.disposables.c> f98610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f98611b;

    public f() {
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean a(io.reactivex.disposables.c cVar) {
        if (!b(cVar)) {
            return false;
        }
        cVar.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean b(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "Disposable item is null");
        if (this.f98611b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f98611b) {
                    return false;
                }
                List<io.reactivex.disposables.c> list = this.f98610a;
                if (list != null && list.remove(cVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean c(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "d is null");
        if (!this.f98611b) {
            synchronized (this) {
                try {
                    if (!this.f98611b) {
                        List linkedList = this.f98610a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f98610a = linkedList;
                        }
                        linkedList.add(cVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        cVar.dispose();
        return false;
    }

    public boolean d(io.reactivex.disposables.c... cVarArr) {
        io.reactivex.internal.functions.b.g(cVarArr, "ds is null");
        if (!this.f98611b) {
            synchronized (this) {
                try {
                    if (!this.f98611b) {
                        List linkedList = this.f98610a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f98610a = linkedList;
                        }
                        for (io.reactivex.disposables.c cVar : cVarArr) {
                            io.reactivex.internal.functions.b.g(cVar, "d is null");
                            linkedList.add(cVar);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        for (io.reactivex.disposables.c cVar2 : cVarArr) {
            cVar2.dispose();
        }
        return false;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        if (this.f98611b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f98611b) {
                    return;
                }
                this.f98611b = true;
                List<io.reactivex.disposables.c> list = this.f98610a;
                this.f98610a = null;
                f(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        if (this.f98611b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f98611b) {
                    return;
                }
                List<io.reactivex.disposables.c> list = this.f98610a;
                this.f98610a = null;
                f(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void f(List<io.reactivex.disposables.c> list) {
        if (list == null) {
            return;
        }
        Iterator<io.reactivex.disposables.c> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                it.next().dispose();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw k.f((Throwable) arrayList.get(0));
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f98611b;
    }

    public f(io.reactivex.disposables.c... cVarArr) {
        io.reactivex.internal.functions.b.g(cVarArr, "resources is null");
        this.f98610a = new LinkedList();
        for (io.reactivex.disposables.c cVar : cVarArr) {
            io.reactivex.internal.functions.b.g(cVar, "Disposable item is null");
            this.f98610a.add(cVar);
        }
    }

    public f(Iterable<? extends io.reactivex.disposables.c> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "resources is null");
        this.f98610a = new LinkedList();
        for (io.reactivex.disposables.c cVar : iterable) {
            io.reactivex.internal.functions.b.g(cVar, "Disposable item is null");
            this.f98610a.add(cVar);
        }
    }
}