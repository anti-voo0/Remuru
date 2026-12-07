package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.j0;
import com.google.crypto.tink.aead.r0;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.proto.j5;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: AesGcmSivKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<j0, com.google.crypto.tink.b> f85452a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.d0(), j0.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y.a<r0> f85453b = new n0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z.a<r0> f85454c = new o0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85455d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesGcmSivKey", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.z0.la());

    private q0() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 a() throws GeneralSecurityException {
        r0.b bVarB = r0.b();
        bVarB.b(16);
        bVarB.c(r0.c.f85506b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() throws GeneralSecurityException {
        r0.b bVarB = r0.b();
        bVarB.b(32);
        bVarB.c(r0.c.f85508d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() throws GeneralSecurityException {
        r0.b bVarB = r0.b();
        bVarB.b(32);
        bVarB.c(r0.c.f85506b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 d() throws GeneralSecurityException {
        r0.b bVarB = r0.b();
        bVarB.b(16);
        bVarB.c(r0.c.f85508d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static final com.google.crypto.tink.b1 f() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new l0());
    }

    public static final com.google.crypto.tink.b1 g() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new m0());
    }

    private static boolean h() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static j0 i(r0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        j0.b bVarF = j0.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(x5.c.c(parameters.c()));
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    static j0 j(r0 parameters, InputStream stream, @tb.h Integer idRequirement, com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        j0.b bVarF = j0.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(com.google.crypto.tink.internal.w0.g(stream, parameters.c(), access));
        return bVarF.a();
    }

    private static Map<String, com.google.crypto.tink.o1> k() throws GeneralSecurityException {
        HashMap map = new HashMap();
        r0.b bVarB = r0.b();
        bVarB.b(16);
        r0.c cVar = r0.c.f85506b;
        bVarB.c(cVar);
        map.put("AES128_GCM_SIV", bVarB.a());
        r0.b bVarB2 = r0.b();
        bVarB2.b(16);
        r0.c cVar2 = r0.c.f85508d;
        bVarB2.c(cVar2);
        map.put("AES128_GCM_SIV_RAW", bVarB2.a());
        r0.b bVarB3 = r0.b();
        bVarB3.b(32);
        bVarB3.c(cVar);
        map.put("AES256_GCM_SIV", bVarB3.a());
        r0.b bVarB4 = r0.b();
        bVarB4.b(32);
        bVarB4.c(cVar2);
        map.put("AES256_GCM_SIV_RAW", bVarB4.a());
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new k0());
    }

    public static final com.google.crypto.tink.b1 m() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new p0());
    }

    public static void n(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        com.google.crypto.tink.aead.internal.u.g();
        if (h()) {
            com.google.crypto.tink.internal.c0.c().d(f85452a);
            com.google.crypto.tink.internal.b0.c().e(k());
            com.google.crypto.tink.internal.z.d().a(f85454c, r0.class);
            com.google.crypto.tink.internal.y.f().b(f85453b, r0.class);
            com.google.crypto.tink.internal.l.d().h(f85455d, newKeyAllowed);
        }
    }
}