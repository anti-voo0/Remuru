package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.l;
import okio.n;
import okio.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WebSocketReader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0016R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lokhttp3/internal/ws/h;", "Ljava/io/Closeable;", "", "isClient", "Lokio/n;", "source", "Lokhttp3/internal/ws/h$a;", "frameCallback", "perMessageDeflate", "noContextTakeover", "<init>", "(ZLokio/n;Lokhttp3/internal/ws/h$a;ZZ)V", "", "d", "()V", "c", "f", "g", "e", "b", "close", "a", "Z", "Lokio/n;", "()Lokio/n;", "Lokhttp3/internal/ws/h$a;", "closed", "", "I", "opcode", "", "h", "J", "frameLength", "i", "isFinalFrame", "j", "isControlFrame", "k", "readingCompressedMessage", "Lokio/l;", "l", "Lokio/l;", "controlFrameBuffer", "m", "messageFrameBuffer", "Lokhttp3/internal/ws/c;", "n", "Lokhttp3/internal/ws/c;", "messageInflater", "", "o", "[B", "maskKey", "Lokio/l$a;", "p", "Lokio/l$a;", "maskCursor", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebSocketReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketReader.kt\nokhttp3/internal/ws/WebSocketReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
public final class h implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final n f115530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final a f115531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f115532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f115533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f115534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f115535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f115536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f115537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f115538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f115539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @l
    private final okio.l f115540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    private final okio.l f115541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private c f115542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m
    private final byte[] f115543o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @m
    private final l.a f115544p;

    /* JADX INFO: compiled from: WebSocketReader.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/ws/h$a;", "", "", "text", "", "i", "(Ljava/lang/String;)V", "Lokio/o;", "bytes", "h", "(Lokio/o;)V", "payload", "c", "e", "", "code", "reason", "f", "(ILjava/lang/String;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        void c(@qd.l o oVar);

        void e(@qd.l o oVar);

        void f(int i10, @qd.l String str);

        void h(@qd.l o oVar) throws IOException;

        void i(@qd.l String str) throws IOException;
    }

    public h(boolean z10, @qd.l n source, @qd.l a frameCallback, boolean z11, boolean z12) {
        Intrinsics.p(source, "source");
        Intrinsics.p(frameCallback, "frameCallback");
        this.f115529a = z10;
        this.f115530b = source;
        this.f115531c = frameCallback;
        this.f115532d = z11;
        this.f115533e = z12;
        this.f115540l = new okio.l();
        this.f115541m = new okio.l();
        this.f115543o = z10 ? null : new byte[4];
        this.f115544p = z10 ? null : new l.a();
    }

    private final void c() throws IOException {
        short s10;
        String strR2;
        long j10 = this.f115536h;
        if (j10 > 0) {
            this.f115530b.T2(this.f115540l, j10);
            if (!this.f115529a) {
                okio.l lVar = this.f115540l;
                l.a aVar = this.f115544p;
                Intrinsics.m(aVar);
                lVar.getClass();
                okio.internal.a.s(lVar, aVar);
                this.f115544p.e(0L);
                g gVar = g.f115506a;
                l.a aVar2 = this.f115544p;
                byte[] bArr = this.f115543o;
                Intrinsics.m(bArr);
                gVar.c(aVar2, bArr);
                this.f115544p.close();
            }
        }
        switch (this.f115535g) {
            case 8:
                long size = this.f115540l.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.f115540l.readShort();
                    strR2 = this.f115540l.r2();
                    String strB = g.f115506a.b(s10);
                    if (strB != null) {
                        throw new ProtocolException(strB);
                    }
                } else {
                    s10 = 1005;
                    strR2 = "";
                }
                this.f115531c.f(s10, strR2);
                this.f115534f = true;
                return;
            case 9:
                this.f115531c.c(this.f115540l.j2());
                return;
            case 10:
                this.f115531c.e(this.f115540l.j2());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: ".concat(gc.f.d0(this.f115535g)));
        }
    }

    private final void d() throws IOException {
        boolean z10;
        if (this.f115534f) {
            throw new IOException("closed");
        }
        long jL = this.f115530b.I().l();
        this.f115530b.I().d();
        try {
            int iD = gc.f.d(this.f115530b.readByte(), 255);
            this.f115530b.I().k(jL, TimeUnit.NANOSECONDS);
            int i10 = iD & 15;
            this.f115535g = i10;
            boolean z11 = (iD & 128) != 0;
            this.f115537i = z11;
            boolean z12 = (iD & 8) != 0;
            this.f115538j = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iD & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.f115532d) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.f115539k = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iD & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iD & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b10 = this.f115530b.readByte();
            boolean z14 = (b10 & 128) != 0;
            if (z14 == this.f115529a) {
                throw new ProtocolException(this.f115529a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = b10 & 127;
            this.f115536h = j10;
            if (j10 == 126) {
                this.f115536h = this.f115530b.readShort() & 65535;
            } else if (j10 == 127) {
                long j11 = this.f115530b.readLong();
                this.f115536h = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + gc.f.e0(this.f115536h) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f115538j && this.f115536h > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                n nVar = this.f115530b;
                byte[] bArr = this.f115543o;
                Intrinsics.m(bArr);
                nVar.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f115530b.I().k(jL, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void e() throws IOException {
        while (!this.f115534f) {
            long j10 = this.f115536h;
            if (j10 > 0) {
                this.f115530b.T2(this.f115541m, j10);
                if (!this.f115529a) {
                    okio.l lVar = this.f115541m;
                    l.a aVar = this.f115544p;
                    Intrinsics.m(aVar);
                    lVar.getClass();
                    okio.internal.a.s(lVar, aVar);
                    this.f115544p.e(this.f115541m.size() - this.f115536h);
                    g gVar = g.f115506a;
                    l.a aVar2 = this.f115544p;
                    byte[] bArr = this.f115543o;
                    Intrinsics.m(bArr);
                    gVar.c(aVar2, bArr);
                    this.f115544p.close();
                }
            }
            if (this.f115537i) {
                return;
            }
            g();
            if (this.f115535g != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: ".concat(gc.f.d0(this.f115535g)));
            }
        }
        throw new IOException("closed");
    }

    private final void f() throws IOException {
        int i10 = this.f115535g;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: ".concat(gc.f.d0(i10)));
        }
        e();
        if (this.f115539k) {
            c cVar = this.f115542n;
            if (cVar == null) {
                cVar = new c(this.f115533e);
                this.f115542n = cVar;
            }
            cVar.a(this.f115541m);
        }
        if (i10 == 1) {
            this.f115531c.i(this.f115541m.r2());
        } else {
            this.f115531c.h(this.f115541m.j2());
        }
    }

    private final void g() throws IOException {
        while (!this.f115534f) {
            d();
            if (!this.f115538j) {
                return;
            } else {
                c();
            }
        }
    }

    @qd.l
    public final n a() {
        return this.f115530b;
    }

    public final void b() throws IOException {
        d();
        if (this.f115538j) {
            c();
        } else {
            f();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c cVar = this.f115542n;
        if (cVar != null) {
            cVar.close();
        }
    }
}