package kotlin.io.encoding;

import androidx.camera.camera2.internal.i1;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Base64IOStream.kt */
/* JADX INFO: loaded from: classes7.dex */
@ExperimentalEncodingApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010#\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001f¨\u0006("}, d2 = {"Lkotlin/io/encoding/b;", "Ljava/io/OutputStream;", "output", "Lkotlin/io/encoding/Base64;", "base64", "<init>", "(Ljava/io/OutputStream;Lkotlin/io/encoding/Base64;)V", "", "source", "", "startIndex", "endIndex", "b", "([BII)I", "", "c", "()V", "d", "a", "write", "(I)V", "offset", "length", "([BII)V", "flush", "close", "Ljava/io/OutputStream;", "Lkotlin/io/encoding/Base64;", "", "Z", "isClosed", "I", "lineLength", "e", "[B", "symbolBuffer", "f", "byteBuffer", "g", "byteBufferLength", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final OutputStream f108155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Base64 f108156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f108157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f108158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final byte[] f108159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final byte[] f108160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f108161g;

    public b(@l OutputStream output, @l Base64 base64) {
        Intrinsics.p(output, "output");
        Intrinsics.p(base64, "base64");
        this.f108155a = output;
        this.f108156b = base64;
        this.f108158d = base64.H() ? base64.E() : -1;
        this.f108159e = new byte[1024];
        this.f108160f = new byte[3];
    }

    private final void a() throws IOException {
        if (this.f108157c) {
            throw new IOException("The output stream is closed.");
        }
    }

    private final int b(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(3 - this.f108161g, i11 - i10);
        ArraysKt.v0(bArr, this.f108160f, this.f108161g, i10, i10 + iMin);
        int i12 = this.f108161g + iMin;
        this.f108161g = i12;
        if (i12 == 3) {
            c();
        }
        return iMin;
    }

    private final void c() {
        if (d(this.f108160f, 0, this.f108161g) != 4) {
            throw new IllegalStateException("Check failed.");
        }
        this.f108161g = 0;
    }

    private final int d(byte[] bArr, int i10, int i11) throws IOException {
        int iV = this.f108156b.v(bArr, this.f108159e, 0, i10, i11);
        if (this.f108158d == 0) {
            OutputStream outputStream = this.f108155a;
            Base64.f108125f.getClass();
            outputStream.write(Base64.b());
            this.f108158d = this.f108156b.E();
            if (iV > this.f108156b.E()) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.f108155a.write(this.f108159e, 0, iV);
        this.f108158d -= iV;
        return iV;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f108157c) {
            return;
        }
        this.f108157c = true;
        if (this.f108161g != 0) {
            c();
        }
        this.f108155a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f108155a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        a();
        byte[] bArr = this.f108160f;
        int i11 = this.f108161g;
        int i12 = i11 + 1;
        this.f108161g = i12;
        bArr[i11] = (byte) i10;
        if (i12 == 3) {
            c();
        }
    }

    @Override // java.io.OutputStream
    public void write(@l byte[] source, int i10, int i11) throws IOException {
        int i12;
        Intrinsics.p(source, "source");
        a();
        if (i10 < 0 || i11 < 0 || (i12 = i10 + i11) > source.length) {
            StringBuilder sbA = i1.a("offset: ", i10, ", length: ", i11, ", source size: ");
            sbA.append(source.length);
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 == 0) {
            return;
        }
        int i13 = this.f108161g;
        if (i13 < 3) {
            if (i13 != 0) {
                i10 += b(source, i10, i12);
                if (this.f108161g != 0) {
                    return;
                }
            }
            while (i10 + 3 <= i12) {
                int iMin = Math.min((this.f108156b.H() ? this.f108158d : this.f108159e.length) / 4, (i12 - i10) / 3);
                int i14 = (iMin * 3) + i10;
                if (d(source, i10, i14) != iMin * 4) {
                    throw new IllegalStateException("Check failed.");
                }
                i10 = i14;
            }
            ArraysKt.v0(source, this.f108160f, 0, i10, i12);
            this.f108161g = i12 - i10;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}