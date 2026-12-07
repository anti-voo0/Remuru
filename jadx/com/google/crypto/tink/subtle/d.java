package com.google.crypto.tink.subtle;

import com.google.crypto.tink.streamingaead.q;
import com.google.crypto.tink.x1;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class d extends b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f87779g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f87780h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f87781i = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f87786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87787f;

    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    class a implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKeySpec f87788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Cipher f87789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f87790c;

        a() {
        }

        @Override // com.google.crypto.tink.subtle.n0
        public synchronized void a(ByteBuffer header, byte[] aad) throws GeneralSecurityException {
            if (header.remaining() != d.this.i()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (header.get() != d.this.i()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f87790c = new byte[7];
            byte[] bArr = new byte[d.this.f87782a];
            header.get(bArr);
            header.get(this.f87790c);
            this.f87788a = d.this.u(bArr, aad);
            this.f87789b = d.s();
        }

        @Override // com.google.crypto.tink.subtle.n0
        public synchronized void b(ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, ByteBuffer plaintext) throws GeneralSecurityException {
            this.f87789b.init(2, this.f87788a, d.z(this.f87790c, segmentNr, isLastSegment));
            this.f87789b.doFinal(ciphertext, plaintext);
        }
    }

    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    class b implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKeySpec f87792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f87793b = d.s();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f87794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ByteBuffer f87795d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f87796e;

        public b(byte[] aad) throws GeneralSecurityException {
            this.f87796e = 0L;
            this.f87796e = 0L;
            byte[] bArrN = d.n(d.this);
            byte[] bArrD = com.google.crypto.tink.internal.s0.d(7);
            this.f87794c = bArrD;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d.this.i());
            this.f87795d = byteBufferAllocate;
            byteBufferAllocate.put((byte) d.this.i());
            byteBufferAllocate.put(bArrN);
            byteBufferAllocate.put(bArrD);
            byteBufferAllocate.flip();
            this.f87792a = d.this.u(bArrN, aad);
        }

        @Override // com.google.crypto.tink.subtle.o0
        public ByteBuffer a() {
            return this.f87795d.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.subtle.o0
        public synchronized void b(ByteBuffer plaintext, boolean isLastSegment, ByteBuffer ciphertext) throws GeneralSecurityException {
            this.f87793b.init(1, this.f87792a, d.z(this.f87794c, this.f87796e, isLastSegment));
            this.f87796e++;
            this.f87793b.doFinal(plaintext, ciphertext);
        }

        @Override // com.google.crypto.tink.subtle.o0
        public synchronized void c(ByteBuffer part1, ByteBuffer part2, boolean isLastSegment, ByteBuffer ciphertext) throws GeneralSecurityException {
            try {
                this.f87793b.init(1, this.f87792a, d.z(this.f87794c, this.f87796e, isLastSegment));
                this.f87796e++;
                if (part2.hasRemaining()) {
                    this.f87793b.update(part1, ciphertext);
                    this.f87793b.doFinal(part2, ciphertext);
                } else {
                    this.f87793b.doFinal(part1, ciphertext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private d(com.google.crypto.tink.streamingaead.i key) throws GeneralSecurityException {
        String str;
        this.f87787f = key.f().e(com.google.crypto.tink.u0.a());
        if (key.g().e().equals(q.c.f87718b)) {
            str = "HmacSha1";
        } else if (key.g().e().equals(q.c.f87719c)) {
            str = "HmacSha256";
        } else {
            if (!key.g().e().equals(q.c.f87720d)) {
                throw new GeneralSecurityException("Unknown HKDF algorithm " + key.g().e());
            }
            str = "HmacSha512";
        }
        this.f87786e = str;
        this.f87782a = key.g().d();
        int iC = key.g().c();
        this.f87783b = iC;
        this.f87785d = 0;
        this.f87784c = iC - 16;
    }

    private static byte[] A() {
        return com.google.crypto.tink.internal.s0.d(7);
    }

    private byte[] B() {
        return com.google.crypto.tink.internal.s0.d(this.f87782a);
    }

    static byte[] n(d dVar) {
        return com.google.crypto.tink.internal.s0.d(dVar.f87782a);
    }

    static byte[] o() {
        return com.google.crypto.tink.internal.s0.d(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher s() throws GeneralSecurityException {
        return u.f88025b.a("AES/GCM/NoPadding");
    }

    public static x1 t(com.google.crypto.tink.streamingaead.i key) throws GeneralSecurityException {
        return new d(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec u(byte[] salt, byte[] aad) throws GeneralSecurityException {
        return new SecretKeySpec(y.b(this.f87786e, this.f87787f, salt, aad, this.f87782a), "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GCMParameterSpec z(byte[] bArr, long j10, boolean z10) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        u0.f(byteBufferAllocate, j10);
        byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
        return new GCMParameterSpec(128, byteBufferAllocate.array());
    }

    @Override // com.google.crypto.tink.subtle.b0, com.google.crypto.tink.x1
    public SeekableByteChannel a(SeekableByteChannel ciphertextSource, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new t0(this, ciphertextSource, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.b0, com.google.crypto.tink.x1
    public OutputStream b(OutputStream ciphertext, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new s0(this, ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.b0, com.google.crypto.tink.x1
    public ReadableByteChannel c(ReadableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new p0(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.b0, com.google.crypto.tink.x1
    public WritableByteChannel d(WritableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new r0(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.b0, com.google.crypto.tink.x1
    public InputStream e(InputStream ciphertextStream, byte[] associatedData) throws GeneralSecurityException, IOException {
        return new q0(this, ciphertextStream, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int f() {
        return i() + this.f87785d;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int g() {
        return 16;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int h() {
        return this.f87783b;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int i() {
        return this.f87782a + 8;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int j() {
        return this.f87784c;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public n0 k() throws GeneralSecurityException {
        return new a();
    }

    @Override // com.google.crypto.tink.subtle.b0
    public o0 l(byte[] aad) throws GeneralSecurityException {
        return new b(aad);
    }

    public long v(long plaintextSize) {
        long jF = plaintextSize + ((long) f());
        int i10 = this.f87784c;
        long j10 = (jF / ((long) i10)) * ((long) this.f87783b);
        long j11 = jF % ((long) i10);
        return j11 > 0 ? j11 + 16 + j10 : j10;
    }

    public int w() {
        return this.f87785d;
    }

    public a x() throws GeneralSecurityException {
        return new a();
    }

    public b y(byte[] aad) throws GeneralSecurityException {
        return new b(aad);
    }

    public d(byte[] ikm, String hkdfAlg, int keySizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws InvalidAlgorithmParameterException {
        if (ikm.length >= 16 && ikm.length >= keySizeInBytes) {
            v0.a(keySizeInBytes);
            if (ciphertextSegmentSize > i() + firstSegmentOffset + 16) {
                this.f87787f = Arrays.copyOf(ikm, ikm.length);
                this.f87786e = hkdfAlg;
                this.f87782a = keySizeInBytes;
                this.f87783b = ciphertextSegmentSize;
                this.f87785d = firstSegmentOffset;
                this.f87784c = ciphertextSegmentSize - 16;
                return;
            }
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
        throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, keySizeInBytes));
    }
}