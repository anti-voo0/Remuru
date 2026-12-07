package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.g2;
import com.google.crypto.tink.aead.j2;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.v0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.i7;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.j7;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.m7;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: XAesGcmProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85362a = "type.googleapis.com/google.crypto.tink.XAesGcmKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85364c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<j2, com.google.crypto.tink.internal.r0> f85365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<g2, com.google.crypto.tink.internal.q0> f85367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85368g;

    /* JADX INFO: compiled from: XAesGcmProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85369a;

        static {
            int[] iArr = new int[e6.values().length];
            f85369a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85369a[e6.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        f85363b = aVarI;
        f85365d = com.google.crypto.tink.internal.i0.a(new n0(), j2.class, com.google.crypto.tink.internal.r0.class);
        f85366e = com.google.crypto.tink.internal.h0.a(new o0(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85367f = com.google.crypto.tink.internal.n.a(new p0(), g2.class, com.google.crypto.tink.internal.q0.class);
        f85368g = com.google.crypto.tink.internal.m.a(new q0(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private r0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g2 e(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
        }
        try {
            i7 i7VarHa = i7.ha(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (i7VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (i7VarHa.c().size() != 32) {
                throw new GeneralSecurityException("Only 32 byte key size is accepted");
            }
            j2 j2VarB = j2.b(m(serialization.e()), i7VarHa.getParams().D3());
            byte[] bArrV0 = i7VarHa.c().v0();
            w1.b(access);
            return g2.f(j2VarB, x5.c.a(bArrV0, access), serialization.c());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing XAesGcmKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j2 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ")));
        }
        try {
            j7 j7VarEa = j7.ea(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (j7VarEa.getVersion() == 0) {
                return j2.b(m(serialization.e().e0()), j7VarEa.getParams().D3());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85365d);
        registry.n(f85366e);
        registry.m(f85367f);
        registry.l(f85368g);
    }

    public static void i(v0.b registryBuilder) throws GeneralSecurityException {
        registryBuilder.i(f85365d);
        registryBuilder.h(f85366e);
        registryBuilder.g(f85367f);
        registryBuilder.f(f85368g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 j(g2 key, @tb.h w1 access) throws GeneralSecurityException {
        i7.b bVarCa = i7.ca();
        x5.c cVarG = key.g();
        w1.b(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        m7.b bVarU9 = m7.U9();
        bVarU9.r9(key.j().c());
        bVarCa.w9(bVarU9.build());
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.XAesGcmKey", bVarCa.build().z1(), j5.c.SYMMETRIC, l(key.j().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 k(j2 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        j7.b bVarZ9 = j7.Z9();
        m7.b bVarU9 = m7.U9();
        bVarU9.r9(parameters.c());
        bVarZ9.u9(bVarU9.build());
        bVarCa.x9(bVarZ9.build().z1());
        bVarCa.t9(l(parameters.d()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 l(j2.a variant) throws GeneralSecurityException {
        if (Objects.equals(variant, j2.a.f85413b)) {
            return e6.TINK;
        }
        if (Objects.equals(variant, j2.a.f85414c)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static j2.a m(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85369a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return j2.a.f85413b;
        }
        if (i10 == 2) {
            return j2.a.f85414c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}