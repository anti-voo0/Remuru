package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: Catalogue.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface e<P> {
    z0<P> a(String typeUrl, String primitiveName, int minVersion) throws GeneralSecurityException;

    com.google.crypto.tink.internal.p0<?, P> b() throws GeneralSecurityException;
}