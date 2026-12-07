package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: PublicKeyVerifyWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class n0 implements com.google.crypto.tink.internal.p0<t1, t1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n0 f87527a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, t1> f87528b = com.google.crypto.tink.internal.k0.b(new m0(), com.google.crypto.tink.internal.s.class, t1.class);

    /* JADX INFO: compiled from: PublicKeyVerifyWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t1 f87529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f87530b;

        public a(t1 publicKeyVerify, int id2) {
            this.f87529a = publicKeyVerify;
            this.f87530b = id2;
        }
    }

    /* JADX INFO: compiled from: PublicKeyVerifyWrapper.java */
    private static class b implements t1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.internal.j0<a> f87531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v.a f87532b;

        public b(com.google.crypto.tink.internal.j0<a> allPublicKeyVerifys, v.a monitoringLogger) {
            this.f87531a = allPublicKeyVerifys;
            this.f87532b = monitoringLogger;
        }

        @Override // com.google.crypto.tink.t1
        public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
            Iterator<a> it = this.f87531a.a(signature).iterator();
            while (it.hasNext()) {
                try {
                    it.next().f87529a.a(signature, data);
                    v.a aVar = this.f87532b;
                    int length = data.length;
                    aVar.getClass();
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f87532b.getClass();
            throw new GeneralSecurityException("invalid signature");
        }
    }

    private static x5.a d(com.google.crypto.tink.x0 key) throws GeneralSecurityException {
        if (key instanceof o1) {
            return ((o1) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.e());
    }

    static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f87527a);
        com.google.crypto.tink.internal.c0.c().d(f87528b);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f87527a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<t1> a() {
        return t1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<t1> b() {
        return t1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public t1 c(final com.google.crypto.tink.internal.n0<t1> primitives) throws GeneralSecurityException {
        j0.b bVar = new j0.b();
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA = qVarG.a(i10);
            bVar.b(d(aVarA.getKey()), new a(primitives.j(aVarA), aVarA.getId()));
        }
        return new b(bVar.a(), !primitives.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "public_key_verify", "verify") : com.google.crypto.tink.internal.w.f86054a);
    }
}