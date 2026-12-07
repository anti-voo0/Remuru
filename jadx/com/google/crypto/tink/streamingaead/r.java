package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.x1;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InputStreamDecrypter.java */
/* JADX INFO: loaded from: classes5.dex */
final class r extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ub.a("this")
    boolean f87722a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ub.a("this")
    InputStream f87723b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ub.a("this")
    InputStream f87724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List<x1> f87725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f87726e;

    public r(List<x1> primitives, InputStream ciphertextStream, final byte[] associatedData) {
        this.f87725d = primitives;
        if (ciphertextStream.markSupported()) {
            this.f87724c = ciphertextStream;
        } else {
            this.f87724c = new BufferedInputStream(ciphertextStream);
        }
        this.f87724c.mark(Integer.MAX_VALUE);
        this.f87726e = (byte[]) associatedData.clone();
    }

    @ub.a("this")
    private void a() throws IOException {
        this.f87724c.mark(0);
    }

    @ub.a("this")
    private void b() throws IOException {
        this.f87724c.reset();
    }

    @Override // java.io.InputStream
    @ub.a("this")
    public synchronized int available() throws IOException {
        InputStream inputStream = this.f87723b;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    @ub.a("this")
    public synchronized void close() throws IOException {
        this.f87724c.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    @ub.a("this")
    public synchronized int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) != 1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    @ub.a("this")
    public synchronized int read(byte[] b10) throws IOException {
        return read(b10, 0, b10.length);
    }

    @Override // java.io.InputStream
    @ub.a("this")
    public synchronized int read(byte[] b10, int offset, int len) throws IOException {
        if (len == 0) {
            return 0;
        }
        InputStream inputStream = this.f87723b;
        if (inputStream != null) {
            return inputStream.read(b10, offset, len);
        }
        if (!this.f87722a) {
            this.f87722a = true;
            Iterator<x1> it = this.f87725d.iterator();
            while (it.hasNext()) {
                try {
                    try {
                        InputStream inputStreamE = it.next().e(this.f87724c, this.f87726e);
                        int i10 = inputStreamE.read(b10, offset, len);
                        if (i10 != 0) {
                            this.f87723b = inputStreamE;
                            a();
                            return i10;
                        }
                        throw new IOException("Could not read bytes from the ciphertext stream");
                    } catch (GeneralSecurityException unused) {
                        b();
                    }
                } catch (IOException unused2) {
                    b();
                }
            }
            throw new IOException("No matching key found for the ciphertext in the stream.");
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
    }
}