package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.h1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.v5;
import com.google.crypto.tink.proto.w5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKmsAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85437a = "type.googleapis.com/google.crypto.tink.KmsAeadKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<h1, com.google.crypto.tink.internal.r0> f85439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<g1, com.google.crypto.tink.internal.q0> f85441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85442f;

    /* JADX INFO: compiled from: LegacyKmsAeadProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85443a;

        static {
            int[] iArr = new int[e6.values().length];
            f85443a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85443a[e6.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        f85438b = aVarI;
        f85439c = com.google.crypto.tink.internal.i0.a(new i1(), h1.class, com.google.crypto.tink.internal.r0.class);
        f85440d = com.google.crypto.tink.internal.h0.a(new j1(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85441e = com.google.crypto.tink.internal.n.a(new k1(), g1.class, com.google.crypto.tink.internal.q0.class);
        f85442f = com.google.crypto.tink.internal.m.a(new l1(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private o1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g1 e(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            v5 v5VarEa = v5.ea(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (v5VarEa.getVersion() == 0) {
                return g1.g(h1.c(v5VarEa.getParams().e5(), l(serialization.e())), serialization.c());
            }
            throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + v5VarEa);
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h1 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ")));
        }
        try {
            return h1.c(w5.aa(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d()).e5(), l(serialization.e().e0()));
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85439c);
        registry.n(f85440d);
        registry.m(f85441e);
        registry.l(f85442f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 i(g1 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        v5.b bVarZ9 = v5.Z9();
        w5.b bVarV9 = w5.V9();
        bVarV9.r9(key.c().d());
        bVarZ9.u9(bVarV9.build());
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.KmsAeadKey", bVarZ9.build().z1(), j5.c.REMOTE, k(key.c().e()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 j(h1 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        w5.b bVarV9 = w5.V9();
        bVarV9.r9(parameters.d());
        bVarCa.x9(bVarV9.build().z1());
        bVarCa.t9(k(parameters.e()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 k(h1.a variant) throws GeneralSecurityException {
        if (h1.a.f85278b.equals(variant)) {
            return e6.TINK;
        }
        if (h1.a.f85279c.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static h1.a l(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85443a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return h1.a.f85278b;
        }
        if (i10 == 2) {
            return h1.a.f85279c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}