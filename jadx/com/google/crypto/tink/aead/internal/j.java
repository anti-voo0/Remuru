package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.aead.s;
import com.google.crypto.tink.aead.z;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g0;
import com.google.crypto.tink.proto.h0;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.k0;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesEaxProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85332a = "type.googleapis.com/google.crypto.tink.AesEaxKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<com.google.crypto.tink.aead.z, com.google.crypto.tink.internal.r0> f85334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.aead.s, com.google.crypto.tink.internal.q0> f85336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85337f;

    /* JADX INFO: compiled from: AesEaxProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85338a;

        static {
            int[] iArr = new int[e6.values().length];
            f85338a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85338a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85338a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85338a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f85333b = aVarI;
        f85334c = com.google.crypto.tink.internal.i0.a(new f(), com.google.crypto.tink.aead.z.class, com.google.crypto.tink.internal.r0.class);
        f85335d = com.google.crypto.tink.internal.h0.a(new g(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85336e = com.google.crypto.tink.internal.n.a(new h(), com.google.crypto.tink.aead.s.class, com.google.crypto.tink.internal.q0.class);
        f85337f = com.google.crypto.tink.internal.m.a(new i(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private j() {
    }

    private static com.google.crypto.tink.proto.k0 e(com.google.crypto.tink.aead.z parameters) throws GeneralSecurityException {
        if (parameters.e() != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(parameters.e())));
        }
        k0.b bVarU9 = com.google.crypto.tink.proto.k0.U9();
        bVarU9.r9(parameters.c());
        return bVarU9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.s f(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            com.google.crypto.tink.proto.g0 g0VarHa = com.google.crypto.tink.proto.g0.ha(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (g0VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            z.b bVarB = com.google.crypto.tink.aead.z.b();
            bVarB.c(g0VarHa.c().size());
            bVarB.b(g0VarHa.getParams().U1());
            bVarB.d(16);
            bVarB.e(m(serialization.e()));
            com.google.crypto.tink.aead.z zVarA = bVarB.a();
            s.b bVarF = com.google.crypto.tink.aead.s.f();
            bVarF.e(zVarA);
            byte[] bArrV0 = g0VarHa.c().v0();
            w1.b(access);
            bVarF.d(x5.c.a(bArrV0, access));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.z g(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ")));
        }
        try {
            com.google.crypto.tink.proto.h0 h0VarEa = com.google.crypto.tink.proto.h0.ea(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            z.b bVarB = com.google.crypto.tink.aead.z.b();
            bVarB.c(h0VarEa.d());
            bVarB.b(h0VarEa.getParams().U1());
            bVarB.d(16);
            bVarB.e(m(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(com.google.crypto.tink.internal.f0.c());
    }

    public static void i(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85334c);
        registry.n(f85335d);
        registry.m(f85336e);
        registry.l(f85337f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 j(com.google.crypto.tink.aead.s key, @tb.h w1 access) throws GeneralSecurityException {
        g0.b bVarCa = com.google.crypto.tink.proto.g0.ca();
        bVarCa.w9(e(key.i()));
        x5.c cVarG = key.g();
        w1.b(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.AesEaxKey", bVarCa.build().z1(), j5.c.SYMMETRIC, l(key.i().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 k(com.google.crypto.tink.aead.z parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesEaxKey");
        h0.b bVarZ9 = com.google.crypto.tink.proto.h0.Z9();
        bVarZ9.v9(e(parameters));
        bVarZ9.t9(parameters.d());
        bVarCa.x9(bVarZ9.build().z1());
        bVarCa.t9(l(parameters.f()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 l(z.c variant) throws GeneralSecurityException {
        if (z.c.f85564b.equals(variant)) {
            return e6.TINK;
        }
        if (z.c.f85565c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (z.c.f85566d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static z.c m(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85338a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return z.c.f85564b;
        }
        if (i10 == 2 || i10 == 3) {
            return z.c.f85565c;
        }
        if (i10 == 4) {
            return z.c.f85566d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}