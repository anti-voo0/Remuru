package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableLift.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.h f98954b;

    public y(io.reactivex.i iVar, io.reactivex.h hVar) {
        this.f98953a = iVar;
        this.f98954b = hVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        try {
            this.f98953a.subscribe(this.f98954b.a(fVar));
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
        }
    }
}