package com.annimon.stream;

/* JADX INFO: compiled from: IntPair.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f73020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f73021b;

    public f(int i10, T t10) {
        this.f73020a = i10;
        this.f73021b = t10;
    }

    public int a() {
        return this.f73020a;
    }

    public T b() {
        return this.f73021b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f73020a != fVar.f73020a) {
            return false;
        }
        T t10 = this.f73021b;
        T t11 = fVar.f73021b;
        return t10 == t11 || (t10 != null && t10.equals(t11));
    }

    public int hashCode() {
        int i10 = (679 + this.f73020a) * 97;
        T t10 = this.f73021b;
        return i10 + (t10 != null ? t10.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IntPair[");
        sb2.append(this.f73020a);
        sb2.append(", ");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f73021b, ']');
    }
}