package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.l;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.proto.a0;
import com.google.crypto.tink.proto.d0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g3;
import com.google.crypto.tink.proto.h3;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o;
import com.google.crypto.tink.proto.p;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.z;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCtrHmacAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85311a = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.aead.r, com.google.crypto.tink.internal.r0> f85313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.aead.l, com.google.crypto.tink.internal.q0> f85315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85316f;

    /* JADX INFO: compiled from: AesCtrHmacAeadProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f85318b;

        static {
            int[] iArr = new int[x2.values().length];
            f85318b = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85318b[x2.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85318b[x2.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85318b[x2.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85318b[x2.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[e6.values().length];
            f85317a = iArr2;
            try {
                iArr2[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85317a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f85317a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f85317a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f85312b = aVarI;
        f85313c = com.google.crypto.tink.internal.i0.a(new com.google.crypto.tink.aead.internal.a(), com.google.crypto.tink.aead.r.class, com.google.crypto.tink.internal.r0.class);
        f85314d = com.google.crypto.tink.internal.h0.a(new b(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85315e = com.google.crypto.tink.internal.n.a(new c(), com.google.crypto.tink.aead.l.class, com.google.crypto.tink.internal.q0.class);
        f85316f = com.google.crypto.tink.internal.m.a(new d(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private e() {
    }

    private static k3 e(com.google.crypto.tink.aead.r parameters) throws GeneralSecurityException {
        k3.b bVarY9 = k3.Y9();
        bVarY9.u9(parameters.h());
        bVarY9.s9(m(parameters.e()));
        return bVarY9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.l f(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            com.google.crypto.tink.proto.o oVarJa = com.google.crypto.tink.proto.o.ja(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (oVarJa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (oVarJa.S3().getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (oVarJa.a7().getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            r.b bVarB = com.google.crypto.tink.aead.r.b();
            bVarB.b(oVarJa.S3().c().size());
            bVarB.d(oVarJa.a7().c().size());
            bVarB.e(oVarJa.S3().getParams().U1());
            bVarB.f(oVarJa.a7().getParams().T0());
            bVarB.c(l(oVarJa.a7().getParams().G()));
            bVarB.g(o(serialization.e()));
            com.google.crypto.tink.aead.r rVarA = bVarB.a();
            l.b bVarF = com.google.crypto.tink.aead.l.f();
            bVarF.f(rVarA);
            byte[] bArrV0 = oVarJa.S3().c().v0();
            w1.b(access);
            bVarF.c(x5.c.a(bArrV0, access));
            bVarF.d(x5.c.a(oVarJa.a7().c().v0(), access));
            bVarF.e(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.r g(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ")));
        }
        try {
            com.google.crypto.tink.proto.p pVarGa = com.google.crypto.tink.proto.p.ga(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (pVarGa.N2().getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            r.b bVarB = com.google.crypto.tink.aead.r.b();
            bVarB.b(pVarGa.l7().d());
            bVarB.d(pVarGa.N2().d());
            bVarB.e(pVarGa.l7().getParams().U1());
            bVarB.f(pVarGa.N2().getParams().T0());
            bVarB.c(l(pVarGa.N2().getParams().G()));
            bVarB.g(o(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(com.google.crypto.tink.internal.f0.c());
    }

    public static void i(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85313c);
        registry.n(f85314d);
        registry.m(f85315e);
        registry.l(f85316f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 j(com.google.crypto.tink.aead.l key, @tb.h w1 access) throws GeneralSecurityException {
        o.b bVarEa = com.google.crypto.tink.proto.o.ea();
        z.b bVarCa = com.google.crypto.tink.proto.z.ca();
        d0.b bVarU9 = com.google.crypto.tink.proto.d0.U9();
        bVarU9.r9(key.j().g());
        bVarCa.w9(bVarU9.build());
        x5.c cVarG = key.g();
        w1.b(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        bVarEa.w9(bVarCa.build());
        g3.b bVarCa2 = g3.ca();
        bVarCa2.w9(e(key.j()));
        byte[] bArrE = key.i().e(access);
        bVarCa2.u9(com.google.crypto.tink.shaded.protobuf.u.x(bArrE, 0, bArrE.length));
        bVarEa.y9(bVarCa2.build());
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", bVarEa.build().z1(), j5.c.SYMMETRIC, n(key.j().i()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 k(com.google.crypto.tink.aead.r parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        p.b bVarBa = com.google.crypto.tink.proto.p.ba();
        a0.b bVarZ9 = com.google.crypto.tink.proto.a0.Z9();
        d0.b bVarU9 = com.google.crypto.tink.proto.d0.U9();
        bVarU9.r9(parameters.g());
        bVarZ9.v9(bVarU9.build());
        bVarZ9.t9(parameters.c());
        bVarBa.v9(bVarZ9.build());
        h3.b bVarCa2 = h3.ca();
        bVarCa2.w9(e(parameters));
        bVarCa2.u9(parameters.f());
        bVarBa.x9(bVarCa2.build());
        bVarCa.x9(bVarBa.build().z1());
        bVarCa.t9(n(parameters.i()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static r.c l(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f85318b[hashType.ordinal()];
        if (i10 == 1) {
            return r.c.f85492b;
        }
        if (i10 == 2) {
            return r.c.f85493c;
        }
        if (i10 == 3) {
            return r.c.f85494d;
        }
        if (i10 == 4) {
            return r.c.f85495e;
        }
        if (i10 == 5) {
            return r.c.f85496f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static x2 m(r.c hashType) throws GeneralSecurityException {
        if (r.c.f85492b.equals(hashType)) {
            return x2.SHA1;
        }
        if (r.c.f85493c.equals(hashType)) {
            return x2.SHA224;
        }
        if (r.c.f85494d.equals(hashType)) {
            return x2.SHA256;
        }
        if (r.c.f85495e.equals(hashType)) {
            return x2.SHA384;
        }
        if (r.c.f85496f.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }

    private static e6 n(r.d variant) throws GeneralSecurityException {
        if (r.d.f85498b.equals(variant)) {
            return e6.TINK;
        }
        if (r.d.f85499c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (r.d.f85500d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static r.d o(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85317a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return r.d.f85498b;
        }
        if (i10 == 2 || i10 == 3) {
            return r.d.f85499c;
        }
        if (i10 == 4) {
            return r.d.f85500d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}