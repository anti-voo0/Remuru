package com.google.crypto.tink.hybrid.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: HpkeKem.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public interface q {
    r a(byte[] recipientPublicKey, t senderPrivateKey) throws GeneralSecurityException;

    byte[] b(byte[] encapsulatedKey, t recipientPrivateKey, byte[] senderPublicKey) throws GeneralSecurityException;

    r c(byte[] recipientPublicKey) throws GeneralSecurityException;

    byte[] d(byte[] encapsulatedKey, t recipientPrivateKey) throws GeneralSecurityException;

    byte[] e() throws GeneralSecurityException;
}