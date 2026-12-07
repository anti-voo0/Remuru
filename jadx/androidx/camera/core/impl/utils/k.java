package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.j2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: ExifAttribute.java */
/* JADX INFO: loaded from: classes.dex */
final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f4831f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f4833h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f4834i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f4835j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f4836k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f4837l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f4838m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f4839n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f4840o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f4841p = 9;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f4842q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f4843r = 11;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f4844s = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f4830e = "ExifAttribute";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Charset f4832g = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String[] f4845t = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int[] f4846u = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final byte[] f4847v = {65, 83, 67, 73, 73, 0, 0, 0};

    k(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }

    @o0
    public static k a(@o0 String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new k(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f4832g);
        return new k(1, bytes.length, bytes);
    }

    @o0
    public static k b(double d10, @o0 ByteOrder byteOrder) {
        return c(new double[]{d10}, byteOrder);
    }

    @o0
    public static k c(@o0 double[] dArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d10 : dArr) {
            byteBufferWrap.putDouble(d10);
        }
        return new k(12, dArr.length, byteBufferWrap.array());
    }

    @o0
    public static k d(int i10, @o0 ByteOrder byteOrder) {
        return e(new int[]{i10}, byteOrder);
    }

    @o0
    public static k e(@o0 int[] iArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putInt(i10);
        }
        return new k(9, iArr.length, byteBufferWrap.array());
    }

    @o0
    public static k f(@o0 p pVar, @o0 ByteOrder byteOrder) {
        return g(new p[]{pVar}, byteOrder);
    }

    @o0
    public static k g(@o0 p[] pVarArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[10] * pVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (p pVar : pVarArr) {
            byteBufferWrap.putInt((int) pVar.b());
            byteBufferWrap.putInt((int) pVar.a());
        }
        return new k(10, pVarArr.length, byteBufferWrap.array());
    }

    @o0
    public static k h(@o0 String str) {
        byte[] bytes = (str + (char) 0).getBytes(f4832g);
        return new k(2, bytes.length, bytes);
    }

    @o0
    public static k i(long j10, @o0 ByteOrder byteOrder) {
        return j(new long[]{j10}, byteOrder);
    }

    @o0
    public static k j(@o0 long[] jArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j10 : jArr) {
            byteBufferWrap.putInt((int) j10);
        }
        return new k(4, jArr.length, byteBufferWrap.array());
    }

    @o0
    public static k k(@o0 p pVar, @o0 ByteOrder byteOrder) {
        return l(new p[]{pVar}, byteOrder);
    }

    @o0
    public static k l(@o0 p[] pVarArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[5] * pVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (p pVar : pVarArr) {
            byteBufferWrap.putInt((int) pVar.b());
            byteBufferWrap.putInt((int) pVar.a());
        }
        return new k(5, pVarArr.length, byteBufferWrap.array());
    }

    @o0
    public static k m(int i10, @o0 ByteOrder byteOrder) {
        return n(new int[]{i10}, byteOrder);
    }

    @o0
    public static k n(@o0 int[] iArr, @o0 ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f4846u[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putShort((short) i10);
        }
        return new k(3, iArr.length, byteBufferWrap.array());
    }

    public double o(@o0 ByteOrder byteOrder) throws Throwable {
        Object objR = r(byteOrder);
        if (objR == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objR instanceof String) {
            return Double.parseDouble((String) objR);
        }
        if (objR instanceof long[]) {
            if (((long[]) objR).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objR instanceof int[]) {
            if (((int[]) objR).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objR instanceof double[]) {
            double[] dArr = (double[]) objR;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objR instanceof p[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        p[] pVarArr = (p[]) objR;
        if (pVarArr.length == 1) {
            return pVarArr[0].c();
        }
        throw new NumberFormatException("There are more than one component");
    }

    public int p(@o0 ByteOrder byteOrder) throws Throwable {
        Object objR = r(byteOrder);
        if (objR == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objR instanceof String) {
            return Integer.parseInt((String) objR);
        }
        if (objR instanceof long[]) {
            long[] jArr = (long[]) objR;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objR instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objR;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    @q0
    public String q(@o0 ByteOrder byteOrder) throws Throwable {
        Object objR = r(byteOrder);
        if (objR == null) {
            return null;
        }
        if (objR instanceof String) {
            return (String) objR;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (objR instanceof long[]) {
            long[] jArr = (long[]) objR;
            while (i10 < jArr.length) {
                sb2.append(jArr[i10]);
                i10++;
                if (i10 != jArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objR instanceof int[]) {
            int[] iArr = (int[]) objR;
            while (i10 < iArr.length) {
                sb2.append(iArr[i10]);
                i10++;
                if (i10 != iArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objR instanceof double[]) {
            double[] dArr = (double[]) objR;
            while (i10 < dArr.length) {
                sb2.append(dArr[i10]);
                i10++;
                if (i10 != dArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (!(objR instanceof p[])) {
            return null;
        }
        p[] pVarArr = (p[]) objR;
        while (i10 < pVarArr.length) {
            sb2.append(pVarArr[i10].b());
            sb2.append('/');
            sb2.append(pVarArr[i10].a());
            i10++;
            if (i10 != pVarArr.length) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:49), block:B:17:0x0030 */
    /* JADX WARN: Removed duplicated region for block: B:162:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Object r(ByteOrder byteOrder) throws Throwable {
        c cVar;
        InputStream inputStream;
        byte b10;
        byte b11;
        int length = 0;
        InputStream inputStream2 = null;
        try {
            try {
                cVar = new c(this.f4851d);
                try {
                    cVar.e(byteOrder);
                    switch (this.f4848a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.f4851d;
                            if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                String str = new String(bArr, f4832g);
                                try {
                                    cVar.close();
                                    return str;
                                } catch (IOException e10) {
                                    j2.d("ExifAttribute", "IOException occurred while closing InputStream", e10);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b10 + 48)});
                            try {
                                cVar.close();
                                return str2;
                            } catch (IOException e11) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e11);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (this.f4849b >= f4847v.length) {
                                int i10 = 0;
                                while (true) {
                                    byte[] bArr2 = f4847v;
                                    if (i10 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (this.f4851d[i10] == bArr2[i10]) {
                                        i10++;
                                    }
                                }
                            }
                            StringBuilder sb2 = new StringBuilder();
                            while (length < this.f4849b && (b11 = this.f4851d[length]) != 0) {
                                if (b11 >= 32) {
                                    sb2.append((char) b11);
                                } else {
                                    sb2.append('?');
                                }
                                length++;
                            }
                            String string = sb2.toString();
                            try {
                                cVar.close();
                                return string;
                            } catch (IOException e12) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e12);
                                return string;
                            }
                        case 3:
                            int[] iArr = new int[this.f4849b];
                            while (length < this.f4849b) {
                                iArr[length] = cVar.readUnsignedShort();
                                length++;
                            }
                            try {
                                cVar.close();
                                return iArr;
                            } catch (IOException e13) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e13);
                                return iArr;
                            }
                        case 4:
                            long[] jArr = new long[this.f4849b];
                            while (length < this.f4849b) {
                                jArr[length] = cVar.c();
                                length++;
                            }
                            try {
                                cVar.close();
                                return jArr;
                            } catch (IOException e14) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e14);
                                return jArr;
                            }
                        case 5:
                            p[] pVarArr = new p[this.f4849b];
                            while (length < this.f4849b) {
                                pVarArr[length] = new p(cVar.c(), cVar.c());
                                length++;
                            }
                            try {
                                cVar.close();
                                return pVarArr;
                            } catch (IOException e15) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e15);
                                return pVarArr;
                            }
                        case 8:
                            int[] iArr2 = new int[this.f4849b];
                            while (length < this.f4849b) {
                                iArr2[length] = cVar.readShort();
                                length++;
                            }
                            try {
                                cVar.close();
                                return iArr2;
                            } catch (IOException e16) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e16);
                                return iArr2;
                            }
                        case 9:
                            int[] iArr3 = new int[this.f4849b];
                            while (length < this.f4849b) {
                                iArr3[length] = cVar.readInt();
                                length++;
                            }
                            try {
                                cVar.close();
                                return iArr3;
                            } catch (IOException e17) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e17);
                                return iArr3;
                            }
                        case 10:
                            p[] pVarArr2 = new p[this.f4849b];
                            while (length < this.f4849b) {
                                pVarArr2[length] = new p(cVar.readInt(), cVar.readInt());
                                length++;
                            }
                            try {
                                cVar.close();
                                return pVarArr2;
                            } catch (IOException e18) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e18);
                                return pVarArr2;
                            }
                        case 11:
                            double[] dArr = new double[this.f4849b];
                            while (length < this.f4849b) {
                                dArr[length] = cVar.readFloat();
                                length++;
                            }
                            try {
                                cVar.close();
                                return dArr;
                            } catch (IOException e19) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e19);
                                return dArr;
                            }
                        case 12:
                            double[] dArr2 = new double[this.f4849b];
                            while (length < this.f4849b) {
                                dArr2[length] = cVar.readDouble();
                                length++;
                            }
                            try {
                                cVar.close();
                                return dArr2;
                            } catch (IOException e20) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e20);
                                return dArr2;
                            }
                        default:
                            try {
                                cVar.close();
                                return null;
                            } catch (IOException e21) {
                                j2.d("ExifAttribute", "IOException occurred while closing InputStream", e21);
                                return null;
                            }
                    }
                } catch (IOException e22) {
                    e = e22;
                    j2.r("ExifAttribute", "IOException occurred during reading a value", e);
                    if (cVar != null) {
                        try {
                            cVar.close();
                        } catch (IOException e23) {
                            j2.d("ExifAttribute", "IOException occurred while closing InputStream", e23);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e24) {
                        j2.d("ExifAttribute", "IOException occurred while closing InputStream", e24);
                    }
                }
                throw th;
            }
        } catch (IOException e25) {
            e = e25;
            cVar = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
            }
            throw th;
        }
    }

    public int s() {
        return f4846u[this.f4848a] * this.f4849b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(f4845t[this.f4848a]);
        sb2.append(", data length:");
        return android.support.v4.media.b.a(sb2, this.f4851d.length, ")");
    }

    k(int i10, int i11, long j10, byte[] bArr) {
        this.f4848a = i10;
        this.f4849b = i11;
        this.f4850c = j10;
        this.f4851d = bArr;
    }
}