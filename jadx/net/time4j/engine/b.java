package net.time4j.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.time4j.engine.a;
import net.time4j.engine.j0;
import net.time4j.engine.n0;
import net.time4j.engine.w;

/* JADX INFO: compiled from: AbstractMetric.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<U extends w, P extends net.time4j.engine.a<U>> implements l0<U, P>, Comparator<U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f113447c = 1000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double f113448d = 1209600.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<U> f113449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f113450b;

    /* JADX INFO: renamed from: net.time4j.engine.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMetric.java */
    private static class C1234b<U extends w, P extends net.time4j.engine.a<U>> implements l0<U, P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<U, P> f113451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f113452b;

        @Override // net.time4j.engine.l0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <T extends m0<? super U, T>> P a(T t10, T t11) {
            return (P) this.f113451a.p(t10, t11, this.f113452b);
        }

        @Override // net.time4j.engine.l0
        public l0<U, P> d() {
            return this;
        }

        private C1234b(b<U, P> bVar) {
            this.f113451a = bVar;
            int size = ((b) bVar).f113449a.size() - 1;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                } else if (Double.compare(((w) ((b) this.f113451a).f113449a.get(size)).getLength(), b.f113448d) > 0) {
                    break;
                } else {
                    size--;
                }
            }
            this.f113452b = size;
        }
    }

    protected b(boolean z10, U... uArr) {
        this(Arrays.asList(uArr), z10);
    }

    private static <U> n0.a<U> A(List<n0.a<U>> list, U u10) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            n0.a<U> aVar = list.get(i10);
            if (aVar.b().equals(u10)) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends m0<? super U, T>> double C(j0<? super U, T> j0Var, U u10) {
        return j0Var.k0(u10);
    }

    private <T extends m0<? super U, T>> void D(j0<? super U, T> j0Var, List<U> list, List<n0.a<U>> list2) {
        n0.a aVarA;
        j0Var.getClass();
        j0.b bVar = new j0.b();
        for (int size = list.size() - 1; size >= 0; size--) {
            if (size > 0) {
                U u10 = list.get(size);
                U u11 = list.get(size - 1);
                long jY = y(j0Var, u11, u10);
                if (jY < 1000000 && j0Var.w0(u11, u10) && (aVarA = A(list2, u10)) != null) {
                    long jA = aVarA.a();
                    long j10 = jA / jY;
                    if (j10 > 0) {
                        long j11 = jA % jY;
                        if (j11 == 0) {
                            K(list2, u10);
                        } else {
                            H(list2, bVar, j11, u10);
                        }
                        n0.a aVarA2 = A(list2, u11);
                        if (aVarA2 == null) {
                            H(list2, bVar, j10, u11);
                        } else {
                            H(list2, bVar, net.time4j.base.c.f(aVarA2.a(), j10), u11);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <U> void H(List<n0.a<U>> list, Comparator<? super U> comparator, long j10, U u10) {
        n0.a<U> aVarC = n0.a.c(j10, u10);
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            U uB = list.get(i11).b();
            if (uB.equals(u10)) {
                list.set(i11, aVarC);
                return;
            }
            if (i10 == i11 && comparator.compare(uB, u10) < 0) {
                i10++;
            }
        }
        list.add(i10, aVarC);
    }

    private static <U> void K(List<n0.a<U>> list, U u10) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).b().equals(u10)) {
                list.remove(i10);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends m0<? super U, T>> P p(T t10, T t11, int i10) {
        m0 m0Var;
        boolean z10;
        m0 m0Var2 = t11;
        if (m0Var2.equals(t10)) {
            return (P) u();
        }
        int i11 = 0;
        if (t10.compareTo(t11) > 0) {
            m0Var = t10;
            z10 = true;
        } else {
            m0Var = m0Var2;
            z10 = false;
            m0Var2 = t10;
        }
        ArrayList arrayList = new ArrayList(10);
        j0<? super U, T> j0VarZ = t10.z();
        int size = this.f113449a.size();
        while (i11 < size) {
            U u10 = this.f113449a.get(i11);
            if (j0VarZ.k0(u10) >= 1.0d || i11 >= size - 1) {
                int i12 = i11 + 1;
                long jY = 1;
                while (i12 < size) {
                    U u11 = this.f113449a.get(i12);
                    jY *= y(j0VarZ, u10, u11);
                    if (jY >= 1000000 || !j0VarZ.w0(u10, u11)) {
                        break;
                    }
                    i12++;
                    u10 = u11;
                }
                i11 = i12 - 1;
                long jU = m0Var2.U(m0Var, u10);
                if (jU < 0) {
                    throw new IllegalStateException("Implementation error: Cannot compute timespan due to illegal negative timespan amounts.");
                }
                while (jU > 0) {
                    m0 m0VarS = m0Var2.S(jU, u10);
                    if (i11 > i10 || i11 == size - 1 || m0VarS.Q(jU, u10).equals(m0Var2)) {
                        arrayList.add(L(n0.a.c(jU, u10)));
                        m0Var2 = m0VarS;
                        break;
                    }
                    jU--;
                }
            }
            i11++;
        }
        if (this.f113450b) {
            D(j0VarZ, this.f113449a, arrayList);
        }
        return (P) v(arrayList, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T extends m0<? super U, T>> long y(j0<? super U, T> j0Var, U u10, U u11) {
        return Math.round(j0Var.k0(u10) / j0Var.k0(u11));
    }

    protected n0.a<U> L(n0.a<U> aVar) {
        return aVar;
    }

    @Override // net.time4j.engine.l0
    public l0<U, P> d() {
        return new C1234b();
    }

    @Override // net.time4j.engine.l0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <T extends m0<? super U, T>> P a(T t10, T t11) {
        return (P) p(t10, t11, -1);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public int compare(U u10, U u11) {
        return Double.compare(u11.getLength(), u10.getLength());
    }

    protected abstract P u();

    protected abstract P v(List<n0.a<U>> list, boolean z10);

    protected b(boolean z10, Collection<? extends U> collection) {
        this(new ArrayList(collection), z10);
    }

    private b(List<U> list, boolean z10) {
        if (!list.isEmpty()) {
            Collections.sort(list, this);
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                U u10 = list.get(i10);
                i10++;
                for (int i11 = i10; i11 < size; i11++) {
                    if (u10.equals(list.get(i11))) {
                        throw new IllegalArgumentException("Duplicate unit: " + u10);
                    }
                }
            }
            this.f113449a = Collections.unmodifiableList(list);
            this.f113450b = z10;
            return;
        }
        throw new IllegalArgumentException("Missing units.");
    }
}