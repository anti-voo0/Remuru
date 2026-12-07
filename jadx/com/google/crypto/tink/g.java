package com.google.crypto.tink;

import com.google.crypto.tink.proto.m6;
import com.google.crypto.tink.proto.o5;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private g() {
    }

    public static o5 a(String catalogueName, String primitiveName, String keyProtoName, int keyManagerVersion, boolean newKeyAllowed) {
        o5.b bVarJa = o5.ja();
        bVarJa.z9(primitiveName);
        bVarJa.B9("type.googleapis.com/google.crypto.tink." + keyProtoName);
        bVarJa.x9(keyManagerVersion);
        bVarJa.y9(newKeyAllowed);
        bVarJa.v9(catalogueName);
        return bVarJa.build();
    }

    public static void b(m6 config) throws GeneralSecurityException {
        Iterator<o5> it = config.Y7().iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public static void c(o5 entry) throws GeneralSecurityException {
        d(entry);
        if (entry.r2().equals("TinkAead") || entry.r2().equals("TinkMac") || entry.r2().equals("TinkHybridDecrypt") || entry.r2().equals("TinkHybridEncrypt") || entry.r2().equals("TinkPublicKeySign") || entry.r2().equals("TinkPublicKeyVerify") || entry.r2().equals("TinkStreamingAead") || entry.r2().equals("TinkDeterministicAead")) {
            return;
        }
        e<?> eVarC = u1.c(entry.r2());
        com.google.crypto.tink.internal.c0.c().e(eVarC.b());
        u1.s(eVarC.a(entry.r(), entry.j5(), entry.z4()), entry.Z2());
    }

    private static void d(o5 entry) throws GeneralSecurityException {
        if (entry.r().isEmpty()) {
            throw new GeneralSecurityException("Missing type_url.");
        }
        if (entry.j5().isEmpty()) {
            throw new GeneralSecurityException("Missing primitive_name.");
        }
        if (entry.r2().isEmpty()) {
            throw new GeneralSecurityException("Missing catalogue_name.");
        }
    }
}