package com.google.crypto.tink.daead;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.daead.a;
import com.google.crypto.tink.daead.h;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.c0;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.e1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.r0;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.z0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesSivKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85586b = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<a, r0> f85585a = k0.b(new b(), a.class, r0.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z0<r0> f85587c = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesSivKey", r0.class, j5.c.SYMMETRIC, e1.la());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.a<h> f85588d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<h> f85589e = new d();

    private g() {
    }

    public static /* synthetic */ b1 b() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(64);
        bVarB.c(h.c.f85594b);
        return b1.b(bVarB.a());
    }

    public static /* synthetic */ b1 c() throws GeneralSecurityException {
        h.b bVarB = h.b();
        bVarB.b(64);
        bVarB.c(h.c.f85596d);
        return b1.b(bVarB.a());
    }

    public static final b1 d() {
        return (b1) TinkBugException.a(new f());
    }

    @com.google.crypto.tink.a
    static a e(h parameters, InputStream stream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        l(parameters);
        a.b bVarF = a.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(w0.g(stream, parameters.c(), access));
        return bVarF.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 f(a key) throws GeneralSecurityException {
        l(key.i());
        return com.google.crypto.tink.subtle.f.c(key);
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    private static Map<String, o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES256_SIV", s.f85624a);
        h.b bVarB = h.b();
        bVarB.b(64);
        bVarB.c(h.c.f85596d);
        map.put("AES256_SIV_RAW", bVarB.a());
        return Collections.unmodifiableMap(map);
    }

    @com.google.crypto.tink.a
    static a i(h parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        l(parameters);
        a.b bVarF = a.f();
        bVarF.e(parameters);
        bVarF.c(idRequirement);
        bVarF.d(x5.c.c(parameters.c()));
        return bVarF.a();
    }

    public static final b1 j() {
        return (b1) TinkBugException.a(new e());
    }

    public static void k(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        com.google.crypto.tink.daead.internal.e.i();
        c0.c().d(f85585a);
        b0.c().e(h());
        z.d().a(f85588d, h.class);
        y.f().b(f85589e, h.class);
        com.google.crypto.tink.internal.l.d().h(f85587c, newKeyAllowed);
    }

    private static void l(h parameters) throws GeneralSecurityException {
        if (parameters.c() == 64) {
            return;
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + parameters.c() + ". Valid keys must have 64 bytes.");
    }
}