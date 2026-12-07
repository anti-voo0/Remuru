package com.google.common.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: AtomicDouble.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
public class y extends Number implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f85179b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient AtomicLong f85180a;

    public y(double initialValue) {
        this.f85180a = new AtomicLong(Double.doubleToRawLongBits(initialValue));
    }

    private void g(ObjectInputStream s10) throws ClassNotFoundException, IOException {
        s10.defaultReadObject();
        this.f85180a = new AtomicLong();
        h(s10.readDouble());
    }

    private void j(ObjectOutputStream s10) throws IOException {
        s10.defaultWriteObject();
        s10.writeDouble(c());
    }

    @y5.a
    public final double a(double delta) {
        long j10;
        double dLongBitsToDouble;
        do {
            j10 = this.f85180a.get();
            dLongBitsToDouble = Double.longBitsToDouble(j10) + delta;
        } while (!this.f85180a.compareAndSet(j10, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean b(double expect, double update) {
        return this.f85180a.compareAndSet(Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double c() {
        return Double.longBitsToDouble(this.f85180a.get());
    }

    @y5.a
    public final double d(double delta) {
        long j10;
        double dLongBitsToDouble;
        do {
            j10 = this.f85180a.get();
            dLongBitsToDouble = Double.longBitsToDouble(j10);
        } while (!this.f85180a.compareAndSet(j10, Double.doubleToRawLongBits(dLongBitsToDouble + delta)));
        return dLongBitsToDouble;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return c();
    }

    public final double e(double newValue) {
        return Double.longBitsToDouble(this.f85180a.getAndSet(Double.doubleToRawLongBits(newValue)));
    }

    public final void f(double newValue) {
        this.f85180a.lazySet(Double.doubleToRawLongBits(newValue));
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) c();
    }

    public final void h(double newValue) {
        this.f85180a.set(Double.doubleToRawLongBits(newValue));
    }

    public final boolean i(double expect, double update) {
        return this.f85180a.weakCompareAndSet(Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) c();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) c();
    }

    public String toString() {
        return Double.toString(c());
    }

    public y() {
        this(0.0d);
    }
}