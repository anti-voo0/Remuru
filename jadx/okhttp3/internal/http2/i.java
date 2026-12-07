package okhttp3.internal.http2;

import androidx.collection.n3;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.c;
import okio.m;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0014J%\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u0010\u000eJ-\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0010J+\u0010?\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010BR\u0014\u0010D\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010CR\u0016\u0010G\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010BR\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\b?\u0010J\u001a\u0004\bE\u0010K¨\u0006M"}, d2 = {"Lokhttp3/internal/http2/i;", "Ljava/io/Closeable;", "Lokio/m;", "sink", "", "client", "<init>", "(Lokio/m;Z)V", "", "streamId", "", "byteCount", "", "i", "(IJ)V", "L0", "()V", "Lokhttp3/internal/http2/l;", "peerSettings", "a", "(Lokhttp3/internal/http2/l;)V", "promisedStreamId", "", "Lokhttp3/internal/http2/b;", "requestHeaders", "j", "(IILjava/util/List;)V", "flush", "Lokhttp3/internal/http2/a;", "errorCode", "g", "(ILokhttp3/internal/http2/a;)V", "J3", "()I", "outFinished", "Lokio/l;", "source", "S2", "(ZILokio/l;I)V", "flags", "buffer", "b", "(IILokio/l;I)V", "settings", "h", "ack", "payload1", "payload2", "l", "(ZII)V", "lastGoodStreamId", "", "debugData", "e", "(ILokhttp3/internal/http2/a;[B)V", "windowSizeIncrement", "q", "length", "type", "c", "(IIII)V", "close", "headerBlock", "f", "(ZILjava/util/List;)V", "Lokio/m;", "Z", "Lokio/l;", "hpackBuffer", "d", "I", "maxFrameSize", "closed", "Lokhttp3/internal/http2/c$b;", "Lokhttp3/internal/http2/c$b;", "()Lokhttp3/internal/http2/c$b;", "hpackWriter", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttp2Writer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Writer.kt\nokhttp3/internal/http2/Http2Writer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1#2:318\n*E\n"})
public final class i implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f115340g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f115341h = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m f115342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final okio.l f115344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f115345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f115346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final c.b f115347f;

    /* JADX INFO: compiled from: Http2Writer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lokhttp3/internal/http2/i$a;", "", "<init>", "()V", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "logger", "Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i(@qd.l m sink, boolean z10) {
        Intrinsics.p(sink, "sink");
        this.f115342a = sink;
        this.f115343b = z10;
        okio.l lVar = new okio.l();
        this.f115344c = lVar;
        this.f115345d = 16384;
        this.f115347f = new c.b(0, false, lVar, 3, null);
    }

    private final void i(int i10, long j10) throws IOException {
        while (j10 > 0) {
            long jMin = Math.min(this.f115345d, j10);
            j10 -= jMin;
            c(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f115342a.m3(this.f115344c, jMin);
        }
    }

    public final int J3() {
        return this.f115345d;
    }

    public final synchronized void L0() throws IOException {
        try {
            if (this.f115346e) {
                throw new IOException("closed");
            }
            if (this.f115343b) {
                Logger logger = f115341h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(gc.f.y(">> CONNECTION " + d.f115186b.u(), new Object[0]));
                }
                this.f115342a.v2(d.f115186b);
                this.f115342a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void S2(boolean z10, int i10, @qd.m okio.l lVar, int i11) throws IOException {
        if (this.f115346e) {
            throw new IOException("closed");
        }
        b(i10, z10 ? 1 : 0, lVar, i11);
    }

    public final synchronized void a(@qd.l l peerSettings) throws IOException {
        try {
            Intrinsics.p(peerSettings, "peerSettings");
            if (this.f115346e) {
                throw new IOException("closed");
            }
            this.f115345d = peerSettings.g(this.f115345d);
            if (peerSettings.d() != -1) {
                this.f115347f.e(peerSettings.d());
            }
            c(0, 0, 4, 1);
            this.f115342a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(int i10, int i11, @qd.m okio.l lVar, int i12) throws IOException {
        c(i10, i12, 0, i11);
        if (i12 > 0) {
            m mVar = this.f115342a;
            Intrinsics.m(lVar);
            mVar.m3(lVar, i12);
        }
    }

    public final void c(int i10, int i11, int i12, int i13) throws IOException {
        int i14;
        int i15;
        int i16;
        int i17;
        Logger logger = f115341h;
        if (logger.isLoggable(Level.FINE)) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            logger.fine(d.f115185a.c(false, i14, i15, i16, i17));
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.f115345d) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f115345d + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("reserved bit set: ", i14).toString());
        }
        gc.f.p0(this.f115342a, i15);
        this.f115342a.writeByte(i16 & 255);
        this.f115342a.writeByte(i17 & 255);
        this.f115342a.writeInt(Integer.MAX_VALUE & i14);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f115346e = true;
        this.f115342a.close();
    }

    @qd.l
    public final c.b d() {
        return this.f115347f;
    }

    public final synchronized void e(int i10, @qd.l okhttp3.internal.http2.a errorCode, @qd.l byte[] debugData) throws IOException {
        Intrinsics.p(errorCode, "errorCode");
        Intrinsics.p(debugData, "debugData");
        if (this.f115346e) {
            throw new IOException("closed");
        }
        if (errorCode.b() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        c(0, debugData.length + 8, 7, 0);
        this.f115342a.writeInt(i10);
        this.f115342a.writeInt(errorCode.b());
        if (debugData.length != 0) {
            this.f115342a.write(debugData);
        }
        this.f115342a.flush();
    }

    public final synchronized void f(boolean z10, int i10, @qd.l List<b> headerBlock) throws IOException {
        Intrinsics.p(headerBlock, "headerBlock");
        if (this.f115346e) {
            throw new IOException("closed");
        }
        this.f115347f.g(headerBlock);
        long size = this.f115344c.size();
        long jMin = Math.min(this.f115345d, size);
        int i11 = size == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        c(i10, (int) jMin, 1, i11);
        this.f115342a.m3(this.f115344c, jMin);
        if (size > jMin) {
            i(i10, size - jMin);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.f115346e) {
            throw new IOException("closed");
        }
        this.f115342a.flush();
    }

    public final synchronized void g(int i10, @qd.l okhttp3.internal.http2.a errorCode) throws IOException {
        Intrinsics.p(errorCode, "errorCode");
        if (this.f115346e) {
            throw new IOException("closed");
        }
        if (errorCode.b() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        c(i10, 4, 3, 0);
        this.f115342a.writeInt(errorCode.b());
        this.f115342a.flush();
    }

    public final synchronized void h(@qd.l l settings) throws IOException {
        try {
            Intrinsics.p(settings, "settings");
            if (this.f115346e) {
                throw new IOException("closed");
            }
            int i10 = 0;
            c(0, settings.l() * 6, 4, 0);
            while (i10 < 10) {
                if (settings.i(i10)) {
                    this.f115342a.writeShort(i10 != 4 ? i10 != 7 ? i10 : 4 : 3);
                    this.f115342a.writeInt(settings.b(i10));
                }
                i10++;
            }
            this.f115342a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(int i10, int i11, @qd.l List<b> requestHeaders) throws IOException {
        Intrinsics.p(requestHeaders, "requestHeaders");
        if (this.f115346e) {
            throw new IOException("closed");
        }
        this.f115347f.g(requestHeaders);
        long size = this.f115344c.size();
        int iMin = (int) Math.min(((long) this.f115345d) - 4, size);
        long j10 = iMin;
        c(i10, iMin + 4, 5, size == j10 ? 4 : 0);
        this.f115342a.writeInt(i11 & Integer.MAX_VALUE);
        this.f115342a.m3(this.f115344c, j10);
        if (size > j10) {
            i(i10, size - j10);
        }
    }

    public final synchronized void l(boolean z10, int i10, int i11) throws IOException {
        if (this.f115346e) {
            throw new IOException("closed");
        }
        c(0, 8, 6, z10 ? 1 : 0);
        this.f115342a.writeInt(i10);
        this.f115342a.writeInt(i11);
        this.f115342a.flush();
    }

    public final synchronized void q(int i10, long j10) throws IOException {
        if (this.f115346e) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        c(i10, 4, 8, 0);
        this.f115342a.writeInt((int) j10);
        this.f115342a.flush();
    }
}