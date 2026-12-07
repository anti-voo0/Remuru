package androidx.media3.extractor.text.pgs;

import android.graphics.Bitmap;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.d;
import androidx.media3.extractor.text.q;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: PgsParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f56737e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56738f = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f56739g = 21;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56740h = 22;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56741i = 128;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f56742a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f56743b = new s0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0473a f56744c = new C0473a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Inflater f56745d;

    /* JADX INFO: renamed from: androidx.media3.extractor.text.pgs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PgsParser.java */
    private static final class C0473a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f56746a = new s0();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f56747b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f56748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56749d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56750e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56751f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56752g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56753h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56754i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(s0 s0Var, int i10) {
            int iX;
            if (i10 < 4) {
                return;
            }
            s0Var.l0(3);
            int i11 = i10 - 4;
            if ((s0Var.U() & 128) != 0) {
                if (i11 < 7 || (iX = s0Var.X()) < 4) {
                    return;
                }
                this.f56753h = s0Var.c0();
                this.f56754i = s0Var.c0();
                this.f56746a.f0(iX - 4);
                i11 = i10 - 11;
            }
            int iG = this.f56746a.g();
            int iJ = this.f56746a.j();
            if (iG >= iJ || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iJ - iG);
            s0Var.w(this.f56746a.f(), iG, iMin);
            this.f56746a.j0(iG + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(s0 s0Var, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f56749d = s0Var.c0();
            this.f56750e = s0Var.c0();
            s0Var.l0(11);
            this.f56751f = s0Var.c0();
            this.f56752g = s0Var.c0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(s0 s0Var, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            s0Var.l0(2);
            Arrays.fill(this.f56747b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iU = s0Var.U();
                int iU2 = s0Var.U();
                int iU3 = s0Var.U();
                int iU4 = s0Var.U();
                int iU5 = s0Var.U();
                double d10 = iU2;
                double d11 = iU3 + z0.f65976n;
                double d12 = iU4 + z0.f65976n;
                this.f56747b[iU] = (r1.x((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (iU5 << 24) | (r1.x((int) ((1.402d * d11) + d10), 0, 255) << 16) | r1.x((int) ((d12 * 1.772d) + d10), 0, 255);
            }
            this.f56748c = true;
        }

        @q0
        public androidx.media3.common.text.a d() {
            int iU;
            if (this.f56749d == 0 || this.f56750e == 0 || this.f56753h == 0 || this.f56754i == 0 || this.f56746a.j() == 0 || this.f56746a.g() != this.f56746a.j() || !this.f56748c) {
                return null;
            }
            this.f56746a.j0(0);
            int i10 = this.f56753h * this.f56754i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iU2 = this.f56746a.U();
                if (iU2 != 0) {
                    iU = i11 + 1;
                    iArr[i11] = this.f56747b[iU2];
                } else {
                    int iU3 = this.f56746a.U();
                    if (iU3 != 0) {
                        iU = ((iU3 & 64) == 0 ? iU3 & 63 : ((iU3 & 63) << 8) | this.f56746a.U()) + i11;
                        Arrays.fill(iArr, i11, iU, (iU3 & 128) == 0 ? this.f56747b[0] : this.f56747b[this.f56746a.U()]);
                    }
                }
                i11 = iU;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.f56753h, this.f56754i, Bitmap.Config.ARGB_8888);
            a.c cVar = new a.c();
            cVar.s(bitmapCreateBitmap);
            cVar.x(this.f56751f / this.f56749d);
            cVar.y(0);
            cVar.u(this.f56752g / this.f56750e, 0);
            cVar.v(0);
            cVar.A(this.f56753h / this.f56749d);
            cVar.t(this.f56754i / this.f56750e);
            return cVar.a();
        }

        public void h() {
            this.f56749d = 0;
            this.f56750e = 0;
            this.f56751f = 0;
            this.f56752g = 0;
            this.f56753h = 0;
            this.f56754i = 0;
            this.f56746a.f0(0);
            this.f56748c = false;
        }
    }

    @q0
    private static androidx.media3.common.text.a e(s0 s0Var, C0473a c0473a) {
        int iJ = s0Var.j();
        int iU = s0Var.U();
        int iC0 = s0Var.c0();
        int iG = s0Var.g() + iC0;
        androidx.media3.common.text.a aVarD = null;
        if (iG > iJ) {
            s0Var.j0(iJ);
            return null;
        }
        if (iU != 128) {
            switch (iU) {
                case 20:
                    c0473a.g(s0Var, iC0);
                    break;
                case 21:
                    c0473a.e(s0Var, iC0);
                    break;
                case 22:
                    c0473a.f(s0Var, iC0);
                    break;
            }
        } else {
            aVarD = c0473a.d();
            c0473a.h();
        }
        s0Var.j0(iG);
        return aVarD;
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<d> rVar) {
        this.f56742a.h0(bArr, i11 + i10);
        this.f56742a.j0(i10);
        if (this.f56745d == null) {
            this.f56745d = new Inflater();
        }
        if (r1.F1(this.f56742a, this.f56743b, this.f56745d)) {
            this.f56742a.h0(this.f56743b.f(), this.f56743b.j());
        }
        this.f56744c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f56742a.a() >= 3) {
            androidx.media3.common.text.a aVarE = e(this.f56742a, this.f56744c);
            if (aVarE != null) {
                arrayList.add(aVarE);
            }
        }
        rVar.accept(new d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 2;
    }
}