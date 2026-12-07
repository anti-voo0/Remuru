package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.internal.c0;
import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.k0;
import com.google.crypto.tink.internal.l;
import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.r0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.prf.e0;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.g6;
import com.google.crypto.tink.proto.h6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.x0;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PrfBasedDeriverKeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements z0<Void> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86354c = "type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0<com.google.crypto.tink.keyderivation.f, a> f86352a = k0.b(new c(), com.google.crypto.tink.keyderivation.f.class, a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y.a<com.google.crypto.tink.keyderivation.g> f86353b = new d();

    e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.google.crypto.tink.a
    public static final com.google.crypto.tink.keyderivation.f k(com.google.crypto.tink.keyderivation.g parameters, @tb.h Integer idRequirement) throws GeneralSecurityException {
        x0 x0VarC = y.f().c(parameters.d(), null);
        if (x0VarC instanceof e0) {
            return com.google.crypto.tink.keyderivation.f.e(parameters, (e0) x0VarC, idRequirement);
        }
        throw new GeneralSecurityException("Failed to create PrfKey from parameters" + parameters.d() + ", instead got " + x0VarC.getClass());
    }

    private static e6 l(u serializedKeyFormat) throws GeneralSecurityException {
        try {
            return h6.ga(serializedKeyFormat, u0.d()).getParams().Q7().e0();
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException("Unexpectedly failed to parse key format", e10);
        }
    }

    public static void o(boolean newKeyAllowed) throws GeneralSecurityException {
        l.d().h(new e(), newKeyAllowed);
        y.f().b(f86353b, com.google.crypto.tink.keyderivation.g.class);
        c0.c().d(f86352a);
        j.g();
    }

    @Override // com.google.crypto.tink.z0
    public final boolean a(String typeUrl) {
        return typeUrl.equals("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey");
    }

    @Override // com.google.crypto.tink.z0
    public final Class<Void> b() {
        return Void.class;
    }

    @Override // com.google.crypto.tink.z0
    public /* bridge */ /* synthetic */ Void c(o2 key) throws GeneralSecurityException {
        n(key);
        throw null;
    }

    @Override // com.google.crypto.tink.z0
    public final o2 d(o2 keyFormat) throws GeneralSecurityException {
        return g(keyFormat.z1());
    }

    @Override // com.google.crypto.tink.z0
    public final j5 e(u serializedKeyFormat) throws GeneralSecurityException {
        e6 e6VarL = l(serializedKeyFormat);
        m5.b bVarCa = m5.ca();
        bVarCa.v9("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey");
        bVarCa.x9(serializedKeyFormat);
        bVarCa.t9(e6VarL);
        q0 q0Var = (q0) f0.c().p(y.f().c(f0.c().j(r0.b(bVarCa.build())), !e6VarL.equals(e6.RAW) ? Integer.valueOf(w.f117685j2) : null), q0.class, com.google.crypto.tink.u0.a());
        j5.b bVarCa2 = j5.ca();
        bVarCa2.v9(q0Var.f());
        bVarCa2.x9(q0Var.g());
        bVarCa2.t9(q0Var.d());
        return bVarCa2.build();
    }

    @Override // com.google.crypto.tink.z0
    public /* bridge */ /* synthetic */ Void f(u serializedKey) throws GeneralSecurityException {
        m(serializedKey);
        throw null;
    }

    @Override // com.google.crypto.tink.z0
    public final o2 g(u serializedKeyFormat) throws GeneralSecurityException {
        try {
            return g6.ja(e(serializedKeyFormat).getValue(), u0.d());
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Unexpectedly failed to parse key");
        }
    }

    @Override // com.google.crypto.tink.z0
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.z0
    public final String h() {
        return "type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey";
    }

    public Void m(u serializedKey) throws GeneralSecurityException {
        throw new GeneralSecurityException("Cannot use the KeyManager to get a primitive for KeyDerivation");
    }

    public final Void n(o2 key) throws GeneralSecurityException {
        throw new GeneralSecurityException("Cannot use the KeyManager to get a primitive for KeyDerivation");
    }
}