package com.google.common.collect;

import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DiscreteDomain.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class y3<C extends Comparable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f83572a;

    /* JADX INFO: compiled from: DiscreteDomain.java */
    private static final class b extends y3<BigInteger> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final b f83573b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final BigInteger f83574c = BigInteger.valueOf(Long.MIN_VALUE);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final BigInteger f83575d = BigInteger.valueOf(Long.MAX_VALUE);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83576e = 0;

        b() {
            super(true);
        }

        private Object o() {
            return f83573b;
        }

        @Override // com.google.common.collect.y3
        public Comparable g(Comparable value) {
            return ((BigInteger) value).add(BigInteger.ONE);
        }

        @Override // com.google.common.collect.y3
        public Comparable i(Comparable value) {
            return ((BigInteger) value).subtract(BigInteger.ONE);
        }

        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public long b(BigInteger start, BigInteger end) {
            return end.subtract(start).max(f83574c).min(f83575d).longValue();
        }

        public BigInteger l(BigInteger value) {
            return value.add(BigInteger.ONE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public BigInteger h(BigInteger origin, long distance) {
            a3.c(distance, "distance");
            return origin.add(BigInteger.valueOf(distance));
        }

        public BigInteger n(BigInteger value) {
            return value.subtract(BigInteger.ONE);
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DiscreteDomain.java */
    static final class c extends y3<Integer> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final c f83577b = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83578c = 0;

        c() {
            super(true);
        }

        private Object q() {
            return f83577b;
        }

        @Override // com.google.common.collect.y3
        public /* bridge */ /* synthetic */ Comparable e() {
            return Integer.MAX_VALUE;
        }

        @Override // com.google.common.collect.y3
        public /* bridge */ /* synthetic */ Comparable f() {
            return Integer.MIN_VALUE;
        }

        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public long b(Integer start, Integer end) {
            return ((long) end.intValue()) - ((long) start.intValue());
        }

        public Integer l() {
            return Integer.MAX_VALUE;
        }

        public Integer m() {
            return Integer.MIN_VALUE;
        }

        @Override // com.google.common.collect.y3
        @tb.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer g(Integer value) {
            int iIntValue = value.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Integer h(Integer origin, long distance) {
            a3.c(distance, "distance");
            return Integer.valueOf(com.google.common.primitives.l.e(origin.longValue() + distance));
        }

        @Override // com.google.common.collect.y3
        @tb.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer i(Integer value) {
            int iIntValue = value.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DiscreteDomain.java */
    static final class d extends y3<Long> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final d f83579b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83580c = 0;

        d() {
            super(true);
        }

        private Object q() {
            return f83579b;
        }

        @Override // com.google.common.collect.y3
        public /* bridge */ /* synthetic */ Comparable e() {
            return Long.MAX_VALUE;
        }

        @Override // com.google.common.collect.y3
        public /* bridge */ /* synthetic */ Comparable f() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public long b(Long start, Long end) {
            long jLongValue = end.longValue() - start.longValue();
            if (end.longValue() > start.longValue() && jLongValue < 0) {
                return Long.MAX_VALUE;
            }
            if (end.longValue() >= start.longValue() || jLongValue <= 0) {
                return jLongValue;
            }
            return Long.MIN_VALUE;
        }

        public Long l() {
            return Long.MAX_VALUE;
        }

        public Long m() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.y3
        @tb.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Long g(Long value) {
            long jLongValue = value.longValue();
            if (jLongValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.y3
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Long h(Long origin, long distance) {
            a3.c(distance, "distance");
            long jLongValue = origin.longValue() + distance;
            if (jLongValue < 0) {
                com.google.common.base.j0.e(origin.longValue() < 0, "overflow");
            }
            return Long.valueOf(jLongValue);
        }

        @Override // com.google.common.collect.y3
        @tb.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Long i(Long value) {
            long jLongValue = value.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }
    }

    public static y3<BigInteger> a() {
        return b.f83573b;
    }

    public static y3<Integer> c() {
        return c.f83577b;
    }

    public static y3<Long> d() {
        return d.f83579b;
    }

    public abstract long b(C start, C end);

    @y5.a
    public C e() {
        throw new NoSuchElementException();
    }

    @y5.a
    public C f() {
        throw new NoSuchElementException();
    }

    @tb.a
    public abstract C g(C value);

    C h(C c10, long j10) {
        a3.c(j10, "distance");
        C c11 = c10;
        for (long j11 = 0; j11 < j10; j11++) {
            c11 = (C) g(c11);
            if (c11 == null) {
                throw new IllegalArgumentException("overflowed computing offset(" + c10 + ", " + j10 + ")");
            }
        }
        return c11;
    }

    @tb.a
    public abstract C i(C value);

    protected y3() {
        this(false);
    }

    private y3(boolean supportsFastOffset) {
        this.f83572a = supportsFastOffset;
    }
}