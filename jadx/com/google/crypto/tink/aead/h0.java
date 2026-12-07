package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.a0;
import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.proto.j5;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesGcmKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<a0, com.google.crypto.tink.b> f85271a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.n(), a0.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85272b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesGcmKey", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.u0.la());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z.a<i0> f85273c = new b0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y.a<i0> f85274d = new c0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f85275e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private h0() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 a() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(i0.c.f85289b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85291d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 e() throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(i0.c.f85289b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static final com.google.crypto.tink.b1 f() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new e0());
    }

    public static final com.google.crypto.tink.b1 g() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new g0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static a0 h(i0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        o(parameters);
        a0.b bVarF = a0.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(x5.c.c(parameters.d()));
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    static a0 i(i0 parameters, InputStream stream, @tb.h Integer idRequirement, com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        o(parameters);
        a0.b bVarF = a0.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(com.google.crypto.tink.internal.w0.g(stream, parameters.d(), access));
        return bVarF.a();
    }

    static String j() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    private static Map<String, com.google.crypto.tink.o1> k() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM", f2.f85244a);
        i0.b bVarB = i0.b();
        bVarB.b(12);
        bVarB.c(16);
        bVarB.d(16);
        i0.c cVar = i0.c.f85291d;
        bVarB.e(cVar);
        map.put("AES128_GCM_RAW", bVarB.a());
        map.put("AES256_GCM", f2.f85245b);
        i0.b bVarB2 = i0.b();
        bVarB2.b(12);
        bVarB2.c(32);
        bVarB2.d(16);
        bVarB2.e(cVar);
        map.put("AES256_GCM_RAW", bVarB2.a());
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new f0());
    }

    public static final com.google.crypto.tink.b1 m() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new d0());
    }

    public static void n(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f85275e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.aead.internal.p.g();
        com.google.crypto.tink.internal.c0.c().d(f85271a);
        com.google.crypto.tink.internal.b0.c().e(k());
        com.google.crypto.tink.internal.z.d().a(f85273c, i0.class);
        com.google.crypto.tink.internal.y.f().b(f85274d, i0.class);
        com.google.crypto.tink.internal.l.d().i(f85272b, bVar, newKeyAllowed);
    }

    private static final void o(i0 parameters) throws GeneralSecurityException {
        if (parameters.d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}