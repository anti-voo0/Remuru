package net.time4j;

import net.time4j.engine.r;

/* JADX INFO: compiled from: RoundingOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class t0<T extends net.time4j.engine.r<T>> implements net.time4j.engine.v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0<?, T> f114287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f114288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f114289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f114290d;

    t0(q0<?, T> q0Var, Boolean bool, int i10) {
        this.f114287a = q0Var;
        this.f114288b = bool;
        this.f114289c = i10;
        this.f114290d = q0Var.getType().equals(Long.class);
    }

    private static <V extends Number, T extends net.time4j.engine.r<T>> net.time4j.engine.v<T> b(q0<V, T> q0Var, Number number) {
        return q0Var.f0(q0Var.getType().cast(number));
    }

    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(T t10) {
        double dFloor;
        double d10;
        double d11;
        double dDoubleValue = ((Number) t10.v(this.f114287a)).doubleValue();
        Boolean bool = this.f114288b;
        if (bool == null) {
            double dCeil = Math.ceil(dDoubleValue / this.f114289c);
            double d12 = this.f114289c;
            d11 = dCeil * d12;
            double dFloor2 = Math.floor(dDoubleValue / d12) * this.f114289c;
            if (dDoubleValue - dFloor2 < d11 - dDoubleValue) {
                d11 = dFloor2;
            }
        } else {
            if (bool.booleanValue()) {
                dFloor = Math.ceil(dDoubleValue / this.f114289c);
                d10 = this.f114289c;
            } else {
                dFloor = Math.floor(dDoubleValue / this.f114289c);
                d10 = this.f114289c;
            }
            d11 = d10 * dFloor;
        }
        return (T) t10.K(b(this.f114287a, this.f114290d ? Long.valueOf((long) d11) : Integer.valueOf((int) d11)));
    }
}