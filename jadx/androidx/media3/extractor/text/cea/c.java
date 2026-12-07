package androidx.media3.extractor.text.cea;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.m;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.j;
import androidx.media3.extractor.text.n;
import androidx.media3.extractor.text.o;
import androidx.work.z0;
import com.google.common.base.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Cea708Decoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c extends e {
    private static final int A = 127;
    private static final int A0 = 48;
    private static final int B = 159;
    private static final int B0 = 49;
    private static final int C = 255;
    private static final int C0 = 50;
    private static final int D = 31;
    private static final int D0 = 51;
    private static final int E = 127;
    private static final int E0 = 52;
    private static final int F = 159;
    private static final int F0 = 53;
    private static final int G = 255;
    private static final int G0 = 57;
    private static final int H = 0;
    private static final int H0 = 58;
    private static final int I = 3;
    private static final int I0 = 60;
    private static final int J = 8;
    private static final int J0 = 61;
    private static final int K = 12;
    private static final int K0 = 63;
    private static final int L = 13;
    private static final int L0 = 118;
    private static final int M = 14;
    private static final int M0 = 119;
    private static final int N = 16;
    private static final int N0 = 120;
    private static final int O = 17;
    private static final int O0 = 121;
    private static final int P = 23;
    private static final int P0 = 122;
    private static final int Q = 24;
    private static final int Q0 = 123;
    private static final int R = 31;
    private static final int R0 = 124;
    private static final int S = 128;
    private static final int S0 = 125;
    private static final int T = 129;
    private static final int T0 = 126;
    private static final int U = 130;
    private static final int U0 = 127;
    private static final int V = 131;
    private static final int W = 132;
    private static final int X = 133;
    private static final int Y = 134;
    private static final int Z = 135;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final int f56538a0 = 136;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int f56539b0 = 137;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int f56540c0 = 138;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int f56541d0 = 139;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final int f56542e0 = 140;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final int f56543f0 = 141;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final int f56544g0 = 142;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f56545h0 = 143;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f56546i0 = 144;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int f56547j0 = 145;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final int f56548k0 = 146;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int f56549l0 = 151;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int f56550m0 = 152;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f56551n0 = 153;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final int f56552o0 = 154;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f56553p0 = 155;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final int f56554q0 = 156;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final int f56555r0 = 157;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int f56556s0 = 158;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final int f56557t0 = 159;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f56558u = "Cea708Decoder";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final int f56559u0 = 127;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56560v = 8;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final int f56561v0 = 32;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f56562w = 2;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final int f56563w0 = 33;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f56564x = 3;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final int f56565x0 = 37;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f56566y = 4;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final int f56567y0 = 42;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f56568z = 31;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final int f56569z0 = 44;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s0 f56570j = new s0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r0 f56571k = new r0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56572l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f56573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f56574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b[] f56575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f56576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private List<androidx.media3.common.text.a> f56577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private List<androidx.media3.common.text.a> f56578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private C0471c f56579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f56580t;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<a> f56581c = new androidx.media3.extractor.text.cea.b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.text.a f56582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56583b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f10, int i10, int i11, float f11, int i12, float f12, boolean z10, int i13, int i14) {
            a.c cVar = new a.c();
            cVar.B(charSequence);
            cVar.C(alignment);
            cVar.u(f10, i10);
            cVar.v(i11);
            cVar.x(f11);
            cVar.y(i12);
            cVar.A(f12);
            if (z10) {
                cVar.F(i13);
            }
            this.f56582a = cVar.a();
            this.f56583b = i14;
        }
    }

    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class b {
        private static final int A = 0;
        private static final int B = 1;
        private static final int C = 2;
        private static final int D = 3;
        private static final int E = 0;
        private static final int F = 1;
        private static final int G = 2;
        private static final int H = 3;
        private static final int I = 0;
        private static final int J = 3;
        public static final int K = h(2, 2, 2, 0);
        public static final int L;
        public static final int M;
        private static final int N = 1;
        private static final int O = 0;
        private static final int P = 1;
        private static final int Q = 2;
        private static final int R = 3;
        private static final int S = 4;
        private static final int T = 1;
        private static final int[] U;
        private static final int[] V;
        private static final int[] W;
        private static final boolean[] X;
        private static final int[] Y;
        private static final int[] Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        private static final int[] f56584a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        private static final int[] f56585b0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final int f56586v = 99;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final int f56587w = 74;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final int f56588x = 209;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int f56589y = 4;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int f56590z = 15;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<SpannableString> f56591a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f56592b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f56593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f56594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f56596f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56597g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56598h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56599i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f56600j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f56601k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f56602l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f56603m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f56604n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f56605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f56606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f56607q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f56608r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f56609s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f56610t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f56611u;

        static {
            int iH = h(0, 0, 0, 0);
            L = iH;
            int iH2 = h(0, 0, 0, 3);
            M = iH2;
            U = new int[]{0, 0, 0, 0, 0, 2, 0};
            V = new int[]{0, 0, 0, 0, 0, 0, 2};
            W = new int[]{3, 3, 3, 3, 3, 3, 1};
            X = new boolean[]{false, false, false, true, true, true, false};
            Y = new int[]{iH, iH2, iH, iH, iH2, iH, iH};
            Z = new int[]{0, 1, 2, 3, 4, 3, 4};
            f56584a0 = new int[]{0, 0, 0, 0, 0, 3, 3};
            f56585b0 = new int[]{iH, iH, iH, iH, iH, iH2, iH2};
        }

        public b() {
            l();
        }

        public static int g(int i10, int i11, int i12) {
            return h(i10, i11, i12, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int h(int i10, int i11, int i12, int i13) {
            int i14;
            j0.C(i10, 4);
            j0.C(i11, 4);
            j0.C(i12, 4);
            j0.C(i13, 4);
            if (i13 == 0 || i13 == 1) {
                i14 = 255;
            } else if (i13 == 2) {
                i14 = 127;
            } else if (i13 == 3) {
                i14 = 0;
            }
            return Color.argb(i14, i10 > 1 ? 255 : 0, i11 > 1 ? 255 : 0, i12 > 1 ? 255 : 0);
        }

        public void a(char c10) {
            if (c10 != '\n') {
                this.f56592b.append(c10);
                return;
            }
            this.f56591a.add(d());
            this.f56592b.clear();
            if (this.f56605o != -1) {
                this.f56605o = 0;
            }
            if (this.f56606p != -1) {
                this.f56606p = 0;
            }
            if (this.f56607q != -1) {
                this.f56607q = 0;
            }
            if (this.f56609s != -1) {
                this.f56609s = 0;
            }
            while (true) {
                if (this.f56591a.size() < this.f56600j && this.f56591a.size() < 15) {
                    this.f56611u = this.f56591a.size();
                    return;
                }
                this.f56591a.remove(0);
            }
        }

        public void b() {
            int length = this.f56592b.length();
            if (length > 0) {
                this.f56592b.delete(length - 1, length);
            }
        }

        @q0
        public a c() {
            Layout.Alignment alignment;
            float f10;
            float f11;
            int i10;
            float f12;
            int i11;
            if (j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i12 = 0; i12 < this.f56591a.size(); i12++) {
                spannableStringBuilder.append((CharSequence) this.f56591a.get(i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) d());
            int i13 = this.f56601k;
            int i14 = 2;
            if (i13 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i13 != 2) {
                if (i13 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f56601k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f56596f) {
                f10 = this.f56598h / 99.0f;
                f11 = this.f56597g / 99.0f;
            } else {
                f10 = this.f56598h / 209.0f;
                f11 = this.f56597g / 74.0f;
            }
            float f13 = (f10 * 0.9f) + 0.05f;
            float f14 = (f11 * 0.9f) + 0.05f;
            int i15 = this.f56599i;
            if (i15 / 3 == 0) {
                i10 = i15;
                f12 = f13;
                i11 = 0;
            } else if (i15 / 3 == 1) {
                i10 = i15;
                f12 = f13;
                i11 = 1;
            } else {
                i10 = i15;
                f12 = f13;
                i11 = 2;
            }
            if (i10 % 3 == 0) {
                i14 = 0;
            } else if (i10 % 3 == 1) {
                i14 = 1;
            }
            int i16 = this.f56604n;
            return new a(spannableStringBuilder, alignment, f14, 0, i11, f12, i14, -3.4028235E38f, i16 != L, i16, this.f56595e);
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f56592b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f56605o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f56605o, length, 33);
                }
                if (this.f56606p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f56606p, length, 33);
                }
                if (this.f56607q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f56608r), this.f56607q, length, 33);
                }
                if (this.f56609s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f56610t), this.f56609s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.f56591a.clear();
            this.f56592b.clear();
            this.f56605o = -1;
            this.f56606p = -1;
            this.f56607q = -1;
            this.f56609s = -1;
            this.f56611u = 0;
        }

        public void f(boolean z10, int i10, boolean z11, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f56593c = true;
            this.f56594d = z10;
            this.f56595e = i10;
            this.f56596f = z11;
            this.f56597g = i11;
            this.f56598h = i12;
            this.f56599i = i14;
            int i17 = i13 + 1;
            if (this.f56600j != i17) {
                this.f56600j = i17;
                while (true) {
                    if (this.f56591a.size() < this.f56600j && this.f56591a.size() < 15) {
                        break;
                    } else {
                        this.f56591a.remove(0);
                    }
                }
            }
            if (i15 != 0 && this.f56602l != i15) {
                this.f56602l = i15;
                int i18 = i15 - 1;
                int i19 = Y[i18];
                boolean z12 = X[i18];
                int i20 = V[i18];
                int i21 = W[i18];
                int i22 = U[i18];
                this.f56604n = i19;
                this.f56601k = i22;
            }
            if (i16 == 0 || this.f56603m == i16) {
                return;
            }
            this.f56603m = i16;
            int i23 = i16 - 1;
            m(0, 1, 1, false, false, f56584a0[i23], Z[i23]);
            n(K, f56585b0[i23], L);
        }

        public boolean i() {
            return this.f56593c;
        }

        public boolean j() {
            if (this.f56593c) {
                return this.f56591a.isEmpty() && this.f56592b.length() == 0;
            }
            return true;
        }

        public boolean k() {
            return this.f56594d;
        }

        public void l() {
            e();
            this.f56593c = false;
            this.f56594d = false;
            this.f56595e = 4;
            this.f56596f = false;
            this.f56597g = 0;
            this.f56598h = 0;
            this.f56599i = 0;
            this.f56600j = 15;
            this.f56601k = 0;
            this.f56602l = 0;
            this.f56603m = 0;
            int i10 = L;
            this.f56604n = i10;
            this.f56608r = K;
            this.f56610t = i10;
        }

        public void m(int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14) {
            if (this.f56605o != -1) {
                if (!z10) {
                    this.f56592b.setSpan(new StyleSpan(2), this.f56605o, this.f56592b.length(), 33);
                    this.f56605o = -1;
                }
            } else if (z10) {
                this.f56605o = this.f56592b.length();
            }
            if (this.f56606p == -1) {
                if (z11) {
                    this.f56606p = this.f56592b.length();
                }
            } else {
                if (z11) {
                    return;
                }
                this.f56592b.setSpan(new UnderlineSpan(), this.f56606p, this.f56592b.length(), 33);
                this.f56606p = -1;
            }
        }

        public void n(int i10, int i11, int i12) {
            if (this.f56607q != -1 && this.f56608r != i10) {
                this.f56592b.setSpan(new ForegroundColorSpan(this.f56608r), this.f56607q, this.f56592b.length(), 33);
            }
            if (i10 != K) {
                this.f56607q = this.f56592b.length();
                this.f56608r = i10;
            }
            if (this.f56609s != -1 && this.f56610t != i11) {
                this.f56592b.setSpan(new BackgroundColorSpan(this.f56610t), this.f56609s, this.f56592b.length(), 33);
            }
            if (i11 != L) {
                this.f56609s = this.f56592b.length();
                this.f56610t = i11;
            }
        }

        public void o(int i10, int i11) {
            if (this.f56611u != i10) {
                a('\n');
            }
            this.f56611u = i10;
        }

        public void p(boolean z10) {
            this.f56594d = z10;
        }

        public void q(int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
            this.f56604n = i10;
            this.f56601k = i15;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.text.cea.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea708Decoder.java */
    private static final class C0471c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f56614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f56615d = 0;

        public C0471c(int i10, int i11) {
            this.f56612a = i10;
            this.f56613b = i11;
            this.f56614c = new byte[(i11 * 2) - 1];
        }
    }

    public c(int i10, @q0 List<byte[]> list) {
        this.f56574n = i10 == -1 ? 1 : i10;
        this.f56573m = list != null && m.O(list);
        this.f56575o = new b[8];
        for (int i11 = 0; i11 < 8; i11++) {
            this.f56575o[i11] = new b();
        }
        this.f56576p = this.f56575o[0];
    }

    private void A(int i10) {
        if (i10 == 160) {
            this.f56576p.a((char) 13252);
        } else {
            androidx.media3.common.audio.g.a("Invalid G3 character: ", i10, "Cea708Decoder");
            this.f56576p.a('_');
        }
    }

    private void B() {
        this.f56576p.m(this.f56571k.h(4), this.f56571k.h(2), this.f56571k.h(2), this.f56571k.g(), this.f56571k.g(), this.f56571k.h(3), this.f56571k.h(3));
    }

    private void C() {
        int iH = b.h(this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2));
        int iH2 = b.h(this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2));
        this.f56571k.s(2);
        this.f56576p.n(iH, iH2, b.h(this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2), 0));
    }

    private void D() {
        this.f56571k.s(4);
        int iH = this.f56571k.h(4);
        this.f56571k.s(2);
        this.f56576p.o(iH, this.f56571k.h(6));
    }

    private void E() {
        int iH = b.h(this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2));
        int iH2 = this.f56571k.h(2);
        int iH3 = b.h(this.f56571k.h(2), this.f56571k.h(2), this.f56571k.h(2), 0);
        if (this.f56571k.g()) {
            iH2 |= 4;
        }
        boolean zG = this.f56571k.g();
        int iH4 = this.f56571k.h(2);
        int iH5 = this.f56571k.h(2);
        int iH6 = this.f56571k.h(2);
        this.f56571k.s(8);
        this.f56576p.q(iH, iH3, zG, iH2, iH4, iH5, iH6);
    }

    @xc.m({"currentDtvCcPacket"})
    private void F() {
        C0471c c0471c = this.f56579s;
        if (c0471c.f56615d != (c0471c.f56613b * 2) - 1) {
            c0.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f56579s.f56613b * 2) - 1) + ", but current index is " + this.f56579s.f56615d + " (sequence number " + this.f56579s.f56612a + ");");
        }
        r0 r0Var = this.f56571k;
        C0471c c0471c2 = this.f56579s;
        r0Var.p(c0471c2.f56614c, c0471c2.f56615d);
        boolean z10 = false;
        while (true) {
            if (this.f56571k.b() <= 0) {
                break;
            }
            int iH = this.f56571k.h(3);
            int iH2 = this.f56571k.h(5);
            if (iH == 7) {
                this.f56571k.s(2);
                iH = this.f56571k.h(6);
                if (iH < 7) {
                    androidx.media3.common.audio.g.a("Invalid extended service number: ", iH, "Cea708Decoder");
                }
            }
            if (iH2 == 0) {
                if (iH != 0) {
                    c0.n("Cea708Decoder", "serviceNumber is non-zero (" + iH + ") when blockSize is 0");
                }
            } else if (iH != this.f56574n) {
                this.f56571k.t(iH2);
            } else {
                int iE = (iH2 * 8) + this.f56571k.e();
                while (this.f56571k.e() < iE) {
                    int iH3 = this.f56571k.h(8);
                    if (iH3 == 16) {
                        int iH4 = this.f56571k.h(8);
                        if (iH4 <= 31) {
                            u(iH4);
                        } else {
                            if (iH4 <= 127) {
                                z(iH4);
                            } else if (iH4 <= 159) {
                                v(iH4);
                            } else if (iH4 <= 255) {
                                A(iH4);
                            } else {
                                androidx.media3.common.audio.g.a("Invalid extended command: ", iH4, "Cea708Decoder");
                            }
                            z10 = true;
                        }
                    } else if (iH3 <= 31) {
                        s(iH3);
                    } else {
                        if (iH3 <= 127) {
                            x(iH3);
                        } else if (iH3 <= 159) {
                            t(iH3);
                        } else if (iH3 <= 255) {
                            y(iH3);
                        } else {
                            androidx.media3.common.audio.g.a("Invalid base command: ", iH3, "Cea708Decoder");
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            this.f56577q = r();
        }
    }

    private void G() {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f56575o[i10].l();
        }
    }

    private void q() {
        if (this.f56579s == null) {
            return;
        }
        F();
        this.f56579s = null;
    }

    private List<androidx.media3.common.text.a> r() {
        a aVarC;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            if (!this.f56575o[i10].j() && this.f56575o[i10].k() && (aVarC = this.f56575o[i10].c()) != null) {
                arrayList.add(aVarC);
            }
        }
        Collections.sort(arrayList, a.f56581c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(((a) arrayList.get(i11)).f56582a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i10) {
        if (i10 != 0) {
            if (i10 == 3) {
                this.f56577q = r();
                return;
            }
            if (i10 == 8) {
                this.f56576p.b();
                return;
            }
            switch (i10) {
                case 12:
                    G();
                    break;
                case 13:
                    this.f56576p.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i10 >= 17 && i10 <= 23) {
                        androidx.media3.common.audio.g.a("Currently unsupported COMMAND_EXT1 Command: ", i10, "Cea708Decoder");
                        this.f56571k.s(8);
                    } else if (i10 >= 24 && i10 <= 31) {
                        androidx.media3.common.audio.g.a("Currently unsupported COMMAND_P16 Command: ", i10, "Cea708Decoder");
                        this.f56571k.s(16);
                    } else {
                        androidx.media3.common.audio.g.a("Invalid C0 command: ", i10, "Cea708Decoder");
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void t(int i10) {
        int i11 = 1;
        switch (i10) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i12 = i10 + z0.f65976n;
                if (this.f56580t != i12) {
                    this.f56580t = i12;
                    this.f56576p = this.f56575o[i12];
                }
                break;
            case 136:
                while (i11 <= 8) {
                    if (this.f56571k.g()) {
                        this.f56575o[8 - i11].e();
                    }
                    i11++;
                }
                break;
            case 137:
                for (int i13 = 1; i13 <= 8; i13++) {
                    if (this.f56571k.g()) {
                        this.f56575o[8 - i13].p(true);
                    }
                }
                break;
            case 138:
                while (i11 <= 8) {
                    if (this.f56571k.g()) {
                        this.f56575o[8 - i11].p(false);
                    }
                    i11++;
                }
                break;
            case 139:
                for (int i14 = 1; i14 <= 8; i14++) {
                    if (this.f56571k.g()) {
                        this.f56575o[8 - i14].p(!r0.k());
                    }
                }
                break;
            case 140:
                while (i11 <= 8) {
                    if (this.f56571k.g()) {
                        this.f56575o[8 - i11].l();
                    }
                    i11++;
                }
                break;
            case 141:
                this.f56571k.s(8);
                break;
            case 142:
                break;
            case 143:
                G();
                break;
            case 144:
                if (this.f56576p.i()) {
                    B();
                } else {
                    this.f56571k.s(16);
                }
                break;
            case 145:
                if (this.f56576p.i()) {
                    C();
                } else {
                    this.f56571k.s(24);
                }
                break;
            case 146:
                if (this.f56576p.i()) {
                    D();
                } else {
                    this.f56571k.s(16);
                }
                break;
            case w.H2 /* 147 */:
            case w.I2 /* 148 */:
            case w.J2 /* 149 */:
            case 150:
            default:
                androidx.media3.common.audio.g.a("Invalid C1 command: ", i10, "Cea708Decoder");
                break;
            case 151:
                if (this.f56576p.i()) {
                    E();
                } else {
                    this.f56571k.s(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case w.T2 /* 159 */:
                int i15 = i10 - 152;
                w(i15);
                if (this.f56580t != i15) {
                    this.f56580t = i15;
                    this.f56576p = this.f56575o[i15];
                }
                break;
        }
    }

    private void u(int i10) {
        if (i10 <= 7) {
            return;
        }
        if (i10 <= 15) {
            this.f56571k.s(8);
        } else if (i10 <= 23) {
            this.f56571k.s(16);
        } else if (i10 <= 31) {
            this.f56571k.s(24);
        }
    }

    private void v(int i10) {
        if (i10 <= 135) {
            this.f56571k.s(32);
            return;
        }
        if (i10 <= 143) {
            this.f56571k.s(40);
        } else if (i10 <= 159) {
            this.f56571k.s(2);
            this.f56571k.s(this.f56571k.h(6) * 8);
        }
    }

    private void w(int i10) {
        b bVar = this.f56575o[i10];
        this.f56571k.s(2);
        boolean zG = this.f56571k.g();
        this.f56571k.s(2);
        int iH = this.f56571k.h(3);
        boolean zG2 = this.f56571k.g();
        int iH2 = this.f56571k.h(7);
        int iH3 = this.f56571k.h(8);
        int iH4 = this.f56571k.h(4);
        int iH5 = this.f56571k.h(4);
        this.f56571k.s(2);
        this.f56571k.s(6);
        this.f56571k.s(2);
        bVar.f(zG, iH, zG2, iH2, iH3, iH5, iH4, this.f56571k.h(3), this.f56571k.h(3));
    }

    private void x(int i10) {
        if (i10 == 127) {
            this.f56576p.a((char) 9835);
        } else {
            this.f56576p.a((char) (i10 & 255));
        }
    }

    private void y(int i10) {
        this.f56576p.a((char) (i10 & 255));
    }

    private void z(int i10) {
        if (i10 == 32) {
            this.f56576p.a(StringUtil.SPACE);
            return;
        }
        if (i10 == 33) {
            this.f56576p.a(Typography.f108792g);
            return;
        }
        if (i10 == 37) {
            this.f56576p.a(Typography.F);
            return;
        }
        if (i10 == 42) {
            this.f56576p.a((char) 352);
            return;
        }
        if (i10 == 44) {
            this.f56576p.a((char) 338);
            return;
        }
        if (i10 == 63) {
            this.f56576p.a((char) 376);
            return;
        }
        if (i10 == 57) {
            this.f56576p.a(Typography.J);
            return;
        }
        if (i10 == 58) {
            this.f56576p.a((char) 353);
            return;
        }
        if (i10 == 60) {
            this.f56576p.a((char) 339);
            return;
        }
        if (i10 == 61) {
            this.f56576p.a((char) 8480);
            return;
        }
        switch (i10) {
            case 48:
                this.f56576p.a((char) 9608);
                break;
            case 49:
                this.f56576p.a(Typography.f108808w);
                break;
            case 50:
                this.f56576p.a(Typography.f108809x);
                break;
            case 51:
                this.f56576p.a(Typography.f108811z);
                break;
            case 52:
                this.f56576p.a(Typography.A);
                break;
            case 53:
                this.f56576p.a(Typography.E);
                break;
            default:
                switch (i10) {
                    case 118:
                        this.f56576p.a((char) 8539);
                        break;
                    case 119:
                        this.f56576p.a((char) 8540);
                        break;
                    case 120:
                        this.f56576p.a((char) 8541);
                        break;
                    case 121:
                        this.f56576p.a((char) 8542);
                        break;
                    case 122:
                        this.f56576p.a((char) 9474);
                        break;
                    case 123:
                        this.f56576p.a((char) 9488);
                        break;
                    case 124:
                        this.f56576p.a((char) 9492);
                        break;
                    case 125:
                        this.f56576p.a((char) 9472);
                        break;
                    case 126:
                        this.f56576p.a((char) 9496);
                        break;
                    case 127:
                        this.f56576p.a((char) 9484);
                        break;
                    default:
                        androidx.media3.common.audio.g.a("Invalid G2 character: ", i10, "Cea708Decoder");
                        break;
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.extractor.text.k
    public /* bridge */ /* synthetic */ void f(long j10) {
        super.f(j10);
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    public void flush() {
        super.flush();
        this.f56577q = null;
        this.f56578r = null;
        this.f56580t = 0;
        this.f56576p = this.f56575o[0];
        G();
        this.f56579s = null;
    }

    @Override // androidx.media3.extractor.text.cea.e
    protected j g() {
        List<androidx.media3.common.text.a> list = this.f56577q;
        this.f56578r = list;
        list.getClass();
        return new f(list);
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    public String getName() {
        return "Cea708Decoder";
    }

    @Override // androidx.media3.extractor.text.cea.e
    protected void h(n nVar) {
        ByteBuffer byteBuffer = nVar.f50212d;
        byteBuffer.getClass();
        this.f56570j.h0(byteBuffer.array(), byteBuffer.limit());
        while (this.f56570j.a() >= 3) {
            int iU = this.f56570j.U();
            int i10 = iU & 3;
            boolean z10 = (iU & 4) == 4;
            byte bU = (byte) this.f56570j.U();
            byte bU2 = (byte) this.f56570j.U();
            if (i10 == 2 || i10 == 3) {
                if (z10) {
                    if (i10 == 3) {
                        q();
                        int i11 = (bU & 192) >> 6;
                        int i12 = this.f56572l;
                        if (i12 != -1 && i11 != (i12 + 1) % 4) {
                            G();
                            c0.n("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f56572l + " current=" + i11);
                        }
                        this.f56572l = i11;
                        int i13 = bU & okio.h1.f115764a;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        C0471c c0471c = new C0471c(i11, i13);
                        this.f56579s = c0471c;
                        byte[] bArr = c0471c.f56614c;
                        c0471c.f56615d = 1;
                        bArr[0] = bU2;
                    } else {
                        j0.d(i10 == 2);
                        C0471c c0471c2 = this.f56579s;
                        if (c0471c2 == null) {
                            c0.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0471c2.f56614c;
                            int i14 = c0471c2.f56615d;
                            int i15 = i14 + 1;
                            c0471c2.f56615d = i15;
                            bArr2[i14] = bU;
                            c0471c2.f56615d = i14 + 2;
                            bArr2[i15] = bU2;
                        }
                    }
                    C0471c c0471c3 = this.f56579s;
                    if (c0471c3.f56615d == (c0471c3.f56613b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.e
    @q0
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ n d() throws SubtitleDecoderException {
        return super.d();
    }

    @Override // androidx.media3.extractor.text.cea.e
    @q0
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ o a() throws SubtitleDecoderException {
        return super.a();
    }

    @Override // androidx.media3.extractor.text.cea.e
    protected boolean m() {
        return this.f56577q != this.f56578r;
    }

    @Override // androidx.media3.extractor.text.cea.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void b(n nVar) throws SubtitleDecoderException {
        super.b(nVar);
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    public /* bridge */ /* synthetic */ void release() {
    }
}