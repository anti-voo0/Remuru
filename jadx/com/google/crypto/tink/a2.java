package com.google.crypto.tink;

import com.google.crypto.tink.proto.m5;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: TinkProtoParametersFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 {
    private a2() {
    }

    public static o1 a(byte[] serializedParameters) throws GeneralSecurityException {
        try {
            return com.google.crypto.tink.internal.f0.c().k(com.google.crypto.tink.internal.r0.b(m5.pa(serializedParameters, com.google.crypto.tink.shaded.protobuf.u0.d())));
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    public static byte[] b(o1 parameters) throws GeneralSecurityException {
        return parameters instanceof com.google.crypto.tink.internal.t ? ((com.google.crypto.tink.internal.t) parameters).b().e().o0() : ((com.google.crypto.tink.internal.r0) com.google.crypto.tink.internal.f0.c().q(parameters, com.google.crypto.tink.internal.r0.class)).e().o0();
    }
}