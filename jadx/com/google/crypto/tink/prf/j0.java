package com.google.crypto.tink.prf;

import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.v;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PrfSetWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public class j0 implements p0<z, h0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j0 f86533a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0<com.google.crypto.tink.internal.s, z> f86534b = k0.b(new i0(), com.google.crypto.tink.internal.s.class, z.class);

    /* JADX INFO: compiled from: PrfSetWrapper.java */
    private static class b extends h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Integer, z> f86535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86536b;

        /* JADX INFO: compiled from: PrfSetWrapper.java */
        @y5.j
        private static class a implements z {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final z f86537a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f86538b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final v.a f86539c;

            public a(z prf, int keyId, v.a logger) {
                this.f86537a = prf;
                this.f86538b = keyId;
                this.f86539c = logger;
            }

            @Override // com.google.crypto.tink.prf.z
            public byte[] a(byte[] input, int outputLength) throws GeneralSecurityException {
                try {
                    byte[] bArrA = this.f86537a.a(input, outputLength);
                    v.a aVar = this.f86539c;
                    int length = input.length;
                    aVar.getClass();
                    return bArrA;
                } catch (GeneralSecurityException e10) {
                    this.f86539c.getClass();
                    throw e10;
                }
            }
        }

        @Override // com.google.crypto.tink.prf.h0
        public Map<Integer, z> b() throws GeneralSecurityException {
            return this.f86535a;
        }

        @Override // com.google.crypto.tink.prf.h0
        public int c() {
            return this.f86536b;
        }

        private b(Map<Integer, z> keyIdToPrfMap, int primaryKeyId) {
            this.f86535a = keyIdToPrfMap;
            this.f86536b = primaryKeyId;
        }
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86533a);
        com.google.crypto.tink.internal.c0.c().d(f86534b);
    }

    public static void e(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f86533a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<z> a() {
        return z.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<h0> b() {
        return h0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public h0 c(n0<z> set) throws GeneralSecurityException {
        com.google.crypto.tink.internal.q qVarG = set.g();
        v.a aVarA = !set.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, set.f(), "prf", "compute") : com.google.crypto.tink.internal.w.f86054a;
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA2 = qVarG.a(i10);
            if ((aVarA2.getKey() instanceof com.google.crypto.tink.internal.s) && ((com.google.crypto.tink.internal.s) aVarA2.getKey()).e().c() != 0) {
                throw new GeneralSecurityException("Cannot build PrfSet with keys with non-empty output prefix");
            }
            map.put(Integer.valueOf(aVarA2.getId()), new b.a((z) set.j(aVarA2), aVarA2.getId(), aVarA));
        }
        return new b(map, qVarG.b().getId());
    }
}