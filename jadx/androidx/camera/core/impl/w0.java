package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes.dex */
public interface w0 {

    /* JADX INFO: compiled from: Config.java */
    @r5.c
    public static abstract class a<T> {
        a() {
        }

        @androidx.annotation.o0
        public static <T> a<T> a(@androidx.annotation.o0 String str, @androidx.annotation.o0 Class<?> cls) {
            return new e(str, cls, null);
        }

        @androidx.annotation.o0
        public static <T> a<T> b(@androidx.annotation.o0 String str, @androidx.annotation.o0 Class<?> cls, @androidx.annotation.q0 Object obj) {
            return new e(str, cls, obj);
        }

        @androidx.annotation.o0
        public abstract String c();

        @androidx.annotation.q0
        public abstract Object d();

        @androidx.annotation.o0
        public abstract Class<T> e();
    }

    /* JADX INFO: compiled from: Config.java */
    public interface b {
        boolean a(@androidx.annotation.o0 a<?> aVar);
    }

    /* JADX INFO: compiled from: Config.java */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    static void A(@androidx.annotation.o0 h2 h2Var, @androidx.annotation.o0 w0 w0Var, @androidx.annotation.o0 w0 w0Var2, @androidx.annotation.o0 a<?> aVar) {
        if (!Objects.equals(aVar, u1.f4697v)) {
            h2Var.o(aVar, w0Var2.j(aVar), w0Var2.c(aVar));
            return;
        }
        androidx.camera.core.resolutionselector.c cVar = (androidx.camera.core.resolutionselector.c) w0Var2.f(aVar, null);
        h2Var.o(aVar, w0Var2.j(aVar), androidx.camera.core.impl.utils.u.a((androidx.camera.core.resolutionselector.c) w0Var.f(aVar, null), cVar));
    }

    static boolean e0(@androidx.annotation.o0 c cVar, @androidx.annotation.o0 c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    @androidx.annotation.o0
    static w0 m0(@androidx.annotation.q0 w0 w0Var, @androidx.annotation.q0 w0 w0Var2) {
        if (w0Var == null && w0Var2 == null) {
            return m2.q0();
        }
        h2 h2VarT0 = w0Var2 != null ? h2.t0(w0Var2) : h2.s0();
        if (w0Var != null) {
            Iterator<a<?>> it = w0Var.i().iterator();
            while (it.hasNext()) {
                A(h2VarT0, w0Var2, w0Var, it.next());
            }
        }
        return m2.r0(h2VarT0);
    }

    @androidx.annotation.q0
    <ValueT> ValueT c(@androidx.annotation.o0 a<ValueT> aVar);

    void d(@androidx.annotation.o0 String str, @androidx.annotation.o0 b bVar);

    @androidx.annotation.o0
    Set<c> e(@androidx.annotation.o0 a<?> aVar);

    @androidx.annotation.q0
    <ValueT> ValueT f(@androidx.annotation.o0 a<ValueT> aVar, @androidx.annotation.q0 ValueT valuet);

    boolean g(@androidx.annotation.o0 a<?> aVar);

    @androidx.annotation.q0
    <ValueT> ValueT h(@androidx.annotation.o0 a<ValueT> aVar, @androidx.annotation.o0 c cVar);

    @androidx.annotation.o0
    Set<a<?>> i();

    @androidx.annotation.o0
    c j(@androidx.annotation.o0 a<?> aVar);
}