package io.reactivex.internal.operators.mixed;

import io.reactivex.i0;
import io.reactivex.internal.operators.maybe.n1;
import io.reactivex.internal.operators.single.v0;
import io.reactivex.q0;
import io.reactivex.y;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ScalarXMapZHelper.java */
/* JADX INFO: loaded from: classes7.dex */
final class r {
    private r() {
        throw new IllegalStateException("No instances!");
    }

    static <T> boolean a(Object obj, qb.o<? super T, ? extends io.reactivex.i> oVar, io.reactivex.f fVar) {
        io.reactivex.i iVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a0.d dVar = (Object) ((Callable) obj).call();
            if (dVar != null) {
                io.reactivex.i iVarApply = oVar.apply(dVar);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                iVar = iVarApply;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                io.reactivex.internal.disposables.e.a(fVar);
            } else {
                iVar.subscribe(fVar);
            }
            return true;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.g(th, fVar);
            return true;
        }
    }

    static <T, R> boolean b(Object obj, qb.o<? super T, ? extends y<? extends R>> oVar, i0<? super R> i0Var) {
        y<? extends R> yVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a0.d dVar = (Object) ((Callable) obj).call();
            if (dVar != null) {
                y<? extends R> yVarApply = oVar.apply(dVar);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                yVar = yVarApply;
            } else {
                yVar = null;
            }
            if (yVar == null) {
                io.reactivex.internal.disposables.e.d(i0Var);
            } else {
                yVar.subscribe(n1.h8(i0Var));
            }
            return true;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
            return true;
        }
    }

    static <T, R> boolean c(Object obj, qb.o<? super T, ? extends q0<? extends R>> oVar, i0<? super R> i0Var) {
        q0<? extends R> q0Var;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            a0.d dVar = (Object) ((Callable) obj).call();
            if (dVar != null) {
                q0<? extends R> q0VarApply = oVar.apply(dVar);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                q0Var = q0VarApply;
            } else {
                q0Var = null;
            }
            if (q0Var == null) {
                io.reactivex.internal.disposables.e.d(i0Var);
            } else {
                q0Var.subscribe(v0.h8(i0Var));
            }
            return true;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
            return true;
        }
    }
}