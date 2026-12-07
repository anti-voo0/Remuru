package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.jwt.g1;
import com.google.crypto.tink.jwt.h1;
import com.google.crypto.tink.jwt.p1;
import com.google.crypto.tink.proto.c5;
import com.google.crypto.tink.proto.d5;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f5;
import com.google.crypto.tink.proto.h5;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPssProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86194b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f86196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<g1, com.google.crypto.tink.internal.r0> f86197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f86198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<p1, com.google.crypto.tink.internal.q0> f86199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<h1, com.google.crypto.tink.internal.q0> f86201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<c5, g1.b> f86203k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86193a = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86195c = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey");
        f86194b = aVarI;
        x5.a aVarI2 = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey");
        f86196d = aVarI2;
        f86197e = com.google.crypto.tink.internal.i0.a(new i1(), g1.class, com.google.crypto.tink.internal.r0.class);
        f86198f = com.google.crypto.tink.internal.h0.a(new j1(), aVarI, com.google.crypto.tink.internal.r0.class);
        f86199g = com.google.crypto.tink.internal.n.a(new k1(), p1.class, com.google.crypto.tink.internal.q0.class);
        f86200h = com.google.crypto.tink.internal.m.a(new l1(), aVarI2, com.google.crypto.tink.internal.q0.class);
        f86201i = com.google.crypto.tink.internal.n.a(new m1(), h1.class, com.google.crypto.tink.internal.q0.class);
        f86202j = com.google.crypto.tink.internal.m.a(new n1(), aVarI, com.google.crypto.tink.internal.q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(c5.PS256, g1.b.f86115b);
        bVarA.a(c5.PS384, g1.b.f86116c);
        bVarA.a(c5.PS512, g1.b.f86117d);
        f86203k = bVarA.b();
    }

    private o1() {
    }

    private static BigInteger g(com.google.crypto.tink.shaded.protobuf.u data) {
        return com.google.crypto.tink.internal.a.a(data.v0());
    }

    private static x5.b h(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.w1 access) {
        return x5.b.b(com.google.crypto.tink.internal.a.a(data.v0()), access);
    }

    private static com.google.crypto.tink.shaded.protobuf.u i(BigInteger i10) {
        return com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.b(i10));
    }

    private static com.google.crypto.tink.shaded.protobuf.u j(x5.b i10, com.google.crypto.tink.w1 access) {
        return i(i10.c(access));
    }

    private static d5 k(g1 parameters) throws GeneralSecurityException {
        if (!parameters.e().equals(g1.d.f86126c) && !parameters.e().equals(g1.d.f86125b)) {
            throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + parameters.e());
        }
        d5.b bVarEa = d5.ea();
        bVarEa.y9(0);
        bVarEa.u9((c5) f86203k.c(parameters.d()));
        bVarEa.w9(parameters.f());
        bVarEa.x9(i(parameters.g()));
        return bVarEa.build();
    }

    private static h5 l(p1 key) throws GeneralSecurityException {
        h5.b bVarJa = h5.ja();
        bVarJa.C9(0);
        bVarJa.w9((c5) f86203k.c(key.i().d()));
        bVarJa.B9(i(key.g()));
        bVarJa.A9(i(key.i().g()));
        if (key.i().e().equals(g1.d.f86127d)) {
            h5.c.a aVarV9 = h5.c.V9();
            aVarV9.r9(key.d().get());
            bVarJa.z9(aVarV9.build());
        }
        return bVarJa.build();
    }

    private static p1 m(h5 protoKey, e6 outputPrefixType, @tb.h Integer idRequirement) throws GeneralSecurityException {
        w(protoKey.getVersion());
        g1.c cVarC = g1.c();
        p1.b bVarF = p1.f();
        if (outputPrefixType.equals(e6.TINK)) {
            if (protoKey.Q()) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK should not have a custom kid");
            }
            if (idRequirement == null) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK need an ID Requirement");
            }
            cVarC.c(g1.d.f86125b);
            bVarF.d(idRequirement);
        } else if (outputPrefixType.equals(e6.RAW)) {
            if (protoKey.Q()) {
                cVarC.c(g1.d.f86127d);
                bVarF.c(protoKey.K().getValue());
            } else {
                cVarC.c(g1.d.f86126c);
            }
        }
        BigInteger bigIntegerG = g(protoKey.Y());
        int iBitLength = bigIntegerG.bitLength();
        cVarC.f86124d = Optional.of((g1.b) f86203k.b(protoKey.getAlgorithm()));
        cVarC.f86122b = Optional.of(g(protoKey.H()));
        cVarC.d(iBitLength);
        bVarF.e(bigIntegerG);
        bVarF.f(cVarC.a());
        return bVarF.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g1 n(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!com.google.crypto.tink.aead.n1.a(serialization, "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException(com.google.crypto.tink.aead.m1.a(serialization, new StringBuilder("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parseParameters: ")));
        }
        try {
            d5 d5VarJa = d5.ja(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            w(d5VarJa.getVersion());
            g1.d dVar = serialization.e().e0().equals(e6.TINK) ? g1.d.f86125b : null;
            if (serialization.e().e0().equals(e6.RAW)) {
                dVar = g1.d.f86126c;
            }
            if (dVar == null) {
                throw new GeneralSecurityException("Invalid OutputPrefixType for JwtHmacKeyFormat");
            }
            g1.c cVarC = g1.c();
            cVarC.f86123c = Optional.of(dVar);
            cVarC.f86124d = Optional.of((g1.b) f86203k.b(d5VarJa.getAlgorithm()));
            cVarC.f86122b = Optional.of(g(d5VarJa.R()));
            cVarC.d(d5VarJa.N());
            return cVarC.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing JwtRsaSsaPssParameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h1 o(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            f5 f5VarWa = f5.wa(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            w(f5VarWa.getVersion());
            p1 p1VarM = m(f5VarWa.h(), serialization.e(), serialization.c());
            com.google.crypto.tink.w1.b(access);
            h1.b bVarG = h1.g();
            bVarG.f(p1VarM);
            bVarG.d(h(f5VarWa.Z(), access), h(f5VarWa.a0(), access));
            bVarG.e(h(f5VarWa.L(), access));
            bVarG.c(h(f5VarWa.T(), access), h(f5VarWa.V(), access));
            bVarG.b(h(f5VarWa.S(), access));
            return bVarG.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing JwtRsaSsaPssPrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p1 p(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey")) {
            try {
                return m(h5.oa(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d()), serialization.e(), serialization.c());
            } catch (InvalidProtocolBufferException unused) {
                throw new GeneralSecurityException("Parsing JwtRsaSsaPssPublicKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parsePublicKey: " + serialization.f());
    }

    public static void q() throws GeneralSecurityException {
        r(com.google.crypto.tink.internal.f0.c());
    }

    public static void r(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f86197e);
        registry.n(f86198f);
        registry.m(f86199g);
        registry.l(f86200h);
        registry.m(f86201i);
        registry.l(f86202j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 s(g1 parameters) throws GeneralSecurityException {
        e6 e6VarV = v(parameters);
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey");
        bVarCa.x9(k(parameters).z1());
        bVarCa.t9(e6VarV);
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 t(h1 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        com.google.crypto.tink.w1.b(access);
        f5.b bVarRa = f5.ra();
        bVarRa.H9(0);
        bVarRa.F9(l(key.p()));
        bVarRa.A9(i(key.o().c(access)));
        bVarRa.D9(i(key.m().c(access)));
        bVarRa.G9(i(key.n().c(access)));
        bVarRa.B9(i(key.k().c(access)));
        bVarRa.C9(i(key.l().c(access)));
        bVarRa.z9(i(key.i().c(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey", bVarRa.build().z1(), j5.c.ASYMMETRIC_PRIVATE, v(key.j()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 u(p1 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey", l(key).z1(), j5.c.ASYMMETRIC_PUBLIC, v(key.i()), key.b());
    }

    private static e6 v(g1 parameters) {
        return parameters.e().equals(g1.d.f86125b) ? e6.TINK : e6.RAW;
    }

    private static void w(int version) throws GeneralSecurityException {
        if (version != 0) {
            throw new GeneralSecurityException(android.support.v4.media.a.a("Parsing failed: unknown version ", version));
        }
    }
}