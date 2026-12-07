package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GzipSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0007J\u0013\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u001b\u0010\u001d\u001a\u00060\u0015j\u0002`\u00168G¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0018R\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0018\u0010(\u001a\u00060$j\u0002`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lokio/a0;", "Lokio/a1;", "sink", "<init>", "(Lokio/a1;)V", "", "d", "()V", "Lokio/l;", "buffer", "", "byteCount", "c", "(Lokio/l;J)V", "source", "m3", "flush", "Lokio/f1;", "I", "()Lokio/f1;", "close", "Ljava/util/zip/Deflater;", "Lokio/Deflater;", "a", "()Ljava/util/zip/Deflater;", "Lokio/v0;", "Lokio/v0;", "b", "Ljava/util/zip/Deflater;", "deflater", "Lokio/r;", "Lokio/r;", "deflaterSink", "", "Z", "closed", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "e", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,152:1\n51#2:153\n1#3:154\n86#4:155\n*S KotlinDebug\n*F\n+ 1 GzipSink.kt\nokio/GzipSink\n*L\n62#1:153\n130#1:155\n*E\n"})
public final class a0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v0 f115711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Deflater f115712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final r f115713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f115714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final CRC32 f115715e;

    public a0(@qd.l a1 sink) {
        Intrinsics.p(sink, "sink");
        v0 v0Var = new v0(sink);
        this.f115711a = v0Var;
        Deflater deflater = new Deflater(okio.internal.o.b(), true);
        this.f115712b = deflater;
        this.f115713c = new r((m) v0Var, deflater);
        this.f115715e = new CRC32();
        l lVar = v0Var.f115974b;
        lVar.M0(8075);
        lVar.p0(8);
        lVar.p0(0);
        lVar.v0(0);
        lVar.p0(0);
        lVar.p0(0);
    }

    private final void c(l lVar, long j10) {
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
            this.f115715e.update(x0Var.f115987a, x0Var.f115988b, iMin);
            j10 -= (long) iMin;
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
        }
    }

    private final void d() throws IOException {
        this.f115711a.P1((int) this.f115715e.getValue());
        this.f115711a.P1((int) this.f115712b.getBytesRead());
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115711a.f115973a.I();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "deflater", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_deflater")
    public final Deflater a() {
        return this.f115712b;
    }

    @qd.l
    @JvmName(name = "deflater")
    public final Deflater b() {
        return this.f115712b;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f115714d) {
            return;
        }
        try {
            this.f115713c.b();
            d();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f115712b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f115711a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f115714d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
        this.f115713c.flush();
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (j10 == 0) {
            return;
        }
        c(source, j10);
        this.f115713c.m3(source, j10);
    }
}