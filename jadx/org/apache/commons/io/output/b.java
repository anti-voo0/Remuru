package org.apache.commons.io.output;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ByteArrayOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f116292f = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<byte[]> f116293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f116296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116297e;

    public b() {
        this(1024);
    }

    private void a(int i10) {
        if (this.f116294b < this.f116293a.size() - 1) {
            this.f116295c += this.f116296d.length;
            int i11 = this.f116294b + 1;
            this.f116294b = i11;
            this.f116296d = this.f116293a.get(i11);
            return;
        }
        byte[] bArr = this.f116296d;
        if (bArr == null) {
            this.f116295c = 0;
        } else {
            i10 = Math.max(bArr.length << 1, i10 - this.f116295c);
            this.f116295c += this.f116296d.length;
        }
        this.f116294b++;
        byte[] bArr2 = new byte[i10];
        this.f116296d = bArr2;
        this.f116293a.add(bArr2);
    }

    private InputStream c() {
        int i10 = this.f116297e;
        if (i10 == 0) {
            return new org.apache.commons.io.input.i();
        }
        ArrayList arrayList = new ArrayList(this.f116293a.size());
        for (byte[] bArr : this.f116293a) {
            int iMin = Math.min(bArr.length, i10);
            arrayList.add(new ByteArrayInputStream(bArr, 0, iMin));
            i10 -= iMin;
            if (i10 == 0) {
                break;
            }
        }
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    public static InputStream d(InputStream inputStream) throws IOException {
        b bVar = new b();
        bVar.g(inputStream);
        return bVar.c();
    }

    public synchronized int b() {
        return this.f116297e;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public synchronized byte[] e() {
        int i10 = this.f116297e;
        if (i10 == 0) {
            return f116292f;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (byte[] bArr2 : this.f116293a) {
            int iMin = Math.min(bArr2.length, i10);
            System.arraycopy(bArr2, 0, bArr, i11, iMin);
            i11 += iMin;
            i10 -= iMin;
            if (i10 == 0) {
                break;
            }
        }
        return bArr;
    }

    public String f(String str) throws UnsupportedEncodingException {
        return new String(e(), str);
    }

    public synchronized int g(InputStream inputStream) throws IOException {
        int i10;
        try {
            int i11 = this.f116297e - this.f116295c;
            byte[] bArr = this.f116296d;
            int i12 = inputStream.read(bArr, i11, bArr.length - i11);
            i10 = 0;
            while (i12 != -1) {
                i10 += i12;
                i11 += i12;
                this.f116297e += i12;
                byte[] bArr2 = this.f116296d;
                if (i11 == bArr2.length) {
                    a(bArr2.length);
                    i11 = 0;
                }
                byte[] bArr3 = this.f116296d;
                i12 = inputStream.read(bArr3, i11, bArr3.length - i11);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i10;
    }

    public synchronized void h(OutputStream outputStream) throws IOException {
        int i10 = this.f116297e;
        for (byte[] bArr : this.f116293a) {
            int iMin = Math.min(bArr.length, i10);
            outputStream.write(bArr, 0, iMin);
            i10 -= iMin;
            if (i10 == 0) {
                break;
            }
        }
    }

    public synchronized void reset() {
        this.f116297e = 0;
        this.f116295c = 0;
        this.f116294b = 0;
        this.f116296d = this.f116293a.get(0);
    }

    public String toString() {
        return new String(e());
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) > bArr.length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return;
        }
        synchronized (this) {
            try {
                int i13 = this.f116297e;
                int i14 = i13 + i11;
                int i15 = i13 - this.f116295c;
                while (i11 > 0) {
                    int iMin = Math.min(i11, this.f116296d.length - i15);
                    System.arraycopy(bArr, i12 - i11, this.f116296d, i15, iMin);
                    i11 -= iMin;
                    if (i11 > 0) {
                        a(i14);
                        i15 = 0;
                    }
                }
                this.f116297e = i14;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(int i10) {
        this.f116293a = new ArrayList();
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Negative initial size: ", i10));
        }
        synchronized (this) {
            a(i10);
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i10) {
        try {
            int i11 = this.f116297e;
            int i12 = i11 - this.f116295c;
            if (i12 == this.f116296d.length) {
                a(i11 + 1);
                i12 = 0;
            }
            this.f116296d[i12] = (byte) i10;
            this.f116297e++;
        } catch (Throwable th) {
            throw th;
        }
    }
}