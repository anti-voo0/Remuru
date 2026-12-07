package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.streamingaead.h;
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
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesCtrHmacStreaming.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.crypto.tink.a
public final class a extends b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c.b f87727i = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f87728j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f87729k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f87730l = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f87737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f87738h;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    class C0931a implements n0 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ boolean f87739g = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKeySpec f87740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretKeySpec f87741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Cipher f87742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Mac f87743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f87744e;

        C0931a() {
        }

        @Override // com.google.crypto.tink.subtle.n0
        public synchronized void a(ByteBuffer header, byte[] aad) throws GeneralSecurityException {
            if (header.remaining() != a.this.i()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (header.get() != a.this.i()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f87744e = new byte[7];
            byte[] bArr = new byte[a.this.f87731a];
            header.get(bArr);
            header.get(this.f87744e);
            byte[] bArrZ = a.this.z(bArr, aad);
            this.f87740a = a.this.A(bArrZ);
            this.f87741b = a.this.y(bArrZ);
            this.f87742c = a.w();
            this.f87743d = a.this.D();
        }

        @Override // com.google.crypto.tink.subtle.n0
        public synchronized void b(ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, ByteBuffer plaintext) throws GeneralSecurityException {
            int iPosition = ciphertext.position();
            byte[] bArrG = a.this.G(this.f87744e, segmentNr, isLastSegment);
            int iRemaining = ciphertext.remaining();
            if (iRemaining < a.this.f87733c) {
                throw new GeneralSecurityException("Ciphertext too short");
            }
            int i10 = (iRemaining - a.this.f87733c) + iPosition;
            ByteBuffer byteBufferDuplicate = ciphertext.duplicate();
            byteBufferDuplicate.limit(i10);
            ByteBuffer byteBufferDuplicate2 = ciphertext.duplicate();
            byteBufferDuplicate2.position(i10);
            this.f87743d.init(this.f87741b);
            this.f87743d.update(bArrG);
            this.f87743d.update(byteBufferDuplicate);
            byte[] bArrCopyOf = Arrays.copyOf(this.f87743d.doFinal(), a.this.f87733c);
            byte[] bArr = new byte[a.this.f87733c];
            byteBufferDuplicate2.get(bArr);
            if (!MessageDigest.isEqual(bArr, bArrCopyOf)) {
                throw new GeneralSecurityException("Tag mismatch");
            }
            ciphertext.limit(i10);
            this.f87742c.init(1, this.f87740a, new IvParameterSpec(bArrG));
            this.f87742c.doFinal(ciphertext, plaintext);
        }
    }

    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    class b implements o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKeySpec f87746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SecretKeySpec f87747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Cipher f87748c = a.w();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Mac f87749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f87750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ByteBuffer f87751f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f87752g;

        public b(byte[] aad) throws GeneralSecurityException {
            this.f87752g = 0L;
            this.f87749d = a.this.D();
            this.f87752g = 0L;
            byte[] bArrO = a.o(a.this);
            byte[] bArrD = com.google.crypto.tink.internal.s0.d(7);
            this.f87750e = bArrD;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(a.this.i());
            this.f87751f = byteBufferAllocate;
            byteBufferAllocate.put((byte) a.this.i());
            this.f87751f.put(bArrO);
            this.f87751f.put(bArrD);
            this.f87751f.flip();
            byte[] bArrZ = a.this.z(bArrO, aad);
            this.f87746a = a.this.A(bArrZ);
            this.f87747b = a.this.y(bArrZ);
        }

        @Override // com.google.crypto.tink.subtle.o0
        public ByteBuffer a() {
            return this.f87751f.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.subtle.o0
        public synchronized void b(ByteBuffer plaintext, boolean isLastSegment, ByteBuffer ciphertext) throws GeneralSecurityException {
            int iPosition = ciphertext.position();
            byte[] bArrG = a.this.G(this.f87750e, this.f87752g, isLastSegment);
            this.f87748c.init(1, this.f87746a, new IvParameterSpec(bArrG));
            this.f87752g++;
            this.f87748c.doFinal(plaintext, ciphertext);
            ByteBuffer byteBufferDuplicate = ciphertext.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f87749d.init(this.f87747b);
            this.f87749d.update(bArrG);
            this.f87749d.update(byteBufferDuplicate);
            ciphertext.put(this.f87749d.doFinal(), 0, a.this.f87733c);
        }

        @Override // com.google.crypto.tink.subtle.o0
        public synchronized void c(ByteBuffer part1, ByteBuffer part2, boolean isLastSegment, ByteBuffer ciphertext) throws GeneralSecurityException {
            int iPosition = ciphertext.position();
            byte[] bArrG = a.this.G(this.f87750e, this.f87752g, isLastSegment);
            this.f87748c.init(1, this.f87746a, new IvParameterSpec(bArrG));
            this.f87752g++;
            this.f87748c.update(part1, ciphertext);
            this.f87748c.doFinal(part2, ciphertext);
            ByteBuffer byteBufferDuplicate = ciphertext.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f87749d.init(this.f87747b);
            this.f87749d.update(bArrG);
            this.f87749d.update(byteBufferDuplicate);
            ciphertext.put(this.f87749d.doFinal(), 0, a.this.f87733c);
        }
    }

    private a(com.google.crypto.tink.streamingaead.a key) throws GeneralSecurityException {
        if (!f87727i.a()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
        }
        this.f87738h = key.f().e(com.google.crypto.tink.u0.a());
        h.c cVarE = key.g().e();
        h.c cVar = h.c.f87675b;
        String str = "HmacSha512";
        this.f87737g = cVarE.equals(cVar) ? "HmacSha1" : key.g().e().equals(h.c.f87676c) ? "HmacSha256" : key.g().e().equals(h.c.f87677d) ? "HmacSha512" : "";
        this.f87731a = key.g().d();
        if (key.g().f().equals(cVar)) {
            str = "HmacSha1";
        } else if (key.g().f().equals(h.c.f87676c)) {
            str = "HmacSha256";
        } else if (!key.g().f().equals(h.c.f87677d)) {
            str = "";
        }
        this.f87732b = str;
        int iG = key.g().g();
        this.f87733c = iG;
        int iC = key.g().c();
        this.f87734d = iC;
        this.f87736f = 0;
        this.f87735e = iC - iG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec A(byte[] keyMaterial) throws GeneralSecurityException {
        return new SecretKeySpec(keyMaterial, 0, this.f87731a, "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Mac D() throws GeneralSecurityException {
        return u.f88026c.a(this.f87732b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] G(byte[] bArr, long j10, boolean z10) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        u0.f(byteBufferAllocate, j10);
        byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }

    private byte[] H() {
        return com.google.crypto.tink.internal.s0.d(7);
    }

    private byte[] I() {
        return com.google.crypto.tink.internal.s0.d(this.f87731a);
    }

    private static void J(int ikmSize, int keySizeInBytes, String tagAlgo, int tagSizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws InvalidAlgorithmParameterException {
        if (ikmSize < 16 || ikmSize < keySizeInBytes) {
            throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, keySizeInBytes));
        }
        if (firstSegmentOffset < 0) {
            throw new InvalidAlgorithmParameterException("firstSegmentOffset must not be negative");
        }
        v0.a(keySizeInBytes);
        if (tagSizeInBytes < 10) {
            throw new InvalidAlgorithmParameterException(android.support.v4.media.a.a("tag size too small ", tagSizeInBytes));
        }
        if ((tagAlgo.equals("HmacSha1") && tagSizeInBytes > 20) || ((tagAlgo.equals("HmacSha256") && tagSizeInBytes > 32) || (tagAlgo.equals("HmacSha512") && tagSizeInBytes > 64))) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        if ((((ciphertextSegmentSize - firstSegmentOffset) - tagSizeInBytes) - keySizeInBytes) - 8 <= 0) {
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
    }

    static byte[] o(a aVar) {
        return com.google.crypto.tink.internal.s0.d(aVar.f87731a);
    }

    static byte[] p(a aVar) {
        aVar.getClass();
        return com.google.crypto.tink.internal.s0.d(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher w() throws GeneralSecurityException {
        return u.f88025b.a("AES/CTR/NoPadding");
    }

    public static x1 x(com.google.crypto.tink.streamingaead.a key) throws GeneralSecurityException {
        return new a(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SecretKeySpec y(byte[] keyMaterial) throws GeneralSecurityException {
        return new SecretKeySpec(keyMaterial, this.f87731a, 32, this.f87732b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] z(byte[] salt, byte[] aad) throws GeneralSecurityException {
        return y.b(this.f87737g, this.f87738h, salt, aad, this.f87731a + 32);
    }

    public long B(long plaintextSize) {
        long jF = plaintextSize + ((long) f());
        int i10 = this.f87735e;
        long j10 = (jF / ((long) i10)) * ((long) this.f87734d);
        long j11 = jF % ((long) i10);
        return j11 > 0 ? j11 + ((long) this.f87733c) + j10 : j10;
    }

    public int C() {
        return this.f87736f;
    }

    public C0931a E() throws GeneralSecurityException {
        return new C0931a();
    }

    public b F(byte[] aad) throws GeneralSecurityException {
        return new b(aad);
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
        return i() + this.f87736f;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int g() {
        return this.f87733c;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int h() {
        return this.f87734d;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int i() {
        return this.f87731a + 8;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public int j() {
        return this.f87735e;
    }

    @Override // com.google.crypto.tink.subtle.b0
    public n0 k() throws GeneralSecurityException {
        return new C0931a();
    }

    @Override // com.google.crypto.tink.subtle.b0
    public o0 l(byte[] aad) throws GeneralSecurityException {
        return new b(aad);
    }

    public a(byte[] ikm, String hkdfAlgo, int keySizeInBytes, String tagAlgo, int tagSizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws GeneralSecurityException {
        if (f87727i.a()) {
            J(ikm.length, keySizeInBytes, tagAlgo, tagSizeInBytes, ciphertextSegmentSize, firstSegmentOffset);
            this.f87738h = Arrays.copyOf(ikm, ikm.length);
            this.f87737g = hkdfAlgo;
            this.f87731a = keySizeInBytes;
            this.f87732b = tagAlgo;
            this.f87733c = tagSizeInBytes;
            this.f87734d = ciphertextSegmentSize;
            this.f87736f = firstSegmentOffset;
            this.f87735e = ciphertextSegmentSize - tagSizeInBytes;
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
    }
}