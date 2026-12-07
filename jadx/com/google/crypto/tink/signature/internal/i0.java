package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.a7;
import com.google.crypto.tink.proto.c7;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.e7;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.y6;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.signature.z0;
import com.google.crypto.tink.w1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: RsaSsaPssProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87430b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f87432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<y0, r0> f87433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<r0> f87434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<a1, q0> f87435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<z0, q0> f87437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, y0.d> f87439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<x2, y0.c> f87440l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87429a = "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87431c = "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey";

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        f87430b = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        f87432d = aVarI2;
        f87433e = com.google.crypto.tink.internal.i0.a(new c0(), y0.class, r0.class);
        f87434f = com.google.crypto.tink.internal.h0.a(new d0(), aVarI, r0.class);
        f87435g = com.google.crypto.tink.internal.n.a(new e0(), a1.class, q0.class);
        f87436h = com.google.crypto.tink.internal.m.a(new f0(), aVarI2, q0.class);
        f87437i = com.google.crypto.tink.internal.n.a(new g0(), z0.class, q0.class);
        f87438j = com.google.crypto.tink.internal.m.a(new h0(), aVarI, q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, y0.d.f87614e);
        bVarA.a(e6.TINK, y0.d.f87611b);
        bVarA.a(e6.CRUNCHY, y0.d.f87612c);
        bVarA.a(e6.LEGACY, y0.d.f87613d);
        f87439k = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(x2.SHA256, y0.c.f87607b);
        bVarA2.a(x2.SHA384, y0.c.f87608c);
        bVarA2.a(x2.SHA512, y0.c.f87609d);
        f87440l = bVarA2.b();
    }

    private i0() {
    }

    private static BigInteger g(com.google.crypto.tink.shaded.protobuf.u data) {
        return com.google.crypto.tink.internal.a.a(data.v0());
    }

    private static x5.b h(com.google.crypto.tink.shaded.protobuf.u data, w1 access) {
        return x5.b.b(com.google.crypto.tink.internal.a.a(data.v0()), access);
    }

    private static com.google.crypto.tink.shaded.protobuf.u i(BigInteger i10) {
        return com.google.crypto.tink.shaded.protobuf.u.w(com.google.crypto.tink.internal.a.b(i10));
    }

    private static com.google.crypto.tink.shaded.protobuf.u j(x5.b i10, w1 access) {
        return i(i10.c(access));
    }

    private static a7 k(y0 parameters) throws GeneralSecurityException {
        a7.b bVarCa = a7.ca();
        com.google.crypto.tink.internal.h<x2, y0.c> hVar = f87440l;
        bVarCa.w9((x2) hVar.c(parameters.g()));
        bVarCa.t9((x2) hVar.c(parameters.c()));
        bVarCa.v9(parameters.f());
        return (a7) bVarCa.build();
    }

    private static e7 l(a1 key) throws GeneralSecurityException {
        e7.b bVarFa = e7.fa();
        bVarFa.y9(k(key.i()));
        bVarFa.w9(i(key.g()));
        bVarFa.v9(i(key.i().e()));
        bVarFa.z9(0);
        return (e7) bVarFa.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y0 m(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ")));
        }
        try {
            y6 y6VarHa = y6.ha(serialization.e().getValue(), u0.d());
            y0.b bVarB = y0.b();
            com.google.crypto.tink.internal.h<x2, y0.c> hVar = f87440l;
            bVarB.f(hVar.b(y6VarHa.getParams().o6()));
            bVarB.b(hVar.b(y6VarHa.getParams().N5()));
            bVarB.d(g(y6VarHa.R()));
            bVarB.c(y6VarHa.N());
            bVarB.e(y6VarHa.getParams().r6());
            bVarB.g(f87439k.b(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z0 n(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            c7 c7VarWa = c7.wa(serialization.g(), u0.d());
            if (c7VarWa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            e7 e7VarH = c7VarWa.h();
            if (e7VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(e7VarH.Y());
            int iBitLength = bigIntegerG.bitLength();
            BigInteger bigIntegerG2 = g(e7VarH.H());
            y0.b bVarB = y0.b();
            com.google.crypto.tink.internal.h<x2, y0.c> hVar = f87440l;
            bVarB.f(hVar.b(e7VarH.getParams().o6()));
            bVarB.b(hVar.b(e7VarH.getParams().N5()));
            bVarB.d(bigIntegerG2);
            bVarB.c(iBitLength);
            bVarB.e(e7VarH.getParams().r6());
            bVarB.g(f87439k.b(serialization.e()));
            y0 y0VarA = bVarB.a();
            a1.b bVarF = a1.f();
            bVarF.e(y0VarA);
            bVarF.d(bigIntegerG);
            bVarF.c(serialization.c());
            a1 a1VarA = bVarF.a();
            w1.b(access);
            z0.b bVarG = z0.g();
            bVarG.f(a1VarA);
            bVarG.d(h(c7VarWa.Z(), access), h(c7VarWa.a0(), access));
            bVarG.e(h(c7VarWa.L(), access));
            bVarG.c(h(c7VarWa.T(), access), h(c7VarWa.V(), access));
            bVarG.b(h(c7VarWa.S(), access));
            return bVarG.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a1 o(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            e7 e7VarKa = e7.ka(serialization.g(), u0.d());
            if (e7VarKa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(e7VarKa.Y());
            int iBitLength = bigIntegerG.bitLength();
            y0.b bVarB = y0.b();
            com.google.crypto.tink.internal.h<x2, y0.c> hVar = f87440l;
            bVarB.f(hVar.b(e7VarKa.getParams().o6()));
            bVarB.b(hVar.b(e7VarKa.getParams().N5()));
            bVarB.d(g(e7VarKa.H()));
            bVarB.c(iBitLength);
            bVarB.e(e7VarKa.getParams().r6());
            bVarB.g(f87439k.b(serialization.e()));
            y0 y0VarA = bVarB.a();
            a1.b bVarF = a1.f();
            bVarF.e(y0VarA);
            bVarF.d(bigIntegerG);
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPublicKey failed");
        }
    }

    public static void p() throws GeneralSecurityException {
        q(com.google.crypto.tink.internal.f0.c());
    }

    public static void q(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f87433e);
        registry.n(f87434f);
        registry.m(f87435g);
        registry.l(f87436h);
        registry.m(f87437i);
        registry.l(f87438j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 r(y0 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        y6.b bVarCa2 = y6.ca();
        bVarCa2.w9(k(parameters));
        bVarCa2.u9(parameters.d());
        bVarCa2.x9(i(parameters.e()));
        bVarCa.x9(((y6) bVarCa2.build()).z1());
        bVarCa.t9((e6) f87439k.c(parameters.h()));
        return r0.c((m5) bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 s(z0 key, @tb.h w1 access) throws GeneralSecurityException {
        w1.b(access);
        c7.b bVarRa = c7.ra();
        bVarRa.H9(0);
        bVarRa.F9(l(key.p()));
        bVarRa.A9(i(key.o().c(access)));
        bVarRa.D9(i(key.m().c(access)));
        bVarRa.G9(i(key.n().c(access)));
        bVarRa.B9(i(key.k().c(access)));
        bVarRa.C9(i(key.l().c(access)));
        bVarRa.z9(i(key.i().c(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((c7) bVarRa.build()).z1(), j5.c.ASYMMETRIC_PRIVATE, (e6) f87439k.c(key.j().h()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 t(a1 key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", l(key).z1(), j5.c.ASYMMETRIC_PUBLIC, (e6) f87439k.c(key.i().h()), key.b());
    }
}