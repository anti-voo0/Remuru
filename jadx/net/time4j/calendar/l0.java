package net.time4j.calendar;

import java.util.Collections;
import java.util.Map;
import net.time4j.engine.r;

/* JADX INFO: compiled from: RelatedGregorianYearRule.java */
/* JADX INFO: loaded from: classes7.dex */
final class l0<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, Integer> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f113334c = "calendrical";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ? extends net.time4j.engine.l<T>> f113335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.q<Integer> f113336b;

    l0(net.time4j.engine.l<T> lVar, net.time4j.engine.q<Integer> qVar) {
        this.f113335a = Collections.singletonMap("calendrical", lVar);
        this.f113336b = qVar;
    }

    private net.time4j.engine.l<T> b(T t10) {
        return t10 instanceof net.time4j.engine.m ? this.f113335a.get(((net.time4j.engine.m) net.time4j.engine.m.class.cast(t10)).t()) : this.f113335a.get("calendrical");
    }

    private static Integer m(long j10) {
        long j11;
        long jF = net.time4j.base.c.f(net.time4j.engine.b0.MODIFIED_JULIAN_DATE.h(j10, net.time4j.engine.b0.UTC), 678881L);
        long jB = net.time4j.base.c.b(jF, 146097);
        int iD = net.time4j.base.c.d(jF, 146097);
        if (iD == 146096) {
            j11 = (jB + 1) * 400;
        } else {
            int i10 = iD / 36524;
            int i11 = iD % 36524;
            int i12 = i11 / 1461;
            int i13 = i11 % 1461;
            if (i13 == 1460) {
                j11 = (jB * 400) + ((long) (i10 * 100)) + ((long) ((i12 + 1) * 4));
            } else {
                j11 = (jB * 400) + ((long) (i10 * 100)) + ((long) (i12 * 4)) + ((long) (i13 / 365));
                if (((((i13 % 365) + 31) * 5) / 153) + 2 > 12) {
                    j11++;
                }
            }
        }
        return Integer.valueOf(net.time4j.base.c.g(j11));
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
        return null;
    }

    public net.time4j.engine.q<?> c(T t10) {
        return null;
    }

    public net.time4j.engine.q<?> e(T t10) {
        return null;
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer u(T t10) {
        net.time4j.engine.l<T> lVarB = b(t10);
        return m(lVarB.a(((net.time4j.engine.r) lVarB.f(lVarB.e())).H(this.f113336b, 1)));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ Object o(Object obj, Integer num, boolean z10) {
        net.time4j.engine.r rVar = (net.time4j.engine.r) obj;
        n(rVar, num, z10);
        return rVar;
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Integer v(T t10) {
        net.time4j.engine.l<T> lVarB = b(t10);
        return m(lVarB.a(((net.time4j.engine.r) lVarB.f(lVarB.g())).H(this.f113336b, 1)));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer p(T t10) {
        return m(b(t10).a(t10.H(this.f113336b, 1)));
    }

    @Override // net.time4j.engine.a0
    public boolean l(T t10, Integer num) {
        return p(t10).equals(num);
    }

    public T n(T t10, Integer num, boolean z10) {
        if (l(t10, num)) {
            return t10;
        }
        throw new IllegalArgumentException("The related gregorian year is read-only.");
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
        return null;
    }

    l0(Map<String, ? extends net.time4j.engine.l<T>> map, net.time4j.engine.q<Integer> qVar) {
        this.f113335a = map;
        this.f113336b = qVar;
    }
}