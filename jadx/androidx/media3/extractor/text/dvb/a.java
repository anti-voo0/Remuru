package androidx.media3.extractor.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.q;
import androidx.work.z0;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: DvbParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f56633h = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56635j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56636k = 17;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56637l = 18;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56638m = 19;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56639n = 20;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56640o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56641p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56642q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56643r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f56644s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56645t = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f56646u = 17;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56647v = 18;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f56648w = 32;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f56649x = 33;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f56650y = 34;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f56651z = 240;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f56652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f56653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f56654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f56655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0472a f56656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f56657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f56658g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f56634i = "DvbParser";
    private static final byte[] A = {0, 7, 8, com.google.common.base.c.f81826q};
    private static final byte[] B = {0, 119, -120, -1};
    private static final byte[] C = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: androidx.media3.extractor.text.dvb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DvbParser.java */
    private static final class C0472a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f56660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f56661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f56662d;

        public C0472a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f56659a = i10;
            this.f56660b = iArr;
            this.f56661c = iArr2;
            this.f56662d = iArr3;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f56667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56668f;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f56663a = i10;
            this.f56664b = i11;
            this.f56665c = i12;
            this.f56666d = i13;
            this.f56667e = i14;
            this.f56668f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f56671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f56672d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f56669a = i10;
            this.f56670b = z10;
            this.f56671c = bArr;
            this.f56672d = bArr2;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f56676d;

        public d(int i10, int i11, int i12, SparseArray<e> sparseArray) {
            this.f56673a = i10;
            this.f56674b = i11;
            this.f56675c = i12;
            this.f56676d = sparseArray;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56678b;

        public e(int i10, int i11) {
            this.f56677a = i10;
            this.f56678b = i11;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f56683e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56684f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f56685g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f56686h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f56687i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f56688j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f56689k;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, SparseArray<g> sparseArray) {
            this.f56679a = i10;
            this.f56680b = z10;
            this.f56681c = i11;
            this.f56682d = i12;
            this.f56683e = i13;
            this.f56684f = i14;
            this.f56685g = i15;
            this.f56686h = i16;
            this.f56687i = i17;
            this.f56688j = i18;
            this.f56689k = sparseArray;
        }

        public void a(f fVar) {
            SparseArray<g> sparseArray = fVar.f56689k;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                this.f56689k.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
            }
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f56694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56695f;

        public g(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f56690a = i10;
            this.f56691b = i11;
            this.f56692c = i12;
            this.f56693d = i13;
            this.f56694e = i14;
            this.f56695f = i15;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f56698c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<C0472a> f56699d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f56700e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<C0472a> f56701f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f56702g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        public b f56703h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        public d f56704i;

        public h(int i10, int i11) {
            this.f56696a = i10;
            this.f56697b = i11;
        }

        public void a() {
            this.f56698c.clear();
            this.f56699d.clear();
            this.f56700e.clear();
            this.f56701f.clear();
            this.f56702g.clear();
            this.f56703h = null;
            this.f56704i = null;
        }
    }

    public a(List<byte[]> list) {
        s0 s0Var = new s0(list.get(0));
        int iC0 = s0Var.c0();
        int iC02 = s0Var.c0();
        Paint paint = new Paint();
        this.f56652a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f56653b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f56654c = new Canvas();
        this.f56655d = new b(719, 575, 0, 719, 0, 575);
        this.f56656e = new C0472a(0, f(), g(), h());
        this.f56657f = new h(iC0, iC02);
    }

    private static byte[] e(int i10, int i11, r0 r0Var) {
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) r0Var.h(i11);
        }
        return bArr;
    }

    private static int[] f() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i10 = 1; i10 < 16; i10++) {
            if (i10 < 8) {
                iArr[i10] = i(255, (i10 & 1) != 0 ? 255 : 0, (i10 & 2) != 0 ? 255 : 0, (i10 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i10] = i(255, (i10 & 1) != 0 ? 127 : 0, (i10 & 2) != 0 ? 127 : 0, (i10 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] h() {
        int i10;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            if (i11 < 8) {
                iArr[i11] = i(63, (i11 & 1) != 0 ? 255 : 0, (i11 & 2) != 0 ? 255 : 0, (i11 & 4) == 0 ? 0 : 255);
            } else {
                int i12 = i11 & 136;
                int i13 = w.f117661e3;
                if (i12 == 0) {
                    int i14 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i15 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = i(255, i14, i15, i10 + i13);
                } else if (i12 == 8) {
                    int i16 = ((i11 & 1) != 0 ? 85 : 0) + ((i11 & 16) != 0 ? 170 : 0);
                    int i17 = ((i11 & 2) != 0 ? 85 : 0) + ((i11 & 32) != 0 ? 170 : 0);
                    i10 = (i11 & 4) == 0 ? 0 : 85;
                    if ((i11 & 64) == 0) {
                        i13 = 0;
                    }
                    iArr[i11] = i(127, i16, i17, i10 + i13);
                } else if (i12 == 128) {
                    iArr[i11] = i(255, ((i11 & 1) != 0 ? 43 : 0) + 127 + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + 127 + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + 127 + ((i11 & 64) == 0 ? 0 : 85));
                } else if (i12 == 136) {
                    iArr[i11] = i(255, ((i11 & 1) != 0 ? 43 : 0) + ((i11 & 16) != 0 ? 85 : 0), ((i11 & 2) != 0 ? 43 : 0) + ((i11 & 32) != 0 ? 85 : 0), ((i11 & 4) == 0 ? 0 : 43) + ((i11 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int i(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    private static int j(r0 r0Var, int[] iArr, @q0 byte[] bArr, int i10, int i11, @q0 Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int iH;
        int iH2;
        boolean z11 = false;
        while (true) {
            int iH3 = r0Var.h(2);
            if (iH3 != 0) {
                z10 = z11;
                i12 = 1;
            } else {
                if (r0Var.g()) {
                    iH = r0Var.h(3) + 3;
                    iH2 = r0Var.h(2);
                } else {
                    if (r0Var.g()) {
                        z10 = z11;
                        i12 = 1;
                    } else {
                        int iH4 = r0Var.h(2);
                        if (iH4 == 0) {
                            z10 = true;
                        } else if (iH4 == 1) {
                            z10 = z11;
                            i12 = 2;
                        } else if (iH4 == 2) {
                            iH = r0Var.h(4) + 12;
                            iH2 = r0Var.h(2);
                        } else if (iH4 != 3) {
                            z10 = z11;
                        } else {
                            iH = r0Var.h(8) + 29;
                            iH2 = r0Var.h(2);
                        }
                        iH3 = 0;
                        i12 = 0;
                    }
                    iH3 = 0;
                }
                z10 = z11;
                i12 = iH;
                iH3 = iH2;
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static int k(r0 r0Var, int[] iArr, @q0 byte[] bArr, int i10, int i11, @q0 Paint paint, Canvas canvas) {
        boolean z10;
        int i12;
        int iH;
        int iH2;
        boolean z11 = false;
        while (true) {
            int iH3 = r0Var.h(4);
            if (iH3 != 0) {
                z10 = z11;
                i12 = 1;
            } else if (r0Var.g()) {
                if (r0Var.g()) {
                    int iH4 = r0Var.h(2);
                    if (iH4 == 0) {
                        z10 = z11;
                        i12 = 1;
                        iH3 = 0;
                    } else if (iH4 == 1) {
                        iH3 = 0;
                        i12 = 2;
                        z10 = z11;
                    } else if (iH4 == 2) {
                        iH = r0Var.h(4) + 9;
                        iH2 = r0Var.h(4);
                    } else if (iH4 != 3) {
                        z10 = z11;
                        iH3 = 0;
                        i12 = 0;
                    } else {
                        iH = r0Var.h(8) + 25;
                        iH2 = r0Var.h(4);
                    }
                } else {
                    iH = r0Var.h(2) + 4;
                    iH2 = r0Var.h(4);
                }
                z10 = z11;
                i12 = iH;
                iH3 = iH2;
            } else {
                int iH5 = r0Var.h(3);
                if (iH5 != 0) {
                    z10 = z11;
                    i12 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z10 = true;
                    iH3 = 0;
                    i12 = 0;
                }
            }
            if (i12 != 0 && paint != null) {
                if (bArr != null) {
                    iH3 = bArr[iH3];
                }
                paint.setColor(iArr[iH3]);
                canvas.drawRect(i10, i11, i10 + i12, 1 + i11, paint);
            }
            i10 += i12;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static int l(r0 r0Var, int[] iArr, @q0 byte[] bArr, int i10, int i11, @q0 Paint paint, Canvas canvas) {
        boolean z10;
        int iH;
        boolean z11 = false;
        while (true) {
            int iH2 = r0Var.h(8);
            if (iH2 != 0) {
                z10 = z11;
                iH = 1;
            } else if (r0Var.g()) {
                z10 = z11;
                iH = r0Var.h(7);
                iH2 = r0Var.h(8);
            } else {
                int iH3 = r0Var.h(7);
                if (iH3 != 0) {
                    z10 = z11;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z10 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (bArr != null) {
                    iH2 = bArr[iH2];
                }
                paint.setColor(iArr[iH2]);
                canvas.drawRect(i10, i11, i10 + iH, 1 + i11, paint);
            }
            i10 += iH;
            if (z10) {
                return i10;
            }
            z11 = z10;
        }
    }

    private static void m(byte[] bArr, int[] iArr, int i10, int i11, int i12, @q0 Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        r0 r0Var = new r0(bArr, bArr.length);
        byte[] bArrE = null;
        byte[] bArrE2 = null;
        int iJ = i11;
        int i13 = i12;
        byte[] bArrE3 = null;
        while (r0Var.b() != 0) {
            int iH = r0Var.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        if (i10 == 3) {
                            bArr3 = bArrE3 == null ? B : bArrE3;
                        } else if (i10 != 2) {
                            bArr2 = null;
                            paint2 = paint3;
                            iJ = j(r0Var, iArr2, bArr2, iJ, i13, paint2, canvas2);
                            r0Var.c();
                        } else {
                            bArr3 = bArrE2 == null ? A : bArrE2;
                        }
                        paint2 = paint3;
                        bArr2 = bArr3;
                        iJ = j(r0Var, iArr2, bArr2, iJ, i13, paint2, canvas2);
                        r0Var.c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint4 = paint;
                        canvas2 = canvas;
                        paint2 = paint4;
                        iJ = k(r0Var, iArr2, i10 == 3 ? bArrE == null ? C : bArrE : null, iJ, i13, paint2, canvas2);
                        r0Var.c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iJ = l(r0Var, iArr2, null, iJ, i13, paint2, canvas2);
                        break;
                    default:
                        switch (iH) {
                            case 32:
                                bArrE2 = e(4, 4, r0Var);
                                break;
                            case 33:
                                bArrE3 = e(4, 8, r0Var);
                                break;
                            case 34:
                                bArrE = e(16, 8, r0Var);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i13 += 2;
                iJ = i11;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    private static void n(c cVar, C0472a c0472a, int i10, int i11, int i12, @q0 Paint paint, Canvas canvas) {
        int[] iArr = i10 == 3 ? c0472a.f56662d : i10 == 2 ? c0472a.f56661c : c0472a.f56660b;
        m(cVar.f56671c, iArr, i10, i11, i12, paint, canvas);
        m(cVar.f56672d, iArr, i10, i11, i12 + 1, paint, canvas);
    }

    private androidx.media3.extractor.text.d o(r0 r0Var) {
        SparseArray<e> sparseArray;
        int i10;
        while (r0Var.b() >= 48 && r0Var.h(8) == 15) {
            u(r0Var, this.f56657f);
        }
        h hVar = this.f56657f;
        d dVar = hVar.f56704i;
        if (dVar == null) {
            return new androidx.media3.extractor.text.d(k6.I(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f56703h;
        if (bVar == null) {
            bVar = this.f56655d;
        }
        Bitmap bitmap = this.f56658g;
        if (bitmap == null || bVar.f56663a + 1 != bitmap.getWidth() || bVar.f56664b + 1 != this.f56658g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f56663a + 1, bVar.f56664b + 1, Bitmap.Config.ARGB_8888);
            this.f56658g = bitmapCreateBitmap;
            this.f56654c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f56676d;
        int i11 = 0;
        while (i11 < sparseArray2.size()) {
            this.f56654c.save();
            e eVarValueAt = sparseArray2.valueAt(i11);
            f fVar = this.f56657f.f56698c.get(sparseArray2.keyAt(i11));
            int i12 = eVarValueAt.f56677a + bVar.f56665c;
            int i13 = eVarValueAt.f56678b + bVar.f56667e;
            this.f56654c.clipRect(i12, i13, Math.min(fVar.f56681c + i12, bVar.f56666d), Math.min(fVar.f56682d + i13, bVar.f56668f));
            C0472a c0472a = this.f56657f.f56699d.get(fVar.f56685g);
            if (c0472a == null && (c0472a = this.f56657f.f56701f.get(fVar.f56685g)) == null) {
                c0472a = this.f56656e;
            }
            C0472a c0472a2 = c0472a;
            SparseArray<g> sparseArray3 = fVar.f56689k;
            int i14 = 0;
            while (i14 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i14);
                g gVarValueAt = sparseArray3.valueAt(i14);
                c cVar = this.f56657f.f56700e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.f56657f.f56702g.get(iKeyAt);
                }
                if (cVar != null) {
                    sparseArray = sparseArray2;
                    i10 = i14;
                    n(cVar, c0472a2, fVar.f56684f, gVarValueAt.f56692c + i12, gVarValueAt.f56693d + i13, cVar.f56670b ? null : this.f56652a, this.f56654c);
                } else {
                    sparseArray = sparseArray2;
                    i10 = i14;
                }
                i14 = i10 + 1;
                sparseArray2 = sparseArray;
            }
            SparseArray<e> sparseArray4 = sparseArray2;
            if (fVar.f56680b) {
                int i15 = fVar.f56684f;
                this.f56653b.setColor(i15 == 3 ? c0472a2.f56662d[fVar.f56686h] : i15 == 2 ? c0472a2.f56661c[fVar.f56687i] : c0472a2.f56660b[fVar.f56688j]);
                this.f56654c.drawRect(i12, i13, fVar.f56681c + i12, fVar.f56682d + i13, this.f56653b);
            }
            a.c cVar2 = new a.c();
            cVar2.s(Bitmap.createBitmap(this.f56658g, i12, i13, fVar.f56681c, fVar.f56682d));
            cVar2.x(i12 / bVar.f56663a);
            cVar2.y(0);
            cVar2.u(i13 / bVar.f56664b, 0);
            cVar2.v(0);
            cVar2.A(fVar.f56681c / bVar.f56663a);
            cVar2.t(fVar.f56682d / bVar.f56664b);
            arrayList.add(cVar2.a());
            this.f56654c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f56654c.restore();
            i11++;
            sparseArray2 = sparseArray4;
        }
        return new androidx.media3.extractor.text.d(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    private static C0472a p(r0 r0Var, int i10) {
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = r0Var.h(8);
        r0Var.s(8);
        int i13 = 2;
        int i14 = i10 - 2;
        int[] iArrF = f();
        int[] iArrG = g();
        int[] iArrH = h();
        while (i14 > 0) {
            int iH6 = r0Var.h(i12);
            int iH7 = r0Var.h(i12);
            int[] iArr = (iH7 & 128) != 0 ? iArrF : (iH7 & 64) != 0 ? iArrG : iArrH;
            if ((iH7 & 1) != 0) {
                iH3 = r0Var.h(i12);
                iH4 = r0Var.h(i12);
                iH = r0Var.h(i12);
                iH2 = r0Var.h(i12);
                i11 = i14 - 6;
            } else {
                int iH8 = r0Var.h(6) << i13;
                int iH9 = r0Var.h(4) << 4;
                iH = r0Var.h(4) << 4;
                i11 = i14 - 4;
                iH2 = r0Var.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d10 = iH3;
            double d11 = iH4 + z0.f65976n;
            double d12 = iH + z0.f65976n;
            iArr[iH6] = i((byte) (255 - (iH2 & 255)), r1.x((int) ((1.402d * d11) + d10), 0, 255), r1.x((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255), r1.x((int) ((d12 * 1.772d) + d10), 0, 255));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new C0472a(iH5, iArrF, iArrG, iArrH);
    }

    private static b q(r0 r0Var) {
        int i10;
        int i11;
        int i12;
        int iH;
        r0Var.s(4);
        boolean zG = r0Var.g();
        r0Var.s(3);
        int iH2 = r0Var.h(16);
        int iH3 = r0Var.h(16);
        if (zG) {
            int iH4 = r0Var.h(16);
            int iH5 = r0Var.h(16);
            int iH6 = r0Var.h(16);
            iH = r0Var.h(16);
            i12 = iH5;
            i11 = iH6;
            i10 = iH4;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = iH2;
            iH = iH3;
        }
        return new b(iH2, iH3, i10, i12, i11, iH);
    }

    private static c r(r0 r0Var) {
        byte[] bArr;
        int iH = r0Var.h(16);
        r0Var.s(4);
        int iH2 = r0Var.h(2);
        boolean zG = r0Var.g();
        r0Var.s(1);
        byte[] bArr2 = r1.f48988f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = r0Var.h(16);
                int iH4 = r0Var.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    r0Var.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    r0Var.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        r0Var.s(r0Var.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d s(r0 r0Var, int i10) {
        int iH = r0Var.h(8);
        int iH2 = r0Var.h(4);
        int iH3 = r0Var.h(2);
        r0Var.s(2);
        int i11 = i10 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = r0Var.h(8);
            r0Var.s(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(r0Var.h(16), r0Var.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f t(r0 r0Var, int i10) {
        int i11;
        int iH;
        int iH2;
        char c10;
        int iH3 = r0Var.h(8);
        int i12 = 4;
        r0Var.s(4);
        boolean zG = r0Var.g();
        r0Var.s(3);
        int i13 = 16;
        int iH4 = r0Var.h(16);
        int iH5 = r0Var.h(16);
        int iH6 = r0Var.h(3);
        int iH7 = r0Var.h(3);
        int i14 = 2;
        r0Var.s(2);
        int iH8 = r0Var.h(8);
        int iH9 = r0Var.h(8);
        int iH10 = r0Var.h(4);
        int iH11 = r0Var.h(2);
        r0Var.s(2);
        int i15 = i10 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i15 > 0) {
            int iH12 = r0Var.h(i13);
            int iH13 = r0Var.h(i14);
            int iH14 = r0Var.h(i14);
            int iH15 = r0Var.h(12);
            r0Var.s(i12);
            int iH16 = r0Var.h(12);
            int i16 = i15 - 6;
            if (iH13 != 1) {
                i11 = 2;
                if (iH13 != 2) {
                    iH2 = 0;
                    iH = 0;
                    i15 = i16;
                    c10 = '\b';
                }
                sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
                i13 = 16;
                i14 = i11;
                i12 = 4;
            } else {
                i11 = 2;
            }
            c10 = '\b';
            i15 -= 8;
            iH2 = r0Var.h(8);
            iH = r0Var.h(8);
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH2, iH));
            i13 = 16;
            i14 = i11;
            i12 = 4;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void u(r0 r0Var, h hVar) {
        f fVar;
        int iH = r0Var.h(8);
        int iH2 = r0Var.h(16);
        int iH3 = r0Var.h(16);
        int iD = r0Var.d() + iH3;
        if (iH3 * 8 > r0Var.b()) {
            c0.n("DvbParser", "Data field length exceeds limit");
            r0Var.s(r0Var.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == hVar.f56696a) {
                    d dVar = hVar.f56704i;
                    d dVarS = s(r0Var, iH3);
                    if (dVarS.f56675c != 0) {
                        hVar.f56704i = dVarS;
                        hVar.f56698c.clear();
                        hVar.f56699d.clear();
                        hVar.f56700e.clear();
                    } else if (dVar != null && dVar.f56674b != dVarS.f56674b) {
                        hVar.f56704i = dVarS;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f56704i;
                if (iH2 == hVar.f56696a && dVar2 != null) {
                    f fVarT = t(r0Var, iH3);
                    if (dVar2.f56675c == 0 && (fVar = hVar.f56698c.get(fVarT.f56679a)) != null) {
                        fVarT.a(fVar);
                    }
                    hVar.f56698c.put(fVarT.f56679a, fVarT);
                }
                break;
            case 18:
                if (iH2 == hVar.f56696a) {
                    C0472a c0472aP = p(r0Var, iH3);
                    hVar.f56699d.put(c0472aP.f56659a, c0472aP);
                } else if (iH2 == hVar.f56697b) {
                    C0472a c0472aP2 = p(r0Var, iH3);
                    hVar.f56701f.put(c0472aP2.f56659a, c0472aP2);
                }
                break;
            case 19:
                if (iH2 == hVar.f56696a) {
                    c cVarR = r(r0Var);
                    hVar.f56700e.put(cVarR.f56669a, cVarR);
                } else if (iH2 == hVar.f56697b) {
                    c cVarR2 = r(r0Var);
                    hVar.f56702g.put(cVarR2.f56669a, cVarR2);
                }
                break;
            case 20:
                if (iH2 == hVar.f56696a) {
                    hVar.f56703h = q(r0Var);
                }
                break;
        }
        r0Var.t(iD - r0Var.d());
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<androidx.media3.extractor.text.d> rVar) {
        r0 r0Var = new r0(bArr, i11 + i10);
        r0Var.q(i10);
        rVar.accept(o(r0Var));
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.q
    public void reset() {
        this.f56657f.a();
    }
}