package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.a0;
import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.v0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.u0;
import com.google.crypto.tink.proto.v0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85355a = "type.googleapis.com/google.crypto.tink.AesGcmKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.aead.i0, com.google.crypto.tink.internal.r0> f85357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.aead.a0, com.google.crypto.tink.internal.q0> f85359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85360f;

    /* JADX INFO: compiled from: AesGcmProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85361a;

        static {
            int[] iArr = new int[e6.values().length];
            f85361a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85361a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85361a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85361a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f85356b = aVarI;
        f85357c = com.google.crypto.tink.internal.i0.a(new l(), com.google.crypto.tink.aead.i0.class, com.google.crypto.tink.internal.r0.class);
        f85358d = com.google.crypto.tink.internal.h0.a(new m(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85359e = com.google.crypto.tink.internal.n.a(new n(), com.google.crypto.tink.aead.a0.class, com.google.crypto.tink.internal.q0.class);
        f85360f = com.google.crypto.tink.internal.m.a(new o(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.a0 e(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            com.google.crypto.tink.proto.u0 u0VarCa = com.google.crypto.tink.proto.u0.ca(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (u0VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            i0.b bVarB = com.google.crypto.tink.aead.i0.b();
            bVarB.c(u0VarCa.c().size());
            bVarB.b(12);
            bVarB.d(16);
            bVarB.e(m(serialization.e()));
            com.google.crypto.tink.aead.i0 i0VarA = bVarB.a();
            a0.b bVarF = com.google.crypto.tink.aead.a0.f();
            bVarF.e(i0VarA);
            byte[] bArrV0 = u0VarCa.c().v0();
            w1.b(access);
            bVarF.d(x5.c.a(bArrV0, access));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.i0 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ")));
        }
        try {
            com.google.crypto.tink.proto.v0 v0VarCa = com.google.crypto.tink.proto.v0.ca(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (v0VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            i0.b bVarB = com.google.crypto.tink.aead.i0.b();
            bVarB.c(v0VarCa.d());
            bVarB.b(12);
            bVarB.d(16);
            bVarB.e(m(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85357c);
        registry.n(f85358d);
        registry.m(f85359e);
        registry.l(f85360f);
    }

    public static void i(v0.b registryBuilder) throws GeneralSecurityException {
        registryBuilder.i(f85357c);
        registryBuilder.h(f85358d);
        registryBuilder.g(f85359e);
        registryBuilder.f(f85360f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 j(com.google.crypto.tink.aead.a0 key, @tb.h w1 access) throws GeneralSecurityException {
        n(key.i());
        u0.b bVarX9 = com.google.crypto.tink.proto.u0.X9();
        x5.c cVarG = key.g();
        w1.b(access);
        bVarX9.s9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.AesGcmKey", bVarX9.build().z1(), j5.c.SYMMETRIC, l(key.i().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 k(com.google.crypto.tink.aead.i0 parameters) throws GeneralSecurityException {
        n(parameters);
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesGcmKey");
        v0.b bVarX9 = com.google.crypto.tink.proto.v0.X9();
        bVarX9.s9(parameters.d());
        bVarCa.x9(bVarX9.build().z1());
        bVarCa.t9(l(parameters.f()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 l(i0.c variant) throws GeneralSecurityException {
        if (i0.c.f85289b.equals(variant)) {
            return e6.TINK;
        }
        if (i0.c.f85290c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (i0.c.f85291d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static i0.c m(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85361a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return i0.c.f85289b;
        }
        if (i10 == 2 || i10 == 3) {
            return i0.c.f85290c;
        }
        if (i10 == 4) {
            return i0.c.f85291d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }

    private static void n(com.google.crypto.tink.aead.i0 parameters) throws GeneralSecurityException {
        if (parameters.e() != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(parameters.e())));
        }
        if (parameters.c() != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(parameters.c())));
        }
    }
}