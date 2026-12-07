package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0018\u0010&\u001a\u00060#j\u0002`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0018\u0010.\u001a\u00060*j\u0002`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lokio/b0;", "Lokio/c1;", "source", "<init>", "(Lokio/c1;)V", "", "b", "()V", "c", "Lokio/l;", "buffer", "", "offset", "byteCount", "d", "(Lokio/l;JJ)V", "", "name", "", "expected", "actual", "a", "(Ljava/lang/String;II)V", "sink", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "close", "", "B", "section", "Lokio/w0;", "Lokio/w0;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "Ljava/util/zip/Inflater;", "inflater", "Lokio/e0;", "Lokio/e0;", "inflaterSource", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,222:1\n1#2:223\n62#3:224\n62#3:226\n62#3:228\n62#3:229\n62#3:230\n62#3:232\n62#3:234\n204#4:225\n204#4:227\n204#4:231\n204#4:233\n89#5:235\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n103#1:224\n105#1:226\n117#1:228\n118#1:229\n120#1:230\n131#1:232\n142#1:234\n104#1:225\n115#1:227\n128#1:231\n139#1:233\n185#1:235\n*E\n"})
public final class b0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f115716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w0 f115717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Inflater f115718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e0 f115719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final CRC32 f115720e;

    public b0(@qd.l c1 source) {
        Intrinsics.p(source, "source");
        w0 w0Var = new w0(source);
        this.f115717b = w0Var;
        Inflater inflater = new Inflater(true);
        this.f115718c = inflater;
        this.f115719d = new e0((n) w0Var, inflater);
        this.f115720e = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, ": actual 0x");
        sbA.append(StringsKt.m4(i.v(i11), 8, '0'));
        sbA.append(" != expected 0x");
        sbA.append(StringsKt.m4(i.v(i10), 8, '0'));
        throw new IOException(sbA.toString());
    }

    private final void b() throws IOException {
        this.f115717b.M3(10L);
        byte bY = this.f115717b.f115980b.y(3L);
        boolean z10 = ((bY >> 1) & 1) == 1;
        if (z10) {
            d(this.f115717b.f115980b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f115717b.readShort());
        this.f115717b.skip(8L);
        if (((bY >> 2) & 1) == 1) {
            this.f115717b.M3(2L);
            if (z10) {
                d(this.f115717b.f115980b, 0L, 2L);
            }
            long jL1 = this.f115717b.f115980b.l1() & UShort.f107783d;
            this.f115717b.M3(jL1);
            if (z10) {
                d(this.f115717b.f115980b, 0L, jL1);
            }
            this.f115717b.skip(jL1);
        }
        if (((bY >> 3) & 1) == 1) {
            long jT1 = this.f115717b.t1((byte) 0);
            if (jT1 == -1) {
                throw new EOFException();
            }
            if (z10) {
                d(this.f115717b.f115980b, 0L, jT1 + 1);
            }
            this.f115717b.skip(jT1 + 1);
        }
        if (((bY >> 4) & 1) == 1) {
            long jT12 = this.f115717b.t1((byte) 0);
            if (jT12 == -1) {
                throw new EOFException();
            }
            if (z10) {
                d(this.f115717b.f115980b, 0L, jT12 + 1);
            }
            this.f115717b.skip(jT12 + 1);
        }
        if (z10) {
            a("FHCRC", this.f115717b.l1(), (short) this.f115720e.getValue());
            this.f115720e.reset();
        }
    }

    private final void c() throws IOException {
        a("CRC", this.f115717b.z4(), (int) this.f115720e.getValue());
        a("ISIZE", this.f115717b.z4(), (int) this.f115718c.getBytesWritten());
    }

    private final void d(l lVar, long j10, long j11) {
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        while (true) {
            int i10 = x0Var.f115989c;
            int i11 = x0Var.f115988b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) x0Var.f115988b) + j10);
            int iMin = (int) Math.min(x0Var.f115989c - i12, j11);
            this.f115720e.update(x0Var.f115987a, i12, iMin);
            j11 -= (long) iMin;
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j10 = 0;
        }
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) throws IOException {
        b0 b0Var;
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f115716a == 0) {
            b();
            this.f115716a = (byte) 1;
        }
        if (this.f115716a == 1) {
            long size = sink.size();
            long jD4 = this.f115719d.D4(sink, j10);
            if (jD4 != -1) {
                d(sink, size, jD4);
                return jD4;
            }
            b0Var = this;
            b0Var.f115716a = (byte) 2;
        } else {
            b0Var = this;
        }
        if (b0Var.f115716a == 2) {
            c();
            b0Var.f115716a = (byte) 3;
            if (!b0Var.f115717b.c4()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115717b.f115979a.I();
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115719d.close();
    }
}