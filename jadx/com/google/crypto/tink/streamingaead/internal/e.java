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
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.t;
import com.google.crypto.tink.proto.u;
import com.google.crypto.tink.proto.x;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.streamingaead.h;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: AesCtrHmacStreamingProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f87689a = "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f87690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.streamingaead.h, r0> f87691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f87692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n<com.google.crypto.tink.streamingaead.a, q0> f87693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m<q0> f87694f;

    /* JADX INFO: compiled from: AesCtrHmacStreamingProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87695a;

        static {
            int[] iArr = new int[x2.values().length];
            f87695a = iArr;
            try {
                iArr[x2.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87695a[x2.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87695a[x2.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        f87690b = aVarI;
        f87691c = i0.a(new com.google.crypto.tink.streamingaead.internal.a(), com.google.crypto.tink.streamingaead.h.class, r0.class);
        f87692d = h0.a(new b(), aVarI, r0.class);
        f87693e = n.a(new c(), com.google.crypto.tink.streamingaead.a.class, q0.class);
        f87694f = m.a(new d(), aVarI, q0.class);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.streamingaead.a e(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters");
        }
        try {
            t tVarHa = t.ha(serialization.g(), u0.d());
            if (tVarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.streamingaead.h hVarL = l(tVarHa.getParams(), tVarHa.c().size());
            byte[] bArrV0 = tVarHa.c().v0();
            w1.b(access);
            return com.google.crypto.tink.streamingaead.a.e(hVarL, x5.c.a(bArrV0, access));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacStreamingKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.streamingaead.h f(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters: ")));
        }
        try {
            u uVarHa = u.ha(serialization.e().getValue(), u0.d());
            return l(uVarHa.getParams(), uVarHa.d());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesCtrHmacStreamingParameters failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(f0.c());
    }

    public static void h(f0 registry) throws GeneralSecurityException {
        registry.o(f87691c);
        registry.n(f87692d);
        registry.m(f87693e);
        registry.l(f87694f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 i(com.google.crypto.tink.streamingaead.a key, @tb.h w1 access) throws GeneralSecurityException {
        t.b bVarCa = t.ca();
        x5.c cVarF = key.f();
        w1.b(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarF.e(access)));
        bVarCa.w9(n(key.g()));
        return q0.b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", ((t) bVarCa.build()).z1(), j5.c.SYMMETRIC, e6.RAW, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 j(com.google.crypto.tink.streamingaead.h parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        u.b bVarCa2 = u.ca();
        bVarCa2.u9(parameters.h());
        bVarCa2.w9(n(parameters));
        bVarCa.x9(((u) bVarCa2.build()).z1());
        bVarCa.t9(e6.RAW);
        return r0.c((m5) bVarCa.build());
    }

    private static h.c k(x2 hashType) throws GeneralSecurityException {
        int i10 = a.f87695a[hashType.ordinal()];
        if (i10 == 1) {
            return h.c.f87675b;
        }
        if (i10 == 2) {
            return h.c.f87676c;
        }
        if (i10 == 3) {
            return h.c.f87677d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static com.google.crypto.tink.streamingaead.h l(x params, int keySize) throws GeneralSecurityException {
        h.b bVar = new h.b();
        bVar.g(keySize);
        bVar.c(params.d2());
        bVar.b(params.o1());
        bVar.d(k(params.j0()));
        bVar.e(k(params.L6().G()));
        bVar.f(Integer.valueOf(params.L6().T0()));
        return bVar.a();
    }

    private static x2 m(h.c hashType) throws GeneralSecurityException {
        if (h.c.f87675b.equals(hashType)) {
            return x2.SHA1;
        }
        if (h.c.f87676c.equals(hashType)) {
            return x2.SHA256;
        }
        if (h.c.f87677d.equals(hashType)) {
            return x2.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + hashType);
    }

    private static x n(com.google.crypto.tink.streamingaead.h parameters) throws GeneralSecurityException {
        x.b bVarGa = x.ga();
        bVarGa.v9(parameters.c());
        bVarGa.w9(parameters.d());
        bVarGa.x9(m(parameters.e()));
        k3.b bVarY9 = k3.Y9();
        bVarY9.s9(m(parameters.f()));
        bVarY9.u9(parameters.g());
        bVarGa.z9(bVarY9);
        return (x) bVarGa.build();
    }
}