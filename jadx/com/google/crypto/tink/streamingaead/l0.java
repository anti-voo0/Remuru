package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.n0;
import com.google.crypto.tink.internal.p0;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.x1;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

/* JADX INFO: compiled from: StreamingAeadWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class l0 implements p0<x1, x1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l0 f87704a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.k0<com.google.crypto.tink.internal.s, x1> f87705b = com.google.crypto.tink.internal.k0.b(new k0(), com.google.crypto.tink.internal.s.class, x1.class);

    l0() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.c0.c().e(f87704a);
        com.google.crypto.tink.internal.c0.c().d(f87705b);
    }

    public static void e(m0.b primitiveRegistryBuilder) throws GeneralSecurityException {
        primitiveRegistryBuilder.e(f87704a);
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<x1> a() {
        return x1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    public Class<x1> b() {
        return x1.class;
    }

    @Override // com.google.crypto.tink.internal.p0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public x1 c(final n0<x1> primitives) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList();
        com.google.crypto.tink.internal.q qVarG = primitives.g();
        for (int i10 = 0; i10 < qVarG.size(); i10++) {
            arrayList.add(primitives.j(qVarG.a(i10)));
        }
        q.a aVarB = qVarG.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("No primary set");
        }
        x1 x1VarJ = primitives.j(aVarB);
        if (x1VarJ != null) {
            return new g0(arrayList, x1VarJ);
        }
        throw new GeneralSecurityException("No primary set");
    }
}