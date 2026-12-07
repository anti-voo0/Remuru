package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<SecureRandom> f86035a = new a();

    /* JADX INFO: compiled from: Random.java */
    class a extends ThreadLocal<SecureRandom> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return s0.c();
        }
    }

    private s0() {
    }

    private static SecureRandom b() {
        Provider providerB = c.b();
        if (providerB != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerB);
            } catch (GeneralSecurityException unused) {
            }
        }
        Provider providerC = c.c();
        if (providerC != null) {
            try {
                return SecureRandom.getInstance("SHA1PRNG", providerC);
            } catch (GeneralSecurityException unused2) {
            }
        }
        return new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom c() {
        SecureRandom secureRandomB = b();
        secureRandomB.nextLong();
        return secureRandomB;
    }

    public static byte[] d(int size) {
        byte[] bArr = new byte[size];
        f86035a.get().nextBytes(bArr);
        return bArr;
    }

    public static final int e() {
        return f86035a.get().nextInt();
    }

    public static final int f(int max) {
        return f86035a.get().nextInt(max);
    }

    public static final void g() throws GeneralSecurityException {
        ThreadLocal<SecureRandom> threadLocal = f86035a;
        if (c.a(threadLocal.get().getProvider())) {
            return;
        }
        throw new GeneralSecurityException("Requires GmsCore_OpenSSL, AndroidOpenSSL or Conscrypt to generate randomness, but got " + threadLocal.get().getProvider().getName());
    }
}