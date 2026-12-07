package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: LockableFileWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class i extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f116309c = ".lck";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Writer f116310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f116311b;

    public i(String str) throws IOException {
        this(str, false, (String) null);
    }

    private void a() throws IOException {
        synchronized (i.class) {
            try {
                if (!this.f116311b.createNewFile()) {
                    throw new IOException("Can't write file, lock " + this.f116311b.getAbsolutePath() + " exists");
                }
                this.f116311b.deleteOnExit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Writer b(File file, Charset charset, boolean z10) throws IOException {
        FileOutputStream fileOutputStream;
        boolean zExists = file.exists();
        try {
            fileOutputStream = new FileOutputStream(file.getAbsolutePath(), z10);
            try {
                return new OutputStreamWriter(fileOutputStream, org.apache.commons.io.b.b(charset));
            } catch (IOException e10) {
                e = e10;
                org.apache.commons.io.m.f(null);
                org.apache.commons.io.m.b(fileOutputStream);
                org.apache.commons.io.i.A(this.f116311b);
                if (!zExists) {
                    org.apache.commons.io.i.A(file);
                }
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                org.apache.commons.io.m.f(null);
                org.apache.commons.io.m.b(fileOutputStream);
                org.apache.commons.io.i.A(this.f116311b);
                if (!zExists) {
                    org.apache.commons.io.i.A(file);
                }
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            fileOutputStream = null;
        } catch (RuntimeException e13) {
            e = e13;
            fileOutputStream = null;
        }
    }

    private void c(File file) throws IOException {
        if (!file.exists()) {
            throw new IOException("Could not find lockDir: " + file.getAbsolutePath());
        }
        if (file.canWrite()) {
            return;
        }
        throw new IOException("Could not write to lockDir: " + file.getAbsolutePath());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f116310a.close();
        } finally {
            this.f116311b.delete();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.f116310a.flush();
    }

    @Override // java.io.Writer
    public void write(int i10) throws IOException {
        this.f116310a.write(i10);
    }

    public i(String str, boolean z10) throws IOException {
        this(str, z10, (String) null);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.f116310a.write(cArr);
    }

    public i(String str, boolean z10, String str2) throws IOException {
        this(new File(str), z10, str2);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        this.f116310a.write(cArr, i10, i11);
    }

    public i(File file) throws IOException {
        this(file, false, (String) null);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.f116310a.write(str);
    }

    public i(File file, boolean z10) throws IOException {
        this(file, z10, (String) null);
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) throws IOException {
        this.f116310a.write(str, i10, i11);
    }

    public i(File file, boolean z10, String str) throws IOException {
        this(file, Charset.defaultCharset(), z10, str);
    }

    public i(File file, Charset charset) throws IOException {
        this(file, charset, false, (String) null);
    }

    public i(File file, String str) throws IOException {
        this(file, str, false, (String) null);
    }

    public i(File file, Charset charset, boolean z10, String str) throws IOException {
        File absoluteFile = file.getAbsoluteFile();
        if (absoluteFile.getParentFile() != null) {
            org.apache.commons.io.i.G(absoluteFile.getParentFile());
        }
        if (!absoluteFile.isDirectory()) {
            File file2 = new File(str == null ? System.getProperty("java.io.tmpdir") : str);
            org.apache.commons.io.i.G(file2);
            c(file2);
            this.f116311b = new File(file2, absoluteFile.getName() + ".lck");
            a();
            this.f116310a = b(absoluteFile, charset, z10);
            return;
        }
        throw new IOException("File specified is a directory");
    }

    public i(File file, String str, boolean z10, String str2) throws IOException {
        this(file, org.apache.commons.io.b.a(str), z10, str2);
    }
}