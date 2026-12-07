package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableScalarXMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m3 {

    /* JADX INFO: compiled from: FlowableScalarXMap.java */
    static final class a<T, R> extends io.reactivex.l<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f99750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f99751b;

        a(T t10, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
            this.f99750a = t10;
            this.f99751b = oVar;
        }

        @Override // io.reactivex.l
        public void subscribeActual(org.reactivestreams.v<? super R> vVar) {
            try {
                org.reactivestreams.u<? extends R> uVarApply = this.f99751b.apply(this.f99750a);
                io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                org.reactivestreams.u<? extends R> uVar = uVarApply;
                if (!(uVar instanceof Callable)) {
                    uVar.subscribe(vVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) uVar).call();
                    if (objCall == null) {
                        io.reactivex.internal.subscriptions.g.a(vVar);
                    } else {
                        vVar.onSubscribe(new io.reactivex.internal.subscriptions.h(vVar, objCall));
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.subscriptions.g.b(th, vVar);
                }
            } catch (Throwable th2) {
                io.reactivex.internal.subscriptions.g.b(th2, vVar);
            }
        }
    }

    private m3() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> io.reactivex.l<U> a(T t10, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar) {
        return io.reactivex.plugins.a.P(new a(t10, oVar));
    }

    public static <T, R> boolean b(org.reactivestreams.u<T> uVar, org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        if (!(uVar instanceof Callable)) {
            return false;
        }
        try {
            a0.d dVar = (Object) ((Callable) uVar).call();
            if (dVar == null) {
                io.reactivex.internal.subscriptions.g.a(vVar);
                return true;
            }
            try {
                org.reactivestreams.u<? extends R> uVarApply = oVar.apply(dVar);
                io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                org.reactivestreams.u<? extends R> uVar2 = uVarApply;
                if (uVar2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) uVar2).call();
                        if (objCall == null) {
                            io.reactivex.internal.subscriptions.g.a(vVar);
                            return true;
                        }
                        vVar.onSubscribe(new io.reactivex.internal.subscriptions.h(vVar, objCall));
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        io.reactivex.internal.subscriptions.g.b(th, vVar);
                        return true;
                    }
                } else {
                    uVar2.subscribe(vVar);
                }
                return true;
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.internal.subscriptions.g.b(th2, vVar);
                return true;
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            io.reactivex.internal.subscriptions.g.b(th3, vVar);
            return true;
        }
    }
}