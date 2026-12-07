package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lokio/r0;", "Lokio/a1;", "Ljava/io/OutputStream;", "out", "Lokio/f1;", "timeout", "<init>", "(Ljava/io/OutputStream;Lokio/f1;)V", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "I", "()Lokio/f1;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/OutputStream;", "b", "Lokio/f1;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmOkio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,236:1\n86#2:237\n*S KotlinDebug\n*F\n+ 1 JvmOkio.kt\nokio/OutputStreamSink\n*L\n55#1:237\n*E\n"})
final class r0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final OutputStream f115926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f1 f115927b;

    public r0(@qd.l OutputStream out, @qd.l f1 timeout) {
        Intrinsics.p(out, "out");
        Intrinsics.p(timeout, "timeout");
        this.f115926a = out;
        this.f115927b = timeout;
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115927b;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115926a.close();
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
        this.f115926a.flush();
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        i.e(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f115927b.j();
            x0 x0Var = source.f115892a;
            Intrinsics.m(x0Var);
            int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
            this.f115926a.write(x0Var.f115987a, x0Var.f115988b, iMin);
            x0Var.f115988b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.a0(source.size() - j11);
            if (x0Var.f115988b == x0Var.f115989c) {
                source.f115892a = x0Var.b();
                y0.d(x0Var);
            }
        }
    }

    @qd.l
    public String toString() {
        return "sink(" + this.f115926a + ')';
    }
}