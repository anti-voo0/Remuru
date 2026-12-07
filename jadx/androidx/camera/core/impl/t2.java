package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: classes.dex */
public class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final List<q2> f4663a;

    public t2(@androidx.annotation.o0 List<q2> list) {
        this.f4663a = new ArrayList(list);
    }

    @androidx.annotation.o0
    public static String e(@androidx.annotation.o0 t2 t2Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<q2> it = t2Var.f4663a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    @androidx.annotation.m1
    public void a(@androidx.annotation.o0 q2 q2Var) {
        this.f4663a.add(q2Var);
    }

    public boolean b(@androidx.annotation.o0 Class<? extends q2> cls) {
        Iterator<q2> it = this.f4663a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.q0
    public <T extends q2> T c(@androidx.annotation.o0 Class<T> cls) {
        Iterator<q2> it = this.f4663a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @androidx.annotation.o0
    public <T extends q2> List<T> d(@androidx.annotation.o0 Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (q2 q2Var : this.f4663a) {
            if (cls.isAssignableFrom(q2Var.getClass())) {
                arrayList.add(q2Var);
            }
        }
        return arrayList;
    }
}