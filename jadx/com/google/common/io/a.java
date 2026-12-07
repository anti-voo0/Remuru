package com.google.common.io;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: AppendableWriter.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
class a extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Appendable f84191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84192b;

    a(Appendable target) {
        target.getClass();
        this.f84191a = target;
    }

    private void a() throws IOException {
        if (this.f84192b) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f84192b = true;
        Appendable appendable = this.f84191a;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        a();
        Appendable appendable = this.f84191a;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cbuf, int off, int len) throws IOException {
        a();
        this.f84191a.append(new String(cbuf, off, len));
    }

    @Override // java.io.Writer
    public void write(int c10) throws IOException {
        a();
        this.f84191a.append((char) c10);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) throws IOException {
        a();
        this.f84191a.append(c10);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        str.getClass();
        a();
        this.f84191a.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(@tb.a CharSequence charSeq) throws IOException {
        a();
        this.f84191a.append(charSeq);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(@tb.a CharSequence charSeq, int start, int end) throws IOException {
        a();
        this.f84191a.append(charSeq, start, end);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int off, int len) throws IOException {
        str.getClass();
        a();
        this.f84191a.append(str, off, len + off);
    }
}