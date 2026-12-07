package com.loc;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bn implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f91683a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f91684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Charset f91685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f91686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f91688f;

    public bn(InputStream inputStream, Charset charset) {
        this(inputStream, charset, (byte) 0);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f91684b;
        byte[] bArr = this.f91686d;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f91687e = 0;
        this.f91688f = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() throws IOException {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f91684b) {
            try {
                if (this.f91686d == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f91687e >= this.f91688f) {
                    b();
                }
                for (int i12 = this.f91687e; i12 != this.f91688f; i12++) {
                    byte[] bArr2 = this.f91686d;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f91687e;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f91685c.name());
                        this.f91687e = i12 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f91688f - this.f91687e) + 80) { // from class: com.loc.bn.1
                    @Override // java.io.ByteArrayOutputStream
                    public final String toString() {
                        int i14 = ((ByteArrayOutputStream) this).count;
                        if (i14 > 0 && ((ByteArrayOutputStream) this).buf[i14 - 1] == 13) {
                            i14--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i14, bn.this.f91685c.name());
                        } catch (UnsupportedEncodingException e10) {
                            throw new AssertionError(e10);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.f91686d;
                    int i14 = this.f91687e;
                    byteArrayOutputStream.write(bArr3, i14, this.f91688f - i14);
                    this.f91688f = -1;
                    b();
                    i10 = this.f91687e;
                    while (i10 != this.f91688f) {
                        bArr = this.f91686d;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f91687e;
                if (i10 != i15) {
                    byteArrayOutputStream.write(bArr, i15, i10 - i15);
                }
                this.f91687e = i10 + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f91684b) {
            try {
                if (this.f91686d != null) {
                    this.f91686d = null;
                    this.f91684b.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private bn(InputStream inputStream, Charset charset, byte b10) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (!charset.equals(f91683a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f91684b = inputStream;
        this.f91685c = charset;
        this.f91686d = new byte[8192];
    }
}