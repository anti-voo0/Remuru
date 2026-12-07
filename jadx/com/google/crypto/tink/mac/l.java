package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.x0;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ChunkedMacWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class l implements p0<i, i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f86448a = new l();

    /* JADX INFO: compiled from: ChunkedMacWrapper.java */
    @y5.j
    private static class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.internal.j0<i> f86449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f86450b;

        @Override // com.google.crypto.tink.mac.i
        public k a(final byte[] tag) throws GeneralSecurityException {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f86449a.a(tag).iterator();
            while (it.hasNext()) {
                arrayList.add(((i) it.next()).a(tag));
            }
            return new c(arrayList);
        }

        @Override // com.google.crypto.tink.mac.i
        public j b() throws GeneralSecurityException {
            return this.f86450b.b();
        }

        private b(com.google.crypto.tink.internal.j0<i> allChunkedMacs, i primaryChunkedMac) {
            this.f86449a = allChunkedMacs;
            this.f86450b = primaryChunkedMac;
        }
    }

    /* JADX INFO: compiled from: ChunkedMacWrapper.java */
    private static class c implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k> f86451a;

        @Override // com.google.crypto.tink.mac.k
        public void a() throws GeneralSecurityException {
            GeneralSecurityException generalSecurityException = new GeneralSecurityException("MAC verification failed for all suitable keys in keyset");
            Iterator<k> it = this.f86451a.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a();
                    return;
                } catch (GeneralSecurityException e10) {
                    generalSecurityException.addSuppressed(e10);
                }
            }
            throw generalSecurityException;
        }

        @Override // com.google.crypto.tink.mac.k
        public void update(ByteBuffer data) throws GeneralSecurityException {
            ByteBuffer byteBufferDuplicate = data.duplicate();
            byteBufferDuplicate.mark();
            for (k kVar : this.f86451a) {
                byteBufferDuplicate.reset();
                kVar.update(byteBufferDuplicate);
            }
            data.position(data.limit());
        }

        private c(List<k> verificationEntries) {
            this.f86451a = verificationEntries;
        }
    }

    private l() {
    }

    private static x5.a d(x0 key) throws GeneralSecurityException {
        if (key instanceof a0) {
            return ((a0) key).d();
        }
        if (key instanceof com.google.crypto.tink.internal.s) {
            return ((com.google.crypto.tink.internal.s) key).e();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + key.getClass().getName() + " with parameters " + key.e());
    }

    static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f86448a);
    }

    public static void f(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f86448a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<i> a() {
        return i.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<i> b() {
        return i.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public i c(final n0<i> primitives) throws GeneralSecurityException {
        if (primitives == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        q.a aVarB = qVarG.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        j0.b bVar = new j0.b();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            q.a aVarA = qVarG.a(i10);
            bVar.b(d(aVarA.getKey()), (i) primitives.j(aVarA));
        }
        return new b(bVar.a(), (i) primitives.j(aVarB));
    }
}