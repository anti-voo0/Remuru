package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: CharSequenceInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetEncoder f116160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharBuffer f116161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f116162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f116163d;

    public e(CharSequence charSequence, Charset charset, int i10) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f116160a = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        this.f116162c = byteBufferAllocate;
        byteBufferAllocate.flip();
        this.f116161b = CharBuffer.wrap(charSequence);
        this.f116163d = -1;
    }

    private void a() throws CharacterCodingException {
        this.f116162c.compact();
        CoderResult coderResultEncode = this.f116160a.encode(this.f116161b, this.f116162c, true);
        if (coderResultEncode.isError()) {
            coderResultEncode.throwException();
        }
        this.f116162c.flip();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f116161b.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        this.f116163d = this.f116161b.position();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Byte array is null");
        }
        if (i11 < 0 || i10 + i11 > bArr.length) {
            StringBuilder sb2 = new StringBuilder("Array Size=");
            androidx.compose.ui.spatial.d.a(sb2, bArr.length, ", offset=", i10, ", length=");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        if (!this.f116162c.hasRemaining() && !this.f116161b.hasRemaining()) {
            return -1;
        }
        while (i11 > 0) {
            if (!this.f116162c.hasRemaining()) {
                a();
                if (!this.f116162c.hasRemaining() && !this.f116161b.hasRemaining()) {
                    break;
                }
            } else {
                int iMin = Math.min(this.f116162c.remaining(), i11);
                this.f116162c.get(bArr, i10, iMin);
                i10 += iMin;
                i11 -= iMin;
                i12 += iMin;
            }
        }
        if (i12 != 0 || this.f116161b.hasRemaining()) {
            return i12;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        int i10 = this.f116163d;
        if (i10 != -1) {
            this.f116161b.position(i10);
            this.f116163d = -1;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        int i10 = 0;
        while (j10 > 0 && this.f116161b.hasRemaining()) {
            this.f116161b.get();
            j10--;
            i10++;
        }
        return i10;
    }

    public e(CharSequence charSequence, String str, int i10) {
        this(charSequence, Charset.forName(str), i10);
    }

    public e(CharSequence charSequence, Charset charset) {
        this(charSequence, charset, 2048);
    }

    public e(CharSequence charSequence, String str) {
        this(charSequence, str, 2048);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (!this.f116162c.hasRemaining()) {
            a();
            if (!this.f116162c.hasRemaining() && !this.f116161b.hasRemaining()) {
                return -1;
            }
        }
        return this.f116162c.get() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}