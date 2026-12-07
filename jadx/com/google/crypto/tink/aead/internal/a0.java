package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.aead.y0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.i1;
import com.google.crypto.tink.proto.j1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85295a = "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<y0, com.google.crypto.tink.internal.r0> f85297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.aead.s0, com.google.crypto.tink.internal.q0> f85299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85300f;

    /* JADX INFO: compiled from: ChaCha20Poly1305ProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85301a;

        static {
            int[] iArr = new int[e6.values().length];
            f85301a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85301a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85301a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85301a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f85296b = aVarI;
        f85297c = com.google.crypto.tink.internal.i0.a(new w(), y0.class, com.google.crypto.tink.internal.r0.class);
        f85298d = com.google.crypto.tink.internal.h0.a(new x(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85299e = com.google.crypto.tink.internal.n.a(new y(), com.google.crypto.tink.aead.s0.class, com.google.crypto.tink.internal.q0.class);
        f85300f = com.google.crypto.tink.internal.m.a(new z(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private a0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.aead.s0 e(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            i1 i1VarCa = i1.ca(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (i1VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            y0.a aVarL = l(serialization.e());
            byte[] bArrV0 = i1VarCa.c().v0();
            w1.b(access);
            return com.google.crypto.tink.aead.s0.f(aVarL, x5.c.a(bArrV0, access), serialization.c());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y0 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ")));
        }
        try {
            j1.W9(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            return y0.c(l(serialization.e().e0()));
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85297c);
        registry.n(f85298d);
        registry.m(f85299e);
        registry.l(f85300f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 i(com.google.crypto.tink.aead.s0 key, @tb.h w1 access) throws GeneralSecurityException {
        i1.b bVarX9 = i1.X9();
        x5.c cVarI = key.i();
        w1.b(access);
        bVarX9.s9(com.google.crypto.tink.shaded.protobuf.u.w(cVarI.e(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", bVarX9.build().z1(), j5.c.SYMMETRIC, k(key.k().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 j(y0 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        bVarCa.x9(j1.Q9().z1());
        bVarCa.t9(k(parameters.d()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 k(y0.a variant) throws GeneralSecurityException {
        if (y0.a.f85552b.equals(variant)) {
            return e6.TINK;
        }
        if (y0.a.f85553c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (y0.a.f85554d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static y0.a l(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85301a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return y0.a.f85552b;
        }
        if (i10 == 2 || i10 == 3) {
            return y0.a.f85553c;
        }
        if (i10 == 4) {
            return y0.a.f85554d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}