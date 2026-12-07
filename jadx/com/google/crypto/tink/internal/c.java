package com.google.crypto.tink.internal;

import java.lang.reflect.InvocationTargetException;
import java.security.Provider;
import java.security.Security;

/* JADX INFO: compiled from: ConscryptUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f85896a = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    private c() {
    }

    public static final boolean a(Provider provider) {
        String name = provider.getName();
        return name.equals("GmsCore_OpenSSL") || name.equals("AndroidOpenSSL") || name.equals("Conscrypt");
    }

    @tb.h
    public static Provider b() {
        for (String str : f85896a) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    @tb.h
    public static Provider c() {
        try {
            return (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}