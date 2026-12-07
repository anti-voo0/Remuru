package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.prf.l;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeyDerivationConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private a() {
    }

    public static void a() throws GeneralSecurityException {
        com.google.crypto.tink.keyderivation.internal.b.d();
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        l.k(true);
        com.google.crypto.tink.keyderivation.internal.e.o(true);
    }
}