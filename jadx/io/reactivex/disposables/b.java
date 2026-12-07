package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.k;
import io.reactivex.internal.util.s;
import java.util.ArrayList;

/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements c, io.reactivex.internal.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    s<c> f98587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f98588b;

    public b() {
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean a(@pb.f c cVar) {
        if (!b(cVar)) {
            return false;
        }
        cVar.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean b(@pb.f c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "disposables is null");
        if (this.f98588b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f98588b) {
                    return false;
                }
                s<c> sVar = this.f98587a;
                if (sVar != null && sVar.e(cVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // io.reactivex.internal.disposables.c
    public boolean c(@pb.f c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "disposable is null");
        if (!this.f98588b) {
            synchronized (this) {
                try {
                    if (!this.f98588b) {
                        s<c> sVar = this.f98587a;
                        if (sVar == null) {
                            sVar = new s<>();
                            this.f98587a = sVar;
                        }
                        sVar.a(cVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        cVar.dispose();
        return false;
    }

    public boolean d(@pb.f c... cVarArr) {
        io.reactivex.internal.functions.b.g(cVarArr, "disposables is null");
        if (!this.f98588b) {
            synchronized (this) {
                try {
                    if (!this.f98588b) {
                        s<c> sVar = this.f98587a;
                        if (sVar == null) {
                            sVar = new s<>(cVarArr.length + 1);
                            this.f98587a = sVar;
                        }
                        for (c cVar : cVarArr) {
                            io.reactivex.internal.functions.b.g(cVar, "A Disposable in the disposables array is null");
                            sVar.a(cVar);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        for (c cVar2 : cVarArr) {
            cVar2.dispose();
        }
        return false;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        if (this.f98588b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f98588b) {
                    return;
                }
                this.f98588b = true;
                s<c> sVar = this.f98587a;
                this.f98587a = null;
                f(sVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        if (this.f98588b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f98588b) {
                    return;
                }
                s<c> sVar = this.f98587a;
                this.f98587a = null;
                f(sVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void f(s<c> sVar) {
        if (sVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : sVar.b()) {
            if (obj instanceof c) {
                try {
                    ((c) obj).dispose();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw k.f((Throwable) arrayList.get(0));
        }
    }

    public int g() {
        if (this.f98588b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f98588b) {
                    return 0;
                }
                s<c> sVar = this.f98587a;
                return sVar != null ? sVar.g() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f98588b;
    }

    public b(@pb.f c... cVarArr) {
        io.reactivex.internal.functions.b.g(cVarArr, "disposables is null");
        this.f98587a = new s<>(cVarArr.length + 1);
        for (c cVar : cVarArr) {
            io.reactivex.internal.functions.b.g(cVar, "A Disposable in the disposables array is null");
            this.f98587a.a(cVar);
        }
    }

    public b(@pb.f Iterable<? extends c> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "disposables is null");
        this.f98587a = new s<>();
        for (c cVar : iterable) {
            io.reactivex.internal.functions.b.g(cVar, "A Disposable item in the disposables sequence is null");
            this.f98587a.a(cVar);
        }
    }
}