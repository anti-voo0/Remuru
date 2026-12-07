package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.a2;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.a2;
import com.google.crypto.tink.proto.d2;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f2;
import com.google.crypto.tink.proto.h2;
import com.google.crypto.tink.proto.j2;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.l2;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p1;
import com.google.crypto.tink.proto.u2;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: EciesProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85726b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f85728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.hybrid.i, r0> f85729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h0<r0> f85730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.hybrid.k, q0> f85731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f85732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.hybrid.j, q0> f85733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f85734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, i.f> f85735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<x2, i.d> f85736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<u2, i.c> f85737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<p1, i.e> f85738n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85725a = "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f85727c = "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        f85726b = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
        f85728d = aVarI2;
        f85729e = i0.a(new d(), com.google.crypto.tink.hybrid.i.class, r0.class);
        f85730f = h0.a(new e(), aVarI, r0.class);
        f85731g = com.google.crypto.tink.internal.n.a(new f(), com.google.crypto.tink.hybrid.k.class, q0.class);
        f85732h = com.google.crypto.tink.internal.m.a(new g(), aVarI2, q0.class);
        f85733i = com.google.crypto.tink.internal.n.a(new h(), com.google.crypto.tink.hybrid.j.class, q0.class);
        f85734j = com.google.crypto.tink.internal.m.a(new i(), aVarI, q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, i.f.f85699d);
        bVarA.a(e6.TINK, i.f.f85697b);
        e6 e6Var = e6.LEGACY;
        i.f fVar = i.f.f85698c;
        bVarA.a(e6Var, fVar);
        bVarA.a(e6.CRUNCHY, fVar);
        f85735k = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(x2.SHA1, i.d.f85687b);
        bVarA2.a(x2.SHA224, i.d.f85688c);
        bVarA2.a(x2.SHA256, i.d.f85689d);
        bVarA2.a(x2.SHA384, i.d.f85690e);
        bVarA2.a(x2.SHA512, i.d.f85691f);
        f85736l = bVarA2.b();
        h.b bVarA3 = com.google.crypto.tink.internal.h.a();
        bVarA3.a(u2.NIST_P256, i.c.f85682b);
        bVarA3.a(u2.NIST_P384, i.c.f85683c);
        bVarA3.a(u2.NIST_P521, i.c.f85684d);
        bVarA3.a(u2.CURVE25519, i.c.f85685e);
        f85737m = bVarA3.b();
        h.b bVarA4 = com.google.crypto.tink.internal.h.a();
        bVarA4.a(p1.UNCOMPRESSED, i.e.f85694c);
        bVarA4.a(p1.COMPRESSED, i.e.f85693b);
        bVarA4.a(p1.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, i.e.f85695d);
        f85738n = bVarA4.b();
    }

    private j() {
    }

    private static com.google.crypto.tink.hybrid.i g(e6 outputPrefixType, f2 protoParams) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9(protoParams.C4().O5().r());
        bVarCa.t9(e6.RAW);
        bVarCa.x9(protoParams.C4().O5().getValue());
        m5 m5VarBuild = bVarCa.build();
        i.b bVarD = com.google.crypto.tink.hybrid.i.d();
        bVarD.g(f85735k.b(outputPrefixType));
        bVarD.b(f85737m.b(protoParams.j6().B7()));
        bVarD.d(f85736l.b(protoParams.j6().j0()));
        bVarD.c(a2.a(m5VarBuild.o0()));
        bVarD.f(x5.a.a(protoParams.j6().Z4().v0()));
        if (!protoParams.j6().B7().equals(u2.CURVE25519)) {
            bVarD.e(f85738n.b(protoParams.X6()));
        } else if (!protoParams.X6().equals(p1.COMPRESSED)) {
            throw new GeneralSecurityException("For CURVE25519 EcPointFormat must be compressed");
        }
        return bVarD.a();
    }

    private static int h(i.c curveType) throws GeneralSecurityException {
        if (i.c.f85682b.equals(curveType)) {
            return 33;
        }
        if (i.c.f85683c.equals(curveType)) {
            return 49;
        }
        if (i.c.f85684d.equals(curveType)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType " + curveType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.hybrid.i i(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to EciesProtoSerialization.parseParameters: ")));
        }
        try {
            return g(serialization.e().e0(), d2.ba(serialization.e().getValue(), u0.d()).getParams());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.hybrid.j j(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            h2 h2VarHa = h2.ha(serialization.g(), u0.d());
            if (h2VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            j2 j2VarH = h2VarHa.h();
            if (j2VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.hybrid.i iVarG = g(serialization.e(), j2VarH.getParams());
            if (iVarG.e().equals(i.c.f85685e)) {
                com.google.crypto.tink.hybrid.k kVarF = com.google.crypto.tink.hybrid.k.f(iVarG, x5.a.a(j2VarH.W().v0()), serialization.c());
                byte[] bArrV0 = h2VarHa.c().v0();
                w1.b(access);
                return com.google.crypto.tink.hybrid.j.g(kVarF, x5.c.a(bArrV0, access));
            }
            com.google.crypto.tink.hybrid.k kVarG = com.google.crypto.tink.hybrid.k.g(iVarG, new ECPoint(com.google.crypto.tink.internal.a.a(j2VarH.W().v0()), com.google.crypto.tink.internal.a.a(j2VarH.X().v0())), serialization.c());
            BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(h2VarHa.c().v0());
            w1.b(access);
            return com.google.crypto.tink.hybrid.j.i(kVarG, x5.b.b(bigIntegerA, access));
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.hybrid.k k(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            j2 j2VarKa = j2.ka(serialization.g(), u0.d());
            if (j2VarKa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.hybrid.i iVarG = g(serialization.e(), j2VarKa.getParams());
            if (!iVarG.e().equals(i.c.f85685e)) {
                return com.google.crypto.tink.hybrid.k.g(iVarG, new ECPoint(com.google.crypto.tink.internal.a.a(j2VarKa.W().v0()), com.google.crypto.tink.internal.a.a(j2VarKa.X().v0())), serialization.c());
            }
            if (j2VarKa.X().isEmpty()) {
                return com.google.crypto.tink.hybrid.k.f(iVarG, x5.a.a(j2VarKa.W().v0()), serialization.c());
            }
            throw new GeneralSecurityException("Y must be empty for X25519 points");
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
        }
    }

    public static void l() throws GeneralSecurityException {
        m(f0.c());
    }

    public static void m(f0 registry) throws GeneralSecurityException {
        registry.o(f85729e);
        registry.n(f85730f);
        registry.m(f85731g);
        registry.l(f85732h);
        registry.m(f85733i);
        registry.l(f85734j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 n(com.google.crypto.tink.hybrid.i parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        d2.b bVarW9 = d2.W9();
        bVarW9.t9(q(parameters));
        bVarCa.x9(bVarW9.build().z1());
        bVarCa.t9((e6) f85735k.c(parameters.j()));
        return r0.c(bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 o(com.google.crypto.tink.hybrid.j key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", r(key, access).z1(), j5.c.ASYMMETRIC_PRIVATE, (e6) f85735k.c(key.k().j()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 p(com.google.crypto.tink.hybrid.k key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", s(key).z1(), j5.c.ASYMMETRIC_PUBLIC, (e6) f85735k.c(key.l().j()), key.b());
    }

    private static f2 q(com.google.crypto.tink.hybrid.i parameters) throws GeneralSecurityException {
        l2.b bVarCa = l2.ca();
        bVarCa.t9((u2) f85737m.c(parameters.e()));
        bVarCa.v9((x2) f85736l.c(parameters.g()));
        if (parameters.i() != null && parameters.i().c() > 0) {
            bVarCa.x9(com.google.crypto.tink.shaded.protobuf.u.w(parameters.i().d()));
        }
        l2 l2VarBuild = bVarCa.build();
        try {
            m5 m5VarPa = m5.pa(a2.b(parameters.f()), u0.d());
            a2.b bVarW9 = com.google.crypto.tink.proto.a2.W9();
            m5.b bVarCa2 = m5.ca();
            bVarCa2.v9(m5VarPa.r());
            bVarCa2.t9(e6.TINK);
            bVarCa2.x9(m5VarPa.getValue());
            bVarW9.t9(bVarCa2.build());
            com.google.crypto.tink.proto.a2 a2VarBuild = bVarW9.build();
            i.e eVarH = parameters.h();
            if (eVarH == null) {
                eVarH = i.e.f85693b;
            }
            f2.b bVarFa = f2.fa();
            bVarFa.A9(l2VarBuild);
            bVarFa.w9(a2VarBuild);
            bVarFa.x9((p1) f85738n.c(eVarH));
            return bVarFa.build();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e10);
        }
    }

    private static h2 r(com.google.crypto.tink.hybrid.j key, @tb.h w1 access) throws GeneralSecurityException {
        h2.b bVarCa = h2.ca();
        bVarCa.x9(0);
        bVarCa.w9(s(key.l()));
        if (key.k().e().equals(i.c.f85685e)) {
            x5.c cVarM = key.m();
            w1.b(access);
            bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarM.e(access)));
        } else {
            int iH = h(key.k().e());
            x5.b bVarJ = key.j();
            w1.b(access);
            bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.c(bVarJ.c(access), iH)));
        }
        return bVarCa.build();
    }

    private static j2 s(com.google.crypto.tink.hybrid.k key) throws GeneralSecurityException {
        if (key.l().e().equals(i.c.f85685e)) {
            j2.b bVarFa = j2.fa();
            bVarFa.x9(0);
            bVarFa.w9(q(key.l()));
            bVarFa.y9(com.google.crypto.tink.shaded.protobuf.u.w(key.m().d()));
            bVarFa.z9(com.google.crypto.tink.shaded.protobuf.u.f87125f);
            return bVarFa.build();
        }
        int iH = h(key.l().e());
        ECPoint eCPointJ = key.j();
        if (eCPointJ == null) {
            throw new GeneralSecurityException("NistCurvePoint was null for NIST curve");
        }
        j2.b bVarFa2 = j2.fa();
        bVarFa2.x9(0);
        bVarFa2.w9(q(key.l()));
        bVarFa2.y9(com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.c(eCPointJ.getAffineX(), iH)));
        byte[] bArrC = com.google.crypto.tink.internal.a.c(eCPointJ.getAffineY(), iH);
        bVarFa2.z9(com.google.crypto.tink.shaded.protobuf.u.x(bArrC, 0, bArrC.length));
        return bVarFa2.build();
    }
}