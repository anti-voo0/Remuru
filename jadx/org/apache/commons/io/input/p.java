package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: ReaderInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class p extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f116185g = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f116186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetEncoder f116187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharBuffer f116188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f116189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CoderResult f116190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f116191f;

    public p(Reader reader, CharsetEncoder charsetEncoder) {
        this(reader, charsetEncoder, 1024);
    }

    private void a() throws IOException {
        CoderResult coderResult;
        if (!this.f116191f && ((coderResult = this.f116190e) == null || coderResult.isUnderflow())) {
            this.f116188c.compact();
            int iPosition = this.f116188c.position();
            int i10 = this.f116186a.read(this.f116188c.array(), iPosition, this.f116188c.remaining());
            if (i10 == -1) {
                this.f116191f = true;
            } else {
                this.f116188c.position(iPosition + i10);
            }
            this.f116188c.flip();
        }
        this.f116189d.compact();
        this.f116190e = this.f116187b.encode(this.f116188c, this.f116189d, this.f116191f);
        this.f116189d.flip();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116186a.close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Byte array must not be null");
        }
        if (i11 < 0 || i10 < 0 || i10 + i11 > bArr.length) {
            StringBuilder sb2 = new StringBuilder("Array Size=");
            androidx.compose.ui.spatial.d.a(sb2, bArr.length, ", offset=", i10, ", length=");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        while (i11 > 0) {
            if (!this.f116189d.hasRemaining()) {
                a();
                if (this.f116191f && !this.f116189d.hasRemaining()) {
                    break;
                }
            } else {
                int iMin = Math.min(this.f116189d.remaining(), i11);
                this.f116189d.get(bArr, i10, iMin);
                i10 += iMin;
                i11 -= iMin;
                i12 += iMin;
            }
        }
        if (i12 == 0 && this.f116191f) {
            return -1;
        }
        return i12;
    }

    public p(Reader reader, CharsetEncoder charsetEncoder, int i10) {
        this.f116186a = reader;
        this.f116187b = charsetEncoder;
        CharBuffer charBufferAllocate = CharBuffer.allocate(i10);
        this.f116188c = charBufferAllocate;
        charBufferAllocate.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        this.f116189d = byteBufferAllocate;
        byteBufferAllocate.flip();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Reader reader, Charset charset, int i10) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i10);
    }

    public p(Reader reader, Charset charset) {
        this(reader, charset, 1024);
    }

    public p(Reader reader, String str, int i10) {
        this(reader, Charset.forName(str), i10);
    }

    public p(Reader reader, String str) {
        this(reader, str, 1024);
    }

    public p(Reader reader) {
        this(reader, Charset.defaultCharset());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (!this.f116189d.hasRemaining()) {
            a();
            if (this.f116191f && !this.f116189d.hasRemaining()) {
                return -1;
            }
        }
        return this.f116189d.get() & 255;
    }
}