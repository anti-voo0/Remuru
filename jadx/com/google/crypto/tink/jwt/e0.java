package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.s;
import com.google.crypto.tink.jwt.z;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o4;
import com.google.crypto.tink.proto.p4;
import com.google.crypto.tink.proto.q4;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: compiled from: JwtHmacProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86099a = "type.googleapis.com/google.crypto.tink.JwtHmacKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<z, com.google.crypto.tink.internal.r0> f86101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f86102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<s, com.google.crypto.tink.internal.q0> f86103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f86104f;

    /* JADX INFO: compiled from: JwtHmacProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86105a;

        static {
            int[] iArr = new int[o4.values().length];
            f86105a = iArr;
            try {
                iArr[o4.HS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86105a[o4.HS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86105a[o4.HS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.JwtHmacKey");
        f86100b = aVarI;
        f86101c = com.google.crypto.tink.internal.i0.a(new a0(), z.class, com.google.crypto.tink.internal.r0.class);
        f86102d = com.google.crypto.tink.internal.h0.a(new b0(), aVarI, com.google.crypto.tink.internal.r0.class);
        f86103e = com.google.crypto.tink.internal.n.a(new c0(), s.class, com.google.crypto.tink.internal.q0.class);
        f86104f = com.google.crypto.tink.internal.m.a(new d0(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private e0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s e(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.JwtHmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            p4 p4VarLa = p4.la(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (p4VarLa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            z.c cVarC = z.c();
            s.b bVarF = s.f();
            if (serialization.e().equals(e6.TINK)) {
                if (p4VarLa.Q()) {
                    throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK should not have a custom kid");
                }
                Integer numC = serialization.c();
                if (numC == null) {
                    throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK need an ID Requirement");
                }
                cVarC.d(z.d.f86302b);
                bVarF.d(numC.intValue());
            } else if (serialization.e().equals(e6.RAW)) {
                if (p4VarLa.Q()) {
                    cVarC.d(z.d.f86304d);
                    bVarF.c(p4VarLa.K().getValue());
                } else {
                    cVarC.d(z.d.f86303c);
                }
            }
            cVarC.b(l(p4VarLa.getAlgorithm()));
            cVarC.c(p4VarLa.c().size());
            byte[] bArrV0 = p4VarLa.c().v0();
            com.google.crypto.tink.w1.b(access);
            bVarF.e(x5.c.a(bArrV0, access));
            bVarF.f(cVarC.a());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!com.google.crypto.tink.aead.n1.a(serialization, "type.googleapis.com/google.crypto.tink.JwtHmacKey")) {
            throw new IllegalArgumentException(com.google.crypto.tink.aead.m1.a(serialization, new StringBuilder("Wrong type URL in call to JwtHmacProtoSerialization.parseParameters: ")));
        }
        try {
            q4 q4VarGa = q4.ga(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (q4VarGa.getVersion() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + q4VarGa.getVersion());
            }
            z.d dVar = serialization.e().e0().equals(e6.TINK) ? z.d.f86302b : null;
            if (serialization.e().e0().equals(e6.RAW)) {
                dVar = z.d.f86303c;
            }
            if (dVar == null) {
                throw new GeneralSecurityException("Invalid OutputPrefixType for JwtHmacKeyFormat");
            }
            z.c cVarC = z.c();
            cVarC.f86301c = Optional.of(l(q4VarGa.getAlgorithm()));
            cVarC.c(q4VarGa.d());
            cVarC.f86300b = Optional.of(dVar);
            return cVarC.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(com.google.crypto.tink.internal.f0.c());
    }

    public static void h(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f86101c);
        registry.n(f86102d);
        registry.m(f86103e);
        registry.l(f86104f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.q0 i(s key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        e6 e6Var;
        p4.b bVarGa = p4.ga();
        bVarGa.A9(0);
        bVarGa.v9(m(key.c().d()));
        x5.c cVarG = key.g();
        com.google.crypto.tink.w1.b(access);
        bVarGa.z9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        if (key.c().f().equals(z.d.f86304d)) {
            p4.c.a aVarV9 = p4.c.V9();
            aVarV9.r9(key.d().get());
            bVarGa.x9(aVarV9);
            e6Var = e6.RAW;
        } else {
            e6Var = null;
        }
        if (key.c().f().equals(z.d.f86303c)) {
            e6Var = e6.RAW;
        }
        if (key.c().f().equals(z.d.f86302b)) {
            e6Var = e6.TINK;
        }
        if (e6Var != null) {
            return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.JwtHmacKey", bVarGa.build().z1(), j5.c.SYMMETRIC, e6Var, key.b());
        }
        throw new GeneralSecurityException("Unknown KID Strategy in " + key.c().f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.internal.r0 j(z parameters) throws GeneralSecurityException {
        e6 e6Var = e6.TINK;
        if (parameters.f().equals(z.d.f86303c)) {
            e6Var = e6.RAW;
        }
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.JwtHmacKey");
        bVarCa.x9(k(parameters).z1());
        bVarCa.t9(e6Var);
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    private static q4 k(z parameters) throws GeneralSecurityException {
        if (parameters.f().equals(z.d.f86304d)) {
            throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy CUSTOM");
        }
        q4.b bVarBa = q4.ba();
        bVarBa.w9(0);
        bVarBa.t9(m(parameters.d()));
        bVarBa.v9(parameters.e());
        return bVarBa.build();
    }

    private static z.b l(o4 hashType) throws GeneralSecurityException {
        int i10 = a.f86105a[hashType.ordinal()];
        if (i10 == 1) {
            return z.b.f86295b;
        }
        if (i10 == 2) {
            return z.b.f86296c;
        }
        if (i10 == 3) {
            return z.b.f86297d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static o4 m(z.b hashType) throws GeneralSecurityException {
        if (z.b.f86295b.equals(hashType)) {
            return o4.HS256;
        }
        if (z.b.f86296c.equals(hashType)) {
            return o4.HS384;
        }
        if (z.b.f86297d.equals(hashType)) {
            return o4.HS512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }
}