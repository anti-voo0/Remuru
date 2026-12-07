package io.reactivex.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;

/* JADX INFO: compiled from: SafeObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i0<? super T> f103416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.reactivex.disposables.c f103417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f103418c;

    public l(@pb.f i0<? super T> i0Var) {
        this.f103416a = i0Var;
    }

    void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f103416a.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
            try {
                this.f103416a.onError(nullPointerException);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
        }
    }

    void b() {
        this.f103418c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f103416a.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
            try {
                this.f103416a.onError(nullPointerException);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.plugins.a.Y(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.f103417b.dispose();
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103417b.isDisposed();
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f103418c) {
            return;
        }
        this.f103418c = true;
        if (this.f103417b == null) {
            a();
            return;
        }
        try {
            this.f103416a.onComplete();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }

    @Override // io.reactivex.i0
    public void onError(@pb.f Throwable th) {
        if (this.f103418c) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103418c = true;
        if (this.f103417b != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f103416a.onError(th);
                return;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(new CompositeException(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f103416a.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
            try {
                this.f103416a.onError(new CompositeException(th, nullPointerException));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(new CompositeException(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            io.reactivex.plugins.a.Y(new CompositeException(th, nullPointerException, th4));
        }
    }

    @Override // io.reactivex.i0
    public void onNext(@pb.f T t10) {
        if (this.f103418c) {
            return;
        }
        if (this.f103417b == null) {
            b();
            return;
        }
        if (t10 == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f103417b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(new CompositeException(nullPointerException, th));
                return;
            }
        }
        try {
            this.f103416a.onNext(t10);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            try {
                this.f103417b.dispose();
                onError(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                onError(new CompositeException(th2, th3));
            }
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f103417b, cVar)) {
            this.f103417b = cVar;
            try {
                this.f103416a.onSubscribe(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f103418c = true;
                try {
                    cVar.dispose();
                    io.reactivex.plugins.a.Y(th);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.plugins.a.Y(new CompositeException(th, th2));
                }
            }
        }
    }
}