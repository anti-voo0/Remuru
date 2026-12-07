package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.l;
import okio.m;
import okio.o;
import qd.l;

/* JADX INFO: compiled from: WebSocketWriter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u0014J\u001d\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b \u0010&R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0014\u0010,\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010!R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lokhttp3/internal/ws/i;", "Ljava/io/Closeable;", "", "isClient", "Lokio/m;", "sink", "Ljava/util/Random;", "random", "perMessageDeflate", "noContextTakeover", "", "minimumDeflateSize", "<init>", "(ZLokio/m;Ljava/util/Random;ZZJ)V", "", "opcode", "Lokio/o;", "payload", "", "d", "(ILokio/o;)V", "f", "(Lokio/o;)V", "g", "code", "reason", "c", "formatOpcode", "data", "e", "close", "()V", "a", "Z", "b", "Lokio/m;", "()Lokio/m;", "Ljava/util/Random;", "()Ljava/util/Random;", "J", "Lokio/l;", "Lokio/l;", "messageBuffer", "h", "sinkBuffer", "i", "writerClosed", "Lokhttp3/internal/ws/a;", "j", "Lokhttp3/internal/ws/a;", "messageDeflater", "", "k", "[B", "maskKey", "Lokio/l$a;", "l", "Lokio/l$a;", "maskCursor", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebSocketWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketWriter.kt\nokhttp3/internal/ws/WebSocketWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
public final class i implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final m f115546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Random f115547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f115548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f115549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f115550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final okio.l f115551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final okio.l f115552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f115553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private a f115554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final byte[] f115555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final l.a f115556l;

    public i(boolean z10, @qd.l m sink, @qd.l Random random, boolean z11, boolean z12, long j10) {
        Intrinsics.p(sink, "sink");
        Intrinsics.p(random, "random");
        this.f115545a = z10;
        this.f115546b = sink;
        this.f115547c = random;
        this.f115548d = z11;
        this.f115549e = z12;
        this.f115550f = j10;
        this.f115551g = new okio.l();
        this.f115552h = sink.getBuffer();
        this.f115555k = z10 ? new byte[4] : null;
        this.f115556l = z10 ? new l.a() : null;
    }

    private final void d(int i10, o oVar) throws IOException {
        if (this.f115553i) {
            throw new IOException("closed");
        }
        int iS = oVar.s();
        if (iS > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f115552h.p0(i10 | 128);
        if (this.f115545a) {
            this.f115552h.p0(iS | 128);
            Random random = this.f115547c;
            byte[] bArr = this.f115555k;
            Intrinsics.m(bArr);
            random.nextBytes(bArr);
            this.f115552h.n0(this.f115555k);
            if (iS > 0) {
                long size = this.f115552h.size();
                this.f115552h.k0(oVar);
                okio.l lVar = this.f115552h;
                l.a aVar = this.f115556l;
                Intrinsics.m(aVar);
                lVar.getClass();
                okio.internal.a.s(lVar, aVar);
                this.f115556l.e(size);
                g.f115506a.c(this.f115556l, this.f115555k);
                this.f115556l.close();
            }
        } else {
            this.f115552h.p0(iS);
            this.f115552h.k0(oVar);
        }
        this.f115546b.flush();
    }

    @qd.l
    public final Random a() {
        return this.f115547c;
    }

    @qd.l
    public final m b() {
        return this.f115546b;
    }

    public final void c(int i10, @qd.m o oVar) throws IOException {
        o oVarJ2 = o.f115906f;
        if (i10 != 0 || oVar != null) {
            if (i10 != 0) {
                g.f115506a.d(i10);
            }
            okio.l lVar = new okio.l();
            lVar.M0(i10);
            if (oVar != null) {
                lVar.k0(oVar);
            }
            oVarJ2 = lVar.j2();
        }
        try {
            d(8, oVarJ2);
        } finally {
            this.f115553i = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a aVar = this.f115554j;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void e(int i10, @qd.l o data) throws IOException {
        Intrinsics.p(data, "data");
        if (this.f115553i) {
            throw new IOException("closed");
        }
        this.f115551g.k0(data);
        int i11 = i10 | 128;
        if (this.f115548d && data.s() >= this.f115550f) {
            a aVar = this.f115554j;
            if (aVar == null) {
                aVar = new a(this.f115549e);
                this.f115554j = aVar;
            }
            aVar.a(this.f115551g);
            i11 = i10 | 192;
        }
        long size = this.f115551g.size();
        this.f115552h.p0(i11);
        int i12 = this.f115545a ? 128 : 0;
        if (size <= 125) {
            this.f115552h.p0(i12 | ((int) size));
        } else if (size <= g.f115525t) {
            this.f115552h.p0(i12 | 126);
            this.f115552h.M0((int) size);
        } else {
            this.f115552h.p0(i12 | 127);
            this.f115552h.H0(size);
        }
        if (this.f115545a) {
            Random random = this.f115547c;
            byte[] bArr = this.f115555k;
            Intrinsics.m(bArr);
            random.nextBytes(bArr);
            this.f115552h.n0(this.f115555k);
            if (size > 0) {
                okio.l lVar = this.f115551g;
                l.a aVar2 = this.f115556l;
                Intrinsics.m(aVar2);
                lVar.getClass();
                okio.internal.a.s(lVar, aVar2);
                this.f115556l.e(0L);
                g.f115506a.c(this.f115556l, this.f115555k);
                this.f115556l.close();
            }
        }
        this.f115552h.m3(this.f115551g, size);
        this.f115546b.L2();
    }

    public final void f(@qd.l o payload) throws IOException {
        Intrinsics.p(payload, "payload");
        d(9, payload);
    }

    public final void g(@qd.l o payload) throws IOException {
        Intrinsics.p(payload, "payload");
        d(10, payload);
    }
}