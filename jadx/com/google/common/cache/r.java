package com.google.common.cache;

import com.google.common.cache.a0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: LongAdder.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b(emulated = true)
final class r extends a0 implements Serializable, p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f82268j = 7249069246863182397L;

    private void j(ObjectInputStream s10) throws ClassNotFoundException, IOException {
        s10.defaultReadObject();
        this.f82057c = 0;
        this.f82055a = null;
        this.f82056b = s10.readLong();
    }

    private void m(ObjectOutputStream s10) throws IOException {
        s10.defaultWriteObject();
        s10.writeLong(a());
    }

    @Override // com.google.common.cache.p
    public long a() {
        long j10 = this.f82056b;
        a0.b[] bVarArr = this.f82055a;
        if (bVarArr != null) {
            for (a0.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f82067h;
                }
            }
        }
        return j10;
    }

    @Override // com.google.common.cache.p
    public void add(long x10) {
        int length;
        a0.b bVar;
        a0.b[] bVarArr = this.f82055a;
        if (bVarArr == null) {
            long j10 = this.f82056b;
            if (c(j10, j10 + x10)) {
                return;
            }
        }
        int[] iArr = (int[]) a0.f82049d.get();
        boolean zA = true;
        if (iArr != null && bVarArr != null && (length = bVarArr.length) >= 1 && (bVar = bVarArr[(length - 1) & iArr[0]]) != null) {
            long j11 = bVar.f82067h;
            zA = bVar.a(j11, j11 + x10);
            if (zA) {
                return;
            }
        }
        h(x10, iArr, zA);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return a();
    }

    @Override // com.google.common.cache.a0
    final long e(long v10, long x10) {
        return v10 + x10;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return a();
    }

    public void i() {
        add(-1L);
    }

    @Override // com.google.common.cache.p
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) a();
    }

    public void k() {
        g(0L);
    }

    public long l() {
        long j10 = this.f82056b;
        a0.b[] bVarArr = this.f82055a;
        this.f82056b = 0L;
        if (bVarArr != null) {
            for (a0.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f82067h;
                    bVar.f82067h = 0L;
                }
            }
        }
        return j10;
    }

    @Override // java.lang.Number
    public long longValue() {
        return a();
    }

    public String toString() {
        return Long.toString(a());
    }
}