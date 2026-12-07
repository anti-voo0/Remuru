package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.streamingaead.h;
import com.google.crypto.tink.x1;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesCtrHmacStreamingKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<a, x1> f87658a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.h0(), a.class, x1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y.a<h> f87659b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z0<x1> f87660c = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", x1.class, j5.c.SYMMETRIC, com.google.crypto.tink.proto.t.qa());

    private g() {
    }

    public static b1 a() {
        h.b bVar = new h.b();
        bVar.g(16);
        bVar.c(16);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(4096);
        return b1.b(bVar.a());
    }

    public static b1 b() {
        h.b bVar = new h.b();
        bVar.g(32);
        bVar.c(32);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(1048576);
        return b1.b(bVar.a());
    }

    public static b1 c() {
        h.b bVar = new h.b();
        bVar.g(16);
        bVar.c(16);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(1048576);
        return b1.b(bVar.a());
    }

    public static b1 d() {
        h.b bVar = new h.b();
        bVar.g(32);
        bVar.c(32);
        h.c cVar = h.c.f87676c;
        bVar.d(cVar);
        bVar.e(cVar);
        bVar.f(32);
        bVar.b(4096);
        return b1.b(bVar.a());
    }

    public static final b1 f() {
        return (b1) TinkBugException.a(new d());
    }

    public static final b1 g() {
        return (b1) TinkBugException.a(new c());
    }

    public static final b1 h() {
        return (b1) TinkBugException.a(new e());
    }

    public static final b1 i() {
        return (b1) TinkBugException.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static a j(h parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return a.e(parameters, x5.c.c(parameters.h()));
    }

    static String k() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    private static Map<String, o1> l() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256_4KB", a0.f87633a);
        map.put("AES128_CTR_HMAC_SHA256_1MB", a0.f87634b);
        map.put("AES256_CTR_HMAC_SHA256_4KB", a0.f87635c);
        map.put("AES256_CTR_HMAC_SHA256_1MB", a0.f87636d);
        return Collections.unmodifiableMap(map);
    }

    public static void m(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES CTR HMAC Streaming AEAD is not supported in FIPS mode");
        }
        com.google.crypto.tink.streamingaead.internal.e.g();
        com.google.crypto.tink.internal.b0.c().e(l());
        com.google.crypto.tink.internal.y.f().b(f87659b, h.class);
        com.google.crypto.tink.internal.c0.c().d(f87658a);
        com.google.crypto.tink.internal.l.d().h(f87660c, newKeyAllowed);
    }
}