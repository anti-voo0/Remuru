package com.squareup.okhttp.internal.framed;

import androidx.collection.n3;
import com.squareup.okhttp.internal.framed.b;
import com.squareup.okhttp.internal.framed.h;
import com.squareup.okhttp.x;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.c1;
import okio.f1;

/* JADX INFO: compiled from: Http2.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f94906a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final okio.o f94907b = okio.o.m("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f94908c = 16384;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte f94909d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final byte f94910e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte f94911f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte f94912g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte f94913h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final byte f94914i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final byte f94915j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final byte f94916k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final byte f94917l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final byte f94918m = 9;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final byte f94919n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final byte f94920o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final byte f94921p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final byte f94922q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final byte f94923r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final byte f94924s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final byte f94925t = 32;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final byte f94926u = 32;

    /* JADX INFO: compiled from: Http2.java */
    static final class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.n f94927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f94928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte f94929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f94930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f94931e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        short f94932f;

        public a(okio.n nVar) {
            this.f94927a = nVar;
        }

        private void a() throws IOException {
            int i10 = this.f94930d;
            int iM = i.m(this.f94927a);
            this.f94931e = iM;
            this.f94928b = iM;
            byte b10 = (byte) (this.f94927a.readByte() & 255);
            this.f94929c = (byte) (this.f94927a.readByte() & 255);
            if (i.f94906a.isLoggable(Level.FINE)) {
                i.f94906a.fine(b.b(true, this.f94930d, this.f94928b, b10, this.f94929c));
            }
            int i11 = this.f94927a.readInt() & Integer.MAX_VALUE;
            this.f94930d = i11;
            if (b10 != 9) {
                i.e("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(b10)});
                throw null;
            }
            if (i11 == i10) {
                return;
            }
            i.e("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            while (true) {
                int i10 = this.f94931e;
                if (i10 != 0) {
                    long jD4 = this.f94927a.D4(lVar, Math.min(j10, i10));
                    if (jD4 == -1) {
                        return -1L;
                    }
                    this.f94931e = (int) (((long) this.f94931e) - jD4);
                    return jD4;
                }
                this.f94927a.skip(this.f94932f);
                this.f94932f = (short) 0;
                if ((this.f94929c & 4) != 0) {
                    return -1L;
                }
                a();
            }
        }

        @Override // okio.c1
        public f1 I() {
            return this.f94927a.I();
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f94933a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f94934b = new String[64];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f94935c = new String[256];

        static {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                String[] strArr = f94935c;
                if (i11 >= strArr.length) {
                    break;
                }
                strArr[i11] = String.format("%8s", Integer.toBinaryString(i11)).replace(' ', '0');
                i11++;
            }
            String[] strArr2 = f94934b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            int i12 = iArr[0];
            strArr2[i12 | 8] = android.support.v4.media.c.a(new StringBuilder(), strArr2[i12], "|PADDED");
            strArr2[4] = "END_HEADERS";
            strArr2[32] = "PRIORITY";
            strArr2[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i13 = 0; i13 < 3; i13++) {
                int i14 = iArr2[i13];
                int i15 = iArr[0];
                String[] strArr3 = f94934b;
                int i16 = i15 | i14;
                strArr3[i16] = strArr3[i15] + '|' + strArr3[i14];
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strArr3[i15]);
                sb2.append('|');
                strArr3[i16 | 8] = android.support.v4.media.c.a(sb2, strArr3[i14], "|PADDED");
            }
            while (true) {
                String[] strArr4 = f94934b;
                if (i10 >= strArr4.length) {
                    return;
                }
                if (strArr4[i10] == null) {
                    strArr4[i10] = f94935c[i10];
                }
                i10++;
            }
        }

        b() {
        }

        static String a(byte b10, byte b11) {
            if (b11 == 0) {
                return "";
            }
            if (b10 != 2 && b10 != 3) {
                if (b10 == 4 || b10 == 6) {
                    return b11 == 1 ? "ACK" : f94935c[b11];
                }
                if (b10 != 7 && b10 != 8) {
                    String[] strArr = f94934b;
                    String str = b11 < strArr.length ? strArr[b11] : f94935c[b11];
                    return (b10 != 5 || (b11 & 4) == 0) ? (b10 != 0 || (b11 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED") : str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return f94935c[b11];
        }

        static String b(boolean z10, int i10, int i11, byte b10, byte b11) {
            String[] strArr = f94933a;
            return String.format("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), b10 < strArr.length ? strArr[b10] : String.format("0x%02x", Byte.valueOf(b10)), a(b10, b11));
        }
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class c implements com.squareup.okhttp.internal.framed.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.n f94936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f94937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f94938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final h.a f94939d;

        c(okio.n nVar, int i10, boolean z10) {
            this.f94936a = nVar;
            this.f94938c = z10;
            a aVar = new a(nVar);
            this.f94937b = aVar;
            this.f94939d = new h.a(i10, aVar);
        }

        private void a(b.a aVar, int i10, byte b10, int i11) throws IOException {
            boolean z10 = (b10 & 1) != 0;
            if ((b10 & 32) != 0) {
                i.e("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                throw null;
            }
            short s10 = (b10 & 8) != 0 ? (short) (this.f94936a.readByte() & 255) : (short) 0;
            aVar.E(z10, i11, this.f94936a, i.l(i10, b10, s10));
            this.f94936a.skip(s10);
        }

        private void b(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i10 < 8) {
                i.e("TYPE_GOAWAY length < 8: %s", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            if (i11 != 0) {
                i.e("TYPE_GOAWAY streamId != 0", new Object[0]);
                throw null;
            }
            int i12 = this.f94936a.readInt();
            int i13 = this.f94936a.readInt();
            int i14 = i10 - 8;
            com.squareup.okhttp.internal.framed.a aVarA = com.squareup.okhttp.internal.framed.a.a(i13);
            if (aVarA == null) {
                i.e("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(i13)});
                throw null;
            }
            okio.o oVarC1 = okio.o.f115906f;
            if (i14 > 0) {
                oVarC1 = this.f94936a.C1(i14);
            }
            aVar.J(i12, aVarA, oVarC1);
        }

        private List<f> c(int i10, short s10, byte b10, int i11) throws IOException {
            a aVar = this.f94937b;
            aVar.f94931e = i10;
            aVar.f94928b = i10;
            aVar.f94932f = s10;
            aVar.f94929c = b10;
            aVar.f94930d = i11;
            this.f94939d.m();
            return this.f94939d.e();
        }

        private void d(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i11 == 0) {
                i.e("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                throw null;
            }
            boolean z10 = (b10 & 1) != 0;
            short s10 = (b10 & 8) != 0 ? (short) (this.f94936a.readByte() & 255) : (short) 0;
            if ((b10 & 32) != 0) {
                f(aVar, i11);
                i10 -= 5;
            }
            aVar.G(false, z10, i11, -1, c(i.l(i10, b10, s10), s10, b10, i11), g.HTTP_20_HEADERS);
        }

        private void e(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i10 != 8) {
                i.e("TYPE_PING length != 8: %s", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            if (i11 != 0) {
                i.e("TYPE_PING streamId != 0", new Object[0]);
                throw null;
            }
            aVar.l((b10 & 1) != 0, this.f94936a.readInt(), this.f94936a.readInt());
        }

        private void f(b.a aVar, int i10) throws IOException {
            this.f94936a.readInt();
            this.f94936a.readByte();
            aVar.getClass();
        }

        private void g(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i10 != 5) {
                i.e("TYPE_PRIORITY length: %d != 5", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            if (i11 != 0) {
                f(aVar, i11);
            } else {
                i.e("TYPE_PRIORITY streamId == 0", new Object[0]);
                throw null;
            }
        }

        private void h(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i11 == 0) {
                i.e("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                throw null;
            }
            short s10 = (b10 & 8) != 0 ? (short) (this.f94936a.readByte() & 255) : (short) 0;
            aVar.j(i11, this.f94936a.readInt() & Integer.MAX_VALUE, c(i.l(i10 - 4, b10, s10), s10, b10, i11));
        }

        private void i(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i10 != 4) {
                i.e("TYPE_RST_STREAM length: %d != 4", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            if (i11 == 0) {
                i.e("TYPE_RST_STREAM streamId == 0", new Object[0]);
                throw null;
            }
            int i12 = this.f94936a.readInt();
            com.squareup.okhttp.internal.framed.a aVarA = com.squareup.okhttp.internal.framed.a.a(i12);
            if (aVarA != null) {
                aVar.B(i11, aVarA);
            } else {
                i.e("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(i12)});
                throw null;
            }
        }

        private void k(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i11 != 0) {
                i.e("TYPE_SETTINGS streamId != 0", new Object[0]);
                throw null;
            }
            if ((b10 & 1) != 0) {
                if (i10 == 0) {
                    aVar.getClass();
                    return;
                } else {
                    i.e("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    throw null;
                }
            }
            if (i10 % 6 != 0) {
                i.e("TYPE_SETTINGS length %% 6 != 0: %s", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            n nVar = new n();
            for (int i12 = 0; i12 < i10; i12 += 6) {
                short s10 = this.f94936a.readShort();
                int i13 = this.f94936a.readInt();
                switch (s10) {
                    case 1:
                    case 6:
                        break;
                    case 2:
                        if (i13 != 0 && i13 != 1) {
                            i.e("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                            throw null;
                        }
                        break;
                        break;
                    case 3:
                        s10 = 4;
                        break;
                    case 4:
                        if (i13 < 0) {
                            i.e("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                            throw null;
                        }
                        s10 = 7;
                        break;
                        break;
                    case 5:
                        if (i13 < 16384 || i13 > 16777215) {
                            i.e("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", new Object[]{Integer.valueOf(i13)});
                            throw null;
                        }
                        break;
                        break;
                    default:
                        i.e("PROTOCOL_ERROR invalid settings id: %s", new Object[]{Short.valueOf(s10)});
                        throw null;
                }
                nVar.u(s10, 0, i13);
            }
            aVar.I(false, nVar);
            if (nVar.i() >= 0) {
                this.f94939d.g(nVar.i());
            }
        }

        private void o(b.a aVar, int i10, byte b10, int i11) throws IOException {
            if (i10 != 4) {
                i.e("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            long j10 = ((long) this.f94936a.readInt()) & n3.f6103c;
            if (j10 != 0) {
                aVar.q(i11, j10);
            } else {
                i.e("windowSizeIncrement was 0", new Object[]{Long.valueOf(j10)});
                throw null;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b
        public boolean X0(b.a aVar) throws IOException {
            try {
                this.f94936a.M3(9L);
                int iM = i.m(this.f94936a);
                if (iM < 0 || iM > 16384) {
                    i.e("FRAME_SIZE_ERROR: %s", new Object[]{Integer.valueOf(iM)});
                    throw null;
                }
                byte b10 = (byte) (this.f94936a.readByte() & 255);
                byte b11 = (byte) (this.f94936a.readByte() & 255);
                int i10 = this.f94936a.readInt() & Integer.MAX_VALUE;
                if (i.f94906a.isLoggable(Level.FINE)) {
                    i.f94906a.fine(b.b(true, i10, iM, b10, b11));
                }
                switch (b10) {
                    case 0:
                        a(aVar, iM, b11, i10);
                        return true;
                    case 1:
                        d(aVar, iM, b11, i10);
                        return true;
                    case 2:
                        g(aVar, iM, b11, i10);
                        return true;
                    case 3:
                        i(aVar, iM, b11, i10);
                        return true;
                    case 4:
                        k(aVar, iM, b11, i10);
                        return true;
                    case 5:
                        h(aVar, iM, b11, i10);
                        return true;
                    case 6:
                        e(aVar, iM, b11, i10);
                        return true;
                    case 7:
                        b(aVar, iM, b11, i10);
                        return true;
                    case 8:
                        o(aVar, iM, b11, i10);
                        return true;
                    default:
                        this.f94936a.skip(iM);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f94936a.close();
        }

        @Override // com.squareup.okhttp.internal.framed.b
        public void e1() throws IOException {
            if (this.f94938c) {
                return;
            }
            okio.o oVarC1 = this.f94936a.C1(i.f94907b.s());
            if (i.f94906a.isLoggable(Level.FINE)) {
                i.f94906a.fine(String.format("<< CONNECTION %s", oVarC1.u()));
            }
            if (i.f94907b.equals(oVarC1)) {
                return;
            }
            i.e("Expected a connection header but was %s", new Object[]{oVarC1.s0()});
            throw null;
        }
    }

    /* JADX INFO: compiled from: Http2.java */
    static final class d implements com.squareup.okhttp.internal.framed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final okio.m f94940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f94941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okio.l f94942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h.b f94943d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f94944e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f94945f;

        d(okio.m mVar, boolean z10) {
            this.f94940a = mVar;
            this.f94941b = z10;
            okio.l lVar = new okio.l();
            this.f94942c = lVar;
            this.f94943d = new h.b(lVar);
            this.f94944e = 16384;
        }

        private void d(int i10, long j10) throws IOException {
            while (j10 > 0) {
                int iMin = (int) Math.min(this.f94944e, j10);
                long j11 = iMin;
                j10 -= j11;
                b(i10, iMin, (byte) 9, j10 == 0 ? (byte) 4 : (byte) 0);
                this.f94940a.m3(this.f94942c, j11);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void B(int i10, com.squareup.okhttp.internal.framed.a aVar) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            if (aVar.httpCode == -1) {
                throw new IllegalArgumentException();
            }
            b(i10, 4, (byte) 3, (byte) 0);
            this.f94940a.writeInt(aVar.httpCode);
            this.f94940a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void B2(n nVar) throws IOException {
            try {
                if (this.f94945f) {
                    throw new IOException("closed");
                }
                int i10 = 0;
                b(0, nVar.v() * 6, (byte) 4, (byte) 0);
                while (i10 < 10) {
                    if (nVar.r(i10)) {
                        this.f94940a.writeShort(i10 == 4 ? 3 : i10 == 7 ? 4 : i10);
                        this.f94940a.writeInt(nVar.c(i10));
                    }
                    i10++;
                }
                this.f94940a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void F0(int i10, com.squareup.okhttp.internal.framed.a aVar, byte[] bArr) throws IOException {
            try {
                if (this.f94945f) {
                    throw new IOException("closed");
                }
                if (aVar.httpCode == -1) {
                    i.h("errorCode.httpCode == -1", new Object[0]);
                    throw null;
                }
                b(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f94940a.writeInt(i10);
                this.f94940a.writeInt(aVar.httpCode);
                if (bArr.length > 0) {
                    this.f94940a.write(bArr);
                }
                this.f94940a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public int J3() {
            return this.f94944e;
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void K4(boolean z10, boolean z11, int i10, int i11, List<f> list) throws IOException {
            if (z11) {
                throw new UnsupportedOperationException();
            }
            if (this.f94945f) {
                throw new IOException("closed");
            }
            c(z10, i10, list);
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void L0() throws IOException {
            try {
                if (this.f94945f) {
                    throw new IOException("closed");
                }
                if (this.f94941b) {
                    if (i.f94906a.isLoggable(Level.FINE)) {
                        i.f94906a.fine(String.format(">> CONNECTION %s", i.f94907b.u()));
                    }
                    this.f94940a.write(i.f94907b.r0());
                    this.f94940a.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void S2(boolean z10, int i10, okio.l lVar, int i11) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            a(i10, z10 ? (byte) 1 : (byte) 0, lVar, i11);
        }

        void a(int i10, byte b10, okio.l lVar, int i11) throws IOException {
            b(i10, i11, (byte) 0, b10);
            if (i11 > 0) {
                this.f94940a.m3(lVar, i11);
            }
        }

        void b(int i10, int i11, byte b10, byte b11) throws IOException {
            if (i.f94906a.isLoggable(Level.FINE)) {
                i.f94906a.fine(b.b(false, i10, i11, b10, b11));
            }
            int i12 = this.f94944e;
            if (i11 > i12) {
                i.h("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i12), Integer.valueOf(i11)});
                throw null;
            }
            if ((Integer.MIN_VALUE & i10) != 0) {
                i.h("reserved bit set: %s", new Object[]{Integer.valueOf(i10)});
                throw null;
            }
            i.n(this.f94940a, i11);
            this.f94940a.writeByte(b10 & 255);
            this.f94940a.writeByte(b11 & 255);
            this.f94940a.writeInt(i10 & Integer.MAX_VALUE);
        }

        void c(boolean z10, int i10, List<f> list) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            this.f94943d.b(list);
            long size = this.f94942c.size();
            int iMin = (int) Math.min(this.f94944e, size);
            long j10 = iMin;
            byte b10 = size == j10 ? (byte) 4 : (byte) 0;
            if (z10) {
                b10 = (byte) (b10 | 1);
            }
            b(i10, iMin, (byte) 1, b10);
            this.f94940a.m3(this.f94942c, j10);
            if (size > j10) {
                d(i10, size - j10);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f94945f = true;
            this.f94940a.close();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void flush() throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            this.f94940a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void g2(n nVar) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            this.f94944e = nVar.l(this.f94944e);
            b(0, 0, (byte) 4, (byte) 1);
            this.f94940a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void j(int i10, int i11, List<f> list) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            this.f94943d.b(list);
            long size = this.f94942c.size();
            int iMin = (int) Math.min(this.f94944e - 4, size);
            long j10 = iMin;
            b(i10, iMin + 4, (byte) 5, size == j10 ? (byte) 4 : (byte) 0);
            this.f94940a.writeInt(i11 & Integer.MAX_VALUE);
            this.f94940a.m3(this.f94942c, j10);
            if (size > j10) {
                d(i10, size - j10);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void l(boolean z10, int i10, int i11) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            b(0, 8, (byte) 6, z10 ? (byte) 1 : (byte) 0);
            this.f94940a.writeInt(i10);
            this.f94940a.writeInt(i11);
            this.f94940a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void q(int i10, long j10) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            if (j10 == 0 || j10 > n3.f6103c) {
                i.h("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{Long.valueOf(j10)});
                throw null;
            }
            b(i10, 4, (byte) 8, (byte) 0);
            this.f94940a.writeInt((int) j10);
            this.f94940a.flush();
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void x0(int i10, List<f> list) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            c(false, i10, list);
        }

        @Override // com.squareup.okhttp.internal.framed.c
        public synchronized void z2(boolean z10, int i10, List<f> list) throws IOException {
            if (this.f94945f) {
                throw new IOException("closed");
            }
            c(z10, i10, list);
        }
    }

    static /* synthetic */ IOException e(String str, Object[] objArr) throws IOException {
        k(str, objArr);
        throw null;
    }

    static /* synthetic */ IllegalArgumentException h(String str, Object[] objArr) {
        j(str, objArr);
        throw null;
    }

    private static IllegalArgumentException j(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    private static IOException k(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(int i10, byte b10, short s10) throws IOException {
        if ((b10 & 8) != 0) {
            i10--;
        }
        if (s10 <= i10) {
            return (short) (i10 - s10);
        }
        k("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s10), Integer.valueOf(i10));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(okio.n nVar) throws IOException {
        return (nVar.readByte() & 255) | ((nVar.readByte() & 255) << 16) | ((nVar.readByte() & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(okio.m mVar, int i10) throws IOException {
        mVar.writeByte((i10 >>> 16) & 255);
        mVar.writeByte((i10 >>> 8) & 255);
        mVar.writeByte(i10 & 255);
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public com.squareup.okhttp.internal.framed.b a(okio.n nVar, boolean z10) {
        return new c(nVar, 4096, z10);
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public com.squareup.okhttp.internal.framed.c b(okio.m mVar, boolean z10) {
        return new d(mVar, z10);
    }

    @Override // com.squareup.okhttp.internal.framed.p
    public x getProtocol() {
        return x.HTTP_2;
    }
}