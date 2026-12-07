package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.q0;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.j;
import androidx.media3.extractor.text.n;
import androidx.media3.extractor.text.o;
import com.google.common.base.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Cea608Decoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a extends e {
    public static final long B = 16000;
    private static final int D = 4;
    private static final int E = 2;
    private static final int F = 1;
    private static final int G = 0;
    private static final int H = 1;
    private static final int I = 0;
    private static final int J = 1;
    private static final int K = 0;
    private static final int L = 1;
    private static final int M = 2;
    private static final int N = 3;
    private static final int R = 7;
    private static final int S = 8;
    private static final int T = 4;
    private static final byte U = -4;
    private static final byte V = 32;
    private static final byte W = 33;
    private static final byte X = 36;
    private static final byte Y = 37;
    private static final byte Z = 38;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final byte f56495a0 = 39;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final byte f56496b0 = 41;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final byte f56497c0 = 42;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final byte f56498d0 = 43;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final byte f56499e0 = 44;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte f56500f0 = 45;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte f56501g0 = 46;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte f56502h0 = 47;
    private long A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f56509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f56510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f56511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f56512n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private List<androidx.media3.common.text.a> f56515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private List<androidx.media3.common.text.a> f56516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f56517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f56518t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f56519u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f56520v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f56521w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f56522x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f56524z;
    private static final String C = "Cea608Decoder";
    private static final int[] O = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] P = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] Q = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int[] f56503i0 = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, w.P1, 104, 105, w.S1, w.T1, 108, 109, w.W1, w.X1, w.Y1, w.Z1, w.f117640a2, w.f117645b2, 116, w.f117655d2, w.f117660e2, w.f117665f2, 120, w.f117675h2, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int[] f56504j0 = {w.f117681i3, 176, 189, w.f117766z3, 8482, w.W2, w.X2, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final int[] f56505k0 = {w.B3, 201, 211, 218, 220, 252, 8216, w.V2, 42, 39, 8212, w.f117656d3, 8480, 8226, 8220, 8221, 192, w.C3, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, w.f117666f3, w.f117746v3};

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int[] f56506l0 = {w.D3, 227, HttpStatus.SC_RESET_CONTENT, 204, 236, 210, 242, 213, 245, w.f117685j2, 125, 92, 94, 95, w.f117690k2, 126, 196, 228, 214, 246, 223, w.Z2, w.Y2, 9474, w.E3, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final boolean[] f56507m0 = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s0 f56508j = new s0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList<C0469a> f56513o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C0469a f56514p = new C0469a(0, 4);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f56523y = 0;

    /* JADX INFO: renamed from: androidx.media3.extractor.text.cea.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cea608Decoder.java */
    private static final class C0469a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f56525i = 32;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f56526j = 15;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<C0470a> f56527a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<SpannableString> f56528b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final StringBuilder f56529c = new StringBuilder();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56531e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56532f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56533g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56534h;

        /* JADX INFO: renamed from: androidx.media3.extractor.text.cea.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cea608Decoder.java */
        private static class C0470a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f56535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f56536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f56537c;

            public C0470a(int i10, boolean z10, int i11) {
                this.f56535a = i10;
                this.f56536b = z10;
                this.f56537c = i11;
            }
        }

        public C0469a(int i10, int i11) {
            j(i10);
            this.f56534h = i11;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f56529c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f56527a.size()) {
                C0470a c0470a = this.f56527a.get(i14);
                boolean z11 = c0470a.f56536b;
                int i16 = c0470a.f56535a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = a.Q[i16];
                    }
                    z10 = z12;
                }
                int i17 = c0470a.f56537c;
                i14++;
                if (i17 != (i14 < this.f56527a.size() ? this.f56527a.get(i14).f56537c : length)) {
                    if (i10 != -1 && !z11) {
                        q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        public void e(char c10) {
            if (this.f56529c.length() < 32) {
                this.f56529c.append(c10);
            }
        }

        public void f() {
            int length = this.f56529c.length();
            if (length > 0) {
                this.f56529c.delete(length - 1, length);
                for (int size = this.f56527a.size() - 1; size >= 0; size--) {
                    C0470a c0470a = this.f56527a.get(size);
                    int i10 = c0470a.f56537c;
                    if (i10 != length) {
                        return;
                    }
                    c0470a.f56537c = i10 - 1;
                }
            }
        }

        @q0
        public androidx.media3.common.text.a g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f56528b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f56528b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f56531e + this.f56532f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f56533g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f56533g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f56530d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f56533g == 1) {
                i14 -= this.f56534h - 1;
            }
            a.c cVar = new a.c();
            cVar.B(spannableStringBuilder);
            cVar.C(Layout.Alignment.ALIGN_NORMAL);
            cVar.u(i14, 1);
            cVar.x(f10);
            cVar.y(i10);
            return cVar.a();
        }

        public boolean i() {
            return this.f56527a.isEmpty() && this.f56528b.isEmpty() && this.f56529c.length() == 0;
        }

        public void j(int i10) {
            this.f56533g = i10;
            this.f56527a.clear();
            this.f56528b.clear();
            this.f56529c.setLength(0);
            this.f56530d = 15;
            this.f56531e = 0;
            this.f56532f = 0;
        }

        public void k() {
            this.f56528b.add(h());
            this.f56529c.setLength(0);
            this.f56527a.clear();
            int iMin = Math.min(this.f56534h, this.f56530d);
            while (this.f56528b.size() >= iMin) {
                this.f56528b.remove(0);
            }
        }

        public void l(int i10) {
            this.f56533g = i10;
        }

        public void m(int i10) {
            this.f56534h = i10;
        }

        public void p(int i10, boolean z10) {
            this.f56527a.add(new C0470a(i10, z10, this.f56529c.length()));
        }
    }

    public a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            j0.d(j10 >= B);
            this.f56512n = j10 * 1000;
        } else {
            this.f56512n = -9223372036854775807L;
        }
        this.f56509k = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f56511m = 0;
            this.f56510l = 0;
        } else if (i10 == 2) {
            this.f56511m = 1;
            this.f56510l = 0;
        } else if (i10 == 3) {
            this.f56511m = 0;
            this.f56510l = 1;
        } else if (i10 != 4) {
            c0.n("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f56511m = 0;
            this.f56510l = 0;
        } else {
            this.f56511m = 1;
            this.f56510l = 1;
        }
        O(0);
        N();
        this.f56524z = true;
        this.A = -9223372036854775807L;
    }

    private void A(byte b10, byte b11) {
        int i10 = O[b10 & 7];
        if ((b11 & 32) != 0) {
            i10++;
        }
        if (i10 != this.f56514p.f56530d) {
            if (this.f56517s != 1 && !this.f56514p.i()) {
                C0469a c0469a = new C0469a(this.f56517s, this.f56518t);
                this.f56514p = c0469a;
                this.f56513o.add(c0469a);
            }
            this.f56514p.f56530d = i10;
        }
        boolean z10 = (b11 & com.google.common.base.c.f81827r) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f56514p.p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f56514p.f56531e = P[i11];
        }
    }

    private static boolean B(byte b10) {
        return (b10 & 224) == 0;
    }

    private static boolean C(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & 224) == 32;
    }

    private static boolean D(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    private static boolean E(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    private static boolean F(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    private static boolean G(byte b10) {
        return (b10 & 240) == 16;
    }

    private boolean H(boolean z10, byte b10, byte b11) {
        if (!z10 || !G(b10)) {
            this.f56520v = false;
        } else {
            if (this.f56520v && this.f56521w == b10 && this.f56522x == b11) {
                this.f56520v = false;
                return true;
            }
            this.f56520v = true;
            this.f56521w = b10;
            this.f56522x = b11;
        }
        return false;
    }

    private static boolean I(byte b10) {
        return (b10 & 246) == 20;
    }

    private static boolean J(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    private static boolean K(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    private static boolean L(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    private void M(byte b10, byte b11) {
        if (L(b10)) {
            this.f56524z = false;
            return;
        }
        if (I(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f56524z = false;
                                break;
                        }
                        return;
                }
            }
            this.f56524z = true;
        }
    }

    private void N() {
        this.f56514p.j(this.f56517s);
        this.f56513o.clear();
        this.f56513o.add(this.f56514p);
    }

    private void O(int i10) {
        int i11 = this.f56517s;
        if (i11 == i10) {
            return;
        }
        this.f56517s = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f56513o.size(); i12++) {
                this.f56513o.get(i12).l(i10);
            }
            return;
        }
        N();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f56515q = Collections.EMPTY_LIST;
        }
    }

    private void P(int i10) {
        this.f56518t = i10;
        this.f56514p.m(i10);
    }

    private boolean Q() {
        return (this.f56512n == -9223372036854775807L || this.A == -9223372036854775807L || l() - this.A < this.f56512n) ? false : true;
    }

    private boolean R(byte b10) {
        if (B(b10)) {
            this.f56523y = s(b10);
        }
        return this.f56523y == this.f56511m;
    }

    private static char r(byte b10) {
        return (char) f56503i0[(b10 & 127) - 32];
    }

    private static int s(byte b10) {
        return (b10 >> 3) & 1;
    }

    private List<androidx.media3.common.text.a> t() {
        int size = this.f56513o.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.media3.common.text.a aVarG = this.f56513o.get(i10).g(Integer.MIN_VALUE);
            arrayList.add(aVarG);
            if (aVarG != null) {
                iMin = Math.min(iMin, aVarG.f48705i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            androidx.media3.common.text.a aVarG2 = (androidx.media3.common.text.a) arrayList.get(i11);
            if (aVarG2 != null) {
                if (aVarG2.f48705i != iMin) {
                    aVarG2 = this.f56513o.get(i11).g(iMin);
                    aVarG2.getClass();
                }
                arrayList2.add(aVarG2);
            }
        }
        return arrayList2;
    }

    private static char u(byte b10) {
        return (char) f56505k0[b10 & com.google.common.base.c.I];
    }

    private static char v(byte b10) {
        return (char) f56506l0[b10 & com.google.common.base.c.I];
    }

    private static char w(byte b10, byte b11) {
        return (b10 & 1) == 0 ? u(b11) : v(b11);
    }

    private static char x(byte b10) {
        return (char) f56504j0[b10 & com.google.common.base.c.f81826q];
    }

    private void y(byte b10) {
        this.f56514p.e(StringUtil.SPACE);
        this.f56514p.p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    private void z(byte b10) {
        if (b10 == 32) {
            O(2);
            return;
        }
        if (b10 == 41) {
            O(3);
            return;
        }
        switch (b10) {
            case 37:
                O(1);
                P(2);
                break;
            case 38:
                O(1);
                P(3);
                break;
            case 39:
                O(1);
                P(4);
                break;
            default:
                int i10 = this.f56517s;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f56515q = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    N();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f56514p.i()) {
                                    this.f56514p.k();
                                    break;
                                }
                                break;
                            case 46:
                                N();
                                break;
                            case 47:
                                this.f56515q = t();
                                N();
                                break;
                        }
                    } else {
                        this.f56514p.f();
                        break;
                    }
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
        this.f56515q = null;
        this.f56516r = null;
        O(0);
        P(4);
        N();
        this.f56519u = false;
        this.f56520v = false;
        this.f56521w = (byte) 0;
        this.f56522x = (byte) 0;
        this.f56523y = 0;
        this.f56524z = true;
        this.A = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.text.cea.e
    protected j g() {
        List<androidx.media3.common.text.a> list = this.f56515q;
        this.f56516r = list;
        list.getClass();
        return new f(list);
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    public String getName() {
        return "Cea608Decoder";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // androidx.media3.extractor.text.cea.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void h(n nVar) {
        ByteBuffer byteBuffer = nVar.f50212d;
        byteBuffer.getClass();
        this.f56508j.h0(byteBuffer.array(), byteBuffer.limit());
        boolean z10 = false;
        while (true) {
            int iA = this.f56508j.a();
            int i10 = this.f56509k;
            if (iA < i10) {
                break;
            }
            int iU = i10 == 2 ? -4 : this.f56508j.U();
            int iU2 = this.f56508j.U();
            int iU3 = this.f56508j.U();
            if ((iU & 2) == 0 && (iU & 1) == this.f56510l) {
                byte b10 = (byte) (iU2 & 127);
                byte b11 = (byte) (iU3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z11 = this.f56519u;
                    if ((iU & 4) == 4) {
                        boolean[] zArr = f56507m0;
                        boolean z12 = zArr[iU2] && zArr[iU3];
                        this.f56519u = z12;
                        if (!H(z12, b10, b11)) {
                            if (this.f56519u) {
                                M(b10, b11);
                                if (this.f56524z && R(b10)) {
                                    if (!B(b10)) {
                                        this.f56514p.e(r(b10));
                                        if ((b11 & 224) != 0) {
                                            this.f56514p.e(r(b11));
                                        }
                                    } else if (J(b10, b11)) {
                                        this.f56514p.e(x(b11));
                                    } else if (C(b10, b11)) {
                                        this.f56514p.f();
                                        this.f56514p.e(w(b10, b11));
                                    } else if (D(b10, b11)) {
                                        y(b11);
                                    } else if (F(b10, b11)) {
                                        A(b10, b11);
                                    } else if (K(b10, b11)) {
                                        this.f56514p.f56532f = b11 - 32;
                                    } else if (E(b10, b11)) {
                                        z(b11);
                                    }
                                    z10 = true;
                                }
                            } else if (z11) {
                                N();
                                z10 = true;
                            }
                        }
                    }
                }
            }
        }
        if (z10) {
            int i11 = this.f56517s;
            if (i11 == 1 || i11 == 3) {
                this.f56515q = t();
                this.A = l();
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.e
    @q0
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ n d() throws SubtitleDecoderException {
        return super.d();
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public o a() throws SubtitleDecoderException {
        o oVarK;
        o oVarA = super.a();
        if (oVarA != null) {
            return oVarA;
        }
        if (!Q() || (oVarK = k()) == null) {
            return null;
        }
        this.f56515q = Collections.EMPTY_LIST;
        this.A = -9223372036854775807L;
        oVarK.q(l(), g(), Long.MAX_VALUE);
        return oVarK;
    }

    @Override // androidx.media3.extractor.text.cea.e
    protected boolean m() {
        return this.f56515q != this.f56516r;
    }

    @Override // androidx.media3.extractor.text.cea.e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void b(n nVar) throws SubtitleDecoderException {
        super.b(nVar);
    }

    @Override // androidx.media3.extractor.text.cea.e, androidx.media3.decoder.d
    public void release() {
    }
}