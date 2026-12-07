package com.bumptech.glide.util;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f76124c = "ContentLengthStream";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f76125d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f76126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f76127b;

    private c(@o0 InputStream inputStream, long j10) {
        super(inputStream);
        this.f76126a = j10;
    }

    private int a(int i10) throws IOException {
        if (i10 >= 0) {
            this.f76127b += i10;
            return i10;
        }
        if (this.f76126a - ((long) this.f76127b) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f76126a + ", but read: " + this.f76127b);
    }

    @o0
    public static InputStream b(@o0 InputStream inputStream, long j10) {
        return new c(inputStream, j10);
    }

    @o0
    public static InputStream c(@o0 InputStream inputStream, @q0 String str) {
        return new c(inputStream, d(str));
    }

    private static int d(@q0 String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            Log.isLoggable("ContentLengthStream", 3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f76126a - ((long) this.f76127b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i10;
        i10 = super.read();
        a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        i12 = super.read(bArr, i10, i11);
        a(i12);
        return i12;
    }
}