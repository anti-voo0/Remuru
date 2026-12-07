package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.a1;
import okio.l;
import okio.o;
import okio.r;
import qd.l;

/* JADX INFO: compiled from: MessageDeflater.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/ws/a;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lokio/l;", "Lokio/o;", "suffix", "b", "(Lokio/l;Lokio/o;)Z", "buffer", "", "a", "(Lokio/l;)V", "close", "()V", "Z", "Lokio/l;", "deflatedBytes", "Ljava/util/zip/Deflater;", "c", "Ljava/util/zip/Deflater;", "deflater", "Lokio/r;", "d", "Lokio/r;", "deflaterSink", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final okio.l f115448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Deflater f115449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final r f115450d;

    public a(boolean z10) {
        this.f115447a = z10;
        okio.l lVar = new okio.l();
        this.f115448b = lVar;
        Deflater deflater = new Deflater(-1, true);
        this.f115449c = deflater;
        this.f115450d = new r((a1) lVar, deflater);
    }

    private final boolean b(okio.l lVar, o oVar) {
        return lVar.Y0(lVar.size() - ((long) oVar.s()), oVar);
    }

    public final void a(@l okio.l buffer) throws IOException {
        Intrinsics.p(buffer, "buffer");
        if (this.f115448b.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f115447a) {
            this.f115449c.reset();
        }
        this.f115450d.m3(buffer, buffer.size());
        this.f115450d.flush();
        if (b(this.f115448b, b.f115451a)) {
            long size = this.f115448b.size() - ((long) 4);
            l.a aVarP = okio.l.P(this.f115448b, null, 1, null);
            try {
                aVarP.d(size);
                aVarP.close();
            } finally {
            }
        } else {
            this.f115448b.p0(0);
        }
        okio.l lVar = this.f115448b;
        buffer.m3(lVar, lVar.size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f115450d.close();
    }
}