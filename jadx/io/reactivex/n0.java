package io.reactivex;

/* JADX INFO: compiled from: SingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface n0<T> {
    void onError(@pb.f Throwable th);

    void onSubscribe(@pb.f io.reactivex.disposables.c cVar);

    void onSuccess(@pb.f T t10);
}