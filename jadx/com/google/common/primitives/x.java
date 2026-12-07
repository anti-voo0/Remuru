package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: UnsignedLong.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b(serializable = true)
public final class x extends Number implements Comparable<x>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f84668b = Long.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f84669c = new x(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f84670d = new x(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f84671e = new x(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f84672a;

    private x(long value) {
        this.f84672a = value;
    }

    public static x d(long bits) {
        return new x(bits);
    }

    @y5.a
    public static x j(long value) {
        j0.p(value >= 0, "value (%s) is outside the range for an unsigned long value", value);
        return new x(value);
    }

    @y5.a
    public static x k(String string) {
        return l(string, 10);
    }

    @y5.a
    public static x l(String string, int radix) {
        return new x(y.j(string, radix));
    }

    @y5.a
    public static x m(BigInteger value) {
        value.getClass();
        j0.u(value.signum() >= 0 && value.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", value);
        return new x(value.longValue());
    }

    public BigInteger a() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.f84672a & Long.MAX_VALUE);
        return this.f84672a < 0 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(x o10) {
        o10.getClass();
        return y.a(this.f84672a, o10.f84672a);
    }

    public x c(x val) {
        long j10 = this.f84672a;
        val.getClass();
        return new x(y.c(j10, val.f84672a));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j10 = this.f84672a;
        if (j10 >= 0) {
            return j10;
        }
        return ((j10 & 1) | (j10 >>> 1)) * 2.0d;
    }

    public x e(x val) {
        long j10 = this.f84672a;
        val.getClass();
        return new x(j10 - val.f84672a);
    }

    public boolean equals(@tb.a Object obj) {
        return (obj instanceof x) && this.f84672a == ((x) obj).f84672a;
    }

    public x f(x val) {
        long j10 = this.f84672a;
        val.getClass();
        return new x(y.k(j10, val.f84672a));
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j10 = this.f84672a;
        if (j10 >= 0) {
            return j10;
        }
        return ((j10 & 1) | (j10 >>> 1)) * 2.0f;
    }

    public x g(x val) {
        long j10 = this.f84672a;
        val.getClass();
        return new x(j10 + val.f84672a);
    }

    public x h(x val) {
        long j10 = this.f84672a;
        val.getClass();
        return new x(j10 * val.f84672a);
    }

    public int hashCode() {
        return n.l(this.f84672a);
    }

    public String i(int radix) {
        return y.q(this.f84672a, radix);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f84672a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f84672a;
    }

    public String toString() {
        return y.q(this.f84672a, 10);
    }
}