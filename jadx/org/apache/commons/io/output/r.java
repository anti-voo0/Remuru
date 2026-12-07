package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: WriterOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class r extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116320f = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f116321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f116322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f116323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f116324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CharBuffer f116325e;

    public r(Writer writer, CharsetDecoder charsetDecoder) {
        this(writer, charsetDecoder, 1024, false);
    }

    private void a() throws IOException {
        if (this.f116325e.position() > 0) {
            this.f116321a.write(this.f116325e.array(), 0, this.f116325e.position());
            this.f116325e.rewind();
        }
    }

    private void b(boolean z10) throws IOException {
        CoderResult coderResultDecode;
        this.f116324d.flip();
        while (true) {
            coderResultDecode = this.f116322b.decode(this.f116324d, this.f116325e, z10);
            if (!coderResultDecode.isOverflow()) {
                break;
            } else {
                a();
            }
        }
        if (!coderResultDecode.isUnderflow()) {
            throw new IOException("Unexpected coder result");
        }
        this.f116324d.compact();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b(true);
        a();
        this.f116321a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f116321a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (i11 > 0) {
            int iMin = Math.min(i11, this.f116324d.remaining());
            this.f116324d.put(bArr, i10, iMin);
            b(false);
            i11 -= iMin;
            i10 += iMin;
        }
        if (this.f116323c) {
            a();
        }
    }

    public r(Writer writer, CharsetDecoder charsetDecoder, int i10, boolean z10) {
        this.f116324d = ByteBuffer.allocate(128);
        this.f116321a = writer;
        this.f116322b = charsetDecoder;
        this.f116323c = z10;
        this.f116325e = CharBuffer.allocate(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(Writer writer, Charset charset, int i10, boolean z10) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(writer, charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).replaceWith("?"), i10, z10);
    }

    public r(Writer writer, Charset charset) {
        this(writer, charset, 1024, false);
    }

    public r(Writer writer, String str, int i10, boolean z10) {
        this(writer, Charset.forName(str), i10, z10);
    }

    public r(Writer writer, String str) {
        this(writer, str, 1024, false);
    }

    public r(Writer writer) {
        this(writer, Charset.defaultCharset(), 1024, false);
    }
}