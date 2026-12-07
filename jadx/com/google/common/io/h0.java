package com.google.common.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* JADX INFO: compiled from: ReaderInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
final class h0 extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f84227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetEncoder f84228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f84229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharBuffer f84230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f84231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f84233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f84234h;

    /* JADX WARN: Illegal instructions before constructor call */
    h0(Reader reader, Charset charset, int bufferSize) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), bufferSize);
    }

    private static int a(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    private int b(byte[] b10, int off, int len) {
        int iMin = Math.min(len, this.f84231e.remaining());
        this.f84231e.get(b10, off, iMin);
        return iMin;
    }

    private static CharBuffer c(CharBuffer buf) {
        CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(buf.array(), buf.capacity() * 2));
        charBufferWrap.position(buf.position());
        charBufferWrap.limit(buf.limit());
        return charBufferWrap;
    }

    private void d() throws IOException {
        if (a(this.f84230d) == 0) {
            if (this.f84230d.position() > 0) {
                this.f84230d.compact().flip();
            } else {
                this.f84230d = c(this.f84230d);
            }
        }
        int iLimit = this.f84230d.limit();
        int i10 = this.f84227a.read(this.f84230d.array(), iLimit, a(this.f84230d));
        if (i10 == -1) {
            this.f84232f = true;
        } else {
            this.f84230d.limit(iLimit + i10);
        }
    }

    private void e(boolean overflow) {
        this.f84231e.flip();
        if (overflow && this.f84231e.remaining() == 0) {
            this.f84231e = ByteBuffer.allocate(this.f84231e.capacity() * 2);
        } else {
            this.f84233g = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f84227a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f84229c) == 1) {
            return this.f84229c[0] & 255;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r2 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return -1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] b10, int off, int len) throws IOException {
        com.google.common.base.j0.f0(off, off + len, b10.length);
        if (len == 0) {
            return 0;
        }
        boolean z10 = this.f84232f;
        int iB = 0;
        while (true) {
            if (this.f84233g) {
                iB += b(b10, off + iB, len - iB);
                if (iB == len || this.f84234h) {
                    break;
                }
                this.f84233g = false;
                this.f84231e.clear();
            }
            while (true) {
                CoderResult coderResultFlush = this.f84234h ? CoderResult.UNDERFLOW : z10 ? this.f84228b.flush(this.f84231e) : this.f84228b.encode(this.f84230d, this.f84231e, this.f84232f);
                if (coderResultFlush.isOverflow()) {
                    e(true);
                    break;
                }
                if (coderResultFlush.isUnderflow()) {
                    if (z10) {
                        this.f84234h = true;
                        e(false);
                        break;
                    }
                    if (this.f84232f) {
                        z10 = true;
                    } else {
                        d();
                    }
                } else if (coderResultFlush.isError()) {
                    coderResultFlush.throwException();
                    return 0;
                }
            }
        }
    }

    h0(Reader reader, CharsetEncoder encoder, int bufferSize) {
        this.f84229c = new byte[1];
        reader.getClass();
        this.f84227a = reader;
        encoder.getClass();
        this.f84228b = encoder;
        com.google.common.base.j0.k(bufferSize > 0, "bufferSize must be positive: %s", bufferSize);
        encoder.reset();
        CharBuffer charBufferAllocate = CharBuffer.allocate(bufferSize);
        this.f84230d = charBufferAllocate;
        charBufferAllocate.flip();
        this.f84231e = ByteBuffer.allocate(bufferSize);
    }
}