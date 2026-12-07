package kotlin.io.encoding;

import androidx.camera.camera2.internal.i1;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Base64IOStream.kt */
/* JADX INFO: loaded from: classes7.dex */
@ExperimentalEncodingApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0016\u0010,\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010/\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019¨\u00060"}, d2 = {"Lkotlin/io/encoding/a;", "Ljava/io/InputStream;", "input", "Lkotlin/io/encoding/Base64;", "base64", "<init>", "(Ljava/io/InputStream;Lkotlin/io/encoding/Base64;)V", "", "dst", "", "dstOffset", "dstEndIndex", "symbolBufferLength", "b", "([BIII)I", "length", "", "a", "([BII)V", "f", "()V", "g", "d", "(I)I", "e", "()I", "read", "destination", "offset", "([BII)I", "close", "Ljava/io/InputStream;", "Lkotlin/io/encoding/Base64;", "", "c", "Z", "isClosed", "isEOF", "[B", "singleByteBuffer", "symbolBuffer", "byteBuffer", "h", "I", "byteBufferStartIndex", "i", "byteBufferEndIndex", "byteBufferLength", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class a extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final InputStream f108146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Base64 f108147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f108148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f108149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final byte[] f108150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final byte[] f108151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final byte[] f108152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f108153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f108154i;

    public a(@l InputStream input, @l Base64 base64) {
        Intrinsics.p(input, "input");
        Intrinsics.p(base64, "base64");
        this.f108146a = input;
        this.f108147b = base64;
        this.f108150e = new byte[1];
        this.f108151f = new byte[1024];
        this.f108152g = new byte[1024];
    }

    private final void a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f108152g;
        int i12 = this.f108153h;
        ArraysKt.v0(bArr2, bArr, i10, i12, i12 + i11);
        this.f108153h += i11;
        f();
    }

    private final int b(byte[] bArr, int i10, int i11, int i12) {
        int i13 = this.f108154i;
        this.f108154i = i13 + this.f108147b.p(this.f108151f, this.f108152g, i13, 0, i12);
        int iMin = Math.min(c(), i11 - i10);
        a(bArr, i10, iMin);
        g();
        return iMin;
    }

    private final int c() {
        return this.f108154i - this.f108153h;
    }

    private final int d(int i10) throws IOException {
        this.f108151f[i10] = 61;
        if ((i10 & 3) != 2) {
            return i10 + 1;
        }
        int iE = e();
        if (iE >= 0) {
            this.f108151f[i10 + 1] = (byte) iE;
        }
        return i10 + 2;
    }

    private final int e() throws IOException {
        int i10;
        if (!this.f108147b.H()) {
            return this.f108146a.read();
        }
        do {
            i10 = this.f108146a.read();
            if (i10 == -1) {
                break;
            }
        } while (!Base64Kt.e(i10));
        return i10;
    }

    private final void f() {
        if (this.f108153h == this.f108154i) {
            this.f108153h = 0;
            this.f108154i = 0;
        }
    }

    private final void g() {
        byte[] bArr = this.f108152g;
        int length = bArr.length;
        int i10 = this.f108154i;
        if ((this.f108151f.length / 4) * 3 > length - i10) {
            ArraysKt.v0(bArr, bArr, 0, this.f108153h, i10);
            this.f108154i -= this.f108153h;
            this.f108153h = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f108148c) {
            return;
        }
        this.f108148c = true;
        this.f108146a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = this.f108153h;
        if (i10 < this.f108154i) {
            int i11 = this.f108152g[i10] & 255;
            this.f108153h = i10 + 1;
            f();
            return i11;
        }
        int i12 = read(this.f108150e, 0, 1);
        if (i12 == -1) {
            return -1;
        }
        if (i12 == 1) {
            return this.f108150e[0] & 255;
        }
        throw new IllegalStateException("Unreachable");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r3 != r11) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r4 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        return r3 - r11;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(@l byte[] destination, int i10, int i11) throws IOException {
        int i12;
        boolean z10;
        Intrinsics.p(destination, "destination");
        if (i10 >= 0 && i11 >= 0 && (i12 = i10 + i11) <= destination.length) {
            if (!this.f108148c) {
                if (this.f108149d) {
                    return -1;
                }
                if (i11 == 0) {
                    return 0;
                }
                if (c() >= i11) {
                    a(destination, i10, i11);
                    return i11;
                }
                int iC = (((i11 - c()) + 2) / 3) * 4;
                int iB = i10;
                while (true) {
                    boolean z11 = this.f108149d;
                    if (z11 || iC <= 0) {
                        break;
                    }
                    int iMin = Math.min(this.f108151f.length, iC);
                    int iD = 0;
                    while (true) {
                        z10 = this.f108149d;
                        if (z10 || iD >= iMin) {
                            break;
                        }
                        int iE = e();
                        if (iE == -1) {
                            this.f108149d = true;
                        } else if (iE != 61) {
                            this.f108151f[iD] = (byte) iE;
                            iD++;
                        } else {
                            iD = d(iD);
                            this.f108149d = true;
                        }
                    }
                    if (!z10 && iD != iMin) {
                        throw new IllegalStateException("Check failed.");
                    }
                    iC -= iD;
                    iB += b(destination, iB, i12, iD);
                }
            } else {
                throw new IOException("The input stream is closed.");
            }
        } else {
            StringBuilder sbA = i1.a("offset: ", i10, ", length: ", i11, ", buffer size: ");
            sbA.append(destination.length);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
    }
}