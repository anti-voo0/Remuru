package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.jwt.a1;
import com.google.crypto.tink.jwt.r0;
import com.google.crypto.tink.jwt.s0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.u4;
import com.google.crypto.tink.proto.v4;
import com.google.crypto.tink.proto.x4;
import com.google.crypto.tink.proto.z4;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1ProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86307b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f86309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<r0, com.google.crypto.tink.internal.r0> f86310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f86311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<a1, com.google.crypto.tink.internal.q0> f86312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<s0, com.google.crypto.tink.internal.q0> f86314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<u4, r0.b> f86316k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86306a = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86308c = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey");
        f86307b = aVarI;
        x5.a aVarI2 = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey");
        f86309d = aVarI2;
        f86310e = com.google.crypto.tink.internal.i0.a(new t0(), r0.class, com.google.crypto.tink.internal.r0.class);
        f86311f = com.google.crypto.tink.internal.h0.a(new u0(), aVarI, com.google.crypto.tink.internal.r0.class);
        f86312g = com.google.crypto.tink.internal.n.a(new v0(), a1.class, com.google.crypto.tink.internal.q0.class);
        f86313h = com.google.crypto.tink.internal.m.a(new w0(), aVarI2, com.google.crypto.tink.internal.q0.class);
        f86314i = com.google.crypto.tink.internal.n.a(new x0(), s0.class, com.google.crypto.tink.internal.q0.class);
        f86315j = com.google.crypto.tink.internal.m.a(new y0(), aVarI, com.google.crypto.tink.internal.q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(u4.RS256, r0.b.f86230b);
        bVarA.a(u4.RS384, r0.b.f86231c);
        bVarA.a(u4.RS512, r0.b.f86232d);
        f86316k = bVarA.b();
    }

    private z0() {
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

    private static v4 k(r0 parameters) throws GeneralSecurityException {
        if (!parameters.e().equals(r0.d.f86241c) && !parameters.e().equals(r0.d.f86240b)) {
            throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + parameters.e());
        }
        v4.b bVarEa = v4.ea();
        bVarEa.y9(0);
        bVarEa.u9((u4) f86316k.c(parameters.d()));
        bVarEa.w9(parameters.f());
        bVarEa.x9(i(parameters.g()));
        return bVarEa.build();
    }

    private static z4 l(a1 key) throws GeneralSecurityException {
        z4.b bVarJa = z4.ja();
        bVarJa.C9(0);
        bVarJa.w9((u4) f86316k.c(key.i().d()));
        bVarJa.B9(i(key.g()));
        bVarJa.A9(i(key.i().g()));
        if (key.i().e().equals(r0.d.f86242d)) {
            z4.c.a aVarV9 = z4.c.V9();
            aVarV9.r9(key.d().get());
            bVarJa.z9(aVarV9.build());
        }
        return bVarJa.build();
    }

    private static a1 m(z4 protoKey, e6 outputPrefixType, @tb.h Integer idRequirement) throws GeneralSecurityException {
        w(protoKey.getVersion());
        r0.c cVarC = r0.c();
        a1.b bVarF = a1.f();
        if (outputPrefixType.equals(e6.TINK)) {
            if (protoKey.Q()) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK should not have a custom kid");
            }
            if (idRequirement == null) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK need an ID Requirement");
            }
            cVarC.c(r0.d.f86240b);
            bVarF.d(idRequirement);
        } else if (outputPrefixType.equals(e6.RAW)) {
            if (protoKey.Q()) {
                cVarC.c(r0.d.f86242d);
                bVarF.c(protoKey.K().getValue());
            } else {
                cVarC.c(r0.d.f86241c);
            }
        }
        BigInteger bigIntegerG = g(protoKey.Y());
        int iBitLength = bigIntegerG.bitLength();
        cVarC.f86239d = Optional.of(f86316k.b(protoKey.getAlgorithm()));
        cVarC.f86237b = Optional.of(g(protoKey.H()));
        cVarC.d(iBitLength);
        bVarF.e(bigIntegerG);
        bVarF.f(cVarC.a());
        return bVarF.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 n(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!com.google.crypto.tink.aead.n1.a(serialization, "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException(com.google.crypto.tink.aead.m1.a(serialization, new StringBuilder("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parseParameters: ")));
        }
        try {
            v4 v4VarJa = v4.ja(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            w(v4VarJa.getVersion());
            r0.d dVar = serialization.e().e0().equals(e6.TINK) ? r0.d.f86240b : null;
            if (serialization.e().e0().equals(e6.RAW)) {
                dVar = r0.d.f86241c;
            }
            if (dVar == null) {
                throw new GeneralSecurityException("Invalid OutputPrefixType for JwtHmacKeyFormat");
            }
            r0.c cVarC = r0.c();
            cVarC.f86238c = Optional.of(dVar);
            cVarC.f86239d = Optional.of(f86316k.b(v4VarJa.getAlgorithm()));
            cVarC.f86237b = Optional.of(g(v4VarJa.R()));
            cVarC.d(v4VarJa.N());
            return cVarC.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing JwtRsaSsaPkcs1Parameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s0 o(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            x4 x4VarWa = x4.wa(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            w(x4VarWa.getVersion());
            a1 a1VarM = m(x4VarWa.h(), serialization.e(), serialization.c());
            com.google.crypto.tink.w1.b(access);
            s0.b bVarG = s0.g();
            bVarG.f(a1VarM);
            bVarG.d(h(x4VarWa.Z(), access), h(x4VarWa.a0(), access));
            bVarG.e(h(x4VarWa.L(), access));
            bVarG.c(h(x4VarWa.T(), access), h(x4VarWa.V(), access));
            bVarG.b(h(x4VarWa.S(), access));
            return bVarG.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing JwtRsaSsaPkcs1PrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a1 p(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey")) {
            try {
                return m(z4.oa(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d()), serialization.e(), serialization.c());
            } catch (InvalidProtocolBufferException unused) {
                throw new GeneralSecurityException("Parsing JwtRsaSsaPkcs1PublicKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parsePublicKey: " + serialization.f());
    }

    public static void q() throws GeneralSecurityException {
        r(com.google.crypto.tink.internal.f0.c());
    }

    public static void r(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f86310e);
        registry.n(f86311f);
        registry.m(f86312g);
        registry.l(f86313h);
        registry.m(f86314i);
        registry.l(f86315j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 s(r0 parameters) throws GeneralSecurityException {
        e6 e6VarV = v(parameters);
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey");
        bVarCa.x9(k(parameters).z1());
        bVarCa.t9(e6VarV);
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 t(s0 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        com.google.crypto.tink.w1.b(access);
        x4.b bVarRa = x4.ra();
        bVarRa.H9(0);
        bVarRa.F9(l(key.p()));
        bVarRa.A9(i(key.o().c(access)));
        bVarRa.D9(i(key.m().c(access)));
        bVarRa.G9(i(key.n().c(access)));
        bVarRa.B9(i(key.k().c(access)));
        bVarRa.C9(i(key.l().c(access)));
        bVarRa.z9(i(key.i().c(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey", bVarRa.build().z1(), j5.c.ASYMMETRIC_PRIVATE, v(key.j()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 u(a1 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey", l(key).z1(), j5.c.ASYMMETRIC_PUBLIC, v(key.i()), key.b());
    }

    private static e6 v(r0 parameters) {
        return parameters.e().equals(r0.d.f86240b) ? e6.TINK : e6.RAW;
    }

    private static void w(int version) throws GeneralSecurityException {
        if (version != 0) {
            throw new GeneralSecurityException(android.support.v4.media.a.a("Parsing failed: unknown version ", version));
        }
    }
}