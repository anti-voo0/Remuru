package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.prf.g;
import com.google.crypto.tink.prf.m;
import com.google.crypto.tink.proto.a3;
import com.google.crypto.tink.proto.d3;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.proto.z2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HkdfPrfProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86515a = "type.googleapis.com/google.crypto.tink.HkdfPrfKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.prf.m, r0> f86517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f86518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.prf.g, q0> f86519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f86520f;

    /* JADX INFO: compiled from: HkdfPrfProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86521a;

        static {
            int[] iArr = new int[x2.values().length];
            f86521a = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86521a[x2.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86521a[x2.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86521a[x2.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86521a[x2.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.HkdfPrfKey");
        f86516b = aVarI;
        f86517c = i0.a(new f(), com.google.crypto.tink.prf.m.class, r0.class);
        f86518d = h0.a(new g(), aVarI, r0.class);
        f86519e = com.google.crypto.tink.internal.n.a(new h(), com.google.crypto.tink.prf.g.class, q0.class);
        f86520f = com.google.crypto.tink.internal.m.a(new i(), aVarI, q0.class);
    }

    private j() {
    }

    private static d3 e(com.google.crypto.tink.prf.m parameters) throws GeneralSecurityException {
        d3.b bVarY9 = d3.Y9();
        bVarY9.s9(m(parameters.c()));
        if (parameters.e() != null && parameters.e().c() > 0) {
            bVarY9.u9(u.w(parameters.e().d()));
        }
        return bVarY9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.g f(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.HkdfPrfKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HkdfPrfProtoSerialization.parseKey");
        }
        try {
            z2 z2VarHa = z2.ha(serialization.g(), u0.d());
            if (z2VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (serialization.c() != null) {
                throw new GeneralSecurityException("ID requirement must be null.");
            }
            m.b bVarB = com.google.crypto.tink.prf.m.b();
            bVarB.c(z2VarHa.c().size());
            bVarB.b(l(z2VarHa.getParams().G()));
            bVarB.d(x5.a.a(z2VarHa.getParams().t5().v0()));
            com.google.crypto.tink.prf.m mVarA = bVarB.a();
            g.b bVarE = com.google.crypto.tink.prf.g.e();
            bVarE.c(mVarA);
            byte[] bArrV0 = z2VarHa.c().v0();
            w1.b(access);
            bVarE.b(x5.c.a(bArrV0, access));
            return bVarE.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HkdfPrfKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.m g(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.HkdfPrfKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to HkdfPrfProtoSerialization.parseParameters: ")));
        }
        try {
            a3 a3VarHa = a3.ha(serialization.e().getValue(), u0.d());
            if (a3VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Parsing HkdfPrfParameters failed: unknown Version " + a3VarHa.getVersion());
            }
            if (serialization.e().e0() != e6.RAW) {
                throw new GeneralSecurityException("Parsing HkdfPrfParameters failed: only RAW output prefix type is accepted");
            }
            m.b bVarB = com.google.crypto.tink.prf.m.b();
            bVarB.c(a3VarHa.d());
            bVarB.b(l(a3VarHa.getParams().G()));
            bVarB.d(x5.a.a(a3VarHa.getParams().t5().v0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing HkdfPrfParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(f0.c());
    }

    public static void i(f0 registry) throws GeneralSecurityException {
        registry.o(f86517c);
        registry.n(f86518d);
        registry.m(f86519e);
        registry.l(f86520f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 j(com.google.crypto.tink.prf.g key, @tb.h w1 access) throws GeneralSecurityException {
        z2.b bVarCa = z2.ca();
        bVarCa.w9(e(key.g()));
        x5.c cVarF = key.f();
        w1.b(access);
        bVarCa.u9(u.w(cVarF.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.HkdfPrfKey", bVarCa.build().z1(), j5.c.SYMMETRIC, e6.RAW, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 k(com.google.crypto.tink.prf.m parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.HkdfPrfKey");
        a3.b bVarCa2 = a3.ca();
        bVarCa2.w9(e(parameters));
        bVarCa2.u9(parameters.d());
        bVarCa.x9(bVarCa2.build().z1());
        bVarCa.t9(e6.RAW);
        return r0.c(bVarCa.build());
    }

    private static m.c l(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f86521a[hashType.ordinal()];
        if (i10 == 1) {
            return m.c.f86552b;
        }
        if (i10 == 2) {
            return m.c.f86553c;
        }
        if (i10 == 3) {
            return m.c.f86554d;
        }
        if (i10 == 4) {
            return m.c.f86555e;
        }
        if (i10 == 5) {
            return m.c.f86556f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static x2 m(m.c hashType) throws GeneralSecurityException {
        if (m.c.f86552b.equals(hashType)) {
            return x2.SHA1;
        }
        if (m.c.f86553c.equals(hashType)) {
            return x2.SHA224;
        }
        if (m.c.f86554d.equals(hashType)) {
            return x2.SHA256;
        }
        if (m.c.f86555e.equals(hashType)) {
            return x2.SHA384;
        }
        if (m.c.f86556f.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }
}