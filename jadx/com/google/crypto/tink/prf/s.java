package com.google.crypto.tink.prf;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.prf.n;
import com.google.crypto.tink.prf.t;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.n3;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.z0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HmacPrfKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<n, z> f86562a = k0.b(new com.google.crypto.tink.o(), n.class, z.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0<z> f86563b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.HmacPrfKey", z.class, j5.c.SYMMETRIC, n3.qa());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<t> f86564c = new p();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.a<t> f86565d = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c.b f86566e = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private s() {
    }

    public static /* synthetic */ b1 a() throws GeneralSecurityException {
        t.b bVarB = t.b();
        bVarB.c(64);
        bVarB.b(t.c.f86576f);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 c() throws GeneralSecurityException {
        t.b bVarB = t.b();
        bVarB.c(32);
        bVarB.b(t.c.f86574d);
        return b1.b(bVarB.a());
    }

    @com.google.crypto.tink.a
    static n d(t parameters, InputStream stream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        n.b bVarE = n.e();
        bVarE.c(parameters);
        bVarE.b(w0.g(stream, parameters.d(), access));
        return bVarE.a();
    }

    static String e() {
        return "type.googleapis.com/google.crypto.tink.HmacPrfKey";
    }

    public static final b1 f() {
        return (b1) TinkBugException.a(new o());
    }

    public static final b1 g() {
        return (b1) TinkBugException.a(new r());
    }

    private static Map<String, o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_PRF", y.f86579b);
        map.put("HMAC_SHA512_PRF", y.f86580c);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static n i(t parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (idRequirement != null) {
            throw new GeneralSecurityException("Id Requirement is not supported for HMAC PRF keys");
        }
        n.b bVarE = n.e();
        bVarE.c(parameters);
        bVarE.b(x5.c.c(parameters.d()));
        return bVarE.a();
    }

    public static void j(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86566e;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.prf.internal.o.h();
        com.google.crypto.tink.internal.c0.c().d(f86562a);
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.y.f().b(f86564c, t.class);
        com.google.crypto.tink.internal.z.d().a(f86565d, t.class);
        com.google.crypto.tink.internal.l.d().i(f86563b, bVar, newKeyAllowed);
    }
}