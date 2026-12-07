package io.reactivex.internal.subscriptions;

import org.reactivestreams.v;
import rb.l;

/* JADX INFO: compiled from: EmptySubscription.java */
/* JADX INFO: loaded from: classes7.dex */
public enum g implements l<Object> {
    INSTANCE;

    public static void a(v<?> vVar) {
        vVar.onSubscribe(INSTANCE);
        vVar.onComplete();
    }

    public static void b(Throwable th, v<?> vVar) {
        vVar.onSubscribe(INSTANCE);
        vVar.onError(th);
    }

    @Override // org.reactivestreams.w
    public void cancel() {
    }

    @Override // rb.o
    public void clear() {
    }

    @Override // rb.k
    public int e(int i10) {
        return i10 & 2;
    }

    @Override // rb.o
    public boolean f(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rb.o
    public boolean isEmpty() {
        return true;
    }

    @Override // rb.o
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rb.o
    @pb.g
    public Object poll() {
        return null;
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        j.j(j10);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }
}