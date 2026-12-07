package com.google.crypto.tink.subtle;

import com.google.crypto.tink.x1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: NonceBasedStreamingAead.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class b0 implements x1 {
    b0() {
    }

    @Override // com.google.crypto.tink.x1
    public SeekableByteChannel a(SeekableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new t0(this, ciphertextSource, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public OutputStream b(OutputStream ciphertext, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new s0(this, ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public ReadableByteChannel c(ReadableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new p0(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public WritableByteChannel d(WritableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new r0(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public InputStream e(InputStream ciphertextStream, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new q0(this, ciphertextStream, associatedData);
    }

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract n0 k() throws GeneralSecurityException;

    public abstract o0 l(byte[] associatedData) throws GeneralSecurityException;
}