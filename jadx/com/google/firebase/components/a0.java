package com.google.firebase.components;

import androidx.annotation.o0;
import androidx.datastore.preferences.protobuf.m2;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends Annotation> f88213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f88214b;

    /* JADX INFO: compiled from: Qualified.java */
    private @interface a {
    }

    public a0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f88213a = cls;
        this.f88214b = cls2;
    }

    @o0
    public static <T> a0<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new a0<>(cls, cls2);
    }

    @o0
    public static <T> a0<T> b(Class<T> cls) {
        return new a0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this.f88214b.equals(a0Var.f88214b)) {
            return this.f88213a.equals(a0Var.f88213a);
        }
        return false;
    }

    public int hashCode() {
        return this.f88213a.hashCode() + (this.f88214b.hashCode() * 31);
    }

    public String toString() {
        if (this.f88213a == a.class) {
            return this.f88214b.getName();
        }
        StringBuilder sb2 = new StringBuilder("@");
        m2.a(this.f88213a, sb2, " ");
        sb2.append(this.f88214b.getName());
        return sb2.toString();
    }
}