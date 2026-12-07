package coil3.decode;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ'\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcoil3/decode/m;", "Ljava/io/InputStream;", "delegate", "<init>", "(Ljava/io/InputStream;)V", "", "bytesRead", "a", "(I)I", "read", "()I", "", "b", "([B)I", "off", "len", "([BII)I", "", "n", "skip", "(J)J", "available", "", "close", "()V", "Ljava/io/InputStream;", "I", "availableBytes", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final InputStream f68925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68926b = 1073741824;

    public m(@qd.l InputStream inputStream) {
        this.f68925a = inputStream;
    }

    private final int a(int i10) {
        if (i10 == -1) {
            this.f68926b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f68926b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f68925a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = this.f68925a.read();
        a(i10);
        return i10;
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.f68925a.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(@qd.l byte[] bArr) throws IOException {
        int i10 = this.f68925a.read(bArr);
        a(i10);
        return i10;
    }

    @Override // java.io.InputStream
    public int read(@qd.l byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f68925a.read(bArr, i10, i11);
        a(i12);
        return i12;
    }
}