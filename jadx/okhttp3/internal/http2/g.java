package okhttp3.internal.http2;

import androidx.camera.camera2.internal.y4;
import androidx.collection.n3;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.c;
import okio.c1;
import okio.f1;
import okio.n;
import okio.o;

/* JADX INFO: compiled from: Http2Reader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0003'# B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J/\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J/\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J/\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010.¨\u00060"}, d2 = {"Lokhttp3/internal/http2/g;", "Ljava/io/Closeable;", "Lokio/n;", "source", "", "client", "<init>", "(Lokio/n;Z)V", "Lokhttp3/internal/http2/g$c;", "handler", "", "length", "flags", "streamId", "", "g", "(Lokhttp3/internal/http2/g$c;III)V", "padding", "", "Lokhttp3/internal/http2/b;", "f", "(IIII)Ljava/util/List;", "d", "k", "i", "(Lokhttp3/internal/http2/g$c;I)V", "p", "r", "o", "h", "e", "t", "c", "(Lokhttp3/internal/http2/g$c;)V", "requireSettings", "b", "(ZLokhttp3/internal/http2/g$c;)Z", "close", "()V", "a", "Lokio/n;", "Z", "Lokhttp3/internal/http2/g$b;", "Lokhttp3/internal/http2/g$b;", "continuation", "Lokhttp3/internal/http2/c$a;", "Lokhttp3/internal/http2/c$a;", "hpackReader", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f115299e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final Logger f115300f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f115301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b f115303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final c.a f115304d;

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/http2/g$a;", "", "<init>", "()V", "", "length", "flags", "padding", "b", "(III)I", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final Logger a() {
            return g.f115300f;
        }

        public final int b(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException(androidx.compose.foundation.text.input.j.a("PROTOCOL_ERROR padding ", i12, " > remaining length ", i10));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010!\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\"\u0010#\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\"\u0010\u001aR\"\u0010%\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b$\u0010\u001a¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/g$b;", "Lokio/c1;", "Lokio/n;", "source", "<init>", "(Lokio/n;)V", "", "f", "()V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "close", "a", "Lokio/n;", "", "b", "c", "()I", "i", "(I)V", "length", "g", "flags", "d", "e", "o", "streamId", "h", "left", "k", "padding", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n f115305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f115306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f115307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f115308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f115309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f115310f;

        public b(@qd.l n source) {
            Intrinsics.p(source, "source");
            this.f115305a = source;
        }

        private final void f() throws IOException {
            int i10 = this.f115308d;
            int iV = gc.f.V(this.f115305a);
            this.f115309e = iV;
            this.f115306b = iV;
            int i11 = this.f115305a.readByte() & 255;
            this.f115307c = this.f115305a.readByte() & 255;
            a aVar = g.f115299e;
            aVar.getClass();
            if (g.f115300f.isLoggable(Level.FINE)) {
                aVar.getClass();
                g.f115300f.fine(d.f115185a.c(true, this.f115308d, this.f115306b, i11, this.f115307c));
            }
            int i12 = this.f115305a.readInt() & Integer.MAX_VALUE;
            this.f115308d = i12;
            if (i11 == 9) {
                if (i12 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(i11 + " != TYPE_CONTINUATION");
            }
        }

        @Override // okio.c1
        public long D4(@qd.l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            while (true) {
                int i10 = this.f115309e;
                if (i10 != 0) {
                    long jD4 = this.f115305a.D4(sink, Math.min(j10, i10));
                    if (jD4 == -1) {
                        return -1L;
                    }
                    this.f115309e -= (int) jD4;
                    return jD4;
                }
                this.f115305a.skip(this.f115310f);
                this.f115310f = 0;
                if ((this.f115307c & 4) != 0) {
                    return -1L;
                }
                f();
            }
        }

        @Override // okio.c1
        @qd.l
        public f1 I() {
            return this.f115305a.I();
        }

        public final int a() {
            return this.f115307c;
        }

        public final int b() {
            return this.f115309e;
        }

        public final int c() {
            return this.f115306b;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public final int d() {
            return this.f115310f;
        }

        public final int e() {
            return this.f115308d;
        }

        public final void g(int i10) {
            this.f115307c = i10;
        }

        public final void h(int i10) {
            this.f115309e = i10;
        }

        public final void i(int i10) {
            this.f115306b = i10;
        }

        public final void k(int i10) {
            this.f115310f = i10;
        }

        public final void o(int i10) {
            this.f115308d = i10;
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b2\u00103J?\u0010:\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u0002042\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020'H&¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lokhttp3/internal/http2/g$c;", "", "", "inFinished", "", "streamId", "Lokio/n;", "source", "length", "", "E", "(ZILokio/n;I)V", "associatedStreamId", "", "Lokhttp3/internal/http2/b;", "headerBlock", "i", "(ZIILjava/util/List;)V", "Lokhttp3/internal/http2/a;", "errorCode", "d", "(ILokhttp3/internal/http2/a;)V", "clearPrevious", "Lokhttp3/internal/http2/l;", "settings", "h", "(ZLokhttp3/internal/http2/l;)V", "D", "()V", "ack", "payload1", "payload2", "l", "(ZII)V", "lastGoodStreamId", "Lokio/o;", "debugData", "e", "(ILokhttp3/internal/http2/a;Lokio/o;)V", "", "windowSizeIncrement", "q", "(IJ)V", "streamDependency", "weight", "exclusive", "F", "(IIIZ)V", "promisedStreamId", "requestHeaders", "j", "(IILjava/util/List;)V", "", "origin", "protocol", "host", "port", "maxAge", "C", "(ILjava/lang/String;Lokio/o;Ljava/lang/String;IJ)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface c {
        void C(int i10, @qd.l String str, @qd.l o oVar, @qd.l String str2, int i11, long j10);

        void D();

        void E(boolean z10, int i10, @qd.l n nVar, int i11) throws IOException;

        void F(int i10, int i11, int i12, boolean z10);

        void d(int i10, @qd.l okhttp3.internal.http2.a aVar);

        void e(int i10, @qd.l okhttp3.internal.http2.a aVar, @qd.l o oVar);

        void h(boolean z10, @qd.l l lVar);

        void i(boolean z10, int i10, int i11, @qd.l List<okhttp3.internal.http2.b> list);

        void j(int i10, int i11, @qd.l List<okhttp3.internal.http2.b> list) throws IOException;

        void l(boolean z10, int i10, int i11);

        void q(int i10, long j10);
    }

    static {
        Logger logger = Logger.getLogger(d.class.getName());
        Intrinsics.o(logger, "getLogger(Http2::class.java.name)");
        f115300f = logger;
    }

    public g(@qd.l n source, boolean z10) {
        Intrinsics.p(source, "source");
        this.f115301a = source;
        this.f115302b = z10;
        b bVar = new b(source);
        this.f115303c = bVar;
        this.f115304d = new c.a(bVar, 4096, 0, 4, null);
    }

    private final void d(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (i11 & 8) != 0 ? gc.f.d(this.f115301a.readByte(), 255) : 0;
        cVar.E(z10, i12, this.f115301a, f115299e.b(i10, i11, iD));
        this.f115301a.skip(iD);
    }

    private final void e(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException(android.support.v4.media.a.a("TYPE_GOAWAY length < 8: ", i10));
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.f115301a.readInt();
        int i14 = this.f115301a.readInt();
        int i15 = i10 - 8;
        okhttp3.internal.http2.a aVarA = okhttp3.internal.http2.a.Companion.a(i14);
        if (aVarA == null) {
            throw new IOException(android.support.v4.media.a.a("TYPE_GOAWAY unexpected error code: ", i14));
        }
        o oVarC1 = o.f115906f;
        if (i15 > 0) {
            oVarC1 = this.f115301a.C1(i15);
        }
        cVar.e(i13, aVarA, oVarC1);
    }

    private final List<okhttp3.internal.http2.b> f(int i10, int i11, int i12, int i13) throws IOException {
        this.f115303c.h(i10);
        b bVar = this.f115303c;
        bVar.i(bVar.b());
        this.f115303c.k(i11);
        this.f115303c.g(i12);
        this.f115303c.o(i13);
        this.f115304d.l();
        return this.f115304d.e();
    }

    private final void g(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iD = (i11 & 8) != 0 ? gc.f.d(this.f115301a.readByte(), 255) : 0;
        if ((i11 & 32) != 0) {
            i(cVar, i12);
            i10 -= 5;
        }
        cVar.i(z10, i12, -1, f(f115299e.b(i10, i11, iD), iD, i11, i12));
    }

    private final void h(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException(android.support.v4.media.a.a("TYPE_PING length != 8: ", i10));
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.l((i11 & 1) != 0, this.f115301a.readInt(), this.f115301a.readInt());
    }

    private final void i(c cVar, int i10) throws IOException {
        this.f115301a.readInt();
        gc.f.d(this.f115301a.readByte(), 255);
        cVar.getClass();
    }

    private final void k(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 5) {
            throw new IOException(y4.a("TYPE_PRIORITY length: ", i10, " != 5"));
        }
        if (i12 == 0) {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        i(cVar, i12);
    }

    private final void o(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (i11 & 8) != 0 ? gc.f.d(this.f115301a.readByte(), 255) : 0;
        cVar.j(i12, this.f115301a.readInt() & Integer.MAX_VALUE, f(f115299e.b(i10 - 4, i11, iD), iD, i11, i12));
    }

    private final void p(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException(y4.a("TYPE_RST_STREAM length: ", i10, " != 4"));
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.f115301a.readInt();
        okhttp3.internal.http2.a aVarA = okhttp3.internal.http2.a.Companion.a(i13);
        if (aVarA == null) {
            throw new IOException(android.support.v4.media.a.a("TYPE_RST_STREAM unexpected error code: ", i13));
        }
        cVar.d(i12, aVarA);
    }

    private final void r(c cVar, int i10, int i11, int i12) throws IOException {
        int i13;
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.getClass();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException(android.support.v4.media.a.a("TYPE_SETTINGS length % 6 != 0: ", i10));
        }
        l lVar = new l();
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, i10), 6);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                int iE = gc.f.e(this.f115301a.readShort(), 65535);
                i13 = this.f115301a.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i13 < 16384 || i13 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i13 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                lVar.k(iE, i13);
                if (iJ == iL) {
                    break;
                } else {
                    iJ += iM;
                }
            }
            throw new IOException(android.support.v4.media.a.a("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i13));
        }
        cVar.h(false, lVar);
    }

    private final void t(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException(android.support.v4.media.a.a("TYPE_WINDOW_UPDATE length !=4: ", i10));
        }
        long jF = gc.f.f(this.f115301a.readInt(), n3.f6103c);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.q(i12, jF);
    }

    public final boolean b(boolean z10, @qd.l c handler) throws IOException {
        Intrinsics.p(handler, "handler");
        try {
            this.f115301a.M3(9L);
            int iV = gc.f.V(this.f115301a);
            if (iV > 16384) {
                throw new IOException(android.support.v4.media.a.a("FRAME_SIZE_ERROR: ", iV));
            }
            int i10 = this.f115301a.readByte() & 255;
            int i11 = this.f115301a.readByte() & 255;
            int i12 = this.f115301a.readInt() & Integer.MAX_VALUE;
            Logger logger = f115300f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.f115185a.c(true, i12, iV, i10, i11));
            }
            if (z10 && i10 != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + d.f115185a.b(i10));
            }
            switch (i10) {
                case 0:
                    d(handler, iV, i11, i12);
                    return true;
                case 1:
                    g(handler, iV, i11, i12);
                    return true;
                case 2:
                    k(handler, iV, i11, i12);
                    return true;
                case 3:
                    p(handler, iV, i11, i12);
                    return true;
                case 4:
                    r(handler, iV, i11, i12);
                    return true;
                case 5:
                    o(handler, iV, i11, i12);
                    return true;
                case 6:
                    h(handler, iV, i11, i12);
                    return true;
                case 7:
                    e(handler, iV, i11, i12);
                    return true;
                case 8:
                    t(handler, iV, i11, i12);
                    return true;
                default:
                    this.f115301a.skip(iV);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void c(@qd.l c handler) throws IOException {
        Intrinsics.p(handler, "handler");
        if (this.f115302b) {
            if (!b(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        n nVar = this.f115301a;
        o oVar = d.f115186b;
        o oVarC1 = nVar.C1(oVar.s());
        Logger logger = f115300f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(gc.f.y("<< CONNECTION " + oVarC1.u(), new Object[0]));
        }
        if (!oVar.equals(oVarC1)) {
            throw new IOException("Expected a connection header but was ".concat(oVarC1.s0()));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115301a.close();
    }
}