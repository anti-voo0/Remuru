package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.m1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: MacWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class e0 implements p0<m1, m1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f86375a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, m1> f86376b = com.google.crypto.tink.internal.k0.b(new d0(), com.google.crypto.tink.internal.s.class, m1.class);

    /* JADX INFO: compiled from: MacWrapper.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m1 f86377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86378b;

        public b(m1 mac, int id2) {
            this.f86377a = mac;
            this.f86378b = id2;
        }
    }

    /* JADX INFO: compiled from: MacWrapper.java */
    private static class c implements m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f86379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.crypto.tink.internal.j0<b> f86380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f86381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v.a f86382d;

        @Override // com.google.crypto.tink.m1
        public void a(final byte[] mac, final byte[] data) throws GeneralSecurityException {
            Iterator it = this.f86380b.a(mac).iterator();
            while (it.hasNext()) {
                try {
                    ((b) it.next()).f86377a.a(mac, data);
                    v.a aVar = this.f86382d;
                    int length = data.length;
                    aVar.getClass();
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f86382d.getClass();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // com.google.crypto.tink.m1
        public byte[] b(final byte[] data) throws GeneralSecurityException {
            try {
                byte[] bArrB = this.f86379a.f86377a.b(data);
                v.a aVar = this.f86381c;
                int i10 = this.f86379a.f86378b;
                int length = data.length;
                aVar.getClass();
                return bArrB;
            } catch (GeneralSecurityException e10) {
                this.f86381c.getClass();
                throw e10;
            }
        }

        private c(b primary, com.google.crypto.tink.internal.j0<b> allMacs, v.a computeLogger, v.a verifyLogger) {
            this.f86379a = primary;
            this.f86380b = allMacs;
            this.f86381c = computeLogger;
            this.f86382d = verifyLogger;
        }
    }

    e0() {
    }

    private static x5.a d(x0 key) throws GeneralSecurityException {
        if (key instanceof a0) {
            return ((a0) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.e());
    }

    static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86375a);
        com.google.crypto.tink.internal.c0.c().d(f86376b);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f86375a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<m1> a() {
        return m1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<m1> b() {
        return m1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public m1 c(final n0<m1> primitives) throws GeneralSecurityException {
        v.a aVar;
        v.a aVarA;
        j0.b bVar = new j0.b();
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA2 = qVarG.a(i10);
            bVar.b(d(aVarA2.getKey()), new b((m1) primitives.j(aVarA2), aVarA2.getId()));
        }
        if (primitives.f().a()) {
            aVar = com.google.crypto.tink.internal.w.f86054a;
            aVarA = aVar;
        } else {
            com.google.crypto.tink.internal.v vVarB = com.google.crypto.tink.internal.a0.c().b();
            v.a aVarA3 = vVarB.a(qVarG, primitives.f(), "mac", "compute");
            aVarA = vVarB.a(qVarG, primitives.f(), "mac", "verify");
            aVar = aVarA3;
        }
        return new c(new b((m1) primitives.j(qVarG.b()), qVarG.b().getId()), bVar.a(), aVar, aVarA);
    }
}