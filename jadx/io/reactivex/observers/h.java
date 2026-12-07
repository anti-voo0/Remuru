package io.reactivex.observers;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ResourceCompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h implements io.reactivex.f, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<io.reactivex.disposables.c> f103408a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.reactivex.internal.disposables.f f103409b = new io.reactivex.internal.disposables.f();

    public final void a(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "resource is null");
        this.f103409b.c(cVar);
    }

    protected void b() {
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        if (io.reactivex.internal.disposables.d.a(this.f103408a)) {
            this.f103409b.dispose();
        }
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return io.reactivex.internal.disposables.d.b(this.f103408a.get());
    }

    @Override // io.reactivex.f
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.util.i.c(this.f103408a, cVar, getClass());
    }
}