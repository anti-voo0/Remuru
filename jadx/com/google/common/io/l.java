package com.google.common.io;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CharStreams.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f84254a = 2048;

    /* JADX INFO: compiled from: CharStreams.java */
    private static final class a extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f84255a = new a();

        private a() {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c10) {
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int c10) {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(@tb.a CharSequence csq) {
            return this;
        }

        @Override // java.io.Writer
        public void write(char[] cbuf, int off, int len) {
            com.google.common.base.j0.f0(off, len + off, cbuf.length);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int off, int len) {
            com.google.common.base.j0.f0(off, len + off, str.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Appendable append(@tb.a CharSequence csq) throws IOException {
            return this;
        }

        @Override // java.io.Writer
        public void write(String str) {
            str.getClass();
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(@tb.a CharSequence csq, int start, int end) throws IOException {
            append(csq, start, end);
            return this;
        }

        @Override // java.io.Writer
        public void write(char[] cbuf) {
            cbuf.getClass();
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(@tb.a CharSequence csq, int start, int end) {
            com.google.common.base.j0.f0(start, end, csq == null ? 4 : csq.length());
            return this;
        }
    }

    private l() {
    }

    public static Writer a(Appendable target) {
        return target instanceof Writer ? (Writer) target : new com.google.common.io.a(target);
    }

    @y5.a
    public static long b(Readable from, Appendable to) throws IOException {
        if (from instanceof Reader) {
            return to instanceof StringBuilder ? c((Reader) from, (StringBuilder) to) : d((Reader) from, a(to));
        }
        from.getClass();
        to.getClass();
        CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
        long jRemaining = 0;
        while (from.read(charBufferAllocate) != -1) {
            charBufferAllocate.flip();
            to.append(charBufferAllocate);
            jRemaining += (long) charBufferAllocate.remaining();
            charBufferAllocate.clear();
        }
        return jRemaining;
    }

    @y5.a
    static long c(Reader from, StringBuilder to) throws IOException {
        from.getClass();
        to.getClass();
        char[] cArr = new char[2048];
        long j10 = 0;
        while (true) {
            int i10 = from.read(cArr);
            if (i10 == -1) {
                return j10;
            }
            to.append(cArr, 0, i10);
            j10 += (long) i10;
        }
    }

    @y5.a
    static long d(Reader from, Writer to) throws IOException {
        from.getClass();
        to.getClass();
        char[] cArr = new char[2048];
        long j10 = 0;
        while (true) {
            int i10 = from.read(cArr);
            if (i10 == -1) {
                return j10;
            }
            to.write(cArr, 0, i10);
            j10 += (long) i10;
        }
    }

    static CharBuffer e() {
        return CharBuffer.allocate(2048);
    }

    @y5.a
    public static long f(Readable readable) throws IOException {
        CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
        long j10 = 0;
        while (true) {
            long j11 = readable.read(charBufferAllocate);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            charBufferAllocate.clear();
        }
    }

    public static Writer g() {
        return a.f84255a;
    }

    @f0
    @y5.a
    public static <T> T h(Readable readable, z<T> processor) throws IOException {
        readable.getClass();
        processor.getClass();
        a0 a0Var = new a0(readable);
        while (true) {
            String strB = a0Var.b();
            if (strB == null) {
                return processor.a();
            }
            processor.b(strB);
        }
    }

    public static List<String> i(Readable r10) throws IOException {
        ArrayList arrayList = new ArrayList();
        a0 a0Var = new a0(r10);
        while (true) {
            String strB = a0Var.b();
            if (strB == null) {
                return arrayList;
            }
            arrayList.add(strB);
        }
    }

    public static void j(Reader reader, long n10) throws IOException {
        reader.getClass();
        while (n10 > 0) {
            long jSkip = reader.skip(n10);
            if (jSkip == 0) {
                throw new EOFException();
            }
            n10 -= jSkip;
        }
    }

    public static String k(Readable r10) throws IOException {
        return l(r10).toString();
    }

    private static StringBuilder l(Readable r10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        if (r10 instanceof Reader) {
            c((Reader) r10, sb2);
            return sb2;
        }
        b(r10, sb2);
        return sb2;
    }
}