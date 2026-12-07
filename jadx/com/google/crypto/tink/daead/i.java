package com.google.crypto.tink.daead;

import com.google.crypto.tink.proto.m6;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: DeterministicAeadConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f85598a = "type.googleapis.com/google.crypto.tink.AesSivKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final m6 f85599b = m6.fa();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final m6 f85600c = m6.fa();

    static {
        try {
            c();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    private i() {
    }

    @y5.l(imports = {"com.google.crypto.tink.daead.DeterministicAeadConfig"}, replacement = "DeterministicAeadConfig.register()")
    @Deprecated
    public static void a() throws GeneralSecurityException {
        c();
    }

    @y5.a
    private static String b(String s10) {
        return s10;
    }

    public static void c() throws GeneralSecurityException {
        q.e();
        if (com.google.crypto.tink.config.internal.c.e()) {
            return;
        }
        g.k(true);
    }
}