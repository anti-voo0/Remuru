package com.bumptech.glide.util;

import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f76143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f76144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f76145c;

    public j() {
    }

    public void a(@o0 Class<?> cls, @o0 Class<?> cls2) {
        b(cls, cls2, null);
    }

    public void b(@o0 Class<?> cls, @o0 Class<?> cls2, @q0 Class<?> cls3) {
        this.f76143a = cls;
        this.f76144b = cls2;
        this.f76145c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f76143a.equals(jVar.f76143a) && this.f76144b.equals(jVar.f76144b) && m.d(this.f76145c, jVar.f76145c);
    }

    public int hashCode() {
        int iHashCode = (this.f76144b.hashCode() + (this.f76143a.hashCode() * 31)) * 31;
        Class<?> cls = this.f76145c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f76143a + ", second=" + this.f76144b + '}';
    }

    public j(@o0 Class<?> cls, @o0 Class<?> cls2) {
        a(cls, cls2);
    }

    public j(@o0 Class<?> cls, @o0 Class<?> cls2, @q0 Class<?> cls3) {
        b(cls, cls2, cls3);
    }
}