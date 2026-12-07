package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: SecretKeyAccess.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.b
@y5.j
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w1 f88061a = new w1();

    private w1() {
    }

    static w1 a() {
        return f88061a;
    }

    @y5.a
    public static w1 b(@tb.h w1 access) throws GeneralSecurityException {
        if (access != null) {
            return access;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}