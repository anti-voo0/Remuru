package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import com.google.common.base.j0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ObuParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49708a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f49709b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49710c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49711d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f49712e = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f49713f = 15;

    /* JADX INFO: compiled from: ObuParser.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f49714b = 4;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f49715c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f49716d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f49717e = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f49718a;

        private b(e eVar, d dVar) throws c {
            int i10 = dVar.f49719a;
            j0.d(i10 == 6 || i10 == 3);
            int iMin = Math.min(4, dVar.f49720b.remaining());
            byte[] bArr = new byte[iMin];
            dVar.f49720b.asReadOnlyBuffer().get(bArr);
            r0 r0Var = new r0(bArr, iMin);
            i.f(eVar.f49721a);
            if (r0Var.g()) {
                this.f49718a = false;
                return;
            }
            int iH = r0Var.h(2);
            boolean zG = r0Var.g();
            i.f(eVar.f49722b);
            if (!zG) {
                this.f49718a = true;
                return;
            }
            boolean zG2 = (iH == 3 || iH == 0) ? true : r0Var.g();
            r0Var.r();
            i.f(!eVar.f49724d);
            if (r0Var.g()) {
                i.f(!eVar.f49725e);
                r0Var.r();
            }
            i.f(eVar.f49723c);
            if (iH != 3) {
                r0Var.r();
            }
            r0Var.s(eVar.f49726f);
            if (iH != 2 && iH != 0 && !zG2) {
                r0Var.s(3);
            }
            this.f49718a = ((iH == 3 || iH == 0) ? 255 : r0Var.h(8)) != 0;
        }

        @q0
        public static b b(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        public boolean a() {
            return this.f49718a;
        }
    }

    /* JADX INFO: compiled from: ObuParser.java */
    private static class c extends Exception {
        private c() {
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ObuParser.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ByteBuffer f49720b;

        private d(int i10, ByteBuffer byteBuffer) {
            this.f49719a = i10;
            this.f49720b = byteBuffer;
        }
    }

    /* JADX INFO: compiled from: ObuParser.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f49727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f49728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49729i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f49730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f49731k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f49732l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f49733m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f49734n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f49735o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f49736p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f49737q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final byte f49738r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final byte f49739s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final byte f49740t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private e(d dVar) throws c {
            int iH;
            int iH2;
            boolean zG;
            ?? r82;
            j0.d(dVar.f49719a == 1);
            int iRemaining = dVar.f49720b.remaining();
            byte[] bArr = new byte[iRemaining];
            dVar.f49720b.asReadOnlyBuffer().get(bArr);
            r0 r0Var = new r0(bArr, iRemaining);
            this.f49727g = r0Var.h(3);
            r0Var.r();
            boolean zG2 = r0Var.g();
            this.f49721a = zG2;
            if (zG2) {
                iH2 = r0Var.h(5);
                this.f49722b = false;
                this.f49730j = false;
                r82 = 0;
                iH = 0;
            } else {
                if (r0Var.g()) {
                    b(r0Var);
                    boolean zG3 = r0Var.g();
                    this.f49722b = zG3;
                    if (zG3) {
                        r0Var.s(47);
                    }
                } else {
                    this.f49722b = false;
                }
                this.f49730j = r0Var.g();
                int iH3 = r0Var.h(5);
                int iH4 = 0;
                int i10 = 0;
                boolean z10 = false;
                iH = 0;
                while (i10 <= iH3) {
                    r0Var.s(12);
                    if (i10 == 0) {
                        iH4 = r0Var.h(5);
                        zG = z10;
                        if (iH4 > 7) {
                            zG = r0Var.g();
                        }
                    } else {
                        zG = z10;
                        if (r0Var.h(5) > 7) {
                            r0Var.r();
                            zG = z10;
                        }
                    }
                    if (this.f49722b) {
                        r0Var.r();
                    }
                    if (this.f49730j && r0Var.g()) {
                        if (i10 == 0) {
                            iH = r0Var.h(4);
                        } else {
                            r0Var.s(4);
                        }
                    }
                    i10++;
                    z10 = zG;
                }
                iH2 = iH4;
                r82 = z10;
            }
            int iH5 = r0Var.h(4);
            int iH6 = r0Var.h(4);
            r0Var.s(iH5 + 1);
            r0Var.s(iH6 + 1);
            if (this.f49721a) {
                this.f49723c = false;
            } else {
                this.f49723c = r0Var.g();
            }
            if (this.f49723c) {
                r0Var.s(4);
                r0Var.s(3);
            }
            r0Var.s(3);
            if (this.f49721a) {
                this.f49725e = true;
                this.f49724d = true;
                this.f49726f = 0;
            } else {
                r0Var.s(4);
                boolean zG4 = r0Var.g();
                if (zG4) {
                    r0Var.s(2);
                }
                if (r0Var.g()) {
                    this.f49724d = true;
                } else {
                    this.f49724d = r0Var.g();
                }
                if (!this.f49724d || r0Var.g()) {
                    this.f49725e = true;
                } else {
                    this.f49725e = r0Var.g();
                }
                if (zG4) {
                    this.f49726f = r0Var.h(3) + 1;
                } else {
                    this.f49726f = 0;
                }
            }
            this.f49728h = iH2;
            this.f49729i = r82;
            this.f49731k = iH;
            r0Var.s(3);
            boolean zG5 = r0Var.g();
            this.f49732l = zG5;
            if (this.f49727g == 2 && zG5) {
                this.f49733m = r0Var.g();
            } else {
                this.f49733m = false;
            }
            if (this.f49727g != 1) {
                this.f49734n = r0Var.g();
            } else {
                this.f49734n = false;
            }
            if (r0Var.g()) {
                this.f49738r = (byte) r0Var.h(8);
                this.f49739s = (byte) r0Var.h(8);
                this.f49740t = (byte) r0Var.h(8);
            } else {
                this.f49738r = (byte) 0;
                this.f49739s = (byte) 0;
                this.f49740t = (byte) 0;
            }
            if (this.f49734n) {
                r0Var.r();
                this.f49735o = false;
                this.f49736p = false;
                this.f49737q = 0;
            } else if (this.f49738r == 1 && this.f49739s == 13 && this.f49740t == 0) {
                this.f49735o = false;
                this.f49736p = false;
                this.f49737q = 0;
            } else {
                r0Var.r();
                int i11 = this.f49727g;
                if (i11 == 0) {
                    this.f49735o = true;
                    this.f49736p = true;
                } else if (i11 == 1) {
                    this.f49735o = false;
                    this.f49736p = false;
                } else if (this.f49733m) {
                    boolean zG6 = r0Var.g();
                    this.f49735o = zG6;
                    if (zG6) {
                        this.f49736p = r0Var.g();
                    } else {
                        this.f49736p = false;
                    }
                } else {
                    this.f49735o = true;
                    this.f49736p = false;
                }
                if (this.f49735o && this.f49736p) {
                    this.f49737q = r0Var.h(2);
                } else {
                    this.f49737q = 0;
                }
            }
            r0Var.r();
        }

        @q0
        public static e a(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        private static void b(r0 r0Var) {
            r0Var.s(64);
            if (r0Var.g()) {
                i.d(r0Var);
            }
        }
    }

    private i() {
    }

    private static int c(ByteBuffer byteBuffer) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            byte b10 = byteBuffer.get();
            i10 |= (b10 & 127) << (i11 * 7);
            if ((b10 & 128) == 0) {
                return i10;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(r0 r0Var) {
        int i10 = 0;
        while (!r0Var.g()) {
            i10++;
        }
        if (i10 < 32) {
            r0Var.s(i10);
        }
    }

    public static List<d> e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b10 = byteBufferAsReadOnlyBuffer.get();
                int i10 = (b10 >> 3) & 15;
                if (((b10 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iC = ((b10 >> 1) & 1) != 0 ? c(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iC > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iC);
                arrayList.add(new d(i10, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iC);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(boolean z10) throws c {
        if (z10) {
            throw new c();
        }
    }
}