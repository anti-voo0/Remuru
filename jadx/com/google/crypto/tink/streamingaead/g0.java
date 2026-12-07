package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.x1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;
import java.util.List;

/* JADX INFO: compiled from: StreamingAeadHelper.java */
/* JADX INFO: loaded from: classes5.dex */
final class g0 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<x1> f87661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x1 f87662b;

    public g0(List<x1> allPrimitives, x1 primary) throws GeneralSecurityException {
        this.f87661a = allPrimitives;
        this.f87662b = primary;
    }

    @Override // com.google.crypto.tink.x1
    public SeekableByteChannel a(SeekableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new c0(this.f87661a, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public OutputStream b(OutputStream ciphertext, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87662b.b(ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public ReadableByteChannel c(ReadableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new b0(this.f87661a, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public WritableByteChannel d(WritableByteChannel ciphertextDestination, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87662b.d(ciphertextDestination, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public InputStream e(InputStream ciphertextStream, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new r(this.f87661a, ciphertextStream, associatedData);
    }
}