package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DeflaterSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lokio/r;", "Lokio/a1;", "Lokio/m;", "sink", "Ljava/util/zip/Deflater;", "deflater", "<init>", "(Lokio/m;Ljava/util/zip/Deflater;)V", "(Lokio/a1;Ljava/util/zip/Deflater;)V", "", "syncFlush", "", "a", "(Z)V", "Lokio/l;", "source", "", "byteCount", "m3", "(Lokio/l;J)V", "flush", "()V", "b", "close", "Lokio/f1;", "I", "()Lokio/f1;", "", "toString", "()Ljava/lang/String;", "Lokio/m;", "Ljava/util/zip/Deflater;", "c", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeflaterSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,135:1\n86#2:136\n*S KotlinDebug\n*F\n+ 1 DeflaterSink.kt\nokio/DeflaterSink\n*L\n38#1:136\n*E\n"})
public final class r implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m f115923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Deflater f115924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f115925c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(@qd.l a1 sink, @qd.l Deflater deflater) {
        this(o0.b(sink), deflater);
        Intrinsics.p(sink, "sink");
        Intrinsics.p(deflater, "deflater");
    }

    private final void a(boolean z10) throws IOException {
        x0 x0VarG0;
        int iDeflate;
        l buffer = this.f115923a.getBuffer();
        while (true) {
            x0VarG0 = buffer.g0(1);
            if (z10) {
                try {
                    Deflater deflater = this.f115924b;
                    byte[] bArr = x0VarG0.f115987a;
                    int i10 = x0VarG0.f115989c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f115924b;
                byte[] bArr2 = x0VarG0.f115987a;
                int i11 = x0VarG0.f115989c;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                x0VarG0.f115989c += iDeflate;
                buffer.a0(buffer.size() + ((long) iDeflate));
                this.f115923a.W2();
            } else if (this.f115924b.needsInput()) {
                break;
            }
        }
        if (x0VarG0.f115988b == x0VarG0.f115989c) {
            buffer.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
        }
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115923a.I();
    }

    public final void b() throws IOException {
        this.f115924b.finish();
        a(false);
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f115925c) {
            return;
        }
        try {
            b();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f115924b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f115923a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f115925c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f115923a.flush();
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        i.e(source.size(), 0L, j10);
        while (j10 > 0) {
            x0 x0Var = source.f115892a;
            Intrinsics.m(x0Var);
            int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
            this.f115924b.setInput(x0Var.f115987a, x0Var.f115988b, iMin);
            a(false);
            long j11 = iMin;
            source.a0(source.size() - j11);
            int i10 = x0Var.f115988b + iMin;
            x0Var.f115988b = i10;
            if (i10 == x0Var.f115989c) {
                source.f115892a = x0Var.b();
                y0.d(x0Var);
            }
            j10 -= j11;
        }
    }

    @qd.l
    public String toString() {
        return "DeflaterSink(" + this.f115923a + ')';
    }

    public r(@qd.l m sink, @qd.l Deflater deflater) {
        Intrinsics.p(sink, "sink");
        Intrinsics.p(deflater, "deflater");
        this.f115923a = sink;
        this.f115924b = deflater;
    }
}