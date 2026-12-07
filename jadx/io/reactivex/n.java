package io.reactivex;

/* JADX INFO: compiled from: FlowableEmitter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface n<T> extends k<T> {
    void a(@pb.g qb.f fVar);

    boolean b(@pb.f Throwable th);

    void c(@pb.g io.reactivex.disposables.c cVar);

    boolean isCancelled();

    long requested();

    @pb.f
    n<T> serialize();
}