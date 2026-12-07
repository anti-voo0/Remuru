package com.google.crypto.tink.mac;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.m1;
import com.google.crypto.tink.mac.a;
import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesCmacKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f86383a = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y.a<h> f86384b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<a, i> f86385c = com.google.crypto.tink.internal.k0.b(new c(), a.class, i.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<a, m1> f86386d = com.google.crypto.tink.internal.k0.b(new d(), a.class, m1.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z0<m1> f86387e = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesCmacKey", m1.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.b.qa());

    private g() {
    }

    public static /* synthetic */ b1 b() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(32);
        bVarB.c(16);
        bVarB.d(h.c.f86397e);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 d() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(32);
        bVarB.c(16);
        bVarB.d(h.c.f86394b);
        return b1.b(bVarB.a());
    }

    public static final b1 f() {
        return (b1) TinkBugException.a(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static a g(h parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        m(parameters);
        a.b bVarF = a.f();
        bVarF.e(parameters);
        bVarF.c(x5.c.c(parameters.d()));
        bVarF.d(idRequirement);
        return bVarF.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i h(a key) throws GeneralSecurityException {
        m(key.i());
        return new com.google.crypto.tink.mac.internal.h(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1 i(a key) throws GeneralSecurityException {
        m(key.i());
        return com.google.crypto.tink.subtle.f0.c(key);
    }

    private static Map<String, o1> j() throws GeneralSecurityException {
        HashMap map = new HashMap();
        h hVar = k0.f86447e;
        map.put("AES_CMAC", hVar);
        map.put("AES256_CMAC", hVar);
        h.b bVarB = h.b();
        bVarB.b(32);
        bVarB.c(16);
        bVarB.d(h.c.f86397e);
        map.put("AES256_CMAC_RAW", bVarB.a());
        return Collections.unmodifiableMap(map);
    }

    public static final b1 k() {
        return (b1) TinkBugException.a(new f());
    }

    public static void l(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        com.google.crypto.tink.mac.internal.e.h();
        com.google.crypto.tink.internal.y.f().b(f86384b, h.class);
        com.google.crypto.tink.internal.c0.c().d(f86385c);
        com.google.crypto.tink.internal.c0.c().d(f86386d);
        com.google.crypto.tink.internal.b0.c().e(j());
        com.google.crypto.tink.internal.l.d().h(f86387e, newKeyAllowed);
    }

    private static void m(h parameters) throws GeneralSecurityException {
        if (parameters.d() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}