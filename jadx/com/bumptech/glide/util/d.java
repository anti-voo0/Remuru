package com.bumptech.glide.util;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionCatchingInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue<d> f76128c = m.f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f76129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f76130b;

    d() {
    }

    static void a() {
        while (true) {
            Queue<d> queue = f76128c;
            if (queue.isEmpty()) {
                return;
            } else {
                queue.remove();
            }
        }
    }

    @o0
    public static d c(@o0 InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = f76128c;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.d(inputStream);
        return dVarPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f76129a.available();
    }

    @q0
    public IOException b() {
        return this.f76130b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f76129a.close();
    }

    void d(@o0 InputStream inputStream) {
        this.f76129a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f76129a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f76129a.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f76129a.read(bArr);
        } catch (IOException e10) {
            this.f76130b = e10;
            return -1;
        }
    }

    public void release() {
        this.f76130b = null;
        this.f76129a = null;
        Queue<d> queue = f76128c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f76129a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        try {
            return this.f76129a.skip(j10);
        } catch (IOException e10) {
            this.f76130b = e10;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f76129a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f76130b = e10;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f76129a.read();
        } catch (IOException e10) {
            this.f76130b = e10;
            return -1;
        }
    }
}