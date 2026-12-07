package com.google.crypto.tink.subtle;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: compiled from: EngineWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public interface v<T> {

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class a implements v<Cipher> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cipher a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? Cipher.getInstance(algorithm) : Cipher.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class b implements v<KeyAgreement> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyAgreement a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyAgreement.getInstance(algorithm) : KeyAgreement.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class c implements v<KeyFactory> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyFactory a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyFactory.getInstance(algorithm) : KeyFactory.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class d implements v<KeyPairGenerator> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyPairGenerator a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyPairGenerator.getInstance(algorithm) : KeyPairGenerator.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class e implements v<Mac> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mac a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? Mac.getInstance(algorithm) : Mac.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class f implements v<MessageDigest> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageDigest a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? MessageDigest.getInstance(algorithm) : MessageDigest.getInstance(algorithm, provider);
        }
    }

    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class g implements v<Signature> {
        @Override // com.google.crypto.tink.subtle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Signature a(String algorithm, Provider provider) throws GeneralSecurityException {
            return provider == null ? Signature.getInstance(algorithm) : Signature.getInstance(algorithm, provider);
        }
    }

    T a(String algorithm, Provider provider) throws GeneralSecurityException;
}