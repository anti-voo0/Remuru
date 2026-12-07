package com.google.crypto.tink.internal;

import com.google.crypto.tink.u1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: RegistryConfiguration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t0 f86038a = new t0();

    private t0() {
    }

    @y5.e
    public static j a(m0 registry) {
        throw new UnsupportedOperationException("Cannot create RegistryConfiguration from a PrimitiveRegistry");
    }

    public static t0 e() {
        return f86038a;
    }

    @Override // com.google.crypto.tink.internal.j
    @tb.h
    public Class<?> b(Class<?> wrapperClassObject) {
        return u1.e(wrapperClassObject);
    }

    @Override // com.google.crypto.tink.internal.j
    public <P> P c(x0 x0Var, Class<P> cls) throws GeneralSecurityException {
        return (P) c0.c().b(x0Var, cls);
    }

    @Override // com.google.crypto.tink.internal.j
    public <B, P> P d(n0<B> n0Var, Class<P> cls) throws GeneralSecurityException {
        return (P) u1.y(n0Var, cls);
    }
}