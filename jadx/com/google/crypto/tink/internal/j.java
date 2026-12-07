package com.google.crypto.tink.internal;

import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: InternalConfiguration.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j extends com.google.crypto.tink.h {

    /* JADX INFO: compiled from: InternalConfiguration.java */
    private static class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0 f85963a;

        @Override // com.google.crypto.tink.internal.j
        public Class<?> b(Class<?> wrapperClassObject) throws GeneralSecurityException {
            return this.f85963a.e(wrapperClassObject);
        }

        @Override // com.google.crypto.tink.internal.j
        public <P> P c(x0 x0Var, Class<P> cls) throws GeneralSecurityException {
            return (P) this.f85963a.f(x0Var, cls);
        }

        @Override // com.google.crypto.tink.internal.j
        public <B, P> P d(n0<B> n0Var, Class<P> cls) throws GeneralSecurityException {
            return (P) this.f85963a.g(n0Var, cls);
        }

        private b(m0 registry) {
            this.f85963a = registry;
        }
    }

    public static j a(m0 registry) {
        return new b(registry);
    }

    public abstract Class<?> b(Class<?> wrapperClassObject) throws GeneralSecurityException;

    public abstract <P> P c(x0 key, Class<P> primitiveClass) throws GeneralSecurityException;

    public abstract <B, P> P d(n0<B> primitiveSet, Class<P> clazz) throws GeneralSecurityException;
}