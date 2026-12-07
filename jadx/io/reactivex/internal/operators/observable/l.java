package io.reactivex.internal.operators.observable;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: ObservableBlockingSubscribe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l {
    private l() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void a(io.reactivex.g0<? extends T> g0Var) {
        io.reactivex.internal.util.f fVar = new io.reactivex.internal.util.f(1);
        io.reactivex.internal.observers.u uVar = new io.reactivex.internal.observers.u(io.reactivex.internal.functions.a.h(), fVar, fVar, io.reactivex.internal.functions.a.h());
        g0Var.b(uVar);
        io.reactivex.internal.util.e.a(fVar, uVar);
        Throwable th = fVar.f103350a;
        if (th != null) {
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    public static <T> void b(io.reactivex.g0<? extends T> g0Var, io.reactivex.i0<? super T> i0Var) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        io.reactivex.internal.observers.i iVar = new io.reactivex.internal.observers.i(linkedBlockingQueue);
        i0Var.onSubscribe(iVar);
        g0Var.b(iVar);
        while (!iVar.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e10) {
                    iVar.dispose();
                    i0Var.onError(e10);
                    return;
                }
            }
            if (iVar.isDisposed() || objPoll == io.reactivex.internal.observers.i.f98674c || io.reactivex.internal.util.q.c(objPoll, i0Var)) {
                return;
            }
        }
    }

    public static <T> void c(io.reactivex.g0<? extends T> g0Var, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar) {
        io.reactivex.internal.functions.b.g(gVar, "onNext is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        b(g0Var, new io.reactivex.internal.observers.u(gVar, gVar2, aVar, io.reactivex.internal.functions.a.h()));
    }
}