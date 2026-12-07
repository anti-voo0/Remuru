package net.time4j;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: ProportionalFunction.java */
/* JADX INFO: loaded from: classes7.dex */
final class r0 implements net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<? extends Number> f114262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f114263b;

    r0(net.time4j.engine.q<? extends Number> qVar, boolean z10) {
        this.f114262a = qVar;
        this.f114263b = z10;
    }

    @Override // net.time4j.engine.t
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BigDecimal apply(net.time4j.engine.r<?> rVar) {
        long jLongValue = ((Number) rVar.v(this.f114262a)).longValue();
        long jLongValue2 = ((Number) rVar.i(this.f114262a)).longValue();
        long jLongValue3 = ((Number) rVar.p(this.f114262a)).longValue();
        if (jLongValue > jLongValue3) {
            jLongValue = jLongValue3;
        }
        if (jLongValue == jLongValue2) {
            return BigDecimal.ZERO;
        }
        if (this.f114263b && (rVar instanceof m0) && !((m0) m0.class.cast(rVar)).T0(this.f114262a)) {
            if (jLongValue == jLongValue3) {
                return BigDecimal.ONE;
            }
            jLongValue3--;
        }
        return com.google.android.gms.internal.measurement.b.a(new BigDecimal(jLongValue - jLongValue2).setScale(15).divide(new BigDecimal((jLongValue3 - jLongValue2) + 1), RoundingMode.HALF_UP));
    }
}