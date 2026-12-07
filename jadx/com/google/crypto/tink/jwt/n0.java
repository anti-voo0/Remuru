package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.v;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: JwtPublicKeySignWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
class n0 implements com.google.crypto.tink.internal.p0<l0, l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n0 f86181a = new n0();

    /* JADX INFO: compiled from: JwtPublicKeySignWrapper.java */
    @y5.j
    private static class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0 f86182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f86183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f86184c;

        public a(final com.google.crypto.tink.internal.n0<l0> primitives) throws GeneralSecurityException {
            com.google.crypto.tink.internal.q qVarG = primitives.g();
            this.f86182a = (l0) primitives.j(qVarG.b());
            this.f86183b = qVarG.b().getId();
            if (primitives.f().a()) {
                this.f86184c = com.google.crypto.tink.internal.w.f86054a;
            } else {
                this.f86184c = com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "jwtsign", "sign");
            }
        }

        @Override // com.google.crypto.tink.jwt.l0
        public String a(a2 token) throws GeneralSecurityException {
            try {
                String strA = this.f86182a.a(token);
                this.f86184c.getClass();
                return strA;
            } catch (GeneralSecurityException e10) {
                this.f86184c.getClass();
                throw e10;
            }
        }
    }

    n0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86181a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<l0> a() {
        return l0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<l0> b() {
        return l0.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l0 c(final com.google.crypto.tink.internal.n0<l0> primitives) throws GeneralSecurityException {
        return new a(primitives);
    }
}