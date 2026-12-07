package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.q1;
import com.google.crypto.tink.proto.a6;
import com.google.crypto.tink.proto.b6;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85537a = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i0<q1, com.google.crypto.tink.internal.r0> f85539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h0<com.google.crypto.tink.internal.r0> f85540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<p1, com.google.crypto.tink.internal.q0> f85541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<com.google.crypto.tink.internal.q0> f85542f;

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadProtoSerialization.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85543a;

        static {
            int[] iArr = new int[e6.values().length];
            f85543a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85543a[e6.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        x5.a aVarI = com.google.crypto.tink.internal.w0.i("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        f85538b = aVarI;
        f85539c = com.google.crypto.tink.internal.i0.a(new r1(), q1.class, com.google.crypto.tink.internal.r0.class);
        f85540d = com.google.crypto.tink.internal.h0.a(new s1(), aVarI, com.google.crypto.tink.internal.r0.class);
        f85541e = com.google.crypto.tink.internal.n.a(new t1(), p1.class, com.google.crypto.tink.internal.q0.class);
        f85542f = com.google.crypto.tink.internal.m.a(new u1(), aVarI, com.google.crypto.tink.internal.q0.class);
    }

    private v1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static p1 e(com.google.crypto.tink.internal.q0 serialization, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            a6 a6VarEa = a6.ea(serialization.g(), com.google.crypto.tink.shaded.protobuf.u0.d());
            if (a6VarEa.getVersion() == 0) {
                return p1.g(g(a6VarEa.getParams(), serialization.e()), serialization.c());
            }
            throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + a6VarEa);
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static q1 f(com.google.crypto.tink.internal.r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ")));
        }
        try {
            return g(b6.fa(serialization.e().getValue(), com.google.crypto.tink.shaded.protobuf.u0.d()), serialization.e().e0());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    @com.google.crypto.tink.a
    private static q1 g(b6 format, e6 outputPrefixType) throws GeneralSecurityException {
        q1.c cVar;
        m5.b bVarCa = m5.ca();
        bVarCa.v9(format.w6().r());
        bVarCa.x9(format.w6().getValue());
        bVarCa.t9(e6.RAW);
        com.google.crypto.tink.o1 o1VarA = com.google.crypto.tink.a2.a(bVarCa.build().o0());
        if (o1VarA instanceof i0) {
            cVar = q1.c.f85464b;
        } else if (o1VarA instanceof y0) {
            cVar = q1.c.f85466d;
        } else if (o1VarA instanceof r2) {
            cVar = q1.c.f85465c;
        } else if (o1VarA instanceof r) {
            cVar = q1.c.f85467e;
        } else if (o1VarA instanceof z) {
            cVar = q1.c.f85468f;
        } else {
            if (!(o1VarA instanceof r0)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing " + o1VarA);
            }
            cVar = q1.c.f85469g;
        }
        q1.b bVar = new q1.b();
        bVar.f(n(outputPrefixType));
        bVar.e(format.S5());
        bVar.c((i) o1VarA);
        bVar.d(cVar);
        return bVar.a();
    }

    public static void h() throws GeneralSecurityException {
        i(com.google.crypto.tink.internal.f0.c());
    }

    public static void i(com.google.crypto.tink.internal.f0 registry) throws GeneralSecurityException {
        registry.o(f85539c);
        registry.n(f85540d);
        registry.m(f85541e);
        registry.l(f85542f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static com.google.crypto.tink.internal.q0 j(p1 key, @tb.h com.google.crypto.tink.w1 access) throws GeneralSecurityException {
        a6.b bVarZ9 = a6.Z9();
        bVarZ9.u9(l(key.c()));
        return com.google.crypto.tink.internal.q0.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", bVarZ9.build().z1(), j5.c.REMOTE, m(key.c().f()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static com.google.crypto.tink.internal.r0 k(q1 parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        bVarCa.x9(l(parameters).z1());
        bVarCa.t9(m(parameters.f()));
        return com.google.crypto.tink.internal.r0.c(bVarCa.build());
    }

    @com.google.crypto.tink.a
    private static b6 l(q1 parameters) throws GeneralSecurityException {
        try {
            m5 m5VarPa = m5.pa(com.google.crypto.tink.a2.b(parameters.c()), com.google.crypto.tink.shaded.protobuf.u0.d());
            b6.b bVarAa = b6.aa();
            bVarAa.v9(parameters.e());
            bVarAa.u9(m5VarPa);
            return bVarAa.build();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    private static e6 m(q1.d variant) throws GeneralSecurityException {
        if (q1.d.f85471b.equals(variant)) {
            return e6.TINK;
        }
        if (q1.d.f85472c.equals(variant)) {
            return e6.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static q1.d n(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f85543a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return q1.d.f85471b;
        }
        if (i10 == 2) {
            return q1.d.f85472c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}