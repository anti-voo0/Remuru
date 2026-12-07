package net.time4j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CalendarUnit.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h implements x {
    private static final /* synthetic */ h[] $VALUES;
    public static final h CENTURIES;
    public static final h DAYS;
    public static final h DECADES;
    public static final h MILLENNIA;
    public static final h MONTHS;
    public static final h QUARTERS;
    public static final h WEEKS;
    public static final h YEARS;
    private final x co;
    private final x eof;
    private final x joda;
    private final x kld;
    private final x nvd;
    private final x ui;

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum a extends h {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 3.1556952E10d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'I';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum b extends h {
        b(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 3.1556952E9d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'C';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum c extends h {
        c(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 3.1556952E8d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'E';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum d extends h {
        d(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 3.1556952E7d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'Y';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum e extends h {
        e(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 7889238.0d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'Q';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum f extends h {
        f(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 2629746.0d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'M';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    enum g extends h {
        g(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 604800.0d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'W';
        }
    }

    /* JADX INFO: renamed from: net.time4j.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarUnit.java */
    enum C1240h extends h {
        C1240h(String str, int i10) {
            super(str, i10, null);
        }

        @Override // net.time4j.engine.w
        public double getLength() {
            return 86400.0d;
        }

        @Override // net.time4j.z
        public char l() {
            return 'D';
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113876a;

        static {
            int[] iArr = new int[h.values().length];
            f113876a = iArr;
            try {
                iArr[h.WEEKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113876a[h.DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113876a[h.MILLENNIA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113876a[h.CENTURIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113876a[h.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113876a[h.YEARS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f113876a[h.QUARTERS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113876a[h.MONTHS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: CalendarUnit.java */
    static class j<T extends net.time4j.engine.r<T>> implements net.time4j.engine.o0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f113877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f113878b;

        j(h hVar) {
            this(hVar, 0);
        }

        private static long e(l0 l0Var, l0 l0Var2) {
            return l0Var.l() == l0Var2.l() ? l0Var2.j1() - l0Var.j1() : l0Var2.k1() - l0Var.k1();
        }

        private long f(l0 l0Var, l0 l0Var2) {
            long jL1 = l0Var2.l1() - l0Var.l1();
            int i10 = this.f113878b;
            if (i10 != 5 && i10 != 2 && i10 != 6) {
                return (jL1 <= 0 || l0Var2.w() >= l0Var.w()) ? (jL1 >= 0 || l0Var2.w() <= l0Var.w()) ? jL1 : jL1 + 1 : jL1 - 1;
            }
            h hVar = h.MONTHS;
            return (jL1 <= 0 || !l0.Z0(hVar, l0Var, jL1, i10).n(l0Var2)) ? (jL1 >= 0 || !l0.Z0(hVar, l0Var, jL1, this.f113878b).h(l0Var2)) ? jL1 : jL1 + 1 : jL1 - 1;
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public T b(T t10, long j10) {
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            return (T) t10.J(qVar, l0.Z0(this.f113877a, (l0) t10.v(qVar), j10, this.f113878b));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(T t10, T t11) {
            long jE;
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            l0 l0Var2 = (l0) t11.v(qVar);
            switch (i.f113876a[this.f113877a.ordinal()]) {
                case 1:
                    jE = e(l0Var, l0Var2) / 7;
                    break;
                case 2:
                    jE = e(l0Var, l0Var2);
                    break;
                case 3:
                    jE = f(l0Var, l0Var2) / 12000;
                    break;
                case 4:
                    jE = f(l0Var, l0Var2) / 1200;
                    break;
                case 5:
                    jE = f(l0Var, l0Var2) / 120;
                    break;
                case 6:
                    jE = f(l0Var, l0Var2) / 12;
                    break;
                case 7:
                    jE = f(l0Var, l0Var2) / 3;
                    break;
                case 8:
                    jE = f(l0Var, l0Var2);
                    break;
                default:
                    throw new UnsupportedOperationException(this.f113877a.name());
            }
            if (jE == 0) {
                return jE;
            }
            net.time4j.engine.q<m0> qVar2 = m0.f114111r;
            if (!t10.o(qVar2) || !t11.o(qVar2)) {
                return jE;
            }
            h hVar = this.f113877a;
            if (hVar != h.DAYS && ((l0) l0Var.S(jE, hVar)).W(l0Var2) != 0) {
                return jE;
            }
            m0 m0Var = (m0) t10.v(qVar2);
            m0 m0Var2 = (m0) t11.v(qVar2);
            return (jE <= 0 || !m0Var.n(m0Var2)) ? (jE >= 0 || !m0Var.h(m0Var2)) ? jE : jE + 1 : jE - 1;
        }

        j(h hVar, int i10) {
            this.f113877a = hVar;
            this.f113878b = i10;
        }
    }

    static {
        a aVar = null;
        a aVar2 = new a("MILLENNIA", 0, aVar);
        MILLENNIA = aVar2;
        b bVar = new b("CENTURIES", 1, aVar);
        CENTURIES = bVar;
        c cVar = new c("DECADES", 2, aVar);
        DECADES = cVar;
        d dVar = new d("YEARS", 3, aVar);
        YEARS = dVar;
        e eVar = new e("QUARTERS", 4, aVar);
        QUARTERS = eVar;
        f fVar = new f("MONTHS", 5, aVar);
        MONTHS = fVar;
        g gVar = new g("WEEKS", 6, aVar);
        WEEKS = gVar;
        C1240h c1240h = new C1240h("DAYS", 7, aVar);
        DAYS = c1240h;
        $VALUES = new h[]{aVar2, bVar, cVar, dVar, eVar, fVar, gVar, c1240h};
    }

    private h(String str, int i10) {
        this.eof = new k0(this, 2);
        this.kld = new k0(this, 5);
        this.ui = new k0(this, 4);
        this.nvd = new k0(this, 1);
        this.co = new k0(this, 3);
        this.joda = new k0(this, 6);
    }

    public static x f() {
        return f1.f113519a;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    public x a() {
        int i10 = i.f113876a[ordinal()];
        if (i10 != 1 && i10 != 2) {
            return this.eof;
        }
        throw new UnsupportedOperationException("Original unit is not month-based: " + name());
    }

    public <T extends net.time4j.engine.m0<? super h, T>> long b(T t10, T t11) {
        return t10.U(t11, this);
    }

    public x c() {
        int i10 = i.f113876a[ordinal()];
        if (i10 != 1 && i10 != 2) {
            return this.kld;
        }
        throw new UnsupportedOperationException("Original unit is not month-based: " + name());
    }

    public x d() {
        int i10 = i.f113876a[ordinal()];
        return (i10 == 1 || i10 == 2) ? this : this.nvd;
    }

    public x e() {
        int i10 = i.f113876a[ordinal()];
        return (i10 == 1 || i10 == 2) ? this : this.ui;
    }

    public x g() {
        int i10 = i.f113876a[ordinal()];
        return (i10 == 1 || i10 == 2) ? this : this.co;
    }

    public x h() {
        int i10 = i.f113876a[ordinal()];
        return (i10 == 1 || i10 == 2) ? this : this.joda;
    }

    @Override // net.time4j.engine.w
    public boolean o() {
        return true;
    }

    /* synthetic */ h(String str, int i10, a aVar) {
        this(str, i10);
    }
}