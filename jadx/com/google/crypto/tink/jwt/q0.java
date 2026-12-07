package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JwtPublicKeyVerifyWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
class q0 implements com.google.crypto.tink.internal.p0<o0, o0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q0 f86216a = new q0();

    /* JADX INFO: compiled from: JwtPublicKeyVerifyWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final o0 f86217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f86218b;

        a(o0 verify, int id2) {
            this.f86217a = verify;
            this.f86218b = id2;
        }
    }

    /* JADX INFO: compiled from: JwtPublicKeyVerifyWrapper.java */
    @y5.j
    private static class b implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v.a f86219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<a> f86220b;

        public b(v.a logger, List<a> allVerifiers) {
            this.f86219a = logger;
            this.f86220b = allVerifiers;
        }

        @Override // com.google.crypto.tink.jwt.o0
        public b2 a(String compact, z1 validator) throws GeneralSecurityException {
            Iterator<a> it = this.f86220b.iterator();
            GeneralSecurityException generalSecurityException = null;
            while (it.hasNext()) {
                try {
                    b2 b2VarA = it.next().f86217a.a(compact, validator);
                    this.f86219a.getClass();
                    return b2VarA;
                } catch (GeneralSecurityException e10) {
                    if (e10 instanceof JwtInvalidException) {
                        generalSecurityException = e10;
                    }
                }
            }
            this.f86219a.getClass();
            if (generalSecurityException != null) {
                throw generalSecurityException;
            }
            throw new GeneralSecurityException("invalid JWT");
        }
    }

    q0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86216a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<o0> a() {
        return o0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<o0> b() {
        return o0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o0 c(final com.google.crypto.tink.internal.n0<o0> primitives) throws GeneralSecurityException {
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        ArrayList arrayList = new ArrayList(qVarG.size());
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA = qVarG.a(i10);
            arrayList.add(new a((o0) primitives.j(aVarA), aVarA.getId()));
        }
        return new b(!primitives.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "jwtverify", "verify") : com.google.crypto.tink.internal.w.f86054a, arrayList);
    }
}