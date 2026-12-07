package com.google.common.reflect;

import com.google.common.base.j0;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: TypeParameter.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public abstract class n<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TypeVariable<?> f84703a;

    protected n() {
        Type typeA = a();
        j0.u(typeA instanceof TypeVariable, "%s should be a type variable.", typeA);
        this.f84703a = (TypeVariable) typeA;
    }

    public final boolean equals(@tb.a Object o10) {
        if (o10 instanceof n) {
            return this.f84703a.equals(((n) o10).f84703a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f84703a.hashCode();
    }

    public String toString() {
        return this.f84703a.toString();
    }
}