package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.r2;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.o7;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: XChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85475b = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<k2, com.google.crypto.tink.b> f85474a = com.google.crypto.tink.internal.k0.b(new n2(), k2.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85476c = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, o7.la());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.a<r2> f85477d = new o2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final y.a<r2> f85478e = new p2();

    private q2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.b d(k2 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.s0.e() ? com.google.crypto.tink.aead.internal.s0.c(key) : com.google.crypto.tink.subtle.y0.c(key);
    }

    @com.google.crypto.tink.a
    static k2 e(r2 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return k2.f(parameters.d(), x5.c.c(32), idRequirement);
    }

    @com.google.crypto.tink.a
    static k2 f(r2 parameters, InputStream stream, @tb.h Integer idRequirement, com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        return k2.f(parameters.d(), com.google.crypto.tink.internal.w0.g(stream, 32, access), idRequirement);
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    private static Map<String, com.google.crypto.tink.o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", r2.c(r2.a.f85511b));
        map.put("XCHACHA20_POLY1305_RAW", r2.c(r2.a.f85513d));
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 i() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new m2());
    }

    public static void j(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        com.google.crypto.tink.aead.internal.x0.g();
        com.google.crypto.tink.internal.c0.c().d(f85474a);
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.y.f().b(f85478e, r2.class);
        com.google.crypto.tink.internal.z.d().a(f85477d, r2.class);
        com.google.crypto.tink.internal.l.d().h(f85476c, newKeyAllowed);
    }

    public static final com.google.crypto.tink.b1 k() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new l2());
    }
}