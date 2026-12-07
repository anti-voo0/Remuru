package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.s0;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: HybridDecryptWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0 implements p0<s0, s0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f85648a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, s0> f85649b = com.google.crypto.tink.internal.k0.b(new z(), com.google.crypto.tink.internal.s.class, s0.class);

    /* JADX INFO: compiled from: HybridDecryptWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s0 f85650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85651b;

        public a(s0 hybridDecrypt, int id2) {
            this.f85650a = hybridDecrypt;
            this.f85651b = id2;
        }
    }

    /* JADX INFO: compiled from: HybridDecryptWrapper.java */
    private static class b implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.internal.j0<a> f85652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v.a f85653b;

        public b(com.google.crypto.tink.internal.j0<a> allHybridDecrypts, v.a decLogger) {
            this.f85652a = allHybridDecrypts;
            this.f85653b = decLogger;
        }

        @Override // com.google.crypto.tink.s0
        public byte[] b(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
            Iterator<a> it = this.f85652a.a(ciphertext).iterator();
            while (it.hasNext()) {
                try {
                    byte[] bArrB = it.next().f85650a.b(ciphertext, contextInfo);
                    this.f85653b.getClass();
                    return bArrB;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f85653b.getClass();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    a0() {
    }

    private static x5.a d(x0 key) throws GeneralSecurityException {
        if (key instanceof h0) {
            return ((h0) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.c());
    }

    public static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f85648a);
        com.google.crypto.tink.internal.c0.c().d(f85649b);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f85648a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<s0> a() {
        return s0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<s0> b() {
        return s0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s0 c(final com.google.crypto.tink.internal.n0<s0> primitives) throws GeneralSecurityException {
        j0.b bVar = new j0.b();
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA = qVarG.a(i10);
            bVar.b(d(aVarA.getKey()), new a(primitives.j(aVarA), aVarA.getId()));
        }
        return new b(bVar.a(), !primitives.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "hybrid_decrypt", "decrypt") : com.google.crypto.tink.internal.w.f86054a);
    }
}