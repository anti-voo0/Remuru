package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.y0;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.j5;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ChaCha20Poly1305KeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f85545b = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<s0, com.google.crypto.tink.b> f85544a = com.google.crypto.tink.internal.k0.b(new v0(), s0.class, com.google.crypto.tink.b.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<y0> f85546c = new w0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85547d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.i1.la());

    private x0() {
    }

    public static final com.google.crypto.tink.b1 d() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.b e(s0 key) throws GeneralSecurityException {
        return com.google.crypto.tink.aead.internal.v.f() ? com.google.crypto.tink.aead.internal.v.d(key) : com.google.crypto.tink.subtle.j.c(key);
    }

    @com.google.crypto.tink.a
    static s0 f(y0 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return s0.f(parameters.d(), x5.c.c(32), idRequirement);
    }

    static String g() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    private static Map<String, com.google.crypto.tink.o1> h() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", y0.c(y0.a.f85552b));
        map.put("CHACHA20_POLY1305_RAW", y0.c(y0.a.f85554d));
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 i() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new t0());
    }

    public static void j(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        com.google.crypto.tink.aead.internal.a0.g();
        com.google.crypto.tink.internal.c0.c().d(f85544a);
        com.google.crypto.tink.internal.y.f().b(f85546c, y0.class);
        com.google.crypto.tink.internal.b0.c().e(h());
        com.google.crypto.tink.internal.l.d().h(f85547d, newKeyAllowed);
    }
}