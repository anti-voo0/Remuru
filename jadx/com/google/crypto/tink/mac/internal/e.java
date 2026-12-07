package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.mac.a;
import com.google.crypto.tink.mac.h;
import com.google.crypto.tink.proto.b;
import com.google.crypto.tink.proto.c;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCmacProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86399a = "type.googleapis.com/google.crypto.tink.AesCmacKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.mac.h, r0> f86401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f86402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.mac.a, q0> f86403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f86404f;

    /* JADX INFO: compiled from: AesCmacProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86405a;

        static {
            int[] iArr = new int[e6.values().length];
            f86405a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86405a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86405a[e6.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86405a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f86400b = aVarI;
        f86401c = i0.a(new com.google.crypto.tink.mac.internal.a(), com.google.crypto.tink.mac.h.class, r0.class);
        f86402d = h0.a(new b(), aVarI, r0.class);
        f86403e = com.google.crypto.tink.internal.n.a(new c(), com.google.crypto.tink.mac.a.class, q0.class);
        f86404f = com.google.crypto.tink.internal.m.a(new d(), aVarI, q0.class);
    }

    private e() {
    }

    private static com.google.crypto.tink.proto.f e(com.google.crypto.tink.mac.h parameters) {
        f.b bVarU9 = com.google.crypto.tink.proto.f.U9();
        bVarU9.r9(parameters.c());
        return bVarU9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.mac.a f(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            com.google.crypto.tink.proto.b bVarHa = com.google.crypto.tink.proto.b.ha(serialization.g(), u0.d());
            if (bVarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            h.b bVarB = com.google.crypto.tink.mac.h.b();
            bVarB.b(bVarHa.c().size());
            bVarB.c(bVarHa.getParams().T0());
            bVarB.d(m(serialization.e()));
            com.google.crypto.tink.mac.h hVarA = bVarB.a();
            a.b bVarF = com.google.crypto.tink.mac.a.f();
            bVarF.e(hVarA);
            byte[] bArrV0 = bVarHa.c().v0();
            w1.b(access);
            bVarF.c(x5.c.a(bArrV0, access));
            bVarF.d(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.mac.h g(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ")));
        }
        try {
            com.google.crypto.tink.proto.c cVarEa = com.google.crypto.tink.proto.c.ea(serialization.e().getValue(), u0.d());
            h.b bVarB = com.google.crypto.tink.mac.h.b();
            bVarB.b(cVarEa.d());
            bVarB.c(cVarEa.getParams().T0());
            bVarB.d(m(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(f0.c());
    }

    public static void i(f0 registry) throws GeneralSecurityException {
        registry.o(f86401c);
        registry.n(f86402d);
        registry.m(f86403e);
        registry.l(f86404f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 j(com.google.crypto.tink.mac.a key, @tb.h w1 access) throws GeneralSecurityException {
        b.C0914b c0914bCa = com.google.crypto.tink.proto.b.ca();
        c0914bCa.w9(e(key.i()));
        x5.c cVarG = key.g();
        w1.b(access);
        c0914bCa.u9(u.w(cVarG.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.AesCmacKey", c0914bCa.build().z1(), j5.c.SYMMETRIC, l(key.i().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 k(com.google.crypto.tink.mac.h parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCmacKey");
        c.b bVarZ9 = com.google.crypto.tink.proto.c.Z9();
        bVarZ9.v9(e(parameters));
        bVarZ9.t9(parameters.d());
        bVarCa.x9(bVarZ9.build().z1());
        bVarCa.t9(l(parameters.f()));
        return r0.c(bVarCa.build());
    }

    private static e6 l(h.c variant) throws GeneralSecurityException {
        if (h.c.f86394b.equals(variant)) {
            return e6.TINK;
        }
        if (h.c.f86395c.equals(variant)) {
            return e6.CRUNCHY;
        }
        if (h.c.f86397e.equals(variant)) {
            return e6.RAW;
        }
        if (h.c.f86396d.equals(variant)) {
            return e6.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static h.c m(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f86405a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return h.c.f86394b;
        }
        if (i10 == 2) {
            return h.c.f86395c;
        }
        if (i10 == 3) {
            return h.c.f86396d;
        }
        if (i10 == 4) {
            return h.c.f86397e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}