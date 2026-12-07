package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o2;
import com.google.crypto.tink.proto.q2;
import com.google.crypto.tink.proto.s2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.signature.i;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: Ed25519ProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87466b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5.a f87468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.signature.i, r0> f87469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<r0> f87470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.signature.p, q0> f87471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.signature.j, q0> f87473i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f87474j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, i.a> f87475k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87465a = "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87467c = "type.googleapis.com/google.crypto.tink.Ed25519PublicKey";

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        f87466b = aVarI;
        x5.a aVarI2 = w0.i("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
        f87468d = aVarI2;
        f87469e = com.google.crypto.tink.internal.i0.a(new j(), com.google.crypto.tink.signature.i.class, r0.class);
        f87470f = com.google.crypto.tink.internal.h0.a(new k(), aVarI, r0.class);
        f87471g = com.google.crypto.tink.internal.n.a(new l(), com.google.crypto.tink.signature.p.class, q0.class);
        f87472h = com.google.crypto.tink.internal.m.a(new m(), aVarI2, q0.class);
        f87473i = com.google.crypto.tink.internal.n.a(new n(), com.google.crypto.tink.signature.j.class, q0.class);
        f87474j = com.google.crypto.tink.internal.m.a(new o(), aVarI, q0.class);
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, i.a.f87361e);
        bVarA.a(e6.TINK, i.a.f87358b);
        bVarA.a(e6.CRUNCHY, i.a.f87359c);
        bVarA.a(e6.LEGACY, i.a.f87360d);
        f87475k = bVarA.b();
    }

    private p() {
    }

    private static s2 g(com.google.crypto.tink.signature.p key) {
        s2.b bVarX9 = s2.X9();
        bVarX9.s9(com.google.crypto.tink.shaded.protobuf.u.w(key.k().d()));
        return (s2) bVarX9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.i h(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ")));
        }
        try {
            if (o2.Z9(serialization.e().getValue(), u0.d()).getVersion() == 0) {
                return com.google.crypto.tink.signature.i.c(f87475k.b(serialization.e().e0()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.j i(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: " + serialization.f());
        }
        try {
            q2 q2VarHa = q2.ha(serialization.g(), u0.d());
            if (q2VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            s2 s2VarH = q2VarHa.h();
            if (s2VarH.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.signature.p pVarF = com.google.crypto.tink.signature.p.f(f87475k.b(serialization.e()), x5.a.a(s2VarH.c().v0()), serialization.c());
            byte[] bArrV0 = q2VarHa.c().v0();
            w1.b(access);
            return com.google.crypto.tink.signature.j.g(pVarF, x5.c.a(bArrV0, access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing Ed25519PrivateKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.signature.p j(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: " + serialization.f());
        }
        try {
            s2 s2VarCa = s2.ca(serialization.g(), u0.d());
            if (s2VarCa.getVersion() == 0) {
                return com.google.crypto.tink.signature.p.f(f87475k.b(serialization.e()), x5.a.a(s2VarCa.c().v0()), serialization.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing Ed25519PublicKey failed");
        }
    }

    public static void k() throws GeneralSecurityException {
        l(com.google.crypto.tink.internal.f0.c());
    }

    public static void l(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f87469e);
        registry.n(f87470f);
        registry.m(f87471g);
        registry.l(f87472h);
        registry.m(f87473i);
        registry.l(f87474j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 m(com.google.crypto.tink.signature.i parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        bVarCa.x9(o2.T9().z1());
        bVarCa.t9((e6) f87475k.c(parameters.d()));
        return r0.c((m5) bVarCa.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 n(com.google.crypto.tink.signature.j key, @tb.h w1 access) throws GeneralSecurityException {
        q2.b bVarCa = q2.ca();
        bVarCa.w9(g(key.k()));
        x5.c cVarJ = key.j();
        w1.b(access);
        byte[] bArrE = cVarJ.e(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.x(bArrE, 0, bArrE.length));
        return q0.b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((q2) bVarCa.build()).z1(), j5.c.ASYMMETRIC_PRIVATE, (e6) f87475k.c(key.i().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 o(com.google.crypto.tink.signature.p key, @tb.h w1 access) throws GeneralSecurityException {
        return q0.b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", g(key).z1(), j5.c.ASYMMETRIC_PUBLIC, (e6) f87475k.c(key.j().d()), key.b());
    }
}