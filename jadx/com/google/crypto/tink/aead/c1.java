package com.google.crypto.tink.aead;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.proto.m5;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: KmsEnvelopeAead.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 implements com.google.crypto.tink.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f85233e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f85234f = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f85236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.crypto.tink.o1 f85237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.crypto.tink.b f85238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f85232d = new byte[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<String> f85235g = g();

    @Deprecated
    public c1(m5 dekTemplate, com.google.crypto.tink.b remote) throws GeneralSecurityException {
        if (f85235g.contains(dekTemplate.r())) {
            this.f85236a = dekTemplate.r();
            this.f85237b = e(dekTemplate);
            this.f85238c = remote;
        } else {
            throw new IllegalArgumentException("Unsupported DEK key type: " + dekTemplate.r() + ". Only Tink AEAD key types are supported.");
        }
    }

    private byte[] c(final byte[] encryptedDek, final byte[] payload) {
        return ByteBuffer.allocate(encryptedDek.length + 4 + payload.length).putInt(encryptedDek.length).put(encryptedDek).put(payload).array();
    }

    public static com.google.crypto.tink.b d(i dekParameters, com.google.crypto.tink.b remote) throws GeneralSecurityException {
        try {
            return new c1(m5.pa(com.google.crypto.tink.a2.b(dekParameters), com.google.crypto.tink.shaded.protobuf.u0.d()), remote);
        } catch (InvalidProtocolBufferException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    private com.google.crypto.tink.o1 e(m5 dekTemplate) throws GeneralSecurityException {
        m5.b bVarDa = m5.da(dekTemplate);
        bVarDa.t9(e6.RAW);
        return com.google.crypto.tink.a2.a(bVarDa.build().o0());
    }

    public static boolean f(String dekKeyTypeUrl) {
        return f85235g.contains(dekKeyTypeUrl);
    }

    private static Set<String> g() {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.crypto.tink.b
    public byte[] a(final byte[] plaintext, final byte[] associatedData) throws GeneralSecurityException {
        com.google.crypto.tink.x0 x0VarC = com.google.crypto.tink.internal.y.f().c(this.f85237b, null);
        byte[] bArrA = this.f85238c.a(((com.google.crypto.tink.internal.q0) com.google.crypto.tink.internal.f0.c().p(x0VarC, com.google.crypto.tink.internal.q0.class, com.google.crypto.tink.u0.a())).g().v0(), f85232d);
        if (bArrA.length <= 4096) {
            return c(bArrA, ((com.google.crypto.tink.b) com.google.crypto.tink.internal.c0.c().b(x0VarC, com.google.crypto.tink.b.class)).a(plaintext, associatedData));
        }
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // com.google.crypto.tink.b
    public byte[] b(final byte[] ciphertext, final byte[] associatedData) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(ciphertext);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > 4096 || i10 > ciphertext.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr = new byte[i10];
            byteBufferWrap.get(bArr, 0, i10);
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2, 0, byteBufferWrap.remaining());
            return ((com.google.crypto.tink.b) com.google.crypto.tink.internal.c0.c().b(com.google.crypto.tink.internal.f0.c().h(com.google.crypto.tink.internal.q0.b(this.f85236a, com.google.crypto.tink.shaded.protobuf.u.w(this.f85238c.b(bArr, f85232d)), j5.c.SYMMETRIC, e6.RAW, null), com.google.crypto.tink.u0.a()), com.google.crypto.tink.b.class)).b(bArr2, associatedData);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}