package org.reactivestreams;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public interface v<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t10);

    void onSubscribe(w wVar);
}