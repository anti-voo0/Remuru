package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.c1;
import okio.e0;
import qd.l;

/* JADX INFO: compiled from: MessageInflater.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/ws/c;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lokio/l;", "buffer", "", "a", "(Lokio/l;)V", "close", "()V", "Z", "b", "Lokio/l;", "deflatedBytes", "Ljava/util/zip/Inflater;", "c", "Ljava/util/zip/Inflater;", "inflater", "Lokio/e0;", "d", "Lokio/e0;", "inflaterSource", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final okio.l f115454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Inflater f115455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final e0 f115456d;

    public c(boolean z10) {
        this.f115453a = z10;
        okio.l lVar = new okio.l();
        this.f115454b = lVar;
        Inflater inflater = new Inflater(true);
        this.f115455c = inflater;
        this.f115456d = new e0((c1) lVar, inflater);
    }

    public final void a(@l okio.l buffer) throws IOException {
        Intrinsics.p(buffer, "buffer");
        if (this.f115454b.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f115453a) {
            this.f115455c.reset();
        }
        this.f115454b.o3(buffer);
        this.f115454b.v0(65535);
        long size = this.f115454b.size() + this.f115455c.getBytesRead();
        do {
            this.f115456d.a(buffer, Long.MAX_VALUE);
        } while (this.f115455c.getBytesRead() < size);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115456d.close();
    }
}