package com.google.common.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: FileBackedOutputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
@com.google.common.annotations.a
public final class s extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f84267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f84268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.a("this")
    private OutputStream f84269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.a("this")
    @tb.a
    private c f84270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z5.a("this")
    @tb.a
    private File f84271f;

    /* JADX INFO: compiled from: FileBackedOutputStream.java */
    class a extends f {
        a() {
        }

        protected void finalize() {
            try {
                s.this.reset();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return s.this.d();
        }
    }

    /* JADX INFO: compiled from: FileBackedOutputStream.java */
    class b extends f {
        b() {
        }

        @Override // com.google.common.io.f
        public InputStream m() throws IOException {
            return s.this.d();
        }
    }

    /* JADX INFO: compiled from: FileBackedOutputStream.java */
    private static class c extends ByteArrayOutputStream {
        private c() {
        }

        byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }

        c(a aVar) {
        }
    }

    public s(int fileThreshold) {
        this(fileThreshold, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized InputStream d() throws IOException {
        if (this.f84271f != null) {
            return new FileInputStream(this.f84271f);
        }
        Objects.requireNonNull(this.f84270e);
        return new ByteArrayInputStream(this.f84270e.a(), 0, this.f84270e.getCount());
    }

    @z5.a("this")
    private void e(int len) throws IOException {
        c cVar = this.f84270e;
        if (cVar == null || cVar.getCount() + len <= this.f84266a) {
            return;
        }
        File fileB = j0.f84240a.b("FileBackedOutputStream");
        if (this.f84267b) {
            fileB.deleteOnExit();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileB);
            fileOutputStream.write(this.f84270e.a(), 0, this.f84270e.getCount());
            fileOutputStream.flush();
            this.f84269d = fileOutputStream;
            this.f84271f = fileB;
            this.f84270e = null;
        } catch (IOException e10) {
            fileB.delete();
            throw e10;
        }
    }

    public f b() {
        return this.f84268c;
    }

    @com.google.common.annotations.e
    @tb.a
    synchronized File c() {
        return this.f84271f;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f84269d.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException {
        this.f84269d.flush();
    }

    public synchronized void reset() throws IOException {
        try {
            close();
            c cVar = this.f84270e;
            if (cVar == null) {
                this.f84270e = new c();
            } else {
                cVar.reset();
            }
            this.f84269d = this.f84270e;
            File file = this.f84271f;
            if (file != null) {
                this.f84271f = null;
                if (!file.delete()) {
                    throw new IOException("Could not delete: " + file);
                }
            }
        } catch (Throwable th) {
            if (this.f84270e == null) {
                this.f84270e = new c();
            } else {
                this.f84270e.reset();
            }
            this.f84269d = this.f84270e;
            File file2 = this.f84271f;
            if (file2 != null) {
                this.f84271f = null;
                if (!file2.delete()) {
                    throw new IOException("Could not delete: " + file2);
                }
            }
            throw th;
        } finally {
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int b10) throws IOException {
        e(1);
        this.f84269d.write(b10);
    }

    public s(int fileThreshold, boolean resetOnFinalize) {
        com.google.common.base.j0.k(fileThreshold >= 0, "fileThreshold must be non-negative, but was %s", fileThreshold);
        this.f84266a = fileThreshold;
        this.f84267b = resetOnFinalize;
        c cVar = new c();
        this.f84270e = cVar;
        this.f84269d = cVar;
        if (resetOnFinalize) {
            this.f84268c = new a();
        } else {
            this.f84268c = new b();
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b10) throws IOException {
        write(b10, 0, b10.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b10, int off, int len) throws IOException {
        e(len);
        this.f84269d.write(b10, off, len);
    }
}