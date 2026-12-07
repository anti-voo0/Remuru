package io.reactivex;

/* JADX INFO: compiled from: MaybeObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface v<T> {
    void onComplete();

    void onError(@pb.f Throwable th);

    void onSubscribe(@pb.f io.reactivex.disposables.c cVar);

    void onSuccess(@pb.f T t10);
}