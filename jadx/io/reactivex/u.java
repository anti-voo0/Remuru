package io.reactivex;

/* JADX INFO: compiled from: MaybeEmitter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface u<T> {
    void a(@pb.g qb.f fVar);

    boolean b(@pb.f Throwable th);

    void c(@pb.g io.reactivex.disposables.c cVar);

    boolean isDisposed();

    void onComplete();

    void onError(@pb.f Throwable th);

    void onSuccess(@pb.f T t10);
}