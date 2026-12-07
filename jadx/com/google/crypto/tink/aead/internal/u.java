package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.j0;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.aead.r0;
import com.google.crypto.tink.proto.a1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.z0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85378a = "type.googleapis.com/google.crypto.tink.AesGcmSivKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.aead.r0, com.google.crypto.tink.internal.r0> f85380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.aead.j0, com.google.crypto.tink.internal.q0> f85382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85383f;

    /* JADX INFO: compiled from: AesGcmSivProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85384a;

        static {
            int[] iArr = new int[e6.values().length];
            f85384a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85384a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85384a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85384a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f85379b = aVarI;
        f85380c = com.google.crypto.tink.internal.i0.a(new q(), com.google.crypto.tink.aead.r0.class, com.google.crypto.tink.internal.r0.class);
        f85381d = com.google.crypto.tink.internal.h0.a(new r(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85382e = com.google.crypto.tink.internal.n.a(new s(), com.google.crypto.tink.aead.j0.class, com.google.crypto.tink.internal.q0.class);
        f85383f = com.google.crypto.tink.internal.m.a(new t(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private u() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.j0 e(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            z0 z0VarCa = z0.ca(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (z0VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            r0.b bVarB = com.google.crypto.tink.aead.r0.b();
            bVarB.b(z0VarCa.c().size());
            bVarB.c(l(serialization.e()));
            com.google.crypto.tink.aead.r0 r0VarA = bVarB.a();
            j0.b bVarF = com.google.crypto.tink.aead.j0.f();
            bVarF.e(r0VarA);
            byte[] bArrV0 = z0VarCa.c().v0();
            w1.b(access);
            bVarF.d(x5.c.a(bArrV0, access));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.r0 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ")));
        }
        try {
            a1 a1VarCa = a1.ca(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (a1VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 parameters are accepted");
            }
            r0.b bVarB = com.google.crypto.tink.aead.r0.b();
            bVarB.b(a1VarCa.d());
            bVarB.c(l(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85380c);
        registry.n(f85381d);
        registry.m(f85382e);
        registry.l(f85383f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 i(com.google.crypto.tink.aead.j0 key, @tb.h w1 access) throws GeneralSecurityException {
        z0.b bVarX9 = z0.X9();
        x5.c cVarG = key.g();
        w1.b(access);
        bVarX9.s9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", bVarX9.build().z1(), j5.c.SYMMETRIC, k(key.i().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 j(com.google.crypto.tink.aead.r0 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a1.b bVarX9 = a1.X9();
        bVarX9.s9(parameters.c());
        bVarCa.x9(bVarX9.build().z1());
        bVarCa.t9(k(parameters.d()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 k(r0.c variant) throws GeneralSecurityException {
        if (r0.c.f85506b.equals(variant)) {
            return e6.TINK;
        }
        if (r0.c.f85507c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (r0.c.f85508d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static r0.c l(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85384a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return r0.c.f85506b;
        }
        if (i10 == 2 || i10 == 3) {
            return r0.c.f85507c;
        }
        if (i10 == 4) {
            return r0.c.f85508d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}