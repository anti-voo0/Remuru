package com.google.crypto.tink.aead;

import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: AeadWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class k implements com.google.crypto.tink.internal.p0<com.google.crypto.tink.b, com.google.crypto.tink.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f85416a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, com.google.crypto.tink.b> f85417b = com.google.crypto.tink.internal.k0.b(new j(), com.google.crypto.tink.internal.s.class, com.google.crypto.tink.b.class);

    /* JADX INFO: compiled from: AeadWrapper.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.crypto.tink.b f85418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85419b;

        public b(com.google.crypto.tink.b aead, int id2) {
            this.f85418a = aead;
            this.f85419b = id2;
        }
    }

    /* JADX INFO: compiled from: AeadWrapper.java */
    private static class c implements com.google.crypto.tink.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f85420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.crypto.tink.internal.j0<b> f85421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f85422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v.a f85423d;

        @Override // com.google.crypto.tink.b
        public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
            try {
                byte[] bArrA = this.f85420a.f85418a.a(plaintext, associatedData);
                v.a aVar = this.f85422c;
                int i10 = this.f85420a.f85419b;
                int length = plaintext.length;
                aVar.getClass();
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f85422c.getClass();
                throw e10;
            }
        }

        @Override // com.google.crypto.tink.b
        public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
            Iterator<b> it = this.f85421b.a(ciphertext).iterator();
            while (it.hasNext()) {
                try {
                    byte[] bArrB = it.next().f85418a.b(ciphertext, associatedData);
                    this.f85423d.getClass();
                    return bArrB;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f85423d.getClass();
            throw new GeneralSecurityException("decryption failed");
        }

        private c(b primary, com.google.crypto.tink.internal.j0<b> allAeads, v.a encLogger, v.a decLogger) {
            this.f85420a = primary;
            this.f85421b = allAeads;
            this.f85422c = encLogger;
            this.f85423d = decLogger;
        }
    }

    k() {
    }

    private static x5.a d(com.google.crypto.tink.x0 key) throws GeneralSecurityException {
        if (key instanceof g) {
            return ((g) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.c());
    }

    public static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f85416a);
        com.google.crypto.tink.internal.c0.c().d(f85417b);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f85416a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<com.google.crypto.tink.b> a() {
        return com.google.crypto.tink.b.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<com.google.crypto.tink.b> b() {
        return com.google.crypto.tink.b.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public com.google.crypto.tink.b c(final com.google.crypto.tink.internal.n0<com.google.crypto.tink.b> pset) throws GeneralSecurityException {
        v.a aVar;
        v.a aVarA;
        j0.b bVar = new j0.b();
        com.google.crypto.tink.internal.q qVarG = pset.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA2 = qVarG.a(i10);
            bVar.b(d(aVarA2.getKey()), new b(pset.j(aVarA2), aVarA2.getId()));
        }
        if (pset.f().a()) {
            aVar = com.google.crypto.tink.internal.w.f86054a;
            aVarA = aVar;
        } else {
            com.google.crypto.tink.internal.v vVarB = com.google.crypto.tink.internal.a0.c().b();
            v.a aVarA3 = vVarB.a(qVarG, pset.f(), "aead", "encrypt");
            aVarA = vVarB.a(qVarG, pset.f(), "aead", "decrypt");
            aVar = aVarA3;
        }
        return new c(new b(pset.j(qVarG.b()), qVarG.b().getId()), bVar.a(), aVar, aVarA);
    }
}