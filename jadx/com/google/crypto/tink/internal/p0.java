package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrimitiveWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public interface p0<B, P> {
    Class<B> a();

    Class<P> b();

    P c(n0<B> primitiveSet) throws GeneralSecurityException;
}