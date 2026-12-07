package net.time4j.engine;

import java.util.Locale;

/* JADX INFO: compiled from: EpochDays.java */
/* JADX INFO: loaded from: classes7.dex */
public enum b0 implements q<Long> {
    UTC(2441317),
    UNIX(2440587),
    MODIFIED_JULIAN_DATE(2400000),
    EXCEL(2415019),
    ANSI(2305812),
    RATA_DIE(1721424),
    JULIAN_DAY_NUMBER(-1),
    LILIAN_DAY_NUMBER(2299159);

    private final int offset;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EpochDays.java */
    static class a<D extends r<D>> implements a0<D, Long> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f113453c = 730;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b0 f113454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l<D> f113455b;

        a(b0 b0Var, l<D> lVar) {
            this.f113454a = b0Var;
            this.f113455b = lVar;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(Object obj) {
            return null;
        }

        public q<?> b(D d10) {
            return null;
        }

        public q<?> c(D d10) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Long u(D d10) {
            return Long.valueOf(this.f113454a.h(this.f113455b.e() + 730, b0.UNIX));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Long v(D d10) {
            return Long.valueOf(this.f113454a.h(this.f113455b.g() + 730, b0.UNIX));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Long p(D d10) {
            return Long.valueOf(this.f113454a.h(this.f113455b.a(d10) + 730, b0.UNIX));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, Long l10) {
            if (l10 == null) {
                return false;
            }
            try {
                long jM = net.time4j.base.c.m(b0.UNIX.h(l10.longValue(), this.f113454a), 730L);
                if (jM <= this.f113455b.e()) {
                    return jM >= this.f113455b.g();
                }
                return false;
            } catch (ArithmeticException | IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public D o(D d10, Long l10, boolean z10) {
            if (l10 == null) {
                throw new IllegalArgumentException("Missing epoch day value.");
            }
            return this.f113455b.f(net.time4j.base.c.m(b0.UNIX.h(l10.longValue(), this.f113454a), 730L));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(Object obj) {
            return null;
        }
    }

    b0(int i10) {
        this.offset = i10 - 2441317;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(p pVar, p pVar2) {
        return ((Long) pVar.v(this)).compareTo((Long) pVar2.v(this));
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        return name();
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    <D extends r<D>> a0<D, Long> a(l<D> lVar) {
        return new a(this, lVar);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long y0() {
        return Long.valueOf(365241779741L - ((long) this.offset));
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Long Y0() {
        return Long.valueOf((-365243219892L) - ((long) this.offset));
    }

    @Override // net.time4j.engine.q
    public Class<Long> getType() {
        return Long.class;
    }

    public long h(long j10, b0 b0Var) {
        try {
            return net.time4j.base.c.f(j10, b0Var.offset - this.offset);
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // net.time4j.engine.q
    public char l() {
        return this == MODIFIED_JULIAN_DATE ? 'g' : (char) 0;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }
}