package net.time4j.engine;

import androidx.collection.n3;
import java.util.Iterator;
import java.util.List;
import net.time4j.engine.n0;
import net.time4j.engine.w;

/* JADX INFO: compiled from: AbstractDuration.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<U extends w> implements n0<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f113446a = 1000000;

    private <T extends m0<? super U, T>> T g(T t10, n0<U> n0Var, boolean z10) {
        j0 j0VarZ = t10.z();
        List<n0.a<U>> listF = n0Var.f();
        boolean zD = n0Var.d();
        if (z10) {
            zD = !n0Var.d();
        }
        if (zD) {
            int size = listF.size() - 1;
            T t11 = t10;
            while (size >= 0) {
                n0.a<U> aVar = listF.get(size);
                U uB = aVar.b();
                long jA = aVar.a();
                size--;
                while (size >= 0) {
                    n0.a<U> aVar2 = listF.get(size);
                    U uB2 = aVar2.b();
                    long jA2 = aVar2.a();
                    long jI = i(j0VarZ, uB2, uB);
                    if (Double.isNaN(jI) || jA2 >= n3.f6103c || jI <= 1 || jI >= 1000000 || !j0VarZ.w0(uB2, uB)) {
                        break;
                    }
                    jA = net.time4j.base.c.f(jA, net.time4j.base.c.i(jA2, jI));
                    size--;
                }
                t11 = (T) t11.S(net.time4j.base.c.k(jA), uB);
            }
            return t11;
        }
        int size2 = listF.size();
        int i10 = 0;
        T t12 = t10;
        while (i10 < size2) {
            n0.a<U> aVar3 = listF.get(i10);
            U uB3 = aVar3.b();
            long jA3 = aVar3.a();
            i10++;
            while (i10 < size2) {
                n0.a<U> aVar4 = listF.get(i10);
                U uB4 = aVar4.b();
                long jI2 = i(j0VarZ, uB3, uB4);
                if (Double.isNaN(jI2) || jA3 >= n3.f6103c || jI2 <= 1 || jI2 >= 1000000 || !j0VarZ.w0(uB3, uB4)) {
                    break;
                }
                jA3 = net.time4j.base.c.f(aVar4.a(), net.time4j.base.c.i(jA3, jI2));
                i10++;
                uB3 = uB4;
            }
            t12 = (T) t12.S(jA3, uB3);
        }
        return t12;
    }

    private static <U> long i(j0<U, ?> j0Var, U u10, U u11) {
        return Math.round(j0Var.k0(u10) / j0Var.k0(u11));
    }

    @Override // net.time4j.engine.n0
    public final <T extends m0<? super U, T>> T a(T t10) {
        return (T) g(t10, this, true);
    }

    @Override // net.time4j.engine.n0
    public final <T extends m0<? super U, T>> T b(T t10) {
        return (T) g(t10, this, false);
    }

    @Override // net.time4j.engine.n0
    public boolean c() {
        return (d() || isEmpty()) ? false : true;
    }

    @Override // net.time4j.engine.n0
    public boolean h(U u10) {
        Iterator<n0.a<U>> it = f().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n0.a<U> next = it.next();
            if (next.b().equals(u10)) {
                if (next.a() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // net.time4j.engine.n0
    public boolean isEmpty() {
        List<n0.a<U>> listF = f();
        int size = listF.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listF.get(i10).a() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // net.time4j.engine.n0
    public long j(U u10) {
        for (n0.a<U> aVar : f()) {
            if (aVar.b().equals(u10)) {
                return aVar.a();
            }
        }
        return 0L;
    }

    public abstract a<U> k();

    public String toString() {
        if (isEmpty()) {
            return "PT0S";
        }
        StringBuilder sb2 = new StringBuilder();
        if (d()) {
            sb2.append(org.objectweb.asm.signature.b.f117578c);
        }
        sb2.append('P');
        int size = f().size();
        for (int i10 = 0; i10 < size; i10++) {
            n0.a<U> aVar = f().get(i10);
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(aVar.a());
            sb2.append('{');
            sb2.append(aVar.b());
            sb2.append('}');
        }
        return sb2.toString();
    }
}