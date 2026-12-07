package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.a2;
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
import com.google.crypto.tink.keyderivation.g;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.prf.e0;
import com.google.crypto.tink.prf.g0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g6;
import com.google.crypto.tink.proto.h6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.k6;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrfBasedKeyDerivationKeyProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86355a = "type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f86356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<com.google.crypto.tink.keyderivation.g, r0> f86357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f86358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n<com.google.crypto.tink.keyderivation.f, q0> f86359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m<q0> f86360f;

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey");
        f86356b = aVarI;
        f86357c = i0.a(new f(), com.google.crypto.tink.keyderivation.g.class, r0.class);
        f86358d = h0.a(new g(), aVarI, r0.class);
        f86359e = n.a(new h(), com.google.crypto.tink.keyderivation.f.class, q0.class);
        f86360f = m.a(new i(), aVarI, q0.class);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static com.google.crypto.tink.keyderivation.f e(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to PrfBasedKeyDerivationKey.parseKey");
        }
        try {
            g6 g6VarJa = g6.ja(serialization.g(), u0.d());
            x0 x0VarH = f0.c().h(q0.b(g6VarJa.o7().r(), g6VarJa.o7().getValue(), g6VarJa.o7().h6(), e6.RAW, null), access);
            if (!(x0VarH instanceof e0)) {
                throw new GeneralSecurityException("Non-PRF key stored in the field prf_key");
            }
            e0 e0Var = (e0) x0VarH;
            r0 r0VarB = r0.b(g6VarJa.getParams().Q7());
            o1 o1VarJ = f0.c().j(r0VarB);
            g.b bVar = new g.b();
            bVar.b(o1VarJ);
            bVar.c(e0Var.e());
            com.google.crypto.tink.keyderivation.g gVarA = bVar.a();
            if (serialization.e() == r0VarB.e().e0()) {
                return com.google.crypto.tink.keyderivation.f.e(gVarA, e0Var, serialization.c());
            }
            throw new GeneralSecurityException("Output-Prefix mismatch in parameters while parsing PrfBasedKeyDerivationKey with parameters " + gVarA);
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.keyderivation.g f(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to PrfBasedKeyDerivationKeyProtoSerialization.parseParameters: ")));
        }
        try {
            h6 h6VarGa = h6.ga(serialization.e().getValue(), u0.d());
            o1 o1VarA = a2.a(h6VarGa.getParams().Q7().o0());
            o1 o1VarA2 = a2.a(h6VarGa.y6().o0());
            if (!(o1VarA2 instanceof g0)) {
                throw new GeneralSecurityException("Non-PRF parameters stored in the field prf_key_template");
            }
            if (serialization.e().e0() != h6VarGa.getParams().Q7().e0()) {
                throw new GeneralSecurityException("Output-Prefix mismatch in parameters while parsing " + h6VarGa);
            }
            g.b bVar = new g.b();
            bVar.c((g0) o1VarA2);
            bVar.b(o1VarA);
            return bVar.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing PrfBasedDeriverKeyFormat failed: ", e10);
        }
    }

    public static void g() throws GeneralSecurityException {
        h(f0.c());
    }

    public static void h(f0 registry) throws GeneralSecurityException {
        registry.o(f86357c);
        registry.n(f86358d);
        registry.m(f86359e);
        registry.l(f86360f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static q0 i(com.google.crypto.tink.keyderivation.f key, @tb.h w1 access) throws GeneralSecurityException {
        q0 q0Var = (q0) f0.c().p(key.g(), q0.class, access);
        r0 r0Var = (r0) f0.c().q(key.f().b(), r0.class);
        g6.b bVarEa = g6.ea();
        j5.b bVarCa = j5.ca();
        bVarCa.x9(q0Var.g());
        bVarCa.v9(q0Var.f());
        bVarCa.t9(q0Var.d());
        bVarEa.x9(bVarCa);
        k6.b bVarW9 = k6.W9();
        bVarW9.t9(r0Var.e());
        bVarEa.v9(bVarW9);
        return q0.b("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey", bVarEa.build().z1(), j5.c.SYMMETRIC, r0Var.e().e0(), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 j(com.google.crypto.tink.keyderivation.g parameters) throws GeneralSecurityException {
        try {
            m5 m5VarPa = m5.pa(a2.b(parameters.d()), u0.d());
            m5 m5VarPa2 = m5.pa(a2.b(parameters.b()), u0.d());
            h6.b bVarBa = h6.ba();
            bVarBa.x9(m5VarPa);
            k6.b bVarW9 = k6.W9();
            bVarW9.t9(m5VarPa2);
            bVarBa.u9(bVarW9);
            h6 h6VarBuild = bVarBa.build();
            m5.b bVarCa = m5.ca();
            bVarCa.v9("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey");
            bVarCa.x9(h6VarBuild.z1());
            bVarCa.t9(m5VarPa2.e0());
            return r0.c(bVarCa.build());
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Serializing PrfBasedKeyDerivationParameters failed: ", e10);
        }
    }
}