package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.f1;
import com.google.crypto.tink.internal.c0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: KeysetDeriverWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements p0<com.google.crypto.tink.keyderivation.internal.a, com.google.crypto.tink.keyderivation.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f86347a = new b();

    /* JADX INFO: renamed from: com.google.crypto.tink.keyderivation.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KeysetDeriverWrapper.java */
    private static class C0912b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.crypto.tink.keyderivation.internal.a f86348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f86349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f86350c;

        C0912b(com.google.crypto.tink.keyderivation.internal.a deriver, int id2, boolean isPrimary) {
            this.f86348a = deriver;
            this.f86349b = id2;
            this.f86350c = isPrimary;
        }
    }

    /* JADX INFO: compiled from: KeysetDeriverWrapper.java */
    @y5.j
    private static class c implements com.google.crypto.tink.keyderivation.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0912b> f86351a;

        private static f1.b.a b(byte[] salt, C0912b deriverWithId) throws GeneralSecurityException {
            com.google.crypto.tink.keyderivation.internal.a aVar = deriverWithId.f86348a;
            if (aVar == null) {
                throw new GeneralSecurityException("Primitive set has non-full primitives -- this is probably a bug");
            }
            f1.b.a aVarG = f1.G(aVar.a(salt));
            aVarG.m(deriverWithId.f86349b);
            if (deriverWithId.f86350c) {
                aVarG.k();
            }
            return aVarG;
        }

        @Override // com.google.crypto.tink.keyderivation.d
        public f1 a(byte[] salt) throws GeneralSecurityException {
            f1.b bVar = new f1.b();
            Iterator<C0912b> it = this.f86351a.iterator();
            while (it.hasNext()) {
                bVar.c(b(salt, it.next()));
            }
            return bVar.d();
        }

        private c(List<C0912b> derivers) {
            this.f86351a = derivers;
        }
    }

    b() {
    }

    public static void d() throws GeneralSecurityException {
        c0.c().e(f86347a);
    }

    private static void e(q keysetHandle) throws GeneralSecurityException {
        if (keysetHandle.b() == null) {
            throw new GeneralSecurityException("Primitive set has no primary.");
        }
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<com.google.crypto.tink.keyderivation.internal.a> a() {
        return com.google.crypto.tink.keyderivation.internal.a.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<com.google.crypto.tink.keyderivation.d> b() {
        return com.google.crypto.tink.keyderivation.d.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public com.google.crypto.tink.keyderivation.d c(final n0<com.google.crypto.tink.keyderivation.internal.a> primitiveSet) throws GeneralSecurityException {
        e(primitiveSet.g());
        q qVarG = primitiveSet.g();
        ArrayList arrayList = new ArrayList(qVarG.size());
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA = qVarG.a(i10);
            arrayList.add(new C0912b((com.google.crypto.tink.keyderivation.internal.a) primitiveSet.j(aVarA), aVarA.getId(), aVarA.a()));
        }
        return new c(arrayList);
    }
}