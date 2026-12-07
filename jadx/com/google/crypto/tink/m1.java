package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: Mac.java */
/* JADX INFO: loaded from: classes5.dex */
public interface m1 {
    void a(final byte[] mac, final byte[] data) throws GeneralSecurityException;

    byte[] b(final byte[] data) throws GeneralSecurityException;
}