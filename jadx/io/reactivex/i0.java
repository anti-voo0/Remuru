package io.reactivex;

/* JADX INFO: compiled from: Observer.java */
/* JADX INFO: loaded from: classes7.dex */
public interface i0<T> {
    void onComplete();

    void onError(@pb.f Throwable th);

    void onNext(@pb.f T t10);

    void onSubscribe(@pb.f io.reactivex.disposables.c cVar);
}