package com.google.crypto.tink;

import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: NoSecretKeysetHandle.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class n1 {
    private n1() {
    }

    @Deprecated
    public static final f1 a(final byte[] serialized) throws GeneralSecurityException {
        try {
            q5 q5VarUa = q5.ua(serialized, com.google.crypto.tink.shaded.protobuf.u0.d());
            c(q5VarUa);
            return f1.o(q5VarUa);
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    public static final f1 b(h1 reader) throws GeneralSecurityException, IOException {
        q5 q5Var = reader.read();
        c(q5Var);
        return f1.o(q5Var);
    }

    private static void c(q5 keyset) throws GeneralSecurityException {
        for (q5.c cVar : keyset.b7()) {
            if (cVar.w7().h6() == j5.c.UNKNOWN_KEYMATERIAL || cVar.w7().h6() == j5.c.SYMMETRIC || cVar.w7().h6() == j5.c.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException("keyset contains secret key material");
            }
        }
    }
}