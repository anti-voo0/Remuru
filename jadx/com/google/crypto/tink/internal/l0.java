package com.google.crypto.tink.internal;

import com.google.crypto.tink.shaded.protobuf.o2;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrimitiveFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l0<PrimitiveT, KeyProtoT extends o2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<PrimitiveT> f85983a;

    public l0(Class<PrimitiveT> clazz) {
        this.f85983a = clazz;
    }

    public abstract PrimitiveT a(KeyProtoT key) throws GeneralSecurityException;

    final Class<PrimitiveT> b() {
        return this.f85983a;
    }
}