package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.p6;
import com.google.crypto.tink.proto.r6;
import com.google.crypto.tink.proto.t6;
import com.google.crypto.tink.proto.v6;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.signature.p0;
import com.google.crypto.tink.signature.q0;
import com.google.crypto.tink.w1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: RsaSsaPkcs1ProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87375b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f87377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<o0, r0> f87378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<r0> f87379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<q0, com.google.crypto.tink.internal.q0> f87380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f87381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<p0, com.google.crypto.tink.internal.q0> f87382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f87383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, o0.d> f87384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<x2, o0.c> f87385l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87374a = "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87376c = "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey";

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        f87375b = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
        f87377d = aVarI2;
        f87378e = com.google.crypto.tink.internal.i0.a(new u(), o0.class, r0.class);
        f87379f = com.google.crypto.tink.internal.h0.a(new v(), aVarI, r0.class);
        f87380g = com.google.crypto.tink.internal.n.a(new w(), q0.class, com.google.crypto.tink.internal.q0.class);
        f87381h = com.google.crypto.tink.internal.m.a(new x(), aVarI2, com.google.crypto.tink.internal.q0.class);
        f87382i = com.google.crypto.tink.internal.n.a(new y(), p0.class, com.google.crypto.tink.internal.q0.class);
        f87383j = com.google.crypto.tink.internal.m.a(new z(), aVarI, com.google.crypto.tink.internal.q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, o0.d.f87557e);
        bVarA.a(e6.TINK, o0.d.f87554b);
        bVarA.a(e6.CRUNCHY, o0.d.f87555c);
        bVarA.a(e6.LEGACY, o0.d.f87556d);
        f87384k = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(x2.SHA256, o0.c.f87550b);
        bVarA2.a(x2.SHA384, o0.c.f87551c);
        bVarA2.a(x2.SHA512, o0.c.f87552d);
        f87385l = bVarA2.b();
    }

    private a0() {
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

    private static r6 k(o0 parameters) throws GeneralSecurityException {
        r6.b bVarV9 = r6.V9();
        bVarV9.r9((x2) f87385l.c(parameters.c()));
        return (r6) bVarV9.build();
    }

    private static v6 l(q0 key) throws GeneralSecurityException {
        v6.b bVarFa = v6.fa();
        bVarFa.y9(k(key.i()));
        bVarFa.w9(i(key.g()));
        bVarFa.v9(i(key.i().e()));
        return (v6) bVarFa.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o0 m(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ")));
        }
        try {
            p6 p6VarHa = p6.ha(serialization.e().getValue(), u0.d());
            o0.b bVarB = o0.b();
            bVarB.b(f87385l.b(p6VarHa.getParams().X0()));
            bVarB.d(g(p6VarHa.R()));
            bVarB.c(p6VarHa.N());
            bVarB.e(f87384k.b(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p0 n(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            t6 t6VarWa = t6.wa(serialization.g(), u0.d());
            if (t6VarWa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            v6 v6VarH = t6VarWa.h();
            if (v6VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(v6VarH.Y());
            int iBitLength = bigIntegerG.bitLength();
            BigInteger bigIntegerG2 = g(v6VarH.H());
            o0.b bVarB = o0.b();
            bVarB.b(f87385l.b(v6VarH.getParams().X0()));
            bVarB.d(bigIntegerG2);
            bVarB.c(iBitLength);
            bVarB.e(f87384k.b(serialization.e()));
            o0 o0VarA = bVarB.a();
            q0.b bVarF = q0.f();
            bVarF.e(o0VarA);
            bVarF.d(bigIntegerG);
            bVarF.c(serialization.c());
            q0 q0VarA = bVarF.a();
            w1.b(access);
            p0.b bVarG = p0.g();
            bVarG.f(q0VarA);
            bVarG.d(h(t6VarWa.Z(), access), h(t6VarWa.a0(), access));
            bVarG.e(h(t6VarWa.L(), access));
            bVarG.c(h(t6VarWa.T(), access), h(t6VarWa.V(), access));
            bVarG.b(h(t6VarWa.S(), access));
            return bVarG.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 o(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            v6 v6VarKa = v6.ka(serialization.g(), u0.d());
            if (v6VarKa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(v6VarKa.Y());
            int iBitLength = bigIntegerG.bitLength();
            o0.b bVarB = o0.b();
            bVarB.b(f87385l.b(v6VarKa.getParams().X0()));
            bVarB.d(g(v6VarKa.H()));
            bVarB.c(iBitLength);
            bVarB.e(f87384k.b(serialization.e()));
            o0 o0VarA = bVarB.a();
            q0.b bVarF = q0.f();
            bVarF.e(o0VarA);
            bVarF.d(bigIntegerG);
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PublicKey failed");
        }
    }

    public static void p() throws GeneralSecurityException {
        q(com.google.crypto.tink.internal.f0.c());
    }

    public static void q(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f87378e);
        registry.n(f87379f);
        registry.m(f87380g);
        registry.l(f87381h);
        registry.m(f87382i);
        registry.l(f87383j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 r(o0 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        p6.b bVarCa2 = p6.ca();
        bVarCa2.w9(k(parameters));
        bVarCa2.u9(parameters.d());
        bVarCa2.x9(i(parameters.e()));
        bVarCa.x9(((p6) bVarCa2.build()).z1());
        bVarCa.t9((e6) f87384k.c(parameters.f()));
        return r0.c((m5) bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 s(p0 key, @tb.h w1 access) throws GeneralSecurityException {
        w1.b(access);
        t6.b bVarRa = t6.ra();
        bVarRa.H9(0);
        bVarRa.F9(l(key.p()));
        bVarRa.A9(i(key.o().c(access)));
        bVarRa.D9(i(key.m().c(access)));
        bVarRa.G9(i(key.n().c(access)));
        bVarRa.B9(i(key.k().c(access)));
        bVarRa.C9(i(key.l().c(access)));
        bVarRa.z9(i(key.i().c(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((t6) bVarRa.build()).z1(), j5.c.ASYMMETRIC_PRIVATE, (e6) f87384k.c(key.j().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 t(q0 key, @tb.h w1 access) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", l(key).z1(), j5.c.ASYMMETRIC_PUBLIC, (e6) f87384k.c(key.i().f()), key.b());
    }
}