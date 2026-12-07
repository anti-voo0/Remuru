package com.google.crypto.tink.prf;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.prf.g;
import com.google.crypto.tink.prf.m;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.z2;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HkdfPrfKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<g, com.google.crypto.tink.subtle.prf.c> f86540a = k0.b(new i(), g.class, com.google.crypto.tink.subtle.prf.c.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0<g, z> f86541b = k0.b(new j(), g.class, z.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z0<z> f86542c = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.HkdfPrfKey", z.class, j5.c.SYMMETRIC, z2.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final y.a<m> f86543d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f86544e = 32;

    private l() {
    }

    public static /* synthetic */ b1 d() throws GeneralSecurityException {
        m.b bVarB = m.b();
        bVarB.c(32);
        bVarB.b(m.c.f86554d);
        return b1.b(bVarB.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z e(g key) throws GeneralSecurityException {
        return com.google.crypto.tink.subtle.prf.b.c(f(key));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.subtle.prf.c f(g key) throws GeneralSecurityException {
        m(key.g());
        return com.google.crypto.tink.subtle.prf.a.f(key);
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.HkdfPrfKey";
    }

    public static final b1 h() {
        return (b1) TinkBugException.a(new h());
    }

    private static Map<String, o1> i() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("HKDF_SHA256", y.f86578a);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static g j(m parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (idRequirement != null) {
            throw new GeneralSecurityException("Id Requirement is not supported for HKDF PRF keys");
        }
        m(parameters);
        g.b bVarE = g.e();
        bVarE.c(parameters);
        bVarE.b(x5.c.c(parameters.d()));
        return bVarE.a();
    }

    public static void k(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering HKDF PRF is not supported in FIPS mode");
        }
        com.google.crypto.tink.prf.internal.j.h();
        com.google.crypto.tink.internal.c0.c().d(f86541b);
        com.google.crypto.tink.internal.c0.c().d(f86540a);
        com.google.crypto.tink.internal.y.f().b(f86543d, m.class);
        com.google.crypto.tink.internal.b0.c().e(i());
        com.google.crypto.tink.internal.l.d().h(f86542c, newKeyAllowed);
    }

    public static String l() {
        return "type.googleapis.com/google.crypto.tink.HkdfPrfKey";
    }

    private static void m(m parameters) throws GeneralSecurityException {
        if (parameters.d() < 32) {
            throw new GeneralSecurityException("Key size must be at least 32");
        }
        if (parameters.c() != m.c.f86554d && parameters.c() != m.c.f86556f) {
            throw new GeneralSecurityException("Hash type must be SHA256 or SHA512");
        }
    }
}