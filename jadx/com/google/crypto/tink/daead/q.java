package com.google.crypto.tink.daead;

import com.google.crypto.tink.internal.a0;
import com.google.crypto.tink.internal.c0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.r0;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: DeterministicAeadWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class q implements p0<r0, r0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q f85616a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0<com.google.crypto.tink.internal.s, r0> f85617b = k0.b(new p(), com.google.crypto.tink.internal.s.class, r0.class);

    /* JADX INFO: compiled from: DeterministicAeadWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f85618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f85619b;

        public a(r0 daead, int id2) {
            this.f85618a = daead;
            this.f85619b = id2;
        }
    }

    /* JADX INFO: compiled from: DeterministicAeadWrapper.java */
    private static class b implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f85620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j0<a> f85621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f85622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v.a f85623d;

        public b(a primary, j0<a> allDaeads, v.a encLogger, v.a decLogger) {
            this.f85620a = primary;
            this.f85621b = allDaeads;
            this.f85622c = encLogger;
            this.f85623d = decLogger;
        }

        @Override // com.google.crypto.tink.r0
        public byte[] a(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
            Iterator<a> it = this.f85621b.a(ciphertext).iterator();
            while (it.hasNext()) {
                try {
                    byte[] bArrA = it.next().f85618a.a(ciphertext, associatedData);
                    this.f85623d.getClass();
                    return bArrA;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f85623d.getClass();
            throw new GeneralSecurityException("decryption failed");
        }

        @Override // com.google.crypto.tink.r0
        public byte[] b(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
            try {
                byte[] bArrB = this.f85620a.f85618a.b(plaintext, associatedData);
                v.a aVar = this.f85622c;
                int i10 = this.f85620a.f85619b;
                int length = plaintext.length;
                aVar.getClass();
                return bArrB;
            } catch (GeneralSecurityException e10) {
                this.f85622c.getClass();
                throw e10;
            }
        }
    }

    q() {
    }

    private static x5.a d(x0 key) throws GeneralSecurityException {
        if (key instanceof m) {
            return ((m) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.c());
    }

    public static void e() throws GeneralSecurityException {
        c0.c().e(f85616a);
        c0.c().d(f85617b);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f85616a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<r0> a() {
        return r0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<r0> b() {
        return r0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public r0 c(final n0<r0> primitives) throws GeneralSecurityException {
        v.a aVarA;
        v.a aVarA2;
        j0.b bVar = new j0.b();
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA3 = qVarG.a(i10);
            bVar.b(d(aVarA3.getKey()), new a(primitives.j(aVarA3), aVarA3.getId()));
        }
        if (primitives.f().a()) {
            aVarA = w.f86054a;
            aVarA2 = aVarA;
        } else {
            v vVarB = a0.c().b();
            aVarA = vVarB.a(qVarG, primitives.f(), "daead", "encrypt");
            aVarA2 = vVarB.a(qVarG, primitives.f(), "daead", "decrypt");
        }
        return new b(new a(primitives.j(qVarG.b()), qVarG.b().getId()), bVar.a(), aVarA, aVarA2);
    }
}