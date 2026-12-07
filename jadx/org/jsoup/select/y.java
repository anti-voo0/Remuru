package org.jsoup.select;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.function.Function;
import org.jsoup.nodes.b0;

/* JADX INFO: compiled from: StructuralEvaluator.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class y extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k f117239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f117240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadLocal<IdentityHashMap<org.jsoup.nodes.v, IdentityHashMap<org.jsoup.nodes.v, Boolean>>> f117241c = ThreadLocal.withInitial(new w());

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class a extends y {
        public a(k kVar) {
            super(kVar);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() * 8;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            if (oVar == vVar) {
                return false;
            }
            do {
                vVar = vVar.D0();
                if (vVar == null) {
                    return false;
                }
                if (m(oVar, vVar)) {
                    return true;
                }
            } while (vVar != oVar);
            return false;
        }

        public String toString() {
            return String.format("%s ", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class b extends y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final org.jsoup.internal.q<org.jsoup.nodes.w<org.jsoup.nodes.v>> f117242e = new org.jsoup.internal.q<>(new z());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f117243d;

        public b(k kVar) {
            super(kVar);
            this.f117243d = o(kVar);
        }

        public static /* synthetic */ org.jsoup.nodes.w n() {
            return new org.jsoup.nodes.w(new b0(""), org.jsoup.nodes.v.class);
        }

        private static boolean o(k kVar) {
            if (kVar instanceof org.jsoup.select.e) {
                ArrayList arrayList = ((org.jsoup.select.e) kVar).f117189a;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    k kVar2 = (k) obj;
                    if ((kVar2 instanceof g) || (kVar2 instanceof d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() * 10;
        }

        @Override // org.jsoup.select.y, org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            if (this.f117243d) {
                for (org.jsoup.nodes.o oVarJ2 = oVar2.j2(); oVarJ2 != null; oVarJ2 = oVarJ2.p0()) {
                    if (oVarJ2 != oVar2 && this.f117239a.f(oVar2, oVarJ2)) {
                        return true;
                    }
                }
            }
            org.jsoup.nodes.w wVar = (org.jsoup.nodes.w) f117242e.b();
            wVar.e(oVar2);
            while (wVar.hasNext()) {
                try {
                    org.jsoup.nodes.v next = wVar.next();
                    if (next != oVar2 && this.f117239a.h(oVar2, next)) {
                        return true;
                    }
                } finally {
                    f117242e.d(wVar);
                }
            }
            f117242e.d(wVar);
            return false;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class c extends y {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final ArrayList<k> f117244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f117245e;

        public c(k kVar) {
            super(kVar);
            ArrayList<k> arrayList = new ArrayList<>();
            this.f117244d = arrayList;
            this.f117245e = 2;
            arrayList.add(kVar);
            this.f117245e += kVar.e();
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117245e;
        }

        @Override // org.jsoup.select.y, org.jsoup.select.k
        protected void i() {
            ArrayList<k> arrayList = this.f117244d;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                k kVar = arrayList.get(i10);
                i10++;
                kVar.i();
            }
            super.i();
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            if (vVar == oVar) {
                return false;
            }
            for (int size = this.f117244d.size() - 1; size >= 0; size--) {
                if (vVar == null || !this.f117244d.get(size).h(oVar, vVar)) {
                    return false;
                }
                vVar = vVar.D0();
            }
            return true;
        }

        void n(k kVar) {
            this.f117244d.add(kVar);
            this.f117245e += kVar.e();
            this.f117240b = kVar.j() | this.f117240b;
        }

        public String toString() {
            return org.jsoup.internal.w.q(this.f117244d, " > ");
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class d extends y {
        public d(k kVar) {
            super(kVar);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() + 2;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            if (oVar == vVar) {
                return false;
            }
            org.jsoup.nodes.v vVarK0 = this.f117240b ? vVar.K0() : vVar.J0();
            return vVarK0 != null && m(oVar, vVarK0);
        }

        public String toString() {
            return String.format("%s + ", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class e extends y {
        public e(k kVar) {
            super(kVar);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() + 2;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            return this.f117239a.h(oVar, vVar);
        }

        public String toString() {
            return String.format(":is(%s)", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class f extends y {
        public f(k kVar) {
            super(kVar);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() + 2;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            return !m(oVar, vVar);
        }

        public String toString() {
            return String.format(":not(%s)", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class g extends y {
        public g(k kVar) {
            super(kVar);
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return this.f117239a.e() * 3;
        }

        @Override // org.jsoup.select.y
        boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
            if (oVar == vVar) {
                return false;
            }
            for (org.jsoup.nodes.v vVarY = vVar.Y(); vVarY != null && vVarY != vVar; vVarY = vVarY.q0()) {
                if (m(oVar, vVarY)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ~ ", this.f117239a);
        }
    }

    /* JADX INFO: compiled from: StructuralEvaluator.java */
    static class h extends k {
        h() {
        }

        @Override // org.jsoup.select.k
        protected int e() {
            return 1;
        }

        @Override // org.jsoup.select.k
        public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            return oVar == oVar2;
        }

        public String toString() {
            return ">";
        }
    }

    public y(k kVar) {
        this.f117239a = kVar;
        this.f117240b = kVar.j();
    }

    @Override // org.jsoup.select.k
    public boolean f(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        return l(oVar, oVar2);
    }

    @Override // org.jsoup.select.k
    boolean g(org.jsoup.nodes.o oVar, org.jsoup.nodes.u uVar) {
        return l(oVar, uVar);
    }

    @Override // org.jsoup.select.k
    protected void i() {
        this.f117241c.get().clear();
        this.f117239a.i();
    }

    @Override // org.jsoup.select.k
    boolean j() {
        return this.f117240b;
    }

    abstract boolean l(org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar);

    boolean m(final org.jsoup.nodes.o oVar, org.jsoup.nodes.v vVar) {
        return this.f117241c.get().computeIfAbsent(oVar, org.jsoup.internal.f.e()).computeIfAbsent(vVar, new Function() { // from class: org.jsoup.select.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f117237a.f117239a.h(oVar, (org.jsoup.nodes.v) obj));
            }
        }).booleanValue();
    }
}