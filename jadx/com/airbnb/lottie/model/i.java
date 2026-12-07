package com.airbnb.lottie.model;

import androidx.annotation.c1;
import androidx.annotation.q0;
import androidx.core.util.p;

/* JADX INFO: compiled from: MutablePair.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    T f70537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    T f70538b;

    private static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void b(T t10, T t11) {
        this.f70537a = t10;
        this.f70538b = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return a(pVar.f43661a, this.f70537a) && a(pVar.f43662b, this.f70538b);
    }

    public int hashCode() {
        T t10 = this.f70537a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f70538b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Pair{");
        sb2.append(this.f70537a);
        sb2.append(" ");
        return androidx.camera.core.impl.d.a(sb2, this.f70538b, "}");
    }
}