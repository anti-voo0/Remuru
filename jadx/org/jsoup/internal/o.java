package org.jsoup.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: SimpleStreamReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class o extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f116859d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f116860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f116861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f116862c;

    public o(InputStream inputStream, Charset charset) {
        this.f116860a = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f116861b = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(n.f116853g.b());
        this.f116862c = byteBufferWrap;
        byteBufferWrap.flip();
    }

    private int a() throws IOException {
        this.f116862c.compact();
        try {
            int iPosition = this.f116862c.position();
            int i10 = this.f116860a.read(this.f116862c.array(), this.f116862c.arrayOffset() + iPosition, this.f116862c.limit() - iPosition);
            if (i10 < 0) {
                return i10;
            }
            if (i10 == 0) {
                throw new IOException("Underlying input stream returned zero bytes");
            }
            this.f116862c.position(iPosition + i10);
            this.f116862c.flip();
            return this.f116862c.remaining();
        } finally {
            this.f116862c.flip();
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ByteBuffer byteBuffer = this.f116862c;
        if (byteBuffer == null) {
            return;
        }
        n.f116853g.d(byteBuffer.array());
        this.f116862c = null;
        this.f116860a.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        org.jsoup.helper.k.q(this.f116862c);
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i10, i11);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        boolean z10 = false;
        while (true) {
            CoderResult coderResultDecode = this.f116861b.decode(this.f116862c, charBufferWrap, z10);
            if (coderResultDecode.isUnderflow()) {
                if (!z10 && charBufferWrap.hasRemaining() && (charBufferWrap.position() <= 0 || this.f116860a.available() > 0)) {
                    if (a() < 0) {
                        if (charBufferWrap.position() == 0 && !this.f116862c.hasRemaining()) {
                            z10 = true;
                            break;
                        }
                        z10 = true;
                    } else {
                        continue;
                    }
                } else {
                    break;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z10) {
            this.f116861b.reset();
        }
        if (charBufferWrap.position() == 0) {
            return -1;
        }
        return charBufferWrap.position();
    }
}