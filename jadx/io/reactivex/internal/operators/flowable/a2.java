package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableLift.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a2<R, T> extends a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.p<? extends R, ? super T> f98994b;

    public a2(io.reactivex.l<T> lVar, io.reactivex.p<? extends R, ? super T> pVar) {
        super(lVar);
        this.f98994b = pVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        try {
            org.reactivestreams.v<? super Object> vVarA = this.f98994b.a(vVar);
            if (vVarA != null) {
                this.f98956a.subscribe(vVarA);
                return;
            }
            throw new NullPointerException("Operator " + this.f98994b + " returned a null Subscriber");
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}