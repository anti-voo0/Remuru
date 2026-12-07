package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.t0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HybridEncryptWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class e0 implements p0<t0, t0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f85654a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, t0> f85655b = com.google.crypto.tink.internal.k0.b(new d0(), com.google.crypto.tink.internal.s.class, t0.class);

    /* JADX INFO: compiled from: HybridEncryptWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t0 f85656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85657b;

        public a(t0 hybridEncrypt, int id2) {
            this.f85656a = hybridEncrypt;
            this.f85657b = id2;
        }
    }

    /* JADX INFO: compiled from: HybridEncryptWrapper.java */
    private static class b implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f85658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v.a f85659b;

        public b(a primary, v.a encLogger) {
            this.f85658a = primary;
            this.f85659b = encLogger;
        }

        @Override // com.google.crypto.tink.t0
        public byte[] a(final byte[] plaintext, final byte[] contextInfo) throws GeneralSecurityException {
            t0 t0Var = this.f85658a.f85656a;
            if (t0Var == null) {
                this.f85659b.getClass();
                throw new GeneralSecurityException("keyset without primary key");
            }
            try {
                byte[] bArrA = t0Var.a(plaintext, contextInfo);
                v.a aVar = this.f85659b;
                int i10 = this.f85658a.f85657b;
                int length = plaintext.length;
                aVar.getClass();
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f85659b.getClass();
                throw e10;
            }
        }
    }

    e0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f85654a);
        com.google.crypto.tink.internal.c0.c().d(f85655b);
    }

    public static void e(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f85654a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<t0> a() {
        return t0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<t0> b() {
        return t0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public t0 c(final com.google.crypto.tink.internal.n0<t0> primitives) throws GeneralSecurityException {
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        v.a aVarA = !primitives.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "hybrid_encrypt", "encrypt") : com.google.crypto.tink.internal.w.f86054a;
        q.a aVarB = qVarG.b();
        return new b(new a(aVarB == null ? null : primitives.j(aVarB), aVarB == null ? 0 : aVarB.getId()), aVarA);
    }
}