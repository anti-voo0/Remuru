package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.c;
import com.google.crypto.tink.jwt.l;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g4;
import com.google.crypto.tink.proto.h4;
import com.google.crypto.tink.proto.j4;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l4;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Optional;

/* JADX INFO: compiled from: JwtEcdsaProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86152b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f86154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<c, com.google.crypto.tink.internal.r0> f86155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f86156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<l, com.google.crypto.tink.internal.q0> f86157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<d, com.google.crypto.tink.internal.q0> f86159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86160j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86151a = "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86153c = "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";

    /* JADX INFO: compiled from: JwtEcdsaProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86161a;

        static {
            int[] iArr = new int[g4.values().length];
            f86161a = iArr;
            try {
                iArr[g4.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86161a[g4.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86161a[g4.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey");
        f86152b = aVarI;
        x5.a aVarI2 = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey");
        f86154d = aVarI2;
        f86155e = com.google.crypto.tink.internal.i0.a(new e(), c.class, com.google.crypto.tink.internal.r0.class);
        f86156f = com.google.crypto.tink.internal.h0.a(new f(), aVarI, com.google.crypto.tink.internal.r0.class);
        f86157g = com.google.crypto.tink.internal.n.a(new g(), l.class, com.google.crypto.tink.internal.q0.class);
        f86158h = com.google.crypto.tink.internal.m.a(new h(), aVarI2, com.google.crypto.tink.internal.q0.class);
        f86159i = com.google.crypto.tink.internal.n.a(new i(), d.class, com.google.crypto.tink.internal.q0.class);
        f86160j = com.google.crypto.tink.internal.m.a(new j(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private k() {
    }

    private static int g(c.b algorithm) throws GeneralSecurityException {
        if (algorithm.equals(c.b.f86078c)) {
            return 33;
        }
        if (algorithm.equals(c.b.f86079d)) {
            return 49;
        }
        if (algorithm.equals(c.b.f86080e)) {
            return 67;
        }
        throw new GeneralSecurityException("Unknown algorithm: " + algorithm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c h(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!com.google.crypto.tink.aead.n1.a(serialization, "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey")) {
            throw new IllegalArgumentException(com.google.crypto.tink.aead.m1.a(serialization, new StringBuilder("Wrong type URL in call to JwtEcdsaParameters.parseParameters: ")));
        }
        try {
            h4 h4VarDa = h4.da(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (h4VarDa.getVersion() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + h4VarDa.getVersion());
            }
            c.d dVar = serialization.e().e0().equals(e6.TINK) ? c.d.f86085b : null;
            if (serialization.e().e0().equals(e6.RAW)) {
                dVar = c.d.f86086c;
            }
            if (dVar == null) {
                throw new GeneralSecurityException("Invalid OutputPrefixType for JwtHmacKeyFormat");
            }
            c.C0911c c0911cC = c.c();
            c0911cC.f86084b = Optional.of(t(h4VarDa.getAlgorithm()));
            c0911cC.f86083a = Optional.of(dVar);
            return c0911cC.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing JwtEcdsaKeyFormat failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d i(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            j4 j4VarHa = j4.ha(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (j4VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            l lVarK = k(j4VarHa.h(), serialization.e(), serialization.c());
            BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(j4VarHa.c().v0());
            com.google.crypto.tink.w1.b(access);
            return d.g(lVarK, x5.b.b(bigIntegerA, access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l j(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey")) {
            try {
                return k(l4.oa(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d()), serialization.e(), serialization.c());
            } catch (InvalidProtocolBufferException unused) {
                throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: " + serialization.f());
    }

    private static l k(l4 protoKey, e6 outputPrefixType, @tb.h Integer idRequirement) throws GeneralSecurityException {
        if (protoKey.getVersion() != 0) {
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        }
        c.C0911c c0911cC = c.c();
        l.b bVarF = l.f();
        if (outputPrefixType.equals(e6.TINK)) {
            if (protoKey.Q()) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK should not have a custom kid");
            }
            if (idRequirement == null) {
                throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK need an ID Requirement");
            }
            c0911cC.c(c.d.f86085b);
            bVarF.d(idRequirement);
        } else if (outputPrefixType.equals(e6.RAW)) {
            if (protoKey.Q()) {
                c0911cC.c(c.d.f86087d);
                bVarF.c(protoKey.K().getValue());
            } else {
                c0911cC.c(c.d.f86086c);
            }
        }
        c0911cC.b(t(protoKey.getAlgorithm()));
        bVarF.f(new ECPoint(com.google.crypto.tink.internal.a.a(protoKey.W().v0()), com.google.crypto.tink.internal.a.a(protoKey.X().v0())));
        bVarF.e(c0911cC.a());
        return bVarF.a();
    }

    public static void l() throws GeneralSecurityException {
        m(com.google.crypto.tink.internal.f0.c());
    }

    public static void m(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f86155e);
        registry.n(f86156f);
        registry.m(f86157g);
        registry.l(f86158h);
        registry.m(f86159i);
        registry.l(f86160j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 n(c parameters) throws GeneralSecurityException {
        e6 e6Var = e6.TINK;
        if (parameters.e().equals(c.d.f86086c)) {
            e6Var = e6.RAW;
        }
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey");
        bVarCa.x9(s(parameters).z1());
        bVarCa.t9(e6Var);
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 o(d key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        com.google.crypto.tink.w1.b(access);
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey", p(key, access).z1(), j5.c.ASYMMETRIC_PRIVATE, v(key.f86089a.g()), key.b());
    }

    private static j4 p(d key, com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        int iG = g(key.f86089a.g().d());
        j4.b bVarCa = j4.ca();
        bVarCa.w9(r(key.f86089a));
        byte[] bArrC = com.google.crypto.tink.internal.a.c(key.f86090b.c(access), iG);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.x(bArrC, 0, bArrC.length));
        return bVarCa.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 q(l key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey", r(key).z1(), j5.c.ASYMMETRIC_PUBLIC, v(key.g()), key.b());
    }

    private static l4 r(l key) throws GeneralSecurityException {
        int iG = g(key.g().d());
        ECPoint eCPointI = key.i();
        l4.b bVarJa = l4.ja();
        bVarJa.A9(0);
        bVarJa.w9(u(key.g().d()));
        bVarJa.B9(com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.c(eCPointI.getAffineX(), iG)));
        byte[] bArrC = com.google.crypto.tink.internal.a.c(eCPointI.getAffineY(), iG);
        bVarJa.C9(com.google.crypto.tink.shaded.protobuf.u.x(bArrC, 0, bArrC.length));
        if (key.g().e().equals(c.d.f86087d)) {
            l4.c.a aVarV9 = l4.c.V9();
            aVarV9.r9(key.d().get());
            bVarJa.z9(aVarV9.build());
        }
        return bVarJa.build();
    }

    private static h4 s(c parameters) throws GeneralSecurityException {
        if (!parameters.e().equals(c.d.f86086c) && !parameters.e().equals(c.d.f86085b)) {
            throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + parameters.e());
        }
        h4.b bVarY9 = h4.Y9();
        bVarY9.u9(0);
        bVarY9.s9(u(parameters.d()));
        return bVarY9.build();
    }

    private static c.b t(g4 algorithm) throws GeneralSecurityException {
        int i10 = a.f86161a[algorithm.ordinal()];
        if (i10 == 1) {
            return c.b.f86078c;
        }
        if (i10 == 2) {
            return c.b.f86079d;
        }
        if (i10 == 3) {
            return c.b.f86080e;
        }
        throw new GeneralSecurityException("Unable to parse algorithm: " + algorithm.getNumber());
    }

    private static g4 u(c.b algorithm) throws GeneralSecurityException {
        if (c.b.f86078c.equals(algorithm)) {
            return g4.ES256;
        }
        if (c.b.f86079d.equals(algorithm)) {
            return g4.ES384;
        }
        if (c.b.f86080e.equals(algorithm)) {
            return g4.ES512;
        }
        throw new GeneralSecurityException("Unable to serialize algorithm: " + algorithm);
    }

    private static e6 v(c parameters) {
        return parameters.e().equals(c.d.f86085b) ? e6.TINK : e6.RAW;
    }
}