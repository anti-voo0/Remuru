package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: compiled from: FileWriterWithEncoding.java */
/* JADX INFO: loaded from: classes7.dex */
public class h extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f116308a;

    public h(String str, String str2) throws IOException {
        this(new File(str), str2, false);
    }

    private static Writer a(File file, Object obj, boolean z10) throws IOException {
        FileOutputStream fileOutputStream;
        if (file == null) {
            throw new NullPointerException("File is missing");
        }
        if (obj == null) {
            throw new NullPointerException("Encoding is missing");
        }
        boolean zExists = file.exists();
        try {
            fileOutputStream = new FileOutputStream(file, z10);
        } catch (IOException e10) {
            e = e10;
            fileOutputStream = null;
        } catch (RuntimeException e11) {
            e = e11;
            fileOutputStream = null;
        }
        try {
            return obj instanceof Charset ? new OutputStreamWriter(fileOutputStream, (Charset) obj) : obj instanceof CharsetEncoder ? new OutputStreamWriter(fileOutputStream, (CharsetEncoder) obj) : new OutputStreamWriter(fileOutputStream, (String) obj);
        } catch (IOException e12) {
            e = e12;
            org.apache.commons.io.m.f(null);
            org.apache.commons.io.m.b(fileOutputStream);
            if (!zExists) {
                org.apache.commons.io.i.A(file);
            }
            throw e;
        } catch (RuntimeException e13) {
            e = e13;
            org.apache.commons.io.m.f(null);
            org.apache.commons.io.m.b(fileOutputStream);
            if (!zExists) {
                org.apache.commons.io.i.A(file);
            }
            throw e;
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116308a.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.f116308a.flush();
    }

    @Override // java.io.Writer
    public void write(int i10) throws IOException {
        this.f116308a.write(i10);
    }

    public h(String str, String str2, boolean z10) throws IOException {
        this(new File(str), str2, z10);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.f116308a.write(cArr);
    }

    public h(String str, Charset charset) throws IOException {
        this(new File(str), charset, false);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        this.f116308a.write(cArr, i10, i11);
    }

    public h(String str, Charset charset, boolean z10) throws IOException {
        this(new File(str), charset, z10);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.f116308a.write(str);
    }

    public h(String str, CharsetEncoder charsetEncoder) throws IOException {
        this(new File(str), charsetEncoder, false);
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) throws IOException {
        this.f116308a.write(str, i10, i11);
    }

    public h(String str, CharsetEncoder charsetEncoder, boolean z10) throws IOException {
        this(new File(str), charsetEncoder, z10);
    }

    public h(File file, String str) throws IOException {
        this(file, str, false);
    }

    public h(File file, String str, boolean z10) throws IOException {
        this.f116308a = a(file, str, z10);
    }

    public h(File file, Charset charset) throws IOException {
        this(file, charset, false);
    }

    public h(File file, Charset charset, boolean z10) throws IOException {
        this.f116308a = a(file, charset, z10);
    }

    public h(File file, CharsetEncoder charsetEncoder) throws IOException {
        this(file, charsetEncoder, false);
    }

    public h(File file, CharsetEncoder charsetEncoder, boolean z10) throws IOException {
        this.f116308a = a(file, charsetEncoder, z10);
    }
}