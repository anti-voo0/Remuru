package androidx.camera.core.impl;

import androidx.camera.core.impl.w0;
import java.util.Set;

/* JADX INFO: compiled from: ReadableConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface u2 extends w0 {
    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    default <ValueT> ValueT c(@androidx.annotation.o0 w0.a<ValueT> aVar) {
        return (ValueT) getConfig().c(aVar);
    }

    @Override // androidx.camera.core.impl.w0
    default void d(@androidx.annotation.o0 String str, @androidx.annotation.o0 w0.b bVar) {
        getConfig().d(str, bVar);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    default Set<w0.c> e(@androidx.annotation.o0 w0.a<?> aVar) {
        return getConfig().e(aVar);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    default <ValueT> ValueT f(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.q0 ValueT valuet) {
        return (ValueT) getConfig().f(aVar, valuet);
    }

    @Override // androidx.camera.core.impl.w0
    default boolean g(@androidx.annotation.o0 w0.a<?> aVar) {
        return getConfig().g(aVar);
    }

    @androidx.annotation.o0
    w0 getConfig();

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.q0
    default <ValueT> ValueT h(@androidx.annotation.o0 w0.a<ValueT> aVar, @androidx.annotation.o0 w0.c cVar) {
        return (ValueT) getConfig().h(aVar, cVar);
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    default Set<w0.a<?>> i() {
        return getConfig().i();
    }

    @Override // androidx.camera.core.impl.w0
    @androidx.annotation.o0
    default w0.c j(@androidx.annotation.o0 w0.a<?> aVar) {
        return getConfig().j(aVar);
    }
}