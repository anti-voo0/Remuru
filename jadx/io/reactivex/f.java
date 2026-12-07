package io.reactivex;

/* JADX INFO: compiled from: CompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void onComplete();

    void onError(@pb.f Throwable th);

    void onSubscribe(@pb.f io.reactivex.disposables.c cVar);
}