package com.google.crypto.tink;

import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeyManager.java */
/* JADX INFO: loaded from: classes5.dex */
public interface z0<P> {
    @Deprecated
    default boolean a(String typeUrl) {
        throw new UnsupportedOperationException();
    }

    Class<P> b();

    @Deprecated
    default P c(o2 key) throws GeneralSecurityException {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    default o2 d(o2 keyFormat) throws GeneralSecurityException {
        throw new UnsupportedOperationException();
    }

    j5 e(com.google.crypto.tink.shaded.protobuf.u serializedKeyFormat) throws GeneralSecurityException;

    P f(com.google.crypto.tink.shaded.protobuf.u serializedKey) throws GeneralSecurityException;

    @Deprecated
    default o2 g(com.google.crypto.tink.shaded.protobuf.u serializedKeyFormat) throws GeneralSecurityException {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    default int getVersion() {
        throw new UnsupportedOperationException();
    }

    String h();
}