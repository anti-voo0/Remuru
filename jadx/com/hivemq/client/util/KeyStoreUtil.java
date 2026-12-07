package com.hivemq.client.util;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.Checks;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes5.dex */
public class KeyStoreUtil {

    @NotNull
    private static final String KEYSTORE_TYPE = "JKS";

    @NotNull
    public static KeyManagerFactory keyManagerFromKeystore(@NotNull File file, @NotNull String str, @NotNull String str2) throws SSLException {
        Checks.notNull(file, "Key store file");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                KeyStore keyStore = KeyStore.getInstance("JKS");
                keyStore.load(fileInputStream, str.toCharArray());
                KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                keyManagerFactory.init(keyStore, str2.toCharArray());
                fileInputStream.close();
                return keyManagerFactory;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e10) {
            e = e10;
            throw new SSLException("Not able to open or read key store '" + file.getAbsolutePath() + "'", e);
        } catch (KeyStoreException e11) {
            e = e11;
            throw new SSLException("Not able to open or read key store '" + file.getAbsolutePath() + "'", e);
        } catch (NoSuchAlgorithmException e12) {
            e = e12;
            throw new SSLException("Not able to read certificate from key store '" + file.getAbsolutePath() + "'", e);
        } catch (UnrecoverableKeyException e13) {
            throw new SSLException("Not able to recover key from key store, please check your private key password and your key store password", e13);
        } catch (CertificateException e14) {
            e = e14;
            throw new SSLException("Not able to read certificate from key store '" + file.getAbsolutePath() + "'", e);
        }
    }

    @NotNull
    public static TrustManagerFactory trustManagerFromKeystore(@NotNull File file, @NotNull String str) throws SSLException {
        Checks.notNull(file, "Trust store file");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                KeyStore keyStore = KeyStore.getInstance("JKS");
                keyStore.load(fileInputStream, str.toCharArray());
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                fileInputStream.close();
                return trustManagerFactory;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e10) {
            e = e10;
            throw new SSLException("Not able to open or read trust store '" + file.getAbsolutePath() + "'", e);
        } catch (KeyStoreException e11) {
            e = e11;
            throw new SSLException("Not able to open or read trust store '" + file.getAbsolutePath() + "'", e);
        } catch (NoSuchAlgorithmException e12) {
            e = e12;
            throw new SSLException("Not able to read certificate from trust store '" + file.getAbsolutePath() + "'", e);
        } catch (CertificateException e13) {
            e = e13;
            throw new SSLException("Not able to read certificate from trust store '" + file.getAbsolutePath() + "'", e);
        }
    }
}