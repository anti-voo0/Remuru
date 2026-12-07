package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.hybrid.l;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.b4;
import com.google.crypto.tink.proto.d4;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.u3;
import com.google.crypto.tink.proto.v3;
import com.google.crypto.tink.proto.w3;
import com.google.crypto.tink.proto.x3;
import com.google.crypto.tink.proto.z3;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f85836a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x5.a f85838c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x5.a f85840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<l, r0> f85841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<r0> f85842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<u, q0> f85843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f85844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<m, q0> f85845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f85846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, l.g> f85847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<w3, l.f> f85848m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<v3, l.e> f85849n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<u3, l.b> f85850o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f85837b = "type.googleapis.com/google.crypto.tink.HpkePrivateKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f85839d = "type.googleapis.com/google.crypto.tink.HpkePublicKey";

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.HpkePrivateKey");
        f85838c = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.HpkePublicKey");
        f85840e = aVarI2;
        f85841f = com.google.crypto.tink.internal.i0.a(new n(), l.class, r0.class);
        f85842g = com.google.crypto.tink.internal.h0.a(new o(), aVarI, r0.class);
        f85843h = com.google.crypto.tink.internal.n.a(new p(), u.class, q0.class);
        f85844i = com.google.crypto.tink.internal.m.a(new q(), aVarI2, q0.class);
        f85845j = com.google.crypto.tink.internal.n.a(new r(), m.class, q0.class);
        f85846k = com.google.crypto.tink.internal.m.a(new s(), aVarI, q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, l.g.f85819d);
        bVarA.a(e6.TINK, l.g.f85817b);
        e6 e6Var = e6.LEGACY;
        l.g gVar = l.g.f85818c;
        bVarA.a(e6Var, gVar);
        bVarA.a(e6.CRUNCHY, gVar);
        f85847l = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(w3.DHKEM_P256_HKDF_SHA256, l.f.f85813c);
        bVarA2.a(w3.DHKEM_P384_HKDF_SHA384, l.f.f85814d);
        bVarA2.a(w3.DHKEM_P521_HKDF_SHA512, l.f.f85815e);
        bVarA2.a(w3.DHKEM_X25519_HKDF_SHA256, l.f.f85816f);
        f85848m = bVarA2.b();
        h.b bVarA3 = com.google.crypto.tink.internal.h.a();
        bVarA3.a(v3.HKDF_SHA256, l.e.f85810c);
        bVarA3.a(v3.HKDF_SHA384, l.e.f85811d);
        bVarA3.a(v3.HKDF_SHA512, l.e.f85812e);
        f85849n = bVarA3.b();
        h.b bVarA4 = com.google.crypto.tink.internal.h.a();
        bVarA4.a(u3.AES_128_GCM, l.b.f85801c);
        bVarA4.a(u3.AES_256_GCM, l.b.f85802d);
        bVarA4.a(u3.CHACHA20_POLY1305, l.b.f85803e);
        f85850o = bVarA4.b();
    }

    private t() {
    }

    private static x5.c g(l.f kemId, byte[] privateKeyBytes, @tb.h w1 access) throws GeneralSecurityException {
        byte[] bArrC = com.google.crypto.tink.internal.a.c(com.google.crypto.tink.internal.a.a(privateKeyBytes), com.google.crypto.tink.hybrid.internal.y.b(kemId));
        w1.b(access);
        return x5.c.a(bArrC, access);
    }

    private static x5.a h(l.f kemId, byte[] publicKeyBytes) throws GeneralSecurityException {
        return x5.a.a(com.google.crypto.tink.internal.a.c(com.google.crypto.tink.internal.a.a(publicKeyBytes), com.google.crypto.tink.hybrid.internal.y.c(kemId)));
    }

    private static l i(e6 outputPrefixType, z3 protoParams) throws GeneralSecurityException {
        l.d dVarB = l.b();
        dVarB.e(f85847l.b(outputPrefixType));
        dVarB.d(f85848m.b(protoParams.q7()));
        dVarB.c(f85849n.b(protoParams.A7()));
        dVarB.b(f85850o.b(protoParams.E2()));
        return dVarB.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l j(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ")));
        }
        try {
            return i(serialization.e().e0(), x3.ba(serialization.e().getValue(), u0.d()).getParams());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m k(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            b4 b4VarHa = b4.ha(serialization.g(), u0.d());
            if (b4VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            d4 d4VarH = b4VarHa.h();
            if (d4VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            l lVarI = i(serialization.e(), d4VarH.getParams());
            return m.g(u.f(lVarI, h(lVarI.e(), d4VarH.h().v0()), serialization.c()), g(lVarI.e(), b4VarHa.T3().v0(), access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing HpkePrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u l(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            d4 d4VarHa = d4.ha(serialization.g(), u0.d());
            if (d4VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            l lVarI = i(serialization.e(), d4VarHa.getParams());
            return u.f(lVarI, h(lVarI.e(), d4VarHa.h().v0()), serialization.c());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing HpkePublicKey failed");
        }
    }

    public static void m() throws GeneralSecurityException {
        n(com.google.crypto.tink.internal.f0.c());
    }

    public static void n(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85841f);
        registry.n(f85842g);
        registry.m(f85843h);
        registry.l(f85844i);
        registry.m(f85845j);
        registry.l(f85846k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 o(l parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.HpkePrivateKey");
        x3.b bVarW9 = x3.W9();
        bVarW9.t9(r(parameters));
        bVarCa.x9(bVarW9.build().z1());
        bVarCa.t9((e6) f85847l.c(parameters.f()));
        return r0.c(bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 p(m key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.HpkePrivateKey", s(key, access).z1(), j5.c.ASYMMETRIC_PRIVATE, (e6) f85847l.c(key.j().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 q(u key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.HpkePublicKey", t(key).z1(), j5.c.ASYMMETRIC_PUBLIC, (e6) f85847l.c(key.j().f()), key.b());
    }

    private static z3 r(l params) throws GeneralSecurityException {
        z3.b bVarDa = z3.da();
        bVarDa.x9((w3) f85848m.c(params.e()));
        bVarDa.v9((v3) f85849n.c(params.d()));
        bVarDa.t9((u3) f85850o.c(params.c()));
        return bVarDa.build();
    }

    private static b4 s(m key, @tb.h w1 access) throws GeneralSecurityException {
        b4.b bVarCa = b4.ca();
        bVarCa.x9(0);
        bVarCa.w9(t(key.l()));
        x5.c cVarK = key.k();
        w1.b(access);
        byte[] bArrE = cVarK.e(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.x(bArrE, 0, bArrE.length));
        return bVarCa.build();
    }

    private static d4 t(u key) throws GeneralSecurityException {
        d4.b bVarCa = d4.ca();
        bVarCa.x9(0);
        bVarCa.v9(r(key.j()));
        bVarCa.w9(com.google.crypto.tink.shaded.protobuf.u.w(key.k().d()));
        return bVarCa.build();
    }
}