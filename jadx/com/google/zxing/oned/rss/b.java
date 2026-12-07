package com.google.zxing.oned.rss;

import androidx.collection.j0;

/* JADX INFO: compiled from: DataCharacter.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90916b;

    public b(int i10, int i11) {
        this.f90915a = i10;
        this.f90916b = i11;
    }

    public final int a() {
        return this.f90916b;
    }

    public final int b() {
        return this.f90915a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f90915a == bVar.f90915a && this.f90916b == bVar.f90916b;
    }

    public final int hashCode() {
        return this.f90915a ^ this.f90916b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f90915a);
        sb2.append("(");
        return j0.a(sb2, this.f90916b, ')');
    }
}