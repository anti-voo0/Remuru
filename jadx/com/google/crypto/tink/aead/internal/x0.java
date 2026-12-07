package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.aead.k2;
import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.aead.r2;
import com.google.crypto.tink.internal.v0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o7;
import com.google.crypto.tink.proto.p7;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85397a = "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<r2, com.google.crypto.tink.internal.r0> f85399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<k2, com.google.crypto.tink.internal.q0> f85401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85402f;

    /* JADX INFO: compiled from: XChaCha20Poly1305ProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85403a;

        static {
            int[] iArr = new int[e6.values().length];
            f85403a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85403a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85403a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85403a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f85398b = aVarI;
        f85399c = com.google.crypto.tink.internal.i0.a(new t0(), r2.class, com.google.crypto.tink.internal.r0.class);
        f85400d = com.google.crypto.tink.internal.h0.a(new u0(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85401e = com.google.crypto.tink.internal.n.a(new v0(), k2.class, com.google.crypto.tink.internal.q0.class);
        f85402f = com.google.crypto.tink.internal.m.a(new w0(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private x0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k2 e(com.google.crypto.tink.internal.q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            o7 o7VarCa = o7.ca(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (o7VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            r2.a aVarM = m(serialization.e());
            byte[] bArrV0 = o7VarCa.c().v0();
            w1.b(access);
            return k2.f(aVarM, x5.c.a(bArrV0, access), serialization.c());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r2 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ")));
        }
        try {
            if (p7.Z9(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d()).getVersion() == 0) {
                return r2.c(m(serialization.e().e0()));
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85399c);
        registry.n(f85400d);
        registry.m(f85401e);
        registry.l(f85402f);
    }

    public static void i(v0.b registryBuilder) throws GeneralSecurityException {
        registryBuilder.i(f85399c);
        registryBuilder.h(f85400d);
        registryBuilder.g(f85401e);
        registryBuilder.f(f85402f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 j(k2 key, @tb.h w1 access) throws GeneralSecurityException {
        o7.b bVarX9 = o7.X9();
        x5.c cVarI = key.i();
        w1.b(access);
        bVarX9.s9(com.google.crypto.tink.shaded.protobuf.u.w(cVarI.e(access)));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", bVarX9.build().z1(), j5.c.SYMMETRIC, l(key.k().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 k(r2 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        bVarCa.x9(p7.T9().z1());
        bVarCa.t9(l(parameters.d()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static e6 l(r2.a variant) throws GeneralSecurityException {
        if (r2.a.f85511b.equals(variant)) {
            return e6.TINK;
        }
        if (r2.a.f85512c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (r2.a.f85513d.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static r2.a m(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85403a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return r2.a.f85511b;
        }
        if (i10 == 2 || i10 == 3) {
            return r2.a.f85512c;
        }
        if (i10 == 4) {
            return r2.a.f85513d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}