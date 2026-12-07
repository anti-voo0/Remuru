package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MutablePrimitiveRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c0 f85897b = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<m0> f85898a = new AtomicReference<>(m0.c().c());

    c0() {
    }

    public static c0 c() {
        return f85897b;
    }

    public static void f() {
        f85897b = new c0();
    }

    public <WrapperPrimitiveT> Class<?> a(Class<WrapperPrimitiveT> wrapperClassObject) throws GeneralSecurityException {
        return this.f85898a.get().e(wrapperClassObject);
    }

    public <KeyT extends x0, PrimitiveT> PrimitiveT b(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        return (PrimitiveT) this.f85898a.get().f(keyt, cls);
    }

    public synchronized <KeyT extends x0, PrimitiveT> void d(k0<KeyT, PrimitiveT> constructor) throws GeneralSecurityException {
        m0.b bVarD = m0.d(this.f85898a.get());
        bVarD.d(constructor);
        this.f85898a.set(bVarD.c());
    }

    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void e(p0<InputPrimitiveT, WrapperPrimitiveT> wrapper) throws GeneralSecurityException {
        m0.b bVarD = m0.d(this.f85898a.get());
        bVarD.e(wrapper);
        this.f85898a.set(bVarD.c());
    }

    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT g(n0<InputPrimitiveT> n0Var, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        return (WrapperPrimitiveT) this.f85898a.get().g(n0Var, cls);
    }
}