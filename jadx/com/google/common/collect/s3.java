package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Count.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class s3 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83291a;

    s3(int value) {
        this.f83291a = value;
    }

    public void a(int delta) {
        this.f83291a += delta;
    }

    public int b(int delta) {
        int i10 = this.f83291a + delta;
        this.f83291a = i10;
        return i10;
    }

    public int c() {
        return this.f83291a;
    }

    public int d(int newValue) {
        int i10 = this.f83291a;
        this.f83291a = newValue;
        return i10;
    }

    public void e(int newValue) {
        this.f83291a = newValue;
    }

    public boolean equals(@tb.a Object obj) {
        return (obj instanceof s3) && ((s3) obj).f83291a == this.f83291a;
    }

    public int hashCode() {
        return this.f83291a;
    }

    public String toString() {
        return Integer.toString(this.f83291a);
    }
}