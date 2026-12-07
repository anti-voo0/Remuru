package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.v;
import com.google.crypto.tink.s1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PublicKeySignWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class j0 implements com.google.crypto.tink.internal.p0<s1, s1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j0 f87501a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, s1> f87502b = com.google.crypto.tink.internal.k0.b(new i0(), com.google.crypto.tink.internal.s.class, s1.class);

    /* JADX INFO: compiled from: PublicKeySignWrapper.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s1 f87503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f87504b;

        public a(s1 publicKeySign, int id2) {
            this.f87503a = publicKeySign;
            this.f87504b = id2;
        }
    }

    /* JADX INFO: compiled from: PublicKeySignWrapper.java */
    private static class b implements s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f87505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v.a f87506b;

        public b(a primary, v.a logger) {
            this.f87505a = primary;
            this.f87506b = logger;
        }

        @Override // com.google.crypto.tink.s1
        public byte[] a(final byte[] data) throws GeneralSecurityException {
            try {
                byte[] bArrA = this.f87505a.f87503a.a(data);
                v.a aVar = this.f87506b;
                int i10 = this.f87505a.f87504b;
                int length = data.length;
                aVar.getClass();
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f87506b.getClass();
                throw e10;
            }
        }
    }

    j0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f87501a);
        com.google.crypto.tink.internal.c0.c().d(f87502b);
    }

    public static void e(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f87501a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<s1> a() {
        return s1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<s1> b() {
        return s1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public s1 c(final com.google.crypto.tink.internal.n0<s1> primitives) throws GeneralSecurityException {
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        return new b(new a(primitives.j(qVarG.b()), qVarG.b().getId()), !primitives.f().a() ? com.google.crypto.tink.internal.a0.c().b().a(qVarG, primitives.f(), "public_key_sign", "sign") : com.google.crypto.tink.internal.w.f86054a);
    }
}