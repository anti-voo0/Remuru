package androidx.media3.extractor.text.vobsub;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.q0;
import androidx.media3.common.audio.g;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.d;
import androidx.media3.extractor.text.q;
import com.google.common.collect.k6;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import xc.m;

/* JADX INFO: compiled from: VobsubParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f57016e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57017f = "VobsubParser";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f57018g = new d(k6.I(), -9223372036854775807L, -9223372036854775807L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57019a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57020b = new s0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f57021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Inflater f57022d;

    /* JADX INFO: compiled from: VobsubParser.java */
    private static final class b {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f57023l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f57024m = 1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f57025n = 2;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f57026o = 3;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f57027p = 4;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f57028q = 5;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f57029r = 6;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final int f57030s = 255;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f57034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f57035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int[] f57036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f57038h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        private Rect f57039i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57032b = -9223372036854775807L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f57033c = -9223372036854775807L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f57031a = new int[4];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f57040j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f57041k = -1;

        /* JADX INFO: renamed from: androidx.media3.extractor.text.vobsub.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VobsubParser.java */
        private static final class C0477a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57042a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f57043b;

            private C0477a() {
            }

            C0477a(C0476a c0476a) {
            }
        }

        private static int e(int[] iArr, int i10) {
            return (i10 < 0 || i10 >= iArr.length) ? iArr[0] : iArr[i10];
        }

        private static int f(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException e10) {
                c0.o("VobsubParser", "Parsing color failed", e10);
                return 0;
            }
        }

        @m({"this.palette"})
        private boolean g(long j10, s0 s0Var) {
            int iU = s0Var.U();
            if (iU == 255) {
                return false;
            }
            switch (iU) {
                case 1:
                    this.f57032b = j10;
                case 0:
                    return true;
                case 2:
                    this.f57033c = j10;
                    return true;
                case 3:
                    return j(s0Var);
                case 4:
                    return h(s0Var);
                case 5:
                    return i(s0Var);
                case 6:
                    return k(s0Var);
                default:
                    g.a("Unrecognized command: ", iU, "VobsubParser");
                    return false;
            }
        }

        private boolean h(s0 s0Var) {
            if (s0Var.a() < 2) {
                c0.n("VobsubParser", "Incomplete alpha command");
                return false;
            }
            if (!this.f57035e) {
                c0.n("VobsubParser", "Ignoring alpha command before color command");
                return false;
            }
            int iU = s0Var.U();
            int iU2 = s0Var.U();
            int[] iArr = this.f57031a;
            iArr[3] = r(iArr[3], iU >> 4);
            int[] iArr2 = this.f57031a;
            iArr2[2] = r(iArr2[2], iU & 15);
            int[] iArr3 = this.f57031a;
            iArr3[1] = r(iArr3[1], iU2 >> 4);
            int[] iArr4 = this.f57031a;
            iArr4[0] = r(iArr4[0], iU2 & 15);
            return true;
        }

        private boolean i(s0 s0Var) {
            if (s0Var.a() < 6) {
                c0.n("VobsubParser", "Incomplete area command");
                return false;
            }
            int iU = s0Var.U();
            int iU2 = s0Var.U();
            int i10 = (iU << 4) | (iU2 >> 4);
            int iU3 = ((iU2 & 15) << 8) | s0Var.U();
            int iU4 = s0Var.U();
            int iU5 = s0Var.U();
            this.f57039i = new Rect(i10, (iU4 << 4) | (iU5 >> 4), iU3 + 1, (s0Var.U() | ((iU5 & 15) << 8)) + 1);
            return true;
        }

        @m({"this.palette"})
        private boolean j(s0 s0Var) {
            if (s0Var.a() < 2) {
                c0.n("VobsubParser", "Incomplete color command");
                return false;
            }
            int iU = s0Var.U();
            int iU2 = s0Var.U();
            this.f57031a[3] = e(this.f57036f, iU >> 4);
            this.f57031a[2] = e(this.f57036f, iU & 15);
            this.f57031a[1] = e(this.f57036f, iU2 >> 4);
            this.f57031a[0] = e(this.f57036f, iU2 & 15);
            this.f57035e = true;
            return true;
        }

        private boolean k(s0 s0Var) {
            if (s0Var.a() < 4) {
                c0.n("VobsubParser", "Incomplete offsets command");
                return false;
            }
            this.f57040j = s0Var.c0();
            this.f57041k = s0Var.c0();
            return true;
        }

        @m({"this.palette"})
        private boolean l(s0 s0Var, int i10) {
            boolean z10 = false;
            if (s0Var.a() < 4) {
                return false;
            }
            int iG = s0Var.g();
            int iC0 = s0Var.c0() * 10000;
            int iC02 = s0Var.c0() + i10;
            boolean zG = true;
            if (iC02 != iG && iC02 < s0Var.j()) {
                z10 = true;
            }
            int iJ = z10 ? iC02 : s0Var.j();
            while (s0Var.g() < iJ && zG) {
                zG = g(iC0, s0Var);
            }
            if (z10) {
                s0Var.j0(iC02);
            }
            return z10;
        }

        private void n(r0 r0Var, boolean z10, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i10 = !z10 ? 1 : 0;
            int i11 = i10 * iWidth;
            C0477a c0477a = new C0477a();
            while (true) {
                int i12 = 0;
                do {
                    o(r0Var, iWidth, c0477a);
                    int iMin = Math.min(c0477a.f57043b, iWidth - i12);
                    if (iMin > 0) {
                        int i13 = i11 + iMin;
                        Arrays.fill(iArr, i11, i13, this.f57031a[c0477a.f57042a]);
                        i12 += iMin;
                        i11 = i13;
                    }
                } while (i12 < iWidth);
                i10 += 2;
                if (i10 >= iHeight) {
                    return;
                }
                i11 = i10 * iWidth;
                r0Var.c();
            }
        }

        private static void o(r0 r0Var, int i10, C0477a c0477a) {
            int iH = 0;
            for (int i11 = 1; iH < i11 && i11 <= 64; i11 <<= 2) {
                if (r0Var.b() < 4) {
                    c0477a.f57042a = -1;
                    c0477a.f57043b = 0;
                    return;
                }
                iH = (iH << 4) | r0Var.h(4);
            }
            c0477a.f57042a = iH & 3;
            if (iH >= 4) {
                i10 = iH >> 2;
            }
            c0477a.f57043b = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(s0 s0Var) {
            if (this.f57036f == null) {
                c0.n("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (!this.f57034d) {
                    c0.n("VobsubParser", "Skipping SPU (no plane)");
                    return;
                }
                int iG = s0Var.g() - 2;
                s0Var.j0(s0Var.c0() + iG);
                while (l(s0Var, iG)) {
                }
            }
        }

        private static int r(int i10, int i11) {
            return (i10 & 16777215) | ((i11 * 17) << 24);
        }

        @q0
        public androidx.media3.common.text.a d(s0 s0Var) {
            Rect rect;
            if (this.f57036f == null || !this.f57034d || !this.f57035e || (rect = this.f57039i) == null || this.f57040j == -1 || this.f57041k == -1 || rect.width() < 2 || this.f57039i.height() < 2) {
                return null;
            }
            Rect rect2 = this.f57039i;
            int[] iArr = new int[rect2.height() * rect2.width()];
            r0 r0Var = new r0();
            s0Var.j0(this.f57040j);
            r0Var.n(s0Var);
            n(r0Var, true, rect2, iArr);
            s0Var.j0(this.f57041k);
            r0Var.n(s0Var);
            n(r0Var, false, rect2, iArr);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
            a.c cVar = new a.c();
            cVar.s(bitmapCreateBitmap);
            cVar.x(rect2.left / this.f57037g);
            cVar.y(0);
            cVar.u(rect2.top / this.f57038h, 0);
            cVar.v(0);
            cVar.A(rect2.width() / this.f57037g);
            cVar.t(rect2.height() / this.f57038h);
            return cVar.a();
        }

        public void m(String str) {
            for (String str2 : r1.z2(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrSplit = str2.substring(9).split(",", -1);
                    this.f57036f = new int[strArrSplit.length];
                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                        this.f57036f[i10] = f(strArrSplit[i10].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                    if (strArrSplit2.length != 2) {
                        c0.n("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                    } else {
                        try {
                            this.f57037g = Integer.parseInt(strArrSplit2[0]);
                            this.f57038h = Integer.parseInt(strArrSplit2[1]);
                            this.f57034d = true;
                        } catch (RuntimeException e10) {
                            c0.o("VobsubParser", "Parsing IDX failed", e10);
                        }
                    }
                }
            }
        }

        public void q() {
            this.f57032b = -9223372036854775807L;
            this.f57033c = -9223372036854775807L;
            this.f57035e = false;
            this.f57039i = null;
            this.f57040j = -1;
            this.f57041k = -1;
        }
    }

    public a(List<byte[]> list) {
        b bVar = new b();
        this.f57021c = bVar;
        bVar.m(new String(list.get(0), StandardCharsets.UTF_8));
    }

    private d e() {
        if (this.f57022d == null) {
            this.f57022d = new Inflater();
        }
        if (r1.F1(this.f57019a, this.f57020b, this.f57022d)) {
            this.f57019a.h0(this.f57020b.f(), this.f57020b.j());
        }
        this.f57021c.q();
        int iA = this.f57019a.a();
        if (iA < 2 || this.f57019a.c0() != iA) {
            return f57018g;
        }
        this.f57021c.p(this.f57019a);
        androidx.media3.common.text.a aVarD = this.f57021c.d(this.f57019a);
        return new d(aVarD != null ? k6.J(aVarD) : k6.I(), this.f57021c.f57032b, this.f57021c.f57033c != -9223372036854775807L ? (this.f57021c.f57032b == -9223372036854775807L || this.f57021c.f57033c <= this.f57021c.f57032b) ? this.f57021c.f57033c : this.f57021c.f57033c - this.f57021c.f57032b : -9223372036854775807L);
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<d> rVar) {
        this.f57019a.h0(bArr, i11 + i10);
        this.f57019a.j0(i10);
        rVar.accept(e());
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 2;
    }
}