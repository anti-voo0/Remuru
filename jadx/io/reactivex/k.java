package io.reactivex;

/* JADX INFO: compiled from: Emitter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface k<T> {
    void onComplete();

    void onError(@pb.f Throwable th);

    void onNext(@pb.f T t10);
}