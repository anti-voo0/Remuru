package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.mac.m;
import com.google.crypto.tink.mac.u;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g3;
import com.google.crypto.tink.proto.h3;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.k3;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.proto.x2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HmacProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86429a = "type.googleapis.com/google.crypto.tink.HmacKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<e6, u.d> f86431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.h<x2, u.c> f86432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i0<u, r0> f86433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h0<r0> f86434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.n<com.google.crypto.tink.mac.m, q0> f86435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.m<q0> f86436h;

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.HmacKey");
        f86430b = aVarI;
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(e6.RAW, u.d.f86482e);
        bVarA.a(e6.TINK, u.d.f86479b);
        bVarA.a(e6.LEGACY, u.d.f86481d);
        bVarA.a(e6.CRUNCHY, u.d.f86480c);
        f86431c = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(x2.SHA1, u.c.f86473b);
        bVarA2.a(x2.SHA224, u.c.f86474c);
        bVarA2.a(x2.SHA256, u.c.f86475d);
        bVarA2.a(x2.SHA384, u.c.f86476e);
        bVarA2.a(x2.SHA512, u.c.f86477f);
        f86432d = bVarA2.b();
        f86433e = i0.a(new m(), u.class, r0.class);
        f86434f = h0.a(new n(), aVarI, r0.class);
        f86435g = com.google.crypto.tink.internal.n.a(new o(), com.google.crypto.tink.mac.m.class, q0.class);
        f86436h = com.google.crypto.tink.internal.m.a(new p(), aVarI, q0.class);
    }

    private q() {
    }

    private static k3 e(u parameters) throws GeneralSecurityException {
        k3.b bVarY9 = k3.Y9();
        bVarY9.u9(parameters.c());
        bVarY9.s9((x2) f86432d.c(parameters.d()));
        return bVarY9.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.mac.m f(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            g3 g3VarHa = g3.ha(serialization.g(), u0.d());
            if (g3VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            u.b bVarB = u.b();
            bVarB.c(g3VarHa.c().size());
            bVarB.d(g3VarHa.getParams().T0());
            bVarB.b((u.c) f86432d.b(g3VarHa.getParams().G()));
            bVarB.e((u.d) f86431c.b(serialization.e()));
            u uVarA = bVarB.a();
            m.b bVarF = com.google.crypto.tink.mac.m.f();
            bVarF.e(uVarA);
            byte[] bArrV0 = g3VarHa.c().v0();
            w1.b(access);
            bVarF.d(x5.c.a(bArrV0, access));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u g(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to HmacProtoSerialization.parseParameters: ")));
        }
        try {
            h3 h3VarHa = h3.ha(serialization.e().getValue(), u0.d());
            if (h3VarHa.getVersion() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + h3VarHa.getVersion());
            }
            u.b bVarB = u.b();
            bVarB.c(h3VarHa.d());
            bVarB.d(h3VarHa.getParams().T0());
            bVarB.b((u.c) f86432d.b(h3VarHa.getParams().G()));
            bVarB.e((u.d) f86431c.b(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e10);
        }
    }

    public static void h() throws GeneralSecurityException {
        i(f0.c());
    }

    public static void i(f0 registry) throws GeneralSecurityException {
        registry.o(f86433e);
        registry.n(f86434f);
        registry.m(f86435g);
        registry.l(f86436h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 j(com.google.crypto.tink.mac.m key, @tb.h w1 access) throws GeneralSecurityException {
        g3.b bVarCa = g3.ca();
        bVarCa.w9(e(key.i()));
        x5.c cVarG = key.g();
        w1.b(access);
        bVarCa.u9(com.google.crypto.tink.shaded.protobuf.u.w(cVarG.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.HmacKey", bVarCa.build().z1(), j5.c.SYMMETRIC, (e6) f86431c.c(key.i().g()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 k(u parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.HmacKey");
        h3.b bVarCa2 = h3.ca();
        bVarCa2.w9(e(parameters));
        bVarCa2.u9(parameters.e());
        bVarCa.x9(bVarCa2.build().z1());
        bVarCa.t9((e6) f86431c.c(parameters.g()));
        return r0.c(bVarCa.build());
    }
}