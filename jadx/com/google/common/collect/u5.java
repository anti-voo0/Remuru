package com.google.common.collect;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: GeneralRange.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class u5<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator<? super T> f83371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f83372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.a
    private final T f83373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f83374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f83375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.a
    private final T f83376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f83377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient u5<T> f83378h;

    /* JADX WARN: Multi-variable type inference failed */
    private u5(Comparator<? super T> comparator, boolean hasLowerBound, @tb.a T lowerEndpoint, x lowerBoundType, boolean hasUpperBound, @tb.a T upperEndpoint, x upperBoundType) {
        comparator.getClass();
        this.f83371a = comparator;
        this.f83372b = hasLowerBound;
        this.f83375e = hasUpperBound;
        this.f83373c = lowerEndpoint;
        lowerBoundType.getClass();
        this.f83374d = lowerBoundType;
        this.f83376f = upperEndpoint;
        upperBoundType.getClass();
        this.f83377g = upperBoundType;
        if (hasLowerBound) {
            comparator.compare(lowerEndpoint, lowerEndpoint);
        }
        if (hasUpperBound) {
            comparator.compare(upperEndpoint, upperEndpoint);
        }
        if (hasLowerBound && hasUpperBound) {
            int iCompare = comparator.compare(lowerEndpoint, upperEndpoint);
            com.google.common.base.j0.y(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", lowerEndpoint, upperEndpoint);
            if (iCompare == 0) {
                x xVar = x.OPEN;
                com.google.common.base.j0.d((lowerBoundType == xVar && upperBoundType == xVar) ? false : true);
            }
        }
    }

    static <T> u5<T> a(Comparator<? super T> comparator) {
        x xVar = x.OPEN;
        return new u5<>(comparator, false, null, xVar, false, null, xVar);
    }

    static <T> u5<T> d(Comparator<? super T> comparator, @a9 T endpoint, x boundType) {
        return new u5<>(comparator, true, endpoint, boundType, false, null, x.OPEN);
    }

    static <T extends Comparable> u5<T> e(e9<T> range) {
        return new u5<>(s8.f83305e, range.q(), range.q() ? range.f82558a.i() : null, range.q() ? range.f82558a.m() : x.OPEN, range.r(), range.r() ? range.f82559b.i() : null, range.r() ? range.f82559b.n() : x.OPEN);
    }

    static <T> u5<T> n(Comparator<? super T> comparator, @a9 T lower, x lowerType, @a9 T upper, x upperType) {
        return new u5<>(comparator, true, lower, lowerType, true, upper, upperType);
    }

    static <T> u5<T> r(Comparator<? super T> comparator, @a9 T endpoint, x boundType) {
        return new u5<>(comparator, false, null, x.OPEN, true, endpoint, boundType);
    }

    Comparator<? super T> b() {
        return this.f83371a;
    }

    boolean c(@a9 T t10) {
        return (q(t10) || p(t10)) ? false : true;
    }

    public boolean equals(@tb.a Object obj) {
        if (obj instanceof u5) {
            u5 u5Var = (u5) obj;
            if (this.f83371a.equals(u5Var.f83371a) && this.f83372b == u5Var.f83372b && this.f83375e == u5Var.f83375e && this.f83374d.equals(u5Var.f83374d) && this.f83377g.equals(u5Var.f83377g) && com.google.common.base.d0.a(this.f83373c, u5Var.f83373c) && com.google.common.base.d0.a(this.f83376f, u5Var.f83376f)) {
                return true;
            }
        }
        return false;
    }

    x f() {
        return this.f83374d;
    }

    @tb.a
    T g() {
        return this.f83373c;
    }

    x h() {
        return this.f83377g;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f83371a, this.f83373c, this.f83374d, this.f83376f, this.f83377g});
    }

    @tb.a
    T i() {
        return this.f83376f;
    }

    boolean j() {
        return this.f83372b;
    }

    boolean k() {
        return this.f83375e;
    }

    u5<T> l(u5<T> u5Var) {
        int iCompare;
        int iCompare2;
        T t10;
        int iCompare3;
        x xVar;
        u5Var.getClass();
        com.google.common.base.j0.d(this.f83371a.equals(u5Var.f83371a));
        boolean z10 = this.f83372b;
        T t11 = this.f83373c;
        x xVar2 = this.f83374d;
        if (!z10) {
            z10 = u5Var.f83372b;
            t11 = u5Var.f83373c;
            xVar2 = u5Var.f83374d;
        } else if (u5Var.f83372b && ((iCompare = this.f83371a.compare(t11, u5Var.f83373c)) < 0 || (iCompare == 0 && u5Var.f83374d == x.OPEN))) {
            t11 = u5Var.f83373c;
            xVar2 = u5Var.f83374d;
        }
        boolean z11 = z10;
        boolean z12 = this.f83375e;
        T t12 = this.f83376f;
        x xVar3 = this.f83377g;
        if (!z12) {
            z12 = u5Var.f83375e;
            t12 = u5Var.f83376f;
            xVar3 = u5Var.f83377g;
        } else if (u5Var.f83375e && ((iCompare2 = this.f83371a.compare(t12, u5Var.f83376f)) > 0 || (iCompare2 == 0 && u5Var.f83377g == x.OPEN))) {
            t12 = u5Var.f83376f;
            xVar3 = u5Var.f83377g;
        }
        boolean z13 = z12;
        T t13 = t12;
        if (z11 && z13 && ((iCompare3 = this.f83371a.compare(t11, t13)) > 0 || (iCompare3 == 0 && xVar2 == (xVar = x.OPEN) && xVar3 == xVar))) {
            xVar2 = x.OPEN;
            xVar3 = x.CLOSED;
            t10 = t13;
        } else {
            t10 = t11;
        }
        return new u5<>(this.f83371a, z11, t10, xVar2, z13, t13, xVar3);
    }

    boolean m() {
        if (this.f83375e && q(this.f83376f)) {
            return true;
        }
        return this.f83372b && p(this.f83373c);
    }

    u5<T> o() {
        u5<T> u5Var = this.f83378h;
        if (u5Var != null) {
            return u5Var;
        }
        u5<T> u5Var2 = new u5<>(z8.v(this.f83371a).l0(), this.f83375e, this.f83376f, this.f83377g, this.f83372b, this.f83373c, this.f83374d);
        u5Var2.f83378h = this;
        this.f83378h = u5Var2;
        return u5Var2;
    }

    boolean p(@a9 T t10) {
        if (!this.f83375e) {
            return false;
        }
        int iCompare = this.f83371a.compare(t10, this.f83376f);
        return ((iCompare == 0) & (this.f83377g == x.OPEN)) | (iCompare > 0);
    }

    boolean q(@a9 T t10) {
        if (!this.f83372b) {
            return false;
        }
        int iCompare = this.f83371a.compare(t10, this.f83373c);
        return ((iCompare == 0) & (this.f83374d == x.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f83371a);
        sb2.append(":");
        x xVar = this.f83374d;
        x xVar2 = x.CLOSED;
        sb2.append(xVar == xVar2 ? '[' : '(');
        sb2.append(this.f83372b ? this.f83373c : "-∞");
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f83375e ? this.f83376f : "∞");
        sb2.append(this.f83377g == xVar2 ? ']' : ')');
        return sb2.toString();
    }
}