package io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SerialDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<c> f98593a;

    public h() {
        this.f98593a = new AtomicReference<>();
    }

    @pb.g
    public c a() {
        c cVar = this.f98593a.get();
        return cVar == io.reactivex.internal.disposables.d.DISPOSED ? io.reactivex.internal.disposables.e.INSTANCE : cVar;
    }

    public boolean b(@pb.g c cVar) {
        return io.reactivex.internal.disposables.d.c(this.f98593a, cVar);
    }

    public boolean c(@pb.g c cVar) {
        return io.reactivex.internal.disposables.d.e(this.f98593a, cVar);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.disposables.d.a(this.f98593a);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return io.reactivex.internal.disposables.d.b(this.f98593a.get());
    }

    public h(@pb.g c cVar) {
        this.f98593a = new AtomicReference<>(cVar);
    }
}