package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ControllableInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f116817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f116819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f116820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f116822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f116823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f116824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private org.jsoup.c<?> f116825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Object f116826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f116827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f116828l;

    private a(n nVar, int i10) {
        super(nVar);
        this.f116820d = 0L;
        this.f116824h = true;
        this.f116827k = -1;
        this.f116828l = 0;
        org.jsoup.helper.k.j(i10 >= 0);
        this.f116817a = nVar;
        this.f116818b = i10;
        this.f116821e = i10;
        this.f116822f = -1;
        this.f116819c = System.nanoTime();
    }

    private void c() {
        if (this.f116825i == null) {
            return;
        }
        int i10 = this.f116827k;
        float fMin = i10 > 0 ? Math.min(100.0f, (this.f116828l * 100.0f) / i10) : 0.0f;
        this.f116825i.a(this.f116828l, this.f116827k, fMin, this.f116826j);
        if (fMin == 100.0f) {
            this.f116825i = null;
        }
    }

    private boolean d() {
        return this.f116820d != 0 && System.nanoTime() - this.f116819c > this.f116820d;
    }

    public static ByteBuffer i(InputStream inputStream, int i10) throws IOException {
        int iMin;
        org.jsoup.helper.k.k(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
        org.jsoup.helper.k.q(inputStream);
        boolean z10 = i10 > 0;
        byte[] bArrB = n.f116853g.b();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(z10 ? Math.min(i10, 8192) : 8192);
        while (true) {
            if (z10) {
                try {
                    iMin = Math.min(i10, 8192);
                } catch (Throwable th) {
                    n.f116853g.d(bArrB);
                    throw th;
                }
            } else {
                iMin = 8192;
            }
            int i11 = inputStream.read(bArrB, 0, iMin);
            if (i11 != -1) {
                if (byteBufferAllocate.remaining() < i11) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate((int) Math.max(((double) byteBufferAllocate.capacity()) * 1.5d, byteBufferAllocate.capacity() + i11));
                    byteBufferAllocate.flip();
                    byteBufferAllocate2.put(byteBufferAllocate);
                    byteBufferAllocate = byteBufferAllocate2;
                }
                byteBufferAllocate.put(bArrB, 0, i11);
                if (z10 && (i10 = i10 - i11) <= 0) {
                    break;
                }
            } else {
                break;
            }
        }
        byteBufferAllocate.flip();
        n.f116853g.d(bArrB);
        return byteBufferAllocate;
    }

    public static a o(InputStream inputStream, int i10) {
        return inputStream instanceof a ? (a) inputStream : new a(new n(inputStream), i10);
    }

    public static a p(InputStream inputStream, int i10, int i11) {
        return o(inputStream, i11);
    }

    public void a(boolean z10) {
        this.f116824h = z10;
    }

    public boolean b() {
        return this.f116817a.b();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f116824h) {
            super.close();
        }
    }

    public BufferedInputStream e() {
        return new BufferedInputStream(this.f116817a);
    }

    public int f() {
        return this.f116818b;
    }

    public void g(int i10) {
        this.f116821e = (i10 - this.f116818b) + this.f116821e;
        this.f116818b = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <ProgressContext> a h(int i10, org.jsoup.c<ProgressContext> cVar, ProgressContext progresscontext) {
        org.jsoup.helper.k.q(cVar);
        org.jsoup.helper.k.q(progresscontext);
        this.f116827k = i10;
        this.f116825i = cVar;
        this.f116826j = progresscontext;
        return this;
    }

    public a k(long j10, long j11) {
        this.f116819c = j10;
        this.f116820d = j11 * 1000000;
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        super.mark(i10);
        this.f116822f = this.f116818b - this.f116821e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        if (this.f116828l == 0) {
            c();
        }
        boolean z10 = this.f116818b != 0;
        if (this.f116823g || (z10 && this.f116821e <= 0)) {
            return -1;
        }
        if (Thread.currentThread().isInterrupted()) {
            this.f116823g = true;
            return -1;
        }
        if (z10 && i11 > (i12 = this.f116821e)) {
            i11 = i12;
        }
        while (!d()) {
            try {
                int i13 = super.read(bArr, i10, i11);
                if (i13 == -1) {
                    this.f116827k = this.f116828l;
                } else {
                    this.f116821e -= i13;
                    this.f116828l += i13;
                }
                c();
                return i13;
            } catch (SocketTimeoutException e10) {
                if (d() || this.f116820d == 0) {
                    throw e10;
                }
            }
        }
        throw new SocketTimeoutException("Read timeout");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        int i10 = this.f116818b;
        int i11 = this.f116822f;
        this.f116821e = i10 - i11;
        this.f116828l = i11;
    }
}