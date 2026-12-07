package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.o0;
import com.google.crypto.tink.streamingaead.q;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x1;
import com.google.crypto.tink.z0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesGcmHkdfStreamingKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<i, x1> f87706a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.i0(), i.class, x1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0<x1> f87707b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", x1.class, j5.c.SYMMETRIC, o0.qa());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<q> f87708c = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.a<q> f87709d = new m();

    private p() {
    }

    public static b1 a() {
        q.b bVar = new q.b();
        bVar.e(32);
        bVar.c(32);
        bVar.b(1048576);
        bVar.d(q.c.f87719c);
        return b1.b(bVar.a());
    }

    public static b1 b() {
        q.b bVar = new q.b();
        bVar.e(16);
        bVar.c(16);
        bVar.b(1048576);
        bVar.d(q.c.f87719c);
        return b1.b(bVar.a());
    }

    public static b1 c() {
        q.b bVar = new q.b();
        bVar.e(32);
        bVar.c(32);
        bVar.b(4096);
        bVar.d(q.c.f87719c);
        return b1.b(bVar.a());
    }

    public static b1 d() {
        q.b bVar = new q.b();
        bVar.e(16);
        bVar.c(16);
        bVar.b(4096);
        bVar.d(q.c.f87719c);
        return b1.b(bVar.a());
    }

    public static final b1 f() {
        return (b1) TinkBugException.a(new n());
    }

    public static final b1 g() {
        return (b1) TinkBugException.a(new o());
    }

    public static final b1 h() {
        return (b1) TinkBugException.a(new j());
    }

    public static final b1 i() {
        return (b1) TinkBugException.a(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static i j(q parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return i.e(parameters, x5.c.c(parameters.f()));
    }

    @com.google.crypto.tink.a
    static i k(q parameters, InputStream stream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        return i.e(parameters, w0.g(stream, parameters.f(), access));
    }

    static String l() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
    }

    private static Map<String, o1> m() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM_HKDF_4KB", a0.f87637e);
        map.put("AES128_GCM_HKDF_1MB", a0.f87638f);
        map.put("AES256_GCM_HKDF_4KB", a0.f87639g);
        map.put("AES256_GCM_HKDF_1MB", a0.f87640h);
        return Collections.unmodifiableMap(map);
    }

    public static void n(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES-GCM HKDF Streaming AEAD is not supported in FIPS mode");
        }
        com.google.crypto.tink.streamingaead.internal.j.g();
        com.google.crypto.tink.internal.b0.c().e(m());
        com.google.crypto.tink.internal.z.d().a(f87709d, q.class);
        com.google.crypto.tink.internal.y.f().b(f87708c, q.class);
        com.google.crypto.tink.internal.c0.c().d(f87706a);
        com.google.crypto.tink.internal.l.d().h(f87707b, newKeyAllowed);
    }
}