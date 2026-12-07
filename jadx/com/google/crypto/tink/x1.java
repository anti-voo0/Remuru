package com.google.crypto.tink;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAead.java */
/* JADX INFO: loaded from: classes5.dex */
public interface x1 {
    SeekableByteChannel a(SeekableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException;

    OutputStream b(OutputStream ciphertextDestination, byte[] associatedData) throws GeneralSecurityException, IOException;

    ReadableByteChannel c(ReadableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException;

    WritableByteChannel d(WritableByteChannel ciphertextDestination, byte[] associatedData) throws GeneralSecurityException, IOException;

    InputStream e(InputStream ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException;
}