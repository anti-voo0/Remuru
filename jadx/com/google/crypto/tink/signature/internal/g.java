package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.r1;
import com.google.crypto.tink.proto.t1;
import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.v1;
import com.google.crypto.tink.proto.x1;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.z1;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.signature.a;
import com.google.crypto.tink.signature.b;
import com.google.crypto.tink.signature.c;
import com.google.crypto.tink.w1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: EcdsaProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87395b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f87397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.signature.a, r0> f87398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<r0> f87399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.signature.c, q0> f87400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.signature.b, q0> f87402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87403j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87394a = "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87396c = "type.googleapis.com/google.crypto.tink.EcdsaPublicKey";

    /* JADX INFO: compiled from: EcdsaProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f87405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f87406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f87407d;

        static {
            int[] iArr = new int[z1.values().length];
            f87407d = iArr;
            try {
                iArr[z1.IEEE_P1363.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87407d[z1.DER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[u2.values().length];
            f87406c = iArr2;
            try {
                iArr2[u2.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87406c[u2.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87406c[u2.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[e6.values().length];
            f87405b = iArr3;
            try {
                iArr3[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87405b[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87405b[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f87405b[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[x2.values().length];
            f87404a = iArr4;
            try {
                iArr4[x2.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f87404a[x2.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f87404a[x2.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        f87395b = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        f87397d = aVarI2;
        f87398e = com.google.crypto.tink.internal.i0.a(new com.google.crypto.tink.signature.internal.a(), com.google.crypto.tink.signature.a.class, r0.class);
        f87399f = com.google.crypto.tink.internal.h0.a(new b(), aVarI, r0.class);
        f87400g = com.google.crypto.tink.internal.n.a(new c(), com.google.crypto.tink.signature.c.class, q0.class);
        f87401h = com.google.crypto.tink.internal.m.a(new d(), aVarI2, q0.class);
        f87402i = com.google.crypto.tink.internal.n.a(new e(), com.google.crypto.tink.signature.b.class, q0.class);
        f87403j = com.google.crypto.tink.internal.m.a(new f(), aVarI, q0.class);
    }

    private g() {
    }

    private static int g(a.c curveType) throws GeneralSecurityException {
        if (a.c.f87296c.equals(curveType)) {
            return 33;
        }
        if (a.c.f87297d.equals(curveType)) {
            return 49;
        }
        if (a.c.f87298e.equals(curveType)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType " + curveType);
    }

    private static t1 h(com.google.crypto.tink.signature.a parameters) throws GeneralSecurityException {
        t1.b bVarDa = t1.da();
        bVarDa.x9(u(parameters.d()));
        bVarDa.t9(t(parameters.c()));
        bVarDa.v9(w(parameters.e()));
        return (t1) bVarDa.build();
    }

    private static x1 i(com.google.crypto.tink.signature.c key) throws GeneralSecurityException {
        int iG = g(key.g().c());
        ECPoint eCPointI = key.i();
        x1.b bVarFa = x1.fa();
        bVarFa.w9(h(key.g()));
        bVarFa.y9(com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.c(eCPointI.getAffineX(), iG)));
        byte[] bArrC = com.google.crypto.tink.internal.a.c(eCPointI.getAffineY(), iG);
        bVarFa.z9(com.google.crypto.tink.shaded.protobuf.u.x(bArrC, 0, bArrC.length));
        return (x1) bVarFa.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.a j(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ")));
        }
        try {
            r1 r1VarEa = r1.ea(serialization.e().getValue(), u0.d());
            a.b bVarB = com.google.crypto.tink.signature.a.b();
            bVarB.c(s(r1VarEa.getParams().X0()));
            bVarB.d(x(r1VarEa.getParams().I3()));
            bVarB.b(r(r1VarEa.getParams().f7()));
            bVarB.e(y(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.b k(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            v1 v1VarHa = v1.ha(serialization.g(), u0.d());
            if (v1VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            x1 x1VarH = v1VarHa.h();
            if (x1VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            a.b bVarB = com.google.crypto.tink.signature.a.b();
            bVarB.c(s(x1VarH.getParams().X0()));
            bVarB.d(x(x1VarH.getParams().I3()));
            bVarB.b(r(x1VarH.getParams().f7()));
            bVarB.e(y(serialization.e()));
            com.google.crypto.tink.signature.a aVarA = bVarB.a();
            c.b bVarF = com.google.crypto.tink.signature.c.f();
            bVarF.d(aVarA);
            bVarF.e(new ECPoint(com.google.crypto.tink.internal.a.a(x1VarH.W().v0()), com.google.crypto.tink.internal.a.a(x1VarH.X().v0())));
            bVarF.c(serialization.c());
            com.google.crypto.tink.signature.c cVarA = bVarF.a();
            b.C0930b c0930bG = com.google.crypto.tink.signature.b.g();
            c0930bG.c(cVarA);
            BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(v1VarHa.c().v0());
            w1.b(access);
            c0930bG.b(x5.b.b(bigIntegerA, access));
            return c0930bG.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.c l(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            x1 x1VarKa = x1.ka(serialization.g(), u0.d());
            if (x1VarKa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            a.b bVarB = com.google.crypto.tink.signature.a.b();
            bVarB.c(s(x1VarKa.getParams().X0()));
            bVarB.d(x(x1VarKa.getParams().I3()));
            bVarB.b(r(x1VarKa.getParams().f7()));
            bVarB.e(y(serialization.e()));
            com.google.crypto.tink.signature.a aVarA = bVarB.a();
            c.b bVarF = com.google.crypto.tink.signature.c.f();
            bVarF.d(aVarA);
            bVarF.e(new ECPoint(com.google.crypto.tink.internal.a.a(x1VarKa.W().v0()), com.google.crypto.tink.internal.a.a(x1VarKa.X().v0())));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
        }
    }

    public static void m() throws GeneralSecurityException {
        n(com.google.crypto.tink.internal.f0.c());
    }

    public static void n(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f87398e);
        registry.n(f87399f);
        registry.m(f87400g);
        registry.l(f87401h);
        registry.m(f87402i);
        registry.l(f87403j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 o(com.google.crypto.tink.signature.a parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        r1.b bVarZ9 = r1.Z9();
        bVarZ9.u9(h(parameters));
        bVarCa.x9(((r1) bVarZ9.build()).z1());
        bVarCa.t9(v(parameters.f()));
        return r0.c((m5) bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 p(com.google.crypto.tink.signature.b key, @tb.h w1 access) throws GeneralSecurityException {
        int iG = g(key.i().c());
        v1.b bVarCa = v1.ca();
        bVarCa.w9(i(key.k()));
        x5.b bVarJ = key.j();
        w1.b(access);
        byte[] bArrC = com.google.crypto.tink.internal.a.c(bVarJ.c(access), iG);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.x(bArrC, 0, bArrC.length));
        return q0.b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((v1) bVarCa.build()).z1(), j5.c.ASYMMETRIC_PRIVATE, v(key.i().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 q(com.google.crypto.tink.signature.c key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", i(key).z1(), j5.c.ASYMMETRIC_PUBLIC, v(key.g().f()), key.b());
    }

    private static a.c r(u2 protoCurveType) throws GeneralSecurityException {
        int i10 = a.f87406c[protoCurveType.ordinal()];
        if (i10 == 1) {
            return a.c.f87296c;
        }
        if (i10 == 2) {
            return a.c.f87297d;
        }
        if (i10 == 3) {
            return a.c.f87298e;
        }
        throw new GeneralSecurityException("Unable to parse EllipticCurveType: " + protoCurveType.getNumber());
    }

    private static a.d s(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f87404a[hashType.ordinal()];
        if (i10 == 1) {
            return a.d.f87301b;
        }
        if (i10 == 2) {
            return a.d.f87302c;
        }
        if (i10 == 3) {
            return a.d.f87303d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static u2 t(a.c curveType) throws GeneralSecurityException {
        if (a.c.f87296c.equals(curveType)) {
            return u2.NIST_P256;
        }
        if (a.c.f87297d.equals(curveType)) {
            return u2.NIST_P384;
        }
        if (a.c.f87298e.equals(curveType)) {
            return u2.NIST_P521;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType " + curveType);
    }

    private static x2 u(a.d hashType) throws GeneralSecurityException {
        if (a.d.f87301b.equals(hashType)) {
            return x2.SHA256;
        }
        if (a.d.f87302c.equals(hashType)) {
            return x2.SHA384;
        }
        if (a.d.f87303d.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }

    private static e6 v(a.f variant) throws GeneralSecurityException {
        if (a.f.f87308b.equals(variant)) {
            return e6.TINK;
        }
        if (a.f.f87309c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (a.f.f87311e.equals(variant)) {
            return e6.RAW;
        }
        if (a.f.f87310d.equals(variant)) {
            return e6.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static z1 w(a.e encoding) throws GeneralSecurityException {
        if (a.e.f87305b.equals(encoding)) {
            return z1.IEEE_P1363;
        }
        if (a.e.f87306c.equals(encoding)) {
            return z1.DER;
        }
        throw new GeneralSecurityException("Unable to serialize SignatureEncoding " + encoding);
    }

    private static a.e x(z1 encoding) throws GeneralSecurityException {
        int i10 = a.f87407d[encoding.ordinal()];
        if (i10 == 1) {
            return a.e.f87305b;
        }
        if (i10 == 2) {
            return a.e.f87306c;
        }
        throw new GeneralSecurityException("Unable to parse EcdsaSignatureEncoding: " + encoding.getNumber());
    }

    private static a.f y(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f87405b[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return a.f.f87308b;
        }
        if (i10 == 2) {
            return a.f.f87309c;
        }
        if (i10 == 3) {
            return a.f.f87310d;
        }
        if (i10 == 4) {
            return a.f.f87311e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}