package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.s;
import com.google.crypto.tink.aead.z;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.j5;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesEaxKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<s, com.google.crypto.tink.b> f85548a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.c0(), s.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85549b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesEaxKey", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.g0.qa());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<z> f85550c = new u();

    private y() {
    }

    public static /* synthetic */ com.google.crypto.tink.b1 a() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(z.c.f85564b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 b() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(32);
        bVarB.d(16);
        bVarB.e(z.c.f85566d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 c() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(z.c.f85566d);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static /* synthetic */ com.google.crypto.tink.b1 e() throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(16);
        bVarB.d(16);
        bVarB.e(z.c.f85564b);
        return com.google.crypto.tink.b1.b(bVarB.a());
    }

    public static final com.google.crypto.tink.b1 f() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new t());
    }

    public static final com.google.crypto.tink.b1 g() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static s h(z parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        n(parameters);
        s.b bVarF = s.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(x5.c.c(parameters.d()));
        return bVarF.a();
    }

    static String i() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    private static Map<String, com.google.crypto.tink.o1> j() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_EAX", f2.f85246c);
        z.b bVarB = z.b();
        bVarB.b(16);
        bVarB.c(16);
        bVarB.d(16);
        z.c cVar = z.c.f85566d;
        bVarB.e(cVar);
        map.put("AES128_EAX_RAW", bVarB.a());
        map.put("AES256_EAX", f2.f85247d);
        z.b bVarB2 = z.b();
        bVarB2.b(16);
        bVarB2.c(32);
        bVarB2.d(16);
        bVarB2.e(cVar);
        map.put("AES256_EAX_RAW", bVarB2.a());
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 k() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new v());
    }

    public static final com.google.crypto.tink.b1 l() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new x());
    }

    public static void m(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        com.google.crypto.tink.aead.internal.j.h();
        com.google.crypto.tink.internal.c0.c().d(f85548a);
        com.google.crypto.tink.internal.b0.c().e(j());
        com.google.crypto.tink.internal.y.f().b(f85550c, z.class);
        com.google.crypto.tink.internal.l.d().h(f85549b, newKeyAllowed);
    }

    private static final void n(z parameters) throws GeneralSecurityException {
        if (parameters.d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}