package com.google.crypto.tink.subtle;

import com.google.crypto.tink.subtle.v;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u<T_WRAPPER extends v<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u<v.a, Cipher> f88025b = new u<>(new v.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u<v.e, Mac> f88026c = new u<>(new v.e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u<v.g, Signature> f88027d = new u<>(new v.g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u<v.f, MessageDigest> f88028e = new u<>(new v.f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u<v.b, KeyAgreement> f88029f = new u<>(new v.b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u<v.d, KeyPairGenerator> f88030g = new u<>(new v.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u<v.c, KeyFactory> f88031h = new u<>(new v.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<JcePrimitiveT> f88032a;

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class b<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<JcePrimitiveT> f88033a;

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT a(String algorithm, List<Provider> preferredProviders) throws GeneralSecurityException {
            return b(algorithm);
        }

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT b(String algorithm) throws GeneralSecurityException {
            ArrayList arrayList = (ArrayList) u.c("GmsCore_OpenSSL", "AndroidOpenSSL");
            int size = arrayList.size();
            int i10 = 0;
            Exception exc = null;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                try {
                    return this.f88033a.a(algorithm, (Provider) obj);
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f88033a.a(algorithm, null);
        }

        private b(v<JcePrimitiveT> jceFactory) {
            this.f88033a = jceFactory;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class c<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<JcePrimitiveT> f88034a;

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT a(String algorithm, List<Provider> preferredProviders) throws GeneralSecurityException {
            Iterator<Provider> it = preferredProviders.iterator();
            while (it.hasNext()) {
                try {
                    return this.f88034a.a(algorithm, it.next());
                } catch (Exception unused) {
                }
            }
            return b(algorithm);
        }

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT b(String algorithm) throws GeneralSecurityException {
            return this.f88034a.a(algorithm, null);
        }

        private c(v<JcePrimitiveT> jceFactory) {
            this.f88034a = jceFactory;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private static class d<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<JcePrimitiveT> f88035a;

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT a(String algorithm, List<Provider> preferredProviders) throws GeneralSecurityException {
            return b(algorithm);
        }

        @Override // com.google.crypto.tink.subtle.u.e
        public JcePrimitiveT b(String algorithm) throws GeneralSecurityException {
            ArrayList arrayList = (ArrayList) u.c("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt");
            int size = arrayList.size();
            Exception exc = null;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                try {
                    return this.f88035a.a(algorithm, (Provider) obj);
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private d(v<JcePrimitiveT> jceFactory) {
            this.f88035a = jceFactory;
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    private interface e<JcePrimitiveT> {
        JcePrimitiveT a(String algorithm, List<Provider> preferredProviders) throws GeneralSecurityException;

        JcePrimitiveT b(String algorithm) throws GeneralSecurityException;
    }

    public u(T_WRAPPER instanceBuilder) {
        if (com.google.crypto.tink.config.internal.c.e()) {
            this.f88032a = new d(instanceBuilder);
        } else if (u0.d()) {
            this.f88032a = new b(instanceBuilder);
        } else {
            this.f88032a = new c(instanceBuilder);
        }
    }

    public static List<Provider> c(String... providerNames) {
        ArrayList arrayList = new ArrayList();
        for (String str : providerNames) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public JcePrimitiveT a(String algorithm) throws GeneralSecurityException {
        return this.f88032a.b(algorithm);
    }

    JcePrimitiveT b(String algorithm, List<Provider> preferredProviders) throws GeneralSecurityException {
        return this.f88032a.a(algorithm, preferredProviders);
    }
}