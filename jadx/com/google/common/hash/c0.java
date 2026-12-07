package com.google.common.hash;

import com.google.common.hash.k0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: LongAdder.java */
/* JADX INFO: loaded from: classes4.dex */
@k
final class c0 extends k0 implements Serializable, a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f83994j = 7249069246863182397L;

    private void j(ObjectInputStream s10) throws ClassNotFoundException, IOException {
        s10.defaultReadObject();
        this.f84094c = 0;
        this.f84092a = null;
        this.f84093b = s10.readLong();
    }

    private void m(ObjectOutputStream s10) throws IOException {
        s10.defaultWriteObject();
        s10.writeLong(a());
    }

    @Override // com.google.common.hash.a0
    public long a() {
        long j10 = this.f84093b;
        k0.b[] bVarArr = this.f84092a;
        if (bVarArr != null) {
            for (k0.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f84104h;
                }
            }
        }
        return j10;
    }

    @Override // com.google.common.hash.a0
    public void add(long x10) {
        int length;
        k0.b bVar;
        k0.b[] bVarArr = this.f84092a;
        if (bVarArr == null) {
            long j10 = this.f84093b;
            if (c(j10, j10 + x10)) {
                return;
            }
        }
        int[] iArr = k0.f84086d.get();
        boolean zA = true;
        if (iArr != null && bVarArr != null && (length = bVarArr.length) >= 1 && (bVar = bVarArr[(length - 1) & iArr[0]]) != null) {
            long j11 = bVar.f84104h;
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

    @Override // com.google.common.hash.k0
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

    @Override // com.google.common.hash.a0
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
        long j10 = this.f84093b;
        k0.b[] bVarArr = this.f84092a;
        this.f84093b = 0L;
        if (bVarArr != null) {
            for (k0.b bVar : bVarArr) {
                if (bVar != null) {
                    j10 += bVar.f84104h;
                    bVar.f84104h = 0L;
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