package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.internal.q0;
import com.google.crypto.tink.internal.s;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.u1;
import com.google.crypto.tink.x1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: LegacyFullStreamingAead.java */
/* JADX INFO: loaded from: classes5.dex */
public class k implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x1 f87703a;

    private k(x1 rawStreamingAead) {
        this.f87703a = rawStreamingAead;
    }

    public static x1 f(s key) throws GeneralSecurityException {
        q0 q0VarF = key.f(u0.a());
        j5.b bVarCa = j5.ca();
        bVarCa.v9(q0VarF.f());
        bVarCa.x9(q0VarF.g());
        bVarCa.t9(q0VarF.d());
        return new k((x1) u1.g((j5) bVarCa.build(), x1.class));
    }

    @Override // com.google.crypto.tink.x1
    public SeekableByteChannel a(SeekableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87703a.a(ciphertextSource, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public OutputStream b(OutputStream ciphertextDestination, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87703a.b(ciphertextDestination, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public ReadableByteChannel c(ReadableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87703a.c(ciphertextSource, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public WritableByteChannel d(WritableByteChannel ciphertextDestination, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87703a.d(ciphertextDestination, associatedData);
    }

    @Override // com.google.crypto.tink.x1
    public InputStream e(InputStream ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException {
        return this.f87703a.e(ciphertextSource, associatedData);
    }
}