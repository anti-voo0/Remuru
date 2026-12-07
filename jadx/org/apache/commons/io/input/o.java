package org.apache.commons.io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;

/* JADX INFO: compiled from: ProxyReader.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class o extends FilterReader implements AutoCloseable {
    public o(Reader reader) {
        super(reader);
    }

    protected void a(int i10) throws IOException {
    }

    protected void b(int i10) throws IOException {
    }

    protected void c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterReader) this).in.close();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void mark(int i10) throws IOException {
        try {
            ((FilterReader) this).in.mark(i10);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean markSupported() {
        return ((FilterReader) this).in.markSupported();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        try {
            return ((FilterReader) this).in.read();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() throws IOException {
        try {
            return ((FilterReader) this).in.ready();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void reset() throws IOException {
        try {
            ((FilterReader) this).in.reset();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j10) throws IOException {
        try {
            return ((FilterReader) this).in.skip(j10);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        try {
            return ((FilterReader) this).in.read(cArr);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        try {
            return ((FilterReader) this).in.read(cArr, i10, i11);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        if (charBuffer != null) {
            try {
                charBuffer.length();
            } catch (IOException e10) {
                c(e10);
                throw null;
            }
        }
        return ((FilterReader) this).in.read(charBuffer);
    }
}