package io.reactivex.internal.operators.single;

import io.reactivex.internal.operators.single.k0;
import io.reactivex.internal.operators.single.y0;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: SingleZipIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z0<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.q0<? extends T>> f103036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f103037b;

    /* JADX INFO: compiled from: SingleZipIterable.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = z0.this.f103037b.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public z0(Iterable<? extends io.reactivex.q0<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        this.f103036a = iterable;
        this.f103037b = oVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        io.reactivex.q0[] q0VarArr = new io.reactivex.q0[8];
        try {
            int i10 = 0;
            for (io.reactivex.q0<? extends T> q0Var : this.f103036a) {
                if (q0Var == null) {
                    io.reactivex.internal.disposables.e.l(new NullPointerException("One of the sources is null"), n0Var);
                    return;
                }
                if (i10 == q0VarArr.length) {
                    q0VarArr = (io.reactivex.q0[]) Arrays.copyOf(q0VarArr, (i10 >> 2) + i10);
                }
                int i11 = i10 + 1;
                q0VarArr[i10] = q0Var;
                i10 = i11;
            }
            if (i10 == 0) {
                io.reactivex.internal.disposables.e.l(new NoSuchElementException(), n0Var);
                return;
            }
            if (i10 == 1) {
                q0VarArr[0].subscribe(new k0.a(n0Var, new a()));
                return;
            }
            y0.b bVar = new y0.b(n0Var, i10, this.f103037b);
            n0Var.onSubscribe(bVar);
            for (int i12 = 0; i12 < i10 && !bVar.isDisposed(); i12++) {
                q0VarArr[i12].subscribe(bVar.f103021c[i12]);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}