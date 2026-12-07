package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.m;
import com.google.crypto.tink.internal.n;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.o0;
import com.google.crypto.tink.proto.p0;
import com.google.crypto.tink.proto.s0;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.streamingaead.q;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesGcmHkdfStreamingProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87696a = "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<q, r0> f87698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f87699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n<com.google.crypto.tink.streamingaead.i, q0> f87700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m<q0> f87701f;

    /* JADX INFO: compiled from: AesGcmHkdfStreamingProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87702a;

        static {
            int[] iArr = new int[x2.values().length];
            f87702a = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87702a[x2.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87702a[x2.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        f87697b = aVarI;
        f87698c = i0.a(new f(), q.class, r0.class);
        f87699d = h0.a(new g(), aVarI, r0.class);
        f87700e = n.a(new h(), com.google.crypto.tink.streamingaead.i.class, q0.class);
        f87701f = m.a(new i(), aVarI, q0.class);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.streamingaead.i e(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters");
        }
        try {
            o0 o0VarHa = o0.ha(serialization.g(), u0.d());
            if (o0VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            q qVarL = l(o0VarHa.getParams(), o0VarHa.c().size());
            byte[] bArrV0 = o0VarHa.c().v0();
            w1.b(access);
            return com.google.crypto.tink.streamingaead.i.e(qVarL, x5.c.a(bArrV0, access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmHkdfStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q f(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters: ")));
        }
        try {
            p0 p0VarHa = p0.ha(serialization.e().getValue(), u0.d());
            if (p0VarHa.getVersion() == 0) {
                return l(p0VarHa.getParams(), p0VarHa.d());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesGcmHkdfStreamingParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(f0.c());
    }

    public static void h(f0 registry) throws GeneralSecurityException {
        registry.o(f87698c);
        registry.n(f87699d);
        registry.m(f87700e);
        registry.l(f87701f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 i(com.google.crypto.tink.streamingaead.i key, @tb.h w1 access) throws GeneralSecurityException {
        o0.b bVarCa = o0.ca();
        x5.c cVarF = key.f();
        w1.b(access);
        bVarCa.u9(u.w(cVarF.e(access)));
        bVarCa.w9(n(key.g()));
        return q0.b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", ((o0) bVarCa.build()).z1(), j5.c.SYMMETRIC, e6.RAW, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 j(q parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        p0.b bVarCa2 = p0.ca();
        bVarCa2.u9(parameters.f());
        bVarCa2.w9(n(parameters));
        bVarCa.x9(((p0) bVarCa2.build()).z1());
        bVarCa.t9(e6.RAW);
        return r0.c((m5) bVarCa.build());
    }

    private static q.c k(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f87702a[hashType.ordinal()];
        if (i10 == 1) {
            return q.c.f87718b;
        }
        if (i10 == 2) {
            return q.c.f87719c;
        }
        if (i10 == 3) {
            return q.c.f87720d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static q l(s0 params, int keySize) throws GeneralSecurityException {
        q.b bVar = new q.b();
        bVar.e(keySize);
        bVar.c(params.d2());
        bVar.b(params.o1());
        bVar.d(k(params.j0()));
        return bVar.a();
    }

    private static x2 m(q.c hashType) throws GeneralSecurityException {
        if (q.c.f87718b.equals(hashType)) {
            return x2.SHA1;
        }
        if (q.c.f87719c.equals(hashType)) {
            return x2.SHA256;
        }
        if (q.c.f87720d.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }

    private static s0 n(q parameters) throws GeneralSecurityException {
        s0.b bVarBa = s0.ba();
        bVarBa.t9(parameters.c());
        bVarBa.u9(parameters.d());
        bVarBa.v9(m(parameters.e()));
        return (s0) bVarBa.build();
    }
}