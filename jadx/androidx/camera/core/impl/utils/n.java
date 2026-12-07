package androidx.camera.core.impl.utils;

import androidx.annotation.o0;
import androidx.camera.core.impl.utils.l;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.UShort;

/* JADX INFO: compiled from: ExifOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends FilterOutputStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f4887h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f4888i = 65536;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f4889j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f4890k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f4891l = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final short f4893n = 18761;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final short f4894o = 19789;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte f4895p = 42;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f4896q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f4897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f4899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f4886g = "ExifOutputStream";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f4892m = "Exif\u0000\u0000".getBytes(k.f4832g);

    /* JADX INFO: compiled from: ExifOutputStream.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final short f4903a = -40;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final short f4904b = -31;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final short f4905c = -39;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final short f4906d = -64;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final short f4907e = -49;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final short f4908f = -60;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final short f4909g = -56;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final short f4910h = -52;

        private a() {
        }

        public static boolean a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public n(@o0 OutputStream outputStream, @o0 l lVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f4898b = new byte[1];
        this.f4899c = ByteBuffer.allocate(4);
        this.f4900d = 0;
        this.f4897a = lVar;
    }

    private int a(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f4899c.position());
        this.f4899c.put(bArr, i11, iMin);
        return iMin;
    }

    private void b(@o0 d dVar) throws IOException {
        o[][] oVarArr = l.f4864o;
        int[] iArr = new int[oVarArr.length];
        int[] iArr2 = new int[oVarArr.length];
        for (o oVar : l.f4862m) {
            for (int i10 = 0; i10 < l.f4864o.length; i10++) {
                this.f4897a.d(i10).remove(oVar.f4912b);
            }
        }
        if (!this.f4897a.d(1).isEmpty()) {
            this.f4897a.d(0).put(l.f4862m[1].f4912b, k.i(0L, this.f4897a.e()));
        }
        if (!this.f4897a.d(2).isEmpty()) {
            this.f4897a.d(0).put(l.f4862m[2].f4912b, k.i(0L, this.f4897a.e()));
        }
        if (!this.f4897a.d(3).isEmpty()) {
            this.f4897a.d(1).put(l.f4862m[3].f4912b, k.i(0L, this.f4897a.e()));
        }
        for (int i11 = 0; i11 < l.f4864o.length; i11++) {
            Iterator it = this.f4897a.d(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int iS = ((k) ((Map.Entry) it.next()).getValue()).s();
                if (iS > 4) {
                    i12 += iS;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < l.f4864o.length; i13++) {
            if (!this.f4897a.d(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.f4897a.d(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size + 8;
        if (!this.f4897a.d(1).isEmpty()) {
            this.f4897a.d(0).put(l.f4862m[1].f4912b, k.i(iArr[1], this.f4897a.e()));
        }
        if (!this.f4897a.d(2).isEmpty()) {
            this.f4897a.d(0).put(l.f4862m[2].f4912b, k.i(iArr[2], this.f4897a.e()));
        }
        if (!this.f4897a.d(3).isEmpty()) {
            this.f4897a.d(1).put(l.f4862m[3].f4912b, k.i(iArr[3], this.f4897a.e()));
        }
        dVar.f(i14);
        dVar.write(f4892m);
        dVar.d(this.f4897a.e() == ByteOrder.BIG_ENDIAN ? f4894o : f4893n);
        dVar.a(this.f4897a.e());
        dVar.f(42);
        dVar.e(8L);
        for (int i15 = 0; i15 < l.f4864o.length; i15++) {
            if (!this.f4897a.d(i15).isEmpty()) {
                dVar.f(this.f4897a.d(i15).size());
                int size2 = (this.f4897a.d(i15).size() * 12) + iArr[i15] + 2 + 4;
                for (Map.Entry entry : this.f4897a.d(i15).entrySet()) {
                    o oVar2 = (o) ((HashMap) l.b.f4878g.get(i15)).get(entry.getKey());
                    androidx.core.util.t.m(oVar2, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                    int i16 = oVar2.f4911a;
                    k kVar = (k) entry.getValue();
                    int iS2 = kVar.s();
                    dVar.f(i16);
                    dVar.f(kVar.f4848a);
                    dVar.c(kVar.f4849b);
                    if (iS2 > 4) {
                        dVar.e(size2);
                        size2 += iS2;
                    } else {
                        dVar.write(kVar.f4851d);
                        if (iS2 < 4) {
                            while (iS2 < 4) {
                                dVar.b(0);
                                iS2++;
                            }
                        }
                    }
                }
                dVar.e(0L);
                Iterator it2 = this.f4897a.d(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((k) ((Map.Entry) it2.next()).getValue()).f4851d;
                    if (bArr.length > 4) {
                        dVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        dVar.a(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(@o0 byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.f4901e;
            if ((i12 <= 0 && this.f4902f <= 0 && this.f4900d == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.f4901e -= iMin;
                i10 += iMin;
            }
            int i13 = this.f4902f;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.f4902f -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.f4900d;
            if (i14 == 0) {
                int iA = a(2, bArr, i10, i11);
                i10 += iA;
                i11 -= iA;
                if (this.f4899c.position() < 2) {
                    return;
                }
                this.f4899c.rewind();
                if (this.f4899c.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.f4899c.array(), 0, 2);
                this.f4900d = 1;
                this.f4899c.rewind();
                d dVar = new d(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                dVar.d((short) -31);
                b(dVar);
            } else if (i14 != 1) {
                continue;
            } else {
                int iA2 = a(4, bArr, i10, i11);
                i10 += iA2;
                i11 -= iA2;
                if (this.f4899c.position() == 2 && this.f4899c.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.f4899c.array(), 0, 2);
                    this.f4899c.rewind();
                }
                if (this.f4899c.position() < 4) {
                    return;
                }
                this.f4899c.rewind();
                short s10 = this.f4899c.getShort();
                if (s10 == -31) {
                    this.f4901e = (this.f4899c.getShort() & UShort.f107783d) - 2;
                    this.f4900d = 2;
                } else if (a.a(s10)) {
                    ((FilterOutputStream) this).out.write(this.f4899c.array(), 0, 4);
                    this.f4900d = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.f4899c.array(), 0, 4);
                    this.f4902f = (this.f4899c.getShort() & UShort.f107783d) - 2;
                }
                this.f4899c.rewind();
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f4898b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@o0 byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}