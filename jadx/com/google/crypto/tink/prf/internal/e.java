package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.i;
import com.google.crypto.tink.proto.j;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCmacPrfProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86509a = "type.googleapis.com/google.crypto.tink.AesCmacPrfKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.prf.f, r0> f86511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f86512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.prf.a, q0> f86513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f86514f;

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.AesCmacPrfKey");
        f86510b = aVarI;
        f86511c = i0.a(new a(), com.google.crypto.tink.prf.f.class, r0.class);
        f86512d = h0.a(new b(), aVarI, r0.class);
        f86513e = com.google.crypto.tink.internal.n.a(new c(), com.google.crypto.tink.prf.a.class, q0.class);
        f86514f = com.google.crypto.tink.internal.m.a(new d(), aVarI, q0.class);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.a e(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesCmacPrfKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacPrfProtoSerialization.parseKey");
        }
        try {
            com.google.crypto.tink.proto.i iVarCa = com.google.crypto.tink.proto.i.ca(serialization.g(), u0.d());
            if (iVarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (serialization.c() != null) {
                throw new GeneralSecurityException("ID requirement must be null.");
            }
            com.google.crypto.tink.prf.f fVarB = com.google.crypto.tink.prf.f.b(iVarCa.c().size());
            byte[] bArrV0 = iVarCa.c().v0();
            w1.b(access);
            return com.google.crypto.tink.prf.a.e(fVarB, x5.c.a(bArrV0, access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesCmacPrfKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.f f(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesCmacPrfKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesCmacPrfProtoSerialization.parseParameters: ")));
        }
        try {
            com.google.crypto.tink.proto.j jVarCa = com.google.crypto.tink.proto.j.ca(serialization.e().getValue(), u0.d());
            if (jVarCa.getVersion() == 0) {
                if (serialization.e().e0() == e6.RAW) {
                    return com.google.crypto.tink.prf.f.b(jVarCa.d());
                }
                throw new GeneralSecurityException("Parsing AesCmacPrfParameters failed: only RAW output prefix type is accepted");
            }
            throw new GeneralSecurityException("Parsing AesCmacPrfParameters failed: unknown Version " + jVarCa.getVersion());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesCmacPrfParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(f0.c());
    }

    public static void h(f0 registry) throws GeneralSecurityException {
        registry.o(f86511c);
        registry.n(f86512d);
        registry.m(f86513e);
        registry.l(f86514f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 i(com.google.crypto.tink.prf.a key, @tb.h w1 access) throws GeneralSecurityException {
        i.b bVarX9 = com.google.crypto.tink.proto.i.X9();
        x5.c cVarF = key.f();
        w1.b(access);
        bVarX9.s9(u.w(cVarF.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.AesCmacPrfKey", bVarX9.build().z1(), j5.c.SYMMETRIC, e6.RAW, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 j(com.google.crypto.tink.prf.f parameters) {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCmacPrfKey");
        j.b bVarX9 = com.google.crypto.tink.proto.j.X9();
        bVarX9.s9(parameters.c());
        bVarCa.x9(bVarX9.build().z1());
        bVarCa.t9(e6.RAW);
        return r0.c(bVarCa.build());
    }
}