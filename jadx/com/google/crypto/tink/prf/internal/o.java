package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.prf.n;
import com.google.crypto.tink.prf.t;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.n3;
import com.google.crypto.tink.proto.o3;
import com.google.crypto.tink.proto.r3;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HmacPrfProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86522a = "type.googleapis.com/google.crypto.tink.HmacPrfKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<t, r0> f86524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f86525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.prf.n, q0> f86526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f86527f;

    /* JADX INFO: compiled from: HmacPrfProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86528a;

        static {
            int[] iArr = new int[x2.values().length];
            f86528a = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86528a[x2.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86528a[x2.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86528a[x2.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86528a[x2.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.HmacPrfKey");
        f86523b = aVarI;
        f86524c = i0.a(new k(), t.class, r0.class);
        f86525d = h0.a(new l(), aVarI, r0.class);
        f86526e = com.google.crypto.tink.internal.n.a(new m(), com.google.crypto.tink.prf.n.class, q0.class);
        f86527f = com.google.crypto.tink.internal.m.a(new n(), aVarI, q0.class);
    }

    private o() {
    }

    private static r3 e(t parameters) throws GeneralSecurityException {
        r3.b bVarV9 = r3.V9();
        bVarV9.r9(m(parameters.c()));
        return bVarV9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.prf.n f(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.HmacPrfKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacPrfProtoSerialization.parseKey");
        }
        try {
            n3 n3VarHa = n3.ha(serialization.g(), u0.d());
            if (n3VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (serialization.c() != null) {
                throw new GeneralSecurityException("ID requirement must be null.");
            }
            t.b bVarB = t.b();
            bVarB.c(n3VarHa.c().size());
            bVarB.b(l(n3VarHa.getParams().G()));
            t tVarA = bVarB.a();
            n.b bVarE = com.google.crypto.tink.prf.n.e();
            bVarE.c(tVarA);
            byte[] bArrV0 = n3VarHa.c().v0();
            w1.b(access);
            bVarE.b(x5.c.a(bArrV0, access));
            return bVarE.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing HmacPrfKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t g(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.HmacPrfKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to HmacPrfProtoSerialization.parseParameters: ")));
        }
        try {
            o3 o3VarHa = o3.ha(serialization.e().getValue(), u0.d());
            if (o3VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Parsing HmacPrfParameters failed: unknown Version " + o3VarHa.getVersion());
            }
            if (serialization.e().e0() != e6.RAW) {
                throw new GeneralSecurityException("Parsing HmacPrfParameters failed: only RAW output prefix type is accepted");
            }
            t.b bVarB = t.b();
            bVarB.c(o3VarHa.d());
            bVarB.b(l(o3VarHa.getParams().G()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing HmacPrfParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(f0.c());
    }

    public static void i(f0 registry) throws GeneralSecurityException {
        registry.o(f86524c);
        registry.n(f86525d);
        registry.m(f86526e);
        registry.l(f86527f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 j(com.google.crypto.tink.prf.n key, @tb.h w1 access) throws GeneralSecurityException {
        n3.b bVarCa = n3.ca();
        bVarCa.w9(e(key.g()));
        x5.c cVarF = key.f();
        w1.b(access);
        bVarCa.u9(u.w(cVarF.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.HmacPrfKey", bVarCa.build().z1(), j5.c.SYMMETRIC, e6.RAW, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 k(t parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.HmacPrfKey");
        o3.b bVarCa2 = o3.ca();
        bVarCa2.w9(e(parameters));
        bVarCa2.u9(parameters.d());
        bVarCa.x9(bVarCa2.build().z1());
        bVarCa.t9(e6.RAW);
        return r0.c(bVarCa.build());
    }

    private static t.c l(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f86528a[hashType.ordinal()];
        if (i10 == 1) {
            return t.c.f86572b;
        }
        if (i10 == 2) {
            return t.c.f86573c;
        }
        if (i10 == 3) {
            return t.c.f86574d;
        }
        if (i10 == 4) {
            return t.c.f86575e;
        }
        if (i10 == 5) {
            return t.c.f86576f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static x2 m(t.c hashType) throws GeneralSecurityException {
        if (t.c.f86572b.equals(hashType)) {
            return x2.SHA1;
        }
        if (t.c.f86573c.equals(hashType)) {
            return x2.SHA224;
        }
        if (t.c.f86574d.equals(hashType)) {
            return x2.SHA256;
        }
        if (t.c.f86575e.equals(hashType)) {
            return x2.SHA384;
        }
        if (t.c.f86576f.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }
}