package com.google.crypto.tink.integration.android;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.k;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: AndroidKeystore.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: compiled from: AndroidKeystore.java */
    private static final class a implements com.google.crypto.tink.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f85875b = 12;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f85876c = 16;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKey f85877a;

        public a(String alias, KeyStore keyStore) throws GeneralSecurityException {
            SecretKey secretKey = (SecretKey) keyStore.getKey(alias, null);
            this.f85877a = secretKey;
            if (secretKey == null) {
                throw new InvalidKeyException(q2.a("Keystore cannot load the key with ID: ", alias));
            }
        }

        @Override // com.google.crypto.tink.b
        public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
            if (plaintext.length > 2147483619) {
                throw new GeneralSecurityException("plaintext too long");
            }
            byte[] bArr = new byte[plaintext.length + 28];
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, this.f85877a);
            cipher.updateAAD(associatedData);
            cipher.doFinal(plaintext, 0, plaintext.length, bArr, 12);
            byte[] iv = cipher.getIV();
            if (iv.length != 12) {
                throw new GeneralSecurityException("IV has unexpected length");
            }
            System.arraycopy(iv, 0, bArr, 0, 12);
            return bArr;
        }

        @Override // com.google.crypto.tink.b
        public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
            if (ciphertext.length < 28) {
                throw new BadPaddingException("ciphertext too short");
            }
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, ciphertext, 0, 12);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, this.f85877a, gCMParameterSpec);
            cipher.updateAAD(associatedData);
            return cipher.doFinal(ciphertext, 12, ciphertext.length - 12);
        }
    }

    private b() {
    }

    public static void a(String alias) throws GeneralSecurityException {
        e().deleteEntry(alias);
    }

    @x0(23)
    public static void b(String alias) throws GeneralSecurityException {
        c(new KeyGenParameterSpec.Builder(alias, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
    }

    @x0(23)
    public static void c(KeyGenParameterSpec spec) throws GeneralSecurityException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(spec);
        keyGenerator.generateKey();
    }

    public static com.google.crypto.tink.b d(String alias) throws GeneralSecurityException {
        return new a(alias, e());
    }

    private static KeyStore e() throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    public static boolean f(String alias) throws GeneralSecurityException {
        return e().containsAlias(alias);
    }

    @k(api = 23)
    private static boolean g() {
        return true;
    }
}