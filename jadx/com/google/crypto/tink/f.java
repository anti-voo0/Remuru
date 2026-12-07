package com.google.crypto.tink;

import com.google.crypto.tink.internal.u;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: compiled from: CleartextKeysetHandle.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private f() {
    }

    @Deprecated
    public static f1 a(q5 keyset) throws GeneralSecurityException {
        return f1.o(keyset);
    }

    @Deprecated
    public static q5 b(f1 keysetHandle) {
        return keysetHandle.y();
    }

    @Deprecated
    public static final f1 c(final byte[] serialized) throws GeneralSecurityException {
        try {
            return f1.o(q5.ua(serialized, com.google.crypto.tink.shaded.protobuf.u0.d()));
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    public static f1 d(h1 reader) throws GeneralSecurityException, IOException {
        return f1.o(reader.read());
    }

    @Deprecated
    public static f1 e(h1 reader, Map<String, String> monitoringAnnotations) throws GeneralSecurityException, IOException {
        q5 q5Var = reader.read();
        u.b bVarB = com.google.crypto.tink.internal.u.b();
        bVarB.b(monitoringAnnotations);
        return f1.p(q5Var, bVarB.c());
    }

    public static void f(f1 handle, i1 keysetWriter) throws IOException {
        keysetWriter.a(handle.y());
    }
}