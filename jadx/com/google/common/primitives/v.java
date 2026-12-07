package com.google.common.primitives;

import com.google.common.base.j0;
import java.math.BigInteger;

/* JADX INFO: compiled from: UnsignedInteger.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b(emulated = true)
public final class v extends Number implements Comparable<v> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f84663b = new v(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f84664c = new v(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f84665d = new v(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84666a;

    private v(int value) {
        this.f84666a = value;
    }

    public static v d(int bits) {
        return new v(bits);
    }

    public static v j(long value) {
        j0.p((4294967295L & value) == value, "value (%s) is outside the range for an unsigned integer value", value);
        return new v((int) value);
    }

    public static v k(String string) {
        return l(string, 10);
    }

    public static v l(String string, int radix) {
        return new v(w.k(string, radix));
    }

    public static v m(BigInteger value) {
        value.getClass();
        j0.u(value.signum() >= 0 && value.bitLength() <= 32, "value (%s) is outside the range for an unsigned integer value", value);
        return new v(value.intValue());
    }

    public BigInteger a() {
        return BigInteger.valueOf(longValue());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(v other) {
        other.getClass();
        return w.b(this.f84666a, other.f84666a);
    }

    public v c(v val) {
        int i10 = this.f84666a;
        val.getClass();
        return new v(w.d(i10, val.f84666a));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public v e(v val) {
        int i10 = this.f84666a;
        val.getClass();
        return new v(i10 - val.f84666a);
    }

    public boolean equals(@tb.a Object obj) {
        return (obj instanceof v) && this.f84666a == ((v) obj).f84666a;
    }

    public v f(v val) {
        int i10 = this.f84666a;
        val.getClass();
        return new v(w.l(i10, val.f84666a));
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public v g(v val) {
        int i10 = this.f84666a;
        val.getClass();
        return new v(i10 + val.f84666a);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public v h(v val) {
        int i10 = this.f84666a;
        val.getClass();
        return new v(i10 * val.f84666a);
    }

    public int hashCode() {
        return this.f84666a;
    }

    public String i(int radix) {
        return w.t(this.f84666a, radix);
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f84666a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.f84666a) & 4294967295L;
    }

    public String toString() {
        return w.t(this.f84666a, 10);
    }
}