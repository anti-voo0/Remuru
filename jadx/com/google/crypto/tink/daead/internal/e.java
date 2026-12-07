package com.google.crypto.tink.daead.internal;

import com.google.crypto.tink.aead.m1;
import com.google.crypto.tink.aead.n1;
import com.google.crypto.tink.daead.a;
import com.google.crypto.tink.daead.h;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.h0;
import com.google.crypto.tink.internal.i0;
import com.google.crypto.tink.internal.m;
import com.google.crypto.tink.internal.n;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.proto.e1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.f1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.w1;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AesSivProtoSerialization.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85601a = "type.googleapis.com/google.crypto.tink.AesSivKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x5.a f85602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i0<h, r0> f85603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0<r0> f85604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n<com.google.crypto.tink.daead.a, q0> f85605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m<q0> f85606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<h.c, e6> f85607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<e6, h.c> f85608h;

    static {
        x5.a aVarI = w0.i("type.googleapis.com/google.crypto.tink.AesSivKey");
        f85602b = aVarI;
        f85603c = i0.a(new a(), h.class, r0.class);
        f85604d = h0.a(new b(), aVarI, r0.class);
        f85605e = n.a(new c(), com.google.crypto.tink.daead.a.class, q0.class);
        f85606f = m.a(new d(), aVarI, q0.class);
        f85607g = f();
        f85608h = e();
    }

    private e() {
    }

    private static Map<e6, h.c> e() {
        EnumMap enumMap = new EnumMap(e6.class);
        enumMap.put(e6.RAW, h.c.f85596d);
        enumMap.put(e6.TINK, h.c.f85594b);
        e6 e6Var = e6.CRUNCHY;
        h.c cVar = h.c.f85595c;
        enumMap.put(e6Var, cVar);
        enumMap.put(e6.LEGACY, cVar);
        return Collections.unmodifiableMap(enumMap);
    }

    private static Map<h.c, e6> f() {
        HashMap map = new HashMap();
        map.put(h.c.f85596d, e6.RAW);
        map.put(h.c.f85594b, e6.TINK);
        map.put(h.c.f85595c, e6.CRUNCHY);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.daead.a g(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        if (!serialization.f().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            e1 e1VarCa = e1.ca(serialization.g(), u0.d());
            if (e1VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            h.b bVarB = h.b();
            bVarB.b(e1VarCa.c().size());
            bVarB.c(n(serialization.e()));
            h hVarA = bVarB.a();
            a.b bVarF = com.google.crypto.tink.daead.a.f();
            bVarF.e(hVarA);
            byte[] bArrV0 = e1VarCa.c().v0();
            w1.b(access);
            bVarF.d(x5.c.a(bArrV0, access));
            bVarF.c(serialization.c());
            return bVarF.a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h h(r0 serialization) throws GeneralSecurityException {
        if (!n1.a(serialization, "type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException(m1.a(serialization, new StringBuilder("Wrong type URL in call to AesSivParameters.parseParameters: ")));
        }
        try {
            f1 f1VarCa = f1.ca(serialization.e().getValue(), u0.d());
            if (f1VarCa.getVersion() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            h.b bVarB = h.b();
            bVarB.b(f1VarCa.d());
            bVarB.c(n(serialization.e().e0()));
            return bVarB.a();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e10);
        }
    }

    public static void i() throws GeneralSecurityException {
        j(f0.c());
    }

    public static void j(f0 registry) throws GeneralSecurityException {
        registry.o(f85603c);
        registry.n(f85604d);
        registry.m(f85605e);
        registry.l(f85606f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q0 k(com.google.crypto.tink.daead.a key, @tb.h w1 access) throws GeneralSecurityException {
        e1.b bVarX9 = e1.X9();
        x5.c cVarG = key.g();
        w1.b(access);
        bVarX9.s9(u.w(cVarG.e(access)));
        return q0.b("type.googleapis.com/google.crypto.tink.AesSivKey", bVarX9.build().z1(), j5.c.SYMMETRIC, m(key.i().d()), key.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r0 l(h parameters) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.AesSivKey");
        f1.b bVarX9 = f1.X9();
        bVarX9.s9(parameters.c());
        bVarCa.x9(bVarX9.build().z1());
        bVarCa.t9(m(parameters.d()));
        return r0.c(bVarCa.build());
    }

    private static e6 m(h.c variant) throws GeneralSecurityException {
        Map<h.c, e6> map = f85607g;
        if (map.containsKey(variant)) {
            return map.get(variant);
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + variant);
    }

    private static h.c n(e6 outputPrefixType) throws GeneralSecurityException {
        Map<e6, h.c> map = f85608h;
        if (map.containsKey(outputPrefixType)) {
            return map.get(outputPrefixType);
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}