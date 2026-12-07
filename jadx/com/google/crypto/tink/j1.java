package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KmsClient.java */
/* JADX INFO: loaded from: classes5.dex */
public interface j1 {
    boolean a(String keyUri);

    j1 b() throws GeneralSecurityException;

    b c(String keyUri) throws GeneralSecurityException;

    j1 d(String credentialPath) throws GeneralSecurityException;
}