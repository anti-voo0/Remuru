package androidx.media3.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: AtomicFile.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f48817c = "AtomicFile";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f48818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f48819b;

    /* JADX INFO: compiled from: AtomicFile.java */
    private static final class a extends OutputStream implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f48820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f48821b = false;

        public a(File file) throws FileNotFoundException {
            this.f48820a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f48821b) {
                return;
            }
            this.f48821b = true;
            flush();
            try {
                this.f48820a.getFD().sync();
            } catch (IOException e10) {
                c0.o("AtomicFile", "Failed to sync file descriptor:", e10);
            }
            this.f48820a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f48820a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f48820a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f48820a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f48820a.write(bArr, i10, i11);
        }
    }

    public b(File file) {
        this.f48818a = file;
        this.f48819b = new File(file.getPath() + ".bak");
    }

    private void e() {
        if (this.f48819b.exists()) {
            this.f48818a.delete();
            this.f48819b.renameTo(this.f48818a);
        }
    }

    public void a() {
        this.f48818a.delete();
        this.f48819b.delete();
    }

    public void b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f48819b.delete();
    }

    public boolean c() {
        return this.f48818a.exists() || this.f48819b.exists();
    }

    public InputStream d() throws FileNotFoundException {
        e();
        return new FileInputStream(this.f48818a);
    }

    public OutputStream f() throws IOException {
        if (this.f48818a.exists()) {
            if (this.f48819b.exists()) {
                this.f48818a.delete();
            } else if (!this.f48818a.renameTo(this.f48819b)) {
                c0.n("AtomicFile", "Couldn't rename file " + this.f48818a + " to backup file " + this.f48819b);
            }
        }
        try {
            return new a(this.f48818a);
        } catch (FileNotFoundException e10) {
            File parentFile = this.f48818a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f48818a, e10);
            }
            try {
                return new a(this.f48818a);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + this.f48818a, e11);
            }
        }
    }
}