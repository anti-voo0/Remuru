package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.i0;
import com.google.crypto.tink.aead.q1;
import com.google.crypto.tink.aead.r;
import com.google.crypto.tink.aead.r0;
import com.google.crypto.tink.aead.r2;
import com.google.crypto.tink.aead.y0;
import com.google.crypto.tink.aead.z;
import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.proto.a6;
import com.google.crypto.tink.proto.j5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KmsEnvelopeAeadKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f85240a = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.z0<com.google.crypto.tink.b> f85241b = com.google.crypto.tink.internal.r.j("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", com.google.crypto.tink.b.class, j5.c.SYMMETRIC, a6.na());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.a<q1> f85242c = new d1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<p1, com.google.crypto.tink.b> f85243d = com.google.crypto.tink.internal.k0.b(new e1(), p1.class, com.google.crypto.tink.b.class);

    private f1() {
    }

    public static p1 a(q1 q1Var, Integer num) {
        return p1.g(q1Var, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b c(p1 key) throws GeneralSecurityException {
        String strE = key.c().e();
        return com.google.crypto.tink.aead.internal.k0.c(c1.d(key.c().c(), com.google.crypto.tink.k1.b(strE).c(strE)), key.d());
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.b1 d(String kekUri, com.google.crypto.tink.b1 dekTemplate) {
        try {
            i iVarG = g(dekTemplate.i());
            q1.b bVar = new q1.b();
            bVar.e(kekUri);
            bVar.d(f(iVarG));
            bVar.c(iVarG);
            return com.google.crypto.tink.b1.b(bVar.a());
        } catch (GeneralSecurityException e10) {
            throw new IllegalArgumentException("Cannot create LegacyKmsEnvelopeAeadParameters for template: " + dekTemplate, e10);
        }
    }

    static String e() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    private static q1.c f(i parameters) {
        if (parameters instanceof i0) {
            return q1.c.f85464b;
        }
        if (parameters instanceof y0) {
            return q1.c.f85466d;
        }
        if (parameters instanceof r2) {
            return q1.c.f85465c;
        }
        if (parameters instanceof r) {
            return q1.c.f85467e;
        }
        if (parameters instanceof z) {
            return q1.c.f85468f;
        }
        if (parameters instanceof r0) {
            return q1.c.f85469g;
        }
        throw new IllegalArgumentException("Illegal parameters" + parameters);
    }

    private static i g(com.google.crypto.tink.o1 parameters) throws GeneralSecurityException {
        if (parameters instanceof i0) {
            return j((i0) parameters);
        }
        if (parameters instanceof y0) {
            return y0.c(y0.a.f85554d);
        }
        if (parameters instanceof r2) {
            return r2.c(r2.a.f85513d);
        }
        if (parameters instanceof r) {
            return h((r) parameters);
        }
        if (parameters instanceof z) {
            return i((z) parameters);
        }
        if (parameters instanceof r0) {
            return k((r0) parameters);
        }
        throw new IllegalArgumentException("Illegal parameters" + parameters);
    }

    private static i h(r parameters) throws GeneralSecurityException {
        r.b bVarB = r.b();
        bVarB.b(parameters.c());
        bVarB.d(parameters.f());
        bVarB.f(parameters.h());
        bVarB.e(parameters.g());
        bVarB.c(parameters.e());
        bVarB.g(r.d.f85500d);
        return bVarB.a();
    }

    private static i i(z parameters) throws GeneralSecurityException {
        z.b bVarB = z.b();
        bVarB.b(parameters.c());
        bVarB.c(parameters.d());
        bVarB.d(parameters.e());
        bVarB.e(z.c.f85566d);
        return bVarB.a();
    }

    private static i j(i0 parameters) throws GeneralSecurityException {
        i0.b bVarB = i0.b();
        bVarB.b(parameters.c());
        bVarB.c(parameters.d());
        bVarB.d(parameters.e());
        bVarB.e(i0.c.f85291d);
        return bVarB.a();
    }

    private static i k(r0 parameters) throws GeneralSecurityException {
        r0.b bVarB = r0.b();
        bVarB.b(parameters.c());
        bVarB.c(r0.c.f85508d);
        return bVarB.a();
    }

    private static i l() {
        return y0.c(y0.a.f85554d);
    }

    private static i m() {
        return r2.c(r2.a.f85513d);
    }

    @com.google.crypto.tink.a
    private static p1 n(q1 parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        return p1.g(parameters, idRequirement);
    }

    public static void o(boolean newKeyAllowed) throws GeneralSecurityException {
        if (!c.b.ALGORITHM_NOT_FIPS.a()) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        v1.h();
        com.google.crypto.tink.internal.y.f().b(f85242c, q1.class);
        com.google.crypto.tink.internal.c0.c().d(f85243d);
        com.google.crypto.tink.internal.l.d().h(f85241b, newKeyAllowed);
    }
}