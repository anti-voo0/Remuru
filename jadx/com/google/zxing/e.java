package com.google.zxing;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90752b;

    public e(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException();
        }
        this.f90751a = i10;
        this.f90752b = i11;
    }

    public int a() {
        return this.f90752b;
    }

    public int b() {
        return this.f90751a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f90751a == eVar.f90751a && this.f90752b == eVar.f90752b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f90751a * 32713) + this.f90752b;
    }

    public String toString() {
        return this.f90751a + "x" + this.f90752b;
    }
}