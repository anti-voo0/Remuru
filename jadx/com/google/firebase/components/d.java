package com.google.firebase.components;

import java.util.Set;

/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: classes5.dex */
public interface d {
    default <T> r6.b<Set<T>> b(Class<T> cls) {
        return h(a0.b(cls));
    }

    default <T> Set<T> c(Class<T> cls) {
        return g(a0.b(cls));
    }

    default <T> r6.b<T> d(Class<T> cls) {
        return f(a0.b(cls));
    }

    <T> r6.a<T> e(a0<T> a0Var);

    <T> r6.b<T> f(a0<T> a0Var);

    default <T> Set<T> g(a0<T> a0Var) {
        return h(a0Var).get();
    }

    default <T> T get(Class<T> cls) {
        return (T) i(a0.b(cls));
    }

    <T> r6.b<Set<T>> h(a0<T> a0Var);

    default <T> T i(a0<T> a0Var) {
        r6.b<T> bVarF = f(a0Var);
        if (bVarF == null) {
            return null;
        }
        return bVarF.get();
    }

    default <T> r6.a<T> j(Class<T> cls) {
        return e(a0.b(cls));
    }
}