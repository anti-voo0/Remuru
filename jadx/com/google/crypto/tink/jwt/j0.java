package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JwtMacWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
class j0 implements com.google.crypto.tink.internal.p0<f0, f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j0 f86144a = new j0();

    /* JADX INFO: compiled from: JwtMacWrapper.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f0 f86145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f86146b;

        b(f0 jwtMac, int id2) {
            this.f86145a = jwtMac;
            this.f86146b = id2;
        }
    }

    /* JADX INFO: compiled from: JwtMacWrapper.java */
    @y5.j
    private static class c implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f86147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b> f86148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f86149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v.a f86150d;

        @Override // com.google.crypto.tink.jwt.f0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            Iterator<b> it = this.f86148b.iterator();
            GeneralSecurityException generalSecurityException = null;
            while (it.hasNext()) {
                try {
                    b2 b2VarA = it.next().f86145a.a(compact, validator);
                    this.f86150d.getClass();
                    return b2VarA;
                } catch (GeneralSecurityException e10) {
                    if (e10 instanceof JwtInvalidException) {
                        generalSecurityException = e10;
                    }
                }
            }
            this.f86150d.getClass();
            if (generalSecurityException != null) {
                throw generalSecurityException;
            }
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // com.google.crypto.tink.jwt.f0
        public String b(a2 token) throws GeneralSecurityException {
            try {
                String strB = this.f86147a.f86145a.b(token);
                v.a aVar = this.f86149c;
                int i10 = this.f86147a.f86146b;
                aVar.getClass();
                return strB;
            } catch (GeneralSecurityException e10) {
                this.f86149c.getClass();
                throw e10;
            }
        }

        private c(b primary, List<b> allMacs, v.a computeLogger, v.a verifyLogger) {
            this.f86147a = primary;
            this.f86148b = allMacs;
            this.f86149c = computeLogger;
            this.f86150d = verifyLogger;
        }
    }

    j0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86144a);
    }

    private static void e(com.google.crypto.tink.internal.n0<f0> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet.g().b() == null) {
            throw new GeneralSecurityException("Primitive set has no primary.");
        }
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<f0> a() {
        return f0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<f0> b() {
        return f0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public f0 c(final com.google.crypto.tink.internal.n0<f0> primitives) throws GeneralSecurityException {
        v.a aVar;
        v.a aVarA;
        e(primitives);
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        ArrayList arrayList = new ArrayList(qVarG.size());
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA2 = qVarG.a(i10);
            arrayList.add(new b((f0) primitives.j(aVarA2), aVarA2.getId()));
        }
        if (primitives.f().a()) {
            aVar = com.google.crypto.tink.internal.w.f86054a;
            aVarA = aVar;
        } else {
            com.google.crypto.tink.internal.v vVarB = com.google.crypto.tink.internal.a0.c().b();
            v.a aVarA3 = vVarB.a(qVarG, primitives.f(), "jwtmac", "compute");
            aVarA = vVarB.a(qVarG, primitives.f(), "jwtmac", "verify");
            aVar = aVarA3;
        }
        return new c(new b((f0) primitives.j(qVarG.b()), qVarG.b().getId()), arrayList, aVar, aVarA);
    }
}