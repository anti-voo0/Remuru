package net.time4j;

import net.time4j.engine.r;

/* JADX INFO: compiled from: FractionOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class s<T extends net.time4j.engine.r<T>> implements net.time4j.engine.v<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f114264c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f114265d = 1000000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f114266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f114267b;

    s(char c10, boolean z10) {
        this.f114266a = c10;
        this.f114267b = z10;
    }

    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(T t10) {
        if (this.f114266a == '9') {
            return t10;
        }
        q0 q0Var = m0.F;
        int iIntValue = ((Integer) t10.v(q0Var)).intValue();
        int iIntValue2 = ((Integer) t10.p(q0Var)).intValue();
        char c10 = this.f114266a;
        if (c10 == '3') {
            return (T) t10.H(q0Var, Math.min(iIntValue2, ((iIntValue / 1000000) * 1000000) + (this.f114267b ? 999999 : 0)));
        }
        if (c10 == '6') {
            return (T) t10.H(q0Var, Math.min(iIntValue2, ((iIntValue / 1000) * 1000) + (this.f114267b ? 999 : 0)));
        }
        throw new UnsupportedOperationException("Unknown: " + this.f114266a);
    }
}