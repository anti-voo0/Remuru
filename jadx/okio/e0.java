package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InflaterSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lokio/e0;", "Lokio/c1;", "Lokio/n;", "source", "Ljava/util/zip/Inflater;", "inflater", "<init>", "(Lokio/n;Ljava/util/zip/Inflater;)V", "(Lokio/c1;Ljava/util/zip/Inflater;)V", "", "c", "()V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "a", "", "b", "()Z", "Lokio/f1;", "I", "()Lokio/f1;", "close", "Lokio/n;", "Ljava/util/zip/Inflater;", "", "bufferBytesHeldByInflater", "d", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInflaterSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,132:1\n1#2:133\n86#3:134\n*S KotlinDebug\n*F\n+ 1 InflaterSource.kt\nokio/InflaterSource\n*L\n66#1:134\n*E\n"})
public final class e0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f115732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Inflater f115733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f115734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f115735d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e0(@qd.l c1 source, @qd.l Inflater inflater) {
        this(o0.c(source), inflater);
        Intrinsics.p(source, "source");
        Intrinsics.p(inflater, "inflater");
    }

    private final void c() throws IOException {
        int i10 = this.f115734c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f115733b.getRemaining();
        this.f115734c -= remaining;
        this.f115732a.skip(remaining);
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        do {
            long jA = a(sink, j10);
            if (jA > 0) {
                return jA;
            }
            if (this.f115733b.finished() || this.f115733b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f115732a.c4());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115732a.I();
    }

    public final long a(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (this.f115735d) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            x0 x0VarG0 = sink.g0(1);
            int iMin = (int) Math.min(j10, 8192 - x0VarG0.f115989c);
            b();
            int iInflate = this.f115733b.inflate(x0VarG0.f115987a, x0VarG0.f115989c, iMin);
            c();
            if (iInflate > 0) {
                x0VarG0.f115989c += iInflate;
                long j11 = iInflate;
                sink.a0(sink.size() + j11);
                return j11;
            }
            if (x0VarG0.f115988b == x0VarG0.f115989c) {
                sink.f115892a = x0VarG0.b();
                y0.d(x0VarG0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() throws IOException {
        if (!this.f115733b.needsInput()) {
            return false;
        }
        if (this.f115732a.c4()) {
            return true;
        }
        x0 x0Var = this.f115732a.getBuffer().f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115989c;
        int i11 = x0Var.f115988b;
        int i12 = i10 - i11;
        this.f115734c = i12;
        this.f115733b.setInput(x0Var.f115987a, i11, i12);
        return false;
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f115735d) {
            return;
        }
        this.f115733b.end();
        this.f115735d = true;
        this.f115732a.close();
    }

    public e0(@qd.l n source, @qd.l Inflater inflater) {
        Intrinsics.p(source, "source");
        Intrinsics.p(inflater, "inflater");
        this.f115732a = source;
        this.f115733b = inflater;
    }
}