package io.reactivex;

/* JADX INFO: compiled from: CompletableEmitter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface e {
    void a(@pb.g qb.f fVar);

    boolean b(@pb.f Throwable th);

    void c(@pb.g io.reactivex.disposables.c cVar);

    boolean isDisposed();

    void onComplete();

    void onError(@pb.f Throwable th);
}