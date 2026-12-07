package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.operators.maybe.t1;
import io.reactivex.internal.operators.maybe.v0;
import java.util.Arrays;

/* JADX INFO: compiled from: MaybeZipIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u1<T, R> extends io.reactivex.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.y<? extends T>> f100914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f100915b;

    /* JADX INFO: compiled from: MaybeZipIterable.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = u1.this.f100915b.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public u1(Iterable<? extends io.reactivex.y<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        this.f100914a = iterable;
        this.f100915b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        io.reactivex.y[] yVarArr = new io.reactivex.y[8];
        try {
            int i10 = 0;
            for (io.reactivex.y<? extends T> yVar : this.f100914a) {
                if (yVar == null) {
                    io.reactivex.internal.disposables.e.h(new NullPointerException("One of the sources is null"), vVar);
                    return;
                }
                if (i10 == yVarArr.length) {
                    yVarArr = (io.reactivex.y[]) Arrays.copyOf(yVarArr, (i10 >> 2) + i10);
                }
                int i11 = i10 + 1;
                yVarArr[i10] = yVar;
                i10 = i11;
            }
            if (i10 == 0) {
                io.reactivex.internal.disposables.e.b(vVar);
                return;
            }
            if (i10 == 1) {
                yVarArr[0].subscribe(new v0.a(vVar, new a()));
                return;
            }
            t1.b bVar = new t1.b(vVar, i10, this.f100915b);
            vVar.onSubscribe(bVar);
            for (int i12 = 0; i12 < i10 && !bVar.isDisposed(); i12++) {
                yVarArr[i12].subscribe(bVar.f100907c[i12]);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.h(th, vVar);
        }
    }
}