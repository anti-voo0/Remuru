package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamSegmentDecrypter.java */
/* JADX INFO: loaded from: classes5.dex */
public interface n0 {
    void a(ByteBuffer header, byte[] aad) throws GeneralSecurityException;

    void b(ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, ByteBuffer plaintext) throws GeneralSecurityException;
}