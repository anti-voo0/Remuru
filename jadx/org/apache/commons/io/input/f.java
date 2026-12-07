package org.apache.commons.io.input;

import java.io.Reader;
import java.io.Serializable;

/* JADX INFO: compiled from: CharSequenceReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class f extends Reader implements Serializable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f116164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116166c;

    public f(String str) {
        this.f116164a = str == null ? "" : str;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f116165b = 0;
        this.f116166c = 0;
    }

    @Override // java.io.Reader
    public void mark(int i10) {
        this.f116166c = this.f116165b;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read() {
        if (this.f116165b >= this.f116164a.length()) {
            return -1;
        }
        CharSequence charSequence = this.f116164a;
        int i10 = this.f116165b;
        this.f116165b = i10 + 1;
        return charSequence.charAt(i10);
    }

    @Override // java.io.Reader
    public void reset() {
        this.f116165b = this.f116166c;
    }

    @Override // java.io.Reader
    public long skip(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Number of characters to skip is less than zero: ", j10));
        }
        if (this.f116165b >= this.f116164a.length()) {
            return -1L;
        }
        int iMin = (int) Math.min(this.f116164a.length(), ((long) this.f116165b) + j10);
        int i10 = iMin - this.f116165b;
        this.f116165b = iMin;
        return i10;
    }

    public String toString() {
        return this.f116164a.toString();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        if (this.f116165b >= this.f116164a.length()) {
            return -1;
        }
        if (cArr != null) {
            if (i11 < 0 || i10 < 0 || i10 + i11 > cArr.length) {
                StringBuilder sb2 = new StringBuilder("Array Size=");
                androidx.compose.ui.spatial.d.a(sb2, cArr.length, ", offset=", i10, ", length=");
                sb2.append(i11);
                throw new IndexOutOfBoundsException(sb2.toString());
            }
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = read();
                if (i14 == -1) {
                    break;
                }
                cArr[i10 + i13] = (char) i14;
                i12++;
            }
            return i12;
        }
        throw new NullPointerException("Character array is missing");
    }
}