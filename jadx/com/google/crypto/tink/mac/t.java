package com.google.crypto.tink.mac;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.m1;
import com.google.crypto.tink.mac.m;
import com.google.crypto.tink.mac.u;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.g3;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.z0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HmacKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<m, i> f86459a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.l(), m.class, i.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<m, m1> f86460b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.i(), m.class, m1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z0<m1> f86461c = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.HmacKey", m1.class, j5.c.SYMMETRIC, g3.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.a<u> f86462d = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<u> f86463e = new r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c.b f86464f = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private t() {
    }

    public static /* synthetic */ b1 a() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(64);
        bVarB.d(32);
        bVarB.b(u.c.f86477f);
        bVarB.e(u.d.f86479b);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 b() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(64);
        bVarB.d(64);
        bVarB.b(u.c.f86477f);
        bVarB.e(u.d.f86479b);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 c() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(32);
        bVarB.d(32);
        bVarB.b(u.c.f86475d);
        bVarB.e(u.d.f86479b);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 d() throws GeneralSecurityException {
        u.b bVarB = u.b();
        bVarB.c(32);
        bVarB.d(16);
        bVarB.b(u.c.f86475d);
        bVarB.e(u.d.f86479b);
        return b1.b(bVarB.a());
    }

    @com.google.crypto.tink.a
    static m e(u parameters, InputStream stream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        m.b bVarF = m.f();
        bVarF.e(parameters);
        bVarF.d(w0.g(stream, parameters.e(), access));
        bVarF.c(idRequirement);
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    static m f(u parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        m.b bVarF = m.f();
        bVarF.e(parameters);
        bVarF.d(x5.c.c(parameters.e()));
        bVarF.c(idRequirement);
        return bVarF.a();
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    public static final b1 h() {
        return (b1) TinkBugException.a(new s());
    }

    public static final b1 i() {
        return (b1) TinkBugException.a(new p());
    }

    public static final b1 j() {
        return (b1) TinkBugException.a(new o());
    }

    public static final b1 k() {
        return (b1) TinkBugException.a(new n());
    }

    private static Map<String, o1> l() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", k0.f86443a);
        u.b bVarB = u.b();
        bVarB.c(32);
        bVarB.d(16);
        u.d dVar = u.d.f86482e;
        bVarB.e(dVar);
        u.c cVar = u.c.f86475d;
        bVarB.b(cVar);
        map.put("HMAC_SHA256_128BITTAG_RAW", bVarB.a());
        u.b bVarB2 = u.b();
        bVarB2.c(32);
        bVarB2.d(32);
        u.d dVar2 = u.d.f86479b;
        bVarB2.e(dVar2);
        bVarB2.b(cVar);
        map.put("HMAC_SHA256_256BITTAG", bVarB2.a());
        u.b bVarB3 = u.b();
        bVarB3.c(32);
        bVarB3.d(32);
        bVarB3.e(dVar);
        bVarB3.b(cVar);
        map.put("HMAC_SHA256_256BITTAG_RAW", bVarB3.a());
        u.b bVarB4 = u.b();
        bVarB4.c(64);
        bVarB4.d(16);
        bVarB4.e(dVar2);
        u.c cVar2 = u.c.f86477f;
        bVarB4.b(cVar2);
        map.put("HMAC_SHA512_128BITTAG", bVarB4.a());
        u.b bVarB5 = u.b();
        bVarB5.c(64);
        bVarB5.d(16);
        bVarB5.e(dVar);
        bVarB5.b(cVar2);
        map.put("HMAC_SHA512_128BITTAG_RAW", bVarB5.a());
        u.b bVarB6 = u.b();
        bVarB6.c(64);
        bVarB6.d(32);
        bVarB6.e(dVar2);
        bVarB6.b(cVar2);
        map.put("HMAC_SHA512_256BITTAG", bVarB6.a());
        u.b bVarB7 = u.b();
        bVarB7.c(64);
        bVarB7.d(32);
        bVarB7.e(dVar);
        bVarB7.b(cVar2);
        map.put("HMAC_SHA512_256BITTAG_RAW", bVarB7.a());
        map.put("HMAC_SHA512_512BITTAG", k0.f86446d);
        u.b bVarB8 = u.b();
        bVarB8.c(64);
        bVarB8.d(64);
        bVarB8.e(dVar);
        bVarB8.b(cVar2);
        map.put("HMAC_SHA512_512BITTAG_RAW", bVarB8.a());
        return Collections.unmodifiableMap(map);
    }

    public static void m(boolean newKeyAllowed) throws GeneralSecurityException {
        c.b bVar = f86464f;
        if (!bVar.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.mac.internal.q.h();
        com.google.crypto.tink.internal.c0.c().d(f86459a);
        com.google.crypto.tink.internal.c0.c().d(f86460b);
        com.google.crypto.tink.internal.b0.c().e(l());
        com.google.crypto.tink.internal.y.f().b(f86463e, u.class);
        com.google.crypto.tink.internal.z.d().a(f86462d, u.class);
        com.google.crypto.tink.internal.l.d().i(f86461c, bVar, newKeyAllowed);
    }
}