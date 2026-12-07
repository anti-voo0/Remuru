package com.google.firebase.components;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0<?> f88272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88274c;

    private q(Class<?> cls, int i10, int i11) {
        this((a0<?>) a0.b(cls), i10, i11);
    }

    public static q a(a0<?> a0Var) {
        return new q(a0Var, 0, 2);
    }

    public static q b(Class<?> cls) {
        return new q(cls, 0, 2);
    }

    private static String c(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return "deferred";
        }
        throw new AssertionError(android.support.v4.media.a.a("Unsupported injection: ", i10));
    }

    @Deprecated
    public static q i(Class<?> cls) {
        return new q(cls, 0, 0);
    }

    public static q j(a0<?> a0Var) {
        return new q(a0Var, 0, 1);
    }

    public static q k(Class<?> cls) {
        return new q(cls, 0, 1);
    }

    public static q l(a0<?> a0Var) {
        return new q(a0Var, 1, 0);
    }

    public static q m(Class<?> cls) {
        return new q(cls, 1, 0);
    }

    public static q n(a0<?> a0Var) {
        return new q(a0Var, 1, 1);
    }

    public static q o(Class<?> cls) {
        return new q(cls, 1, 1);
    }

    public static q p(a0<?> a0Var) {
        return new q(a0Var, 2, 0);
    }

    public static q q(Class<?> cls) {
        return new q(cls, 2, 0);
    }

    public static q r(a0<?> a0Var) {
        return new q(a0Var, 2, 1);
    }

    public static q s(Class<?> cls) {
        return new q(cls, 2, 1);
    }

    public a0<?> d() {
        return this.f88272a;
    }

    public boolean e() {
        return this.f88274c == 2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f88272a.equals(qVar.f88272a) && this.f88273b == qVar.f88273b && this.f88274c == qVar.f88274c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f88274c == 0;
    }

    public boolean g() {
        return this.f88273b == 1;
    }

    public boolean h() {
        return this.f88273b == 2;
    }

    public int hashCode() {
        return ((((this.f88272a.hashCode() ^ 1000003) * 1000003) ^ this.f88273b) * 1000003) ^ this.f88274c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f88272a);
        sb2.append(", type=");
        int i10 = this.f88273b;
        sb2.append(i10 == 1 ? "required" : i10 == 0 ? "optional" : "set");
        sb2.append(", injection=");
        return android.support.v4.media.c.a(sb2, c(this.f88274c), "}");
    }

    private q(a0<?> a0Var, int i10, int i11) {
        z.c(a0Var, "Null dependency anInterface.");
        this.f88272a = a0Var;
        this.f88273b = i10;
        this.f88274c = i11;
    }
}