package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: IterableByteBufferInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
class q1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f45043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f45044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45045c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f45049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f45050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f45051i;

    q1(Iterable<ByteBuffer> iterable) {
        this.f45043a = iterable.iterator();
        for (ByteBuffer byteBuffer : iterable) {
            this.f45045c++;
        }
        this.f45046d = -1;
        if (a()) {
            return;
        }
        this.f45044b = p1.f45014e;
        this.f45046d = 0;
        this.f45047e = 0;
        this.f45051i = 0L;
    }

    private boolean a() {
        this.f45046d++;
        if (!this.f45043a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f45043a.next();
        this.f45044b = next;
        this.f45047e = next.position();
        if (this.f45044b.hasArray()) {
            this.f45048f = true;
            this.f45049g = this.f45044b.array();
            this.f45050h = this.f45044b.arrayOffset();
        } else {
            this.f45048f = false;
            this.f45051i = q4.i(this.f45044b);
            this.f45049g = null;
        }
        return true;
    }

    private void b(int i10) {
        int i11 = this.f45047e + i10;
        this.f45047e = i11;
        if (i11 == this.f45044b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f45046d == this.f45045c) {
            return -1;
        }
        if (this.f45048f) {
            int i10 = this.f45049g[this.f45047e + this.f45050h] & 255;
            b(1);
            return i10;
        }
        int iY = q4.y(((long) this.f45047e) + this.f45051i) & 255;
        b(1);
        return iY;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f45046d == this.f45045c) {
            return -1;
        }
        int iLimit = this.f45044b.limit();
        int i12 = this.f45047e;
        int i13 = iLimit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f45048f) {
            System.arraycopy(this.f45049g, i12 + this.f45050h, bArr, i10, i11);
            b(i11);
            return i11;
        }
        int iPosition = this.f45044b.position();
        this.f45044b.position(this.f45047e);
        this.f45044b.get(bArr, i10, i11);
        this.f45044b.position(iPosition);
        b(i11);
        return i11;
    }
}