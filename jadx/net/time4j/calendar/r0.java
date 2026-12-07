package net.time4j.calendar;

import androidx.collection.n3;
import net.time4j.engine.h;
import net.time4j.engine.r;
import net.time4j.g1;

/* JADX INFO: compiled from: WeekdayInMonthElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class r0<T extends net.time4j.engine.r<T> & net.time4j.engine.h> extends net.time4j.calendar.service.j<T> implements g0<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f113361j = Integer.MAX_VALUE;
    private static final long serialVersionUID = 4275169663905222176L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient net.time4j.engine.q<Integer> f113362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient net.time4j.engine.q<g1> f113363i;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WeekdayInMonthElement.java */
    static class a<T extends net.time4j.engine.r<T> & net.time4j.engine.h> implements net.time4j.engine.e0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0<T> f113364a;

        a(r0<T> r0Var) {
            this.f113364a = r0Var;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)I */
        private int f(net.time4j.engine.r rVar) {
            int iS = rVar.s(((r0) this.f113364a).f113362h);
            while (true) {
                int i10 = iS + 7;
                if (i10 > ((Integer) rVar.p(((r0) this.f113364a).f113362h)).intValue()) {
                    return net.time4j.base.c.a(iS - 1, 7) + 1;
                }
                iS = i10;
            }
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
            return null;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Lnet/time4j/engine/q<*>; */
        public net.time4j.engine.q b(net.time4j.engine.r rVar) {
            return null;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Lnet/time4j/engine/q<*>; */
        public net.time4j.engine.q c(net.time4j.engine.r rVar) {
            return null;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)I */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(net.time4j.engine.r rVar) {
            return net.time4j.base.c.a(rVar.s(((r0) this.f113364a).f113362h) - 1, 7) + 1;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(net.time4j.engine.r rVar) {
            return Integer.valueOf(f(rVar));
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
        public Integer j(net.time4j.engine.r rVar) {
            return 1;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer p(net.time4j.engine.r rVar) {
            return Integer.valueOf(getInt(rVar));
        }

        /* JADX WARN: Incorrect types in method signature: (TT;I)Z */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean k(net.time4j.engine.r rVar, int i10) {
            return i10 >= 1 && i10 <= f(rVar);
        }

        /* JADX WARN: Incorrect types in method signature: (TT;Ljava/lang/Integer;)Z */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public boolean l(net.time4j.engine.r rVar, Integer num) {
            return num != null && k(rVar, num.intValue());
        }

        /* JADX WARN: Incorrect return type in method signature: (TT;IZ)TT; */
        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.r d(net.time4j.engine.r rVar, int i10, boolean z10) {
            if (!k(rVar, i10)) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid value: ", i10));
            }
            g1 g1Var = (g1) rVar.v(((r0) this.f113364a).f113363i);
            r0<T> r0Var = this.f113364a;
            r0Var.getClass();
            return rVar.K(new b(r0Var, i10, g1Var));
        }

        /* JADX WARN: Incorrect return type in method signature: (TT;Ljava/lang/Integer;Z)TT; */
        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.r o(net.time4j.engine.r rVar, Integer num, boolean z10) {
            if (num != null) {
                return d(rVar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
            return null;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: WeekdayInMonthElement.java */
    private static class b<T extends net.time4j.engine.r<T> & net.time4j.engine.h> implements net.time4j.engine.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0<T> f113365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f113366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g1 f113367c;

        b(r0<T> r0Var, int i10, g1 g1Var) {
            if (g1Var == null) {
                throw new NullPointerException("Missing value.");
            }
            this.f113365a = r0Var;
            this.f113366b = i10;
            this.f113367c = g1Var;
        }

        /* JADX WARN: Incorrect return type in method signature: (TT;)TT; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.r apply(net.time4j.engine.r rVar) {
            long jA;
            g1 g1Var = (g1) rVar.v(((r0) this.f113365a).f113363i);
            int iS = rVar.s(((r0) this.f113365a).f113362h);
            if (this.f113366b == n3.f6103c) {
                int iIntValue = ((Integer) rVar.p(((r0) this.f113365a).f113362h)).intValue() - iS;
                int iD = (iIntValue % 7) + g1Var.d();
                if (iD > 7) {
                    iD -= 7;
                }
                int iD2 = this.f113367c.d() - iD;
                jA = iIntValue + iD2;
                if (iD2 > 0) {
                    jA -= 7;
                }
            } else {
                jA = ((this.f113366b - ((long) (net.time4j.base.c.a((iS + r2) - 1, 7) + 1))) * 7) + ((long) (this.f113367c.d() - g1Var.d()));
            }
            return rVar.I(net.time4j.engine.b0.UTC, ((net.time4j.engine.h) rVar).d() + jA);
        }
    }

    /* JADX INFO: compiled from: WeekdayInMonthElement.java */
    private static class c<T extends net.time4j.engine.r<T>> implements net.time4j.engine.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f113368a;

        c(boolean z10) {
            this.f113368a = z10;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T apply(T t10) {
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            long jLongValue = ((Long) t10.v(b0Var)).longValue();
            return (T) t10.I(b0Var, this.f113368a ? jLongValue - 7 : jLongValue + 7);
        }
    }

    r0(Class<T> cls, net.time4j.engine.q<Integer> qVar, net.time4j.engine.q<g1> qVar2) {
        super("WEEKDAY_IN_MONTH", cls, 1, qVar.y0().intValue() / 7, 'F', new c(true), new c(false));
        this.f113362h = qVar;
        this.f113363i = qVar2;
    }

    static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> net.time4j.engine.a0<T, Integer> V(r0<T> r0Var) {
        return new a(r0Var);
    }

    @Override // net.time4j.calendar.g0
    public net.time4j.engine.v<T> I(int i10, g1 g1Var) {
        return new b(this, i10, g1Var);
    }

    @Override // net.time4j.calendar.g0
    public net.time4j.engine.v<T> j(g1 g1Var) {
        return new b(this, 1, g1Var);
    }

    @Override // net.time4j.calendar.g0
    public net.time4j.engine.v<T> n(g1 g1Var) {
        return new b(this, Integer.MAX_VALUE, g1Var);
    }
}