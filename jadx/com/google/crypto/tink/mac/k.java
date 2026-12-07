package com.google.crypto.tink.mac;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChunkedMacVerification.java */
/* JADX INFO: loaded from: classes5.dex */
public interface k {
    void a() throws GeneralSecurityException;

    void update(ByteBuffer data) throws GeneralSecurityException;
}