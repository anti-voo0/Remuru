package com.google.crypto.tink;

import com.google.crypto.tink.aead.k2;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.prf.m;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ConfigurationV0.java */
/* JADX INFO: loaded from: classes5.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f86490a = 32;

    private p0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1 h(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        if (key.i().d() == 32) {
            return com.google.crypto.tink.subtle.f0.c(key);
        }
        throw new GeneralSecurityException("AesCmac key size is not 32 bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.z i(com.google.crypto.tink.prf.a key) throws GeneralSecurityException {
        if (key.g().c() == 32) {
            return com.google.crypto.tink.subtle.d0.c(key);
        }
        throw new GeneralSecurityException("Key size must be 32 bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 j(com.google.crypto.tink.daead.a key) throws GeneralSecurityException {
        if (key.i().c() == 64) {
            return com.google.crypto.tink.subtle.f.c(key);
        }
        throw new GeneralSecurityException("invalid key size: " + key.i().c() + ". Valid keys must have 64 bytes.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b k(com.google.crypto.tink.aead.s0 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.v.f() ? com.google.crypto.tink.aead.internal.v.d(key) : com.google.crypto.tink.subtle.j.c(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.mac.i l(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        if (key.i().d() == 32) {
            return new com.google.crypto.tink.mac.internal.h(key);
        }
        throw new GeneralSecurityException("AesCmac key size is not 32 bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.z m(com.google.crypto.tink.prf.g key) throws GeneralSecurityException {
        if (key.g().d() < 32) {
            throw new GeneralSecurityException("Key size must be at least 32");
        }
        if (key.g().c() == m.c.f86554d || key.g().c() == m.c.f86556f) {
            return com.google.crypto.tink.subtle.prf.b.c(com.google.crypto.tink.subtle.prf.a.f(key));
        }
        throw new GeneralSecurityException("Hash type must be SHA256 or SHA512");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b n(k2 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.s0.e() ? com.google.crypto.tink.aead.internal.s0.c(key) : com.google.crypto.tink.subtle.y0.c(key);
    }

    public static h o() throws GeneralSecurityException {
        if (com.google.crypto.tink.config.internal.c.e()) {
            throw new GeneralSecurityException("Cannot use non-FIPS-compliant ConfigurationV0 in FIPS mode");
        }
        m0.b bVarC = com.google.crypto.tink.internal.m0.c();
        com.google.crypto.tink.mac.e0.f(bVarC);
        com.google.crypto.tink.mac.l.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new u(), com.google.crypto.tink.mac.a.class, m1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new i(), com.google.crypto.tink.mac.m.class, m1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new b0(), com.google.crypto.tink.mac.a.class, com.google.crypto.tink.mac.i.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new l(), com.google.crypto.tink.mac.m.class, com.google.crypto.tink.mac.i.class));
        com.google.crypto.tink.aead.k.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new m(), com.google.crypto.tink.aead.l.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new c0(), com.google.crypto.tink.aead.s.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new n(), com.google.crypto.tink.aead.a0.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new d0(), com.google.crypto.tink.aead.j0.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new e0(), com.google.crypto.tink.aead.s0.class, b.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new g0(), k2.class, b.class));
        com.google.crypto.tink.daead.q.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new f0(), com.google.crypto.tink.daead.a.class, r0.class));
        com.google.crypto.tink.streamingaead.l0.e(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new h0(), com.google.crypto.tink.streamingaead.a.class, x1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new i0(), com.google.crypto.tink.streamingaead.i.class, x1.class));
        com.google.crypto.tink.hybrid.e0.e(bVarC);
        com.google.crypto.tink.hybrid.a0.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new j0(), com.google.crypto.tink.hybrid.k.class, t0.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new k0(), com.google.crypto.tink.hybrid.j.class, s0.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new l0(), com.google.crypto.tink.hybrid.u.class, t0.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new m0(), com.google.crypto.tink.hybrid.m.class, s0.class));
        com.google.crypto.tink.prf.j0.e(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new n0(), com.google.crypto.tink.prf.a.class, com.google.crypto.tink.prf.z.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new o0(), com.google.crypto.tink.prf.g.class, com.google.crypto.tink.prf.z.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new o(), com.google.crypto.tink.prf.n.class, com.google.crypto.tink.prf.z.class));
        com.google.crypto.tink.signature.j0.e(bVarC);
        com.google.crypto.tink.signature.n0.f(bVarC);
        bVarC.d(com.google.crypto.tink.internal.k0.b(new p(), com.google.crypto.tink.signature.b.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new q(), com.google.crypto.tink.signature.c.class, t1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new v(), com.google.crypto.tink.signature.j.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new w(), com.google.crypto.tink.signature.p.class, t1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new x(), com.google.crypto.tink.signature.p0.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new y(), com.google.crypto.tink.signature.q0.class, t1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new z(), com.google.crypto.tink.signature.z0.class, s1.class));
        bVarC.d(com.google.crypto.tink.internal.k0.b(new a0(), com.google.crypto.tink.signature.a1.class, t1.class));
        return com.google.crypto.tink.internal.j.a(bVarC.c());
    }
}