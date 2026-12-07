package com.squareup.okhttp.internal.framed;

import androidx.collection.n3;
import androidx.core.view.y1;
import com.squareup.okhttp.internal.framed.b;
import com.squareup.okhttp.x;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import okio.a1;
import okio.m0;
import okio.r;

/* JADX INFO: compiled from: Spdy3.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f94985a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f94986b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f94987c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f94988d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f94989e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f94990f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f94991g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f94992h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f94993i = 9;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f94994j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f94995k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f94996l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final byte[] f94997m;

    /* JADX INFO: compiled from: Spdy3.java */
    static final class a implements com.squareup.okhttp.internal.framed.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.n f94998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f94999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k f95000c;

        a(okio.n nVar, boolean z10) {
            this.f94998a = nVar;
            this.f95000c = new k(nVar);
            this.f94999b = z10;
        }

        private static IOException a(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        private void b(b.a aVar, int i10, int i11) throws IOException {
            if (i11 != 8) {
                a("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i11));
                throw null;
            }
            int i12 = this.f94998a.readInt() & Integer.MAX_VALUE;
            int i13 = this.f94998a.readInt();
            com.squareup.okhttp.internal.framed.a aVarC = com.squareup.okhttp.internal.framed.a.c(i13);
            if (aVarC != null) {
                aVar.J(i12, aVarC, okio.o.f115906f);
            } else {
                a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i13));
                throw null;
            }
        }

        private void c(b.a aVar, int i10, int i11) throws IOException {
            aVar.G(false, false, this.f94998a.readInt() & Integer.MAX_VALUE, -1, this.f95000c.f(i11 - 4), g.SPDY_HEADERS);
        }

        private void d(b.a aVar, int i10, int i11) throws IOException {
            if (i11 != 4) {
                a("TYPE_PING length: %d != 4", Integer.valueOf(i11));
                throw null;
            }
            int i12 = this.f94998a.readInt();
            aVar.l(this.f94999b == ((i12 & 1) == 1), i12, 0);
        }

        private void e(b.a aVar, int i10, int i11) throws IOException {
            if (i11 != 8) {
                a("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i11));
                throw null;
            }
            int i12 = this.f94998a.readInt() & Integer.MAX_VALUE;
            int i13 = this.f94998a.readInt();
            com.squareup.okhttp.internal.framed.a aVarB = com.squareup.okhttp.internal.framed.a.b(i13);
            if (aVarB != null) {
                aVar.B(i12, aVarB);
            } else {
                a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i13));
                throw null;
            }
        }

        private void f(b.a aVar, int i10, int i11) throws IOException {
            int i12 = this.f94998a.readInt();
            if (i11 != (i12 * 8) + 4) {
                a("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i11), Integer.valueOf(i12));
                throw null;
            }
            n nVar = new n();
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = this.f94998a.readInt();
                nVar.u(i14 & y1.f44346x, ((-16777216) & i14) >>> 24, this.f94998a.readInt());
            }
            aVar.I((i10 & 1) != 0, nVar);
        }

        private void g(b.a aVar, int i10, int i11) throws IOException {
            aVar.G(false, (i10 & 1) != 0, this.f94998a.readInt() & Integer.MAX_VALUE, -1, this.f95000c.f(i11 - 4), g.SPDY_REPLY);
        }

        private void h(b.a aVar, int i10, int i11) throws IOException {
            int i12 = this.f94998a.readInt() & Integer.MAX_VALUE;
            int i13 = this.f94998a.readInt() & Integer.MAX_VALUE;
            this.f94998a.readShort();
            aVar.G((i10 & 2) != 0, (i10 & 1) != 0, i12, i13, this.f95000c.f(i11 - 10), g.SPDY_SYN_STREAM);
        }

        private void i(b.a aVar, int i10, int i11) throws IOException {
            if (i11 != 8) {
                a("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i11));
                throw null;
            }
            int i12 = this.f94998a.readInt() & Integer.MAX_VALUE;
            long j10 = this.f94998a.readInt() & Integer.MAX_VALUE;
            if (j10 != 0) {
                aVar.q(i12, j10);
            } else {
                a("windowSizeIncrement was 0", Long.valueOf(j10));
                throw null;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b
        public boolean X0(b.a aVar) throws IOException {
            try {
                int i10 = this.f94998a.readInt();
                int i11 = this.f94998a.readInt();
                boolean z10 = (Integer.MIN_VALUE & i10) != 0;
                int i12 = ((-16777216) & i11) >>> 24;
                int i13 = i11 & y1.f44346x;
                if (!z10) {
                    aVar.E((i12 & 1) != 0, i10 & Integer.MAX_VALUE, this.f94998a, i13);
                    return true;
                }
                int i14 = (2147418112 & i10) >>> 16;
                int i15 = i10 & 65535;
                if (i14 != 3) {
                    throw new ProtocolException(android.support.v4.media.a.a("version != 3: ", i14));
                }
                switch (i15) {
                    case 1:
                        h(aVar, i12, i13);
                        return true;
                    case 2:
                        g(aVar, i12, i13);
                        return true;
                    case 3:
                        e(aVar, i12, i13);
                        return true;
                    case 4:
                        f(aVar, i12, i13);
                        return true;
                    case 5:
                    default:
                        this.f94998a.skip(i13);
                        return true;
                    case 6:
                        d(aVar, i12, i13);
                        return true;
                    case 7:
                        b(aVar, i12, i13);
                        return true;
                    case 8:
                        c(aVar, i12, i13);
                        return true;
                    case 9:
                        i(aVar, i12, i13);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f95000c.c();
        }

        @Override // com.squareup.okhttp.internal.framed.b
        public void e1() {
        }
    }

    /* JADX INFO: compiled from: Spdy3.java */
    static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.m f95001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okio.l f95002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okio.m f95003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f95004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f95005e;

        b(okio.m mVar, boolean z10) {
            this.f95001a = mVar;
            this.f95004d = z10;
            Deflater deflater = new Deflater();
            deflater.setDictionary(o.f94997m);
            okio.l lVar = new okio.l();
            this.f95002b = lVar;
            this.f95003c = m0.d(new r((a1) lVar, deflater));
        }

        private void b(List<f> list) throws IOException {
            this.f95003c.writeInt(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                okio.o oVar = list.get(i10).f94888a;
                this.f95003c.writeInt(oVar.s());
                this.f95003c.v2(oVar);
                okio.o oVar2 = list.get(i10).f94889b;
                this.f95003c.writeInt(oVar2.s());
                this.f95003c.v2(oVar2);
            }
            this.f95003c.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void B(int i10, com.squareup.okhttp.internal.framed.a aVar) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            if (aVar.spdyRstCode == -1) {
                throw new IllegalArgumentException();
            }
            this.f95001a.writeInt(-2147287037);
            this.f95001a.writeInt(8);
            this.f95001a.writeInt(i10 & Integer.MAX_VALUE);
            this.f95001a.writeInt(aVar.spdyRstCode);
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void B2(n nVar) throws IOException {
            try {
                if (this.f95005e) {
                    throw new IOException("closed");
                }
                int iV = nVar.v();
                this.f95001a.writeInt(-2147287036);
                this.f95001a.writeInt(((iV * 8) + 4) & y1.f44346x);
                this.f95001a.writeInt(iV);
                for (int i10 = 0; i10 <= 10; i10++) {
                    if (nVar.r(i10)) {
                        this.f95001a.writeInt(((nVar.b(i10) & 255) << 24) | (i10 & y1.f44346x));
                        this.f95001a.writeInt(nVar.c(i10));
                    }
                }
                this.f95001a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void F0(int i10, com.squareup.okhttp.internal.framed.a aVar, byte[] bArr) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            if (aVar.spdyGoAwayCode == -1) {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
            this.f95001a.writeInt(-2147287033);
            this.f95001a.writeInt(8);
            this.f95001a.writeInt(i10);
            this.f95001a.writeInt(aVar.spdyGoAwayCode);
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public int J3() {
            return 16383;
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void K4(boolean z10, boolean z11, int i10, int i11, List<f> list) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            b(list);
            int size = (int) (this.f95002b.size() + 10);
            int i12 = (z10 ? 1 : 0) | (z11 ? 2 : 0);
            this.f95001a.writeInt(-2147287039);
            this.f95001a.writeInt(((i12 & 255) << 24) | (size & y1.f44346x));
            this.f95001a.writeInt(i10 & Integer.MAX_VALUE);
            this.f95001a.writeInt(Integer.MAX_VALUE & i11);
            this.f95001a.writeShort(0);
            this.f95001a.o3(this.f95002b);
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void L0() {
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void S2(boolean z10, int i10, okio.l lVar, int i11) throws IOException {
            a(i10, z10 ? 1 : 0, lVar, i11);
        }

        void a(int i10, int i11, okio.l lVar, int i12) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            long j10 = i12;
            if (j10 > 16777215) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("FRAME_TOO_LARGE max size is 16Mib: ", i12));
            }
            this.f95001a.writeInt(i10 & Integer.MAX_VALUE);
            this.f95001a.writeInt(((i11 & 255) << 24) | (16777215 & i12));
            if (i12 > 0) {
                this.f95001a.m3(lVar, j10);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f95005e = true;
            com.squareup.okhttp.internal.j.b(this.f95001a, this.f95003c);
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void flush() throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public void g2(n nVar) {
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public void j(int i10, int i11, List<f> list) throws IOException {
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void l(boolean z10, int i10, int i11) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            if (z10 != (this.f95004d != ((i10 & 1) == 1))) {
                throw new IllegalArgumentException("payload != reply");
            }
            this.f95001a.writeInt(-2147287034);
            this.f95001a.writeInt(4);
            this.f95001a.writeInt(i10);
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void q(int i10, long j10) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            if (j10 == 0 || j10 > n3.f6103c) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j10);
            }
            this.f95001a.writeInt(-2147287031);
            this.f95001a.writeInt(8);
            this.f95001a.writeInt(i10);
            this.f95001a.writeInt((int) j10);
            this.f95001a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void x0(int i10, List<f> list) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            b(list);
            int size = (int) (this.f95002b.size() + 4);
            this.f95001a.writeInt(-2147287032);
            this.f95001a.writeInt(size & y1.f44346x);
            this.f95001a.writeInt(i10 & Integer.MAX_VALUE);
            this.f95001a.o3(this.f95002b);
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void z2(boolean z10, int i10, List<f> list) throws IOException {
            if (this.f95005e) {
                throw new IOException("closed");
            }
            b(list);
            int size = (int) (this.f95002b.size() + 4);
            this.f95001a.writeInt(-2147287038);
            this.f95001a.writeInt((((z10 ? 1 : 0) & 255) << 24) | (size & y1.f44346x));
            this.f95001a.writeInt(i10 & Integer.MAX_VALUE);
            this.f95001a.o3(this.f95002b);
            this.f95001a.flush();
        }
    }

    static {
        try {
            f94997m = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(com.squareup.okhttp.internal.j.f95172c.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public com.squareup.okhttp.internal.framed.b a(okio.n nVar, boolean z10) {
        return new a(nVar, z10);
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public c b(okio.m mVar, boolean z10) {
        return new b(mVar, z10);
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public x getProtocol() {
        return x.SPDY_3;
    }
}