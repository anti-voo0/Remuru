package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.q1;
import com.google.crypto.tink.r1;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.f3;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.z0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyKeyManagerImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class r<P> implements z0<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f86023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Class<P> f86024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final j5.c f86025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f3<? extends o2> f86026d;

    /* JADX INFO: compiled from: LegacyKeyManagerImpl.java */
    private static class a<P> extends r<P> implements r1<P> {
        protected a(String typeUrl, Class<P> primitiveClass, f3<? extends o2> protobufKeyParser) {
            super(typeUrl, primitiveClass, j5.c.ASYMMETRIC_PRIVATE, protobufKeyParser);
        }

        @Override // com.google.crypto.tink.r1
        public j5 i(com.google.crypto.tink.shaded.protobuf.u serializedKey) throws GeneralSecurityException {
            Object objH = f0.c().h(q0.b(this.f86023a, serializedKey, this.f86025c, e6.RAW, null), com.google.crypto.tink.u0.a());
            if (!(objH instanceof q1)) {
                throw new GeneralSecurityException("Key not private key");
            }
            q0 q0Var = (q0) f0.c().p(((q1) objH).h(), q0.class, com.google.crypto.tink.u0.a());
            j5.b bVarCa = j5.ca();
            bVarCa.v9(q0Var.f());
            bVarCa.x9(q0Var.g());
            bVarCa.t9(q0Var.d());
            return bVarCa.build();
        }
    }

    r(String typeUrl, Class<P> primitiveClass, j5.c keyMaterialType, f3<? extends o2> protobufKeyParser) {
        this.f86026d = protobufKeyParser;
        this.f86023a = typeUrl;
        this.f86024b = primitiveClass;
        this.f86025c = keyMaterialType;
    }

    public static <P> z0<P> j(String typeUrl, Class<P> primitiveClass, j5.c keyMaterialType, f3<? extends o2> protobufKeyParser) {
        return new r(typeUrl, primitiveClass, keyMaterialType, protobufKeyParser);
    }

    public static <P> r1<P> k(String typeUrl, Class<P> primitiveClass, f3<? extends o2> protobufKeyParser) {
        return new a(typeUrl, primitiveClass, protobufKeyParser);
    }

    @Override // com.google.crypto.tink.z0
    public final boolean a(String typeUrl) {
        return typeUrl.equals(this.f86023a);
    }

    @Override // com.google.crypto.tink.z0
    public final Class<P> b() {
        return this.f86024b;
    }

    @Override // com.google.crypto.tink.z0
    public final P c(o2 key) throws GeneralSecurityException {
        return f(key.z1());
    }

    @Override // com.google.crypto.tink.z0
    public final o2 d(o2 keyFormat) throws GeneralSecurityException {
        return g(keyFormat.z1());
    }

    @Override // com.google.crypto.tink.z0
    public final j5 e(com.google.crypto.tink.shaded.protobuf.u serializedKeyFormat) throws GeneralSecurityException {
        m5.b bVarCa = m5.ca();
        bVarCa.v9(this.f86023a);
        bVarCa.x9(serializedKeyFormat);
        bVarCa.t9(e6.RAW);
        q0 q0Var = (q0) f0.c().p(y.f().c(f0.c().j(r0.b(bVarCa.build())), null), q0.class, com.google.crypto.tink.u0.a());
        j5.b bVarCa2 = j5.ca();
        bVarCa2.v9(q0Var.f());
        bVarCa2.x9(q0Var.g());
        bVarCa2.t9(q0Var.d());
        return bVarCa2.build();
    }

    @Override // com.google.crypto.tink.z0
    public P f(com.google.crypto.tink.shaded.protobuf.u uVar) throws GeneralSecurityException {
        return (P) c0.c().b(f0.c().h(q0.b(this.f86023a, uVar, this.f86025c, e6.RAW, null), com.google.crypto.tink.u0.a()), this.f86024b);
    }

    @Override // com.google.crypto.tink.z0
    public final o2 g(com.google.crypto.tink.shaded.protobuf.u serializedKeyFormat) throws GeneralSecurityException {
        try {
            return this.f86026d.n(e(serializedKeyFormat).getValue(), com.google.crypto.tink.shaded.protobuf.u0.d());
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
        return this.f86023a;
    }
}