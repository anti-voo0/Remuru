package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: compiled from: PrfSet.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public abstract class h0 {
    public byte[] a(byte[] input, int outputLength) throws GeneralSecurityException {
        return b().get(Integer.valueOf(c())).a(input, outputLength);
    }

    public abstract Map<Integer, z> b() throws GeneralSecurityException;

    public abstract int c();
}