package com.codebutler.android_websockets;

import androidx.camera.camera2.internal.u;
import com.codebutler.android_websockets.d;
import com.google.common.primitives.t;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class HybiParser {
    private static final int A = 1;
    private static final int B = 2;
    private static final int C = 8;
    private static final int D = 9;
    private static final int E = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f76166p = 255;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f76167q = 128;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f76168r = 128;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f76169s = 64;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f76170t = 32;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f76171u = 16;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f76172v = 15;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f76173w = 127;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f76174x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f76175y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f76176z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f76177a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f76179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f76181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f76182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f76183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f76184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f76185i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f76165o = "HybiParser";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Logger f76164n = Logger.getLogger("HybiParser");
    private static final List<Integer> F = Arrays.asList(0, 1, 2, 8, 9, 10);
    private static final List<Integer> G = Arrays.asList(0, 1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f76178b = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f76186j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f76187k = new byte[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f76188l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteArrayOutputStream f76189m = new ByteArrayOutputStream();

    public static class ProtocolError extends IOException {
        public ProtocolError(String str) {
            super(str);
        }
    }

    public static class a extends DataInputStream {
        public a(InputStream inputStream) {
            super(inputStream);
        }

        public byte[] a(int i10) throws IOException {
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    break;
                }
                i11 += i12;
            }
            if (i11 == i10) {
                return bArr;
            }
            throw new IOException(String.format("Read wrong number of bytes. Got: %s, Expected: %s.", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public HybiParser(d dVar) {
        this.f76177a = dVar;
    }

    private static long a(byte[] bArr, int i10, int i11) {
        if (bArr.length < i11) {
            throw new IllegalArgumentException("length must be less than or equal to b.length");
        }
        long j10 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j10 += (long) ((bArr[i12 + i10] & 255) << (((i11 - 1) - i12) * 8));
        }
        return j10;
    }

    private static byte[] c(byte[] bArr, int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        int length = bArr.length;
        if (i10 < 0 || i10 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        int iMin = Math.min(i12, length - i10);
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10, bArr2, 0, iMin);
        return bArr2;
    }

    private byte[] d(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private void e() throws IOException {
        byte[] bArrM = m(this.f76187k, this.f76186j, 0);
        int i10 = this.f76182f;
        if (i10 == 0) {
            if (this.f76185i == 0) {
                throw new ProtocolError("Mode was not set.");
            }
            this.f76189m.write(bArrM);
            if (this.f76180d) {
                byte[] byteArray = this.f76189m.toByteArray();
                d.c cVarS = this.f76177a.s();
                if (cVarS != null) {
                    if (this.f76185i == 1) {
                        cVarS.b(f(byteArray));
                    } else {
                        cVarS.e(byteArray);
                    }
                }
                r();
                return;
            }
            return;
        }
        if (i10 == 1) {
            if (!this.f76180d) {
                this.f76185i = 1;
                this.f76189m.write(bArrM);
                return;
            }
            String strF = f(bArrM);
            d.c cVarS2 = this.f76177a.s();
            if (cVarS2 != null) {
                cVarS2.b(strF);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (!this.f76180d) {
                this.f76185i = 2;
                this.f76189m.write(bArrM);
                return;
            } else {
                d.c cVarS3 = this.f76177a.s();
                if (cVarS3 != null) {
                    cVarS3.e(bArrM);
                    return;
                }
                return;
            }
        }
        if (i10 != 8) {
            if (i10 != 9) {
                if (i10 == 10) {
                    b.a("Got pong! ", f(bArrM), f76164n);
                    return;
                }
                return;
            } else {
                if (bArrM.length > 125) {
                    throw new ProtocolError("Ping payload too large");
                }
                f76164n.debug("Sending pong!!");
                this.f76177a.A(k(bArrM, 10, -1));
                return;
            }
        }
        int i11 = bArrM.length >= 2 ? bArrM[1] + (bArrM[0] * 256) : 0;
        String strF2 = bArrM.length > 2 ? f(s(bArrM, 2)) : null;
        f76164n.debug("Got close op! " + i11 + " " + strF2);
        d.c cVarS4 = this.f76177a.s();
        if (cVarS4 != null) {
            cVarS4.c(i11, strF2);
        }
    }

    private String f(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] g(Object obj, int i10, int i11) {
        char c10;
        char c11;
        int i12;
        if (this.f76188l) {
            return null;
        }
        byte[] bArrD = obj instanceof String ? d((String) obj) : (byte[]) obj;
        int i13 = i11 > 0 ? 2 : 0;
        int length = bArrD.length + i13;
        int i14 = length <= 125 ? 2 : length <= 65535 ? 4 : 10;
        boolean z10 = this.f76178b;
        int i15 = (z10 ? 4 : 0) + i14;
        int i16 = z10 ? 128 : 0;
        byte[] bArr = new byte[length + i15];
        bArr[0] = (byte) (((byte) i10) | (-128));
        if (length <= 125) {
            bArr[1] = (byte) (i16 | length);
        } else {
            if (length > 65535) {
                bArr[1] = (byte) (i16 | 127);
                double d10 = length;
                c10 = 2;
                c11 = 1;
                i12 = i15;
                bArr[2] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 56.0d))) & 255);
                bArr[3] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 48.0d))) & 255);
                bArr[4] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 40.0d))) & 255);
                bArr[5] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 32.0d))) & 255);
                bArr[6] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 24.0d))) & 255);
                bArr[7] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 16.0d))) & 255);
                bArr[8] = (byte) (((int) Math.floor(d10 / Math.pow(2.0d, 8.0d))) & 255);
                bArr[9] = (byte) (length & 255);
                if (i11 > 0) {
                    bArr[i12] = (byte) (((int) Math.floor(i11 / 256)) & 255);
                    bArr[i12 + 1] = (byte) (i11 & 255);
                }
                System.arraycopy(bArrD, 0, bArr, i12 + i13, bArrD.length);
                if (this.f76178b) {
                    byte[] bArr2 = new byte[4];
                    bArr2[0] = (byte) Math.floor(Math.random() * 256.0d);
                    bArr2[c11] = (byte) Math.floor(Math.random() * 256.0d);
                    bArr2[c10] = (byte) Math.floor(Math.random() * 256.0d);
                    bArr2[3] = (byte) Math.floor(Math.random() * 256.0d);
                    System.arraycopy(bArr2, 0, bArr, i14, 4);
                    m(bArr, bArr2, i12);
                }
                return bArr;
            }
            bArr[1] = (byte) (i16 | 126);
            bArr[2] = (byte) Math.floor(length / 256);
            bArr[3] = (byte) (length & 255);
        }
        c10 = 2;
        c11 = 1;
        i12 = i15;
        if (i11 > 0) {
        }
        System.arraycopy(bArrD, 0, bArr, i12 + i13, bArrD.length);
        if (this.f76178b) {
        }
        return bArr;
    }

    private byte[] i(String str, int i10, int i11) {
        return g(str, i10, i11);
    }

    private byte[] k(byte[] bArr, int i10, int i11) {
        return g(bArr, i10, i11);
    }

    private int l(byte[] bArr) throws ProtocolError {
        long jA = a(bArr, 0, bArr.length);
        if (jA < 0 || jA > 2147483647L) {
            throw new ProtocolError(u.a("Bad integer: ", jA));
        }
        return (int) jA;
    }

    private static byte[] m(byte[] bArr, byte[] bArr2, int i10) {
        if (bArr2.length == 0) {
            return bArr;
        }
        for (int i11 = 0; i11 < bArr.length - i10; i11++) {
            int i12 = i10 + i11;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i11 % 4]);
        }
        return bArr;
    }

    private void n(byte[] bArr) throws ProtocolError {
        this.f76184h = l(bArr);
        this.f76179c = this.f76181e ? 3 : 4;
    }

    private void o(byte b10) {
        boolean z10 = (b10 & 128) == 128;
        this.f76181e = z10;
        int i10 = b10 & 127;
        this.f76184h = i10;
        if (i10 >= 0 && i10 <= 125) {
            this.f76179c = z10 ? 3 : 4;
        } else {
            this.f76183g = i10 == 126 ? 2 : 8;
            this.f76179c = 2;
        }
    }

    private void p(byte b10) throws ProtocolError {
        boolean z10 = (b10 & t.f84657a) == 64;
        boolean z11 = (b10 & 32) == 32;
        boolean z12 = (b10 & com.google.common.base.c.f81827r) == 16;
        if (z10 || z11 || z12) {
            throw new ProtocolError("RSV not zero");
        }
        this.f76180d = (b10 & 128) == 128;
        int i10 = b10 & com.google.common.base.c.f81826q;
        this.f76182f = i10;
        this.f76186j = new byte[0];
        this.f76187k = new byte[0];
        if (!F.contains(Integer.valueOf(i10))) {
            throw new ProtocolError("Bad opcode");
        }
        if (G.contains(Integer.valueOf(this.f76182f)) && !this.f76180d) {
            throw new ProtocolError("Expected non-final packet");
        }
        this.f76179c = 1;
    }

    private void r() {
        this.f76185i = 0;
        this.f76189m.reset();
    }

    private byte[] s(byte[] bArr, int i10) {
        return c(bArr, i10, bArr.length);
    }

    public void b(int i10, String str) {
        if (this.f76188l) {
            return;
        }
        this.f76177a.z(i(str, 8, i10));
        this.f76188l = true;
    }

    public byte[] h(String str) {
        return i(str, 1, -1);
    }

    public byte[] j(byte[] bArr) {
        return k(bArr, 2, -1);
    }

    public void q(String str) {
        this.f76177a.z(i(str, 9, -1));
    }

    public void t(a aVar) throws IOException {
        while (aVar.available() != -1) {
            int i10 = this.f76179c;
            if (i10 == 0) {
                p(aVar.readByte());
            } else if (i10 == 1) {
                o(aVar.readByte());
            } else if (i10 == 2) {
                n(aVar.a(this.f76183g));
            } else if (i10 == 3) {
                this.f76186j = aVar.a(4);
                this.f76179c = 4;
            } else if (i10 == 4) {
                this.f76187k = aVar.a(this.f76184h);
                e();
                this.f76179c = 0;
            }
        }
        d.c cVarS = this.f76177a.s();
        if (cVarS != null) {
            cVarS.c(0, "EOF");
        }
    }
}