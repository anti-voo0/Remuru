package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrfConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f86493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f86494b;

    static {
        l.g();
        f86493a = "type.googleapis.com/google.crypto.tink.HkdfPrfKey";
        s.e();
        f86494b = "type.googleapis.com/google.crypto.tink.HmacPrfKey";
    }

    private a0() {
    }

    public static void a() throws GeneralSecurityException {
        j0.d();
        s.j(true);
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        e.i(true);
        l.k(true);
    }
}