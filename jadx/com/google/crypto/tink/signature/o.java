package com.google.crypto.tink.signature;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.q2;
import com.google.crypto.tink.proto.s2;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.i;
import com.google.crypto.tink.subtle.q;
import com.google.crypto.tink.t1;
import com.google.crypto.tink.w1;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Ed25519PrivateKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<j, s1> f87533a = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.v(), j.class, s1.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<p, t1> f87534b = com.google.crypto.tink.internal.k0.b(new com.google.crypto.tink.w(), p.class, t1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r1<s1> f87535c = com.google.crypto.tink.internal.r.k("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", s1.class, q2.qa());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<t1> f87536d = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", t1.class, j5.c.ASYMMETRIC_PUBLIC, s2.la());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z.a<i> f87537e = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final y.a<i> f87538f = new n();

    private o() {
    }

    @com.google.crypto.tink.a
    static j c(i parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        q.a aVarC = q.a.c();
        return j.g(p.f(parameters.d(), x5.a.a(aVarC.b()), idRequirement), x5.c.a(aVarC.a(), com.google.crypto.tink.u0.a()));
    }

    @com.google.crypto.tink.a
    static j d(i parameters, InputStream stream, @tb.h Integer idRequirement, w1 access) throws GeneralSecurityException {
        q.a aVarD = q.a.d(com.google.crypto.tink.internal.w0.g(stream, 32, access).e(access));
        return j.g(p.f(parameters.d(), x5.a.a(aVarD.b()), idRequirement), x5.c.a(aVarD.a(), access));
    }

    public static final com.google.crypto.tink.b1 e() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new l());
    }

    static String f() {
        return "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";
    }

    private static Map<String, com.google.crypto.tink.o1> g() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("ED25519", i.c(i.a.f87358b));
        i.a aVar = i.a.f87361e;
        map.put("ED25519_RAW", i.c(aVar));
        map.put("ED25519WithRawOutput", i.c(aVar));
        return Collections.unmodifiableMap(map);
    }

    public static final com.google.crypto.tink.b1 h() {
        return (com.google.crypto.tink.b1) TinkBugException.a(new k());
    }

    public static void i(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        com.google.crypto.tink.signature.internal.p.k();
        com.google.crypto.tink.internal.b0.c().e(g());
        com.google.crypto.tink.internal.y.f().b(f87538f, i.class);
        com.google.crypto.tink.internal.z.d().a(f87537e, i.class);
        com.google.crypto.tink.internal.c0.c().d(f87533a);
        com.google.crypto.tink.internal.c0.c().d(f87534b);
        com.google.crypto.tink.internal.l.d().h(f87535c, newKeyAllowed);
        com.google.crypto.tink.internal.l.d().h(f87536d, false);
    }
}