package io.reactivex;

/* JADX INFO: compiled from: ObservableEmitter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface d0<T> extends k<T> {
    void a(@pb.g qb.f fVar);

    boolean b(@pb.f Throwable th);

    void c(@pb.g io.reactivex.disposables.c cVar);

    boolean isDisposed();

    @pb.f
    d0<T> serialize();
}