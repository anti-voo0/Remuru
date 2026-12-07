package com.google.common.util.concurrent;

import com.google.common.primitives.k;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: AtomicDoubleArray.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public class z implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f85192b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient AtomicLongArray f85193a;

    public z(int length) {
        this.f85193a = new AtomicLongArray(length);
    }

    private void h(ObjectInputStream s10) throws ClassNotFoundException, IOException {
        s10.defaultReadObject();
        int i10 = s10.readInt();
        k.c cVarE = com.google.common.primitives.k.e();
        for (int i11 = 0; i11 < i10; i11++) {
            cVarE.a(Double.doubleToRawLongBits(s10.readDouble()));
        }
        this.f85193a = new AtomicLongArray(cVarE.f().A());
    }

    private void k(ObjectOutputStream s10) throws IOException {
        s10.defaultWriteObject();
        int length = this.f85193a.length();
        s10.writeInt(length);
        for (int i10 = 0; i10 < length; i10++) {
            s10.writeDouble(c(i10));
        }
    }

    @y5.a
    public double a(int i10, double delta) {
        while (true) {
            long j10 = this.f85193a.get(i10);
            double dLongBitsToDouble = Double.longBitsToDouble(j10) + delta;
            int i11 = i10;
            if (this.f85193a.compareAndSet(i11, j10, Double.doubleToRawLongBits(dLongBitsToDouble))) {
                return dLongBitsToDouble;
            }
            i10 = i11;
        }
    }

    public final boolean b(int i10, double expect, double update) {
        return this.f85193a.compareAndSet(i10, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double c(int i10) {
        return Double.longBitsToDouble(this.f85193a.get(i10));
    }

    @y5.a
    public final double d(int i10, double delta) {
        while (true) {
            long j10 = this.f85193a.get(i10);
            double dLongBitsToDouble = Double.longBitsToDouble(j10);
            int i11 = i10;
            if (this.f85193a.compareAndSet(i11, j10, Double.doubleToRawLongBits(dLongBitsToDouble + delta))) {
                return dLongBitsToDouble;
            }
            i10 = i11;
        }
    }

    public final double e(int i10, double newValue) {
        return Double.longBitsToDouble(this.f85193a.getAndSet(i10, Double.doubleToRawLongBits(newValue)));
    }

    public final void f(int i10, double newValue) {
        this.f85193a.lazySet(i10, Double.doubleToRawLongBits(newValue));
    }

    public final int g() {
        return this.f85193a.length();
    }

    public final void i(int i10, double newValue) {
        this.f85193a.set(i10, Double.doubleToRawLongBits(newValue));
    }

    public final boolean j(int i10, double expect, double update) {
        return this.f85193a.weakCompareAndSet(i10, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public String toString() {
        int length = this.f85193a.length();
        int i10 = length - 1;
        if (i10 == -1) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(length * 19);
        sb2.append('[');
        int i11 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.f85193a.get(i11)));
            if (i11 == i10) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            i11++;
        }
    }

    public z(double[] array) {
        int length = array.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = Double.doubleToRawLongBits(array[i10]);
        }
        this.f85193a = new AtomicLongArray(jArr);
    }
}