package androidx.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.q0;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.common.z;
import androidx.media3.extractor.a;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.b1;
import androidx.media3.extractor.l0;
import androidx.media3.extractor.p;
import androidx.media3.extractor.s;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.t0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import androidx.media3.extractor.z0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.objectweb.asm.w;
import xc.m;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class f implements s {
    private static final int A1 = 155;
    private static final int A2 = 2274716;
    private static final int A3 = 65534;
    private static final int B1 = 30113;
    private static final int B2 = 30320;
    private static final int B3 = 1;
    private static final int C1 = 166;
    private static final int C2 = 30321;
    private static final int D1 = 238;
    private static final int D2 = 30322;
    private static final Map<String, Integer> D3;
    private static final int E1 = 165;
    private static final int E2 = 30323;
    private static final int F1 = 251;
    private static final int F2 = 30324;
    private static final int G1 = 374648427;
    private static final int G2 = 30325;
    private static final int H1 = 174;
    private static final int H2 = 21432;
    private static final int I1 = 215;
    private static final int I2 = 21936;
    private static final int J1 = 131;
    private static final int J2 = 21945;
    private static final int K1 = 136;
    private static final int K2 = 21938;
    private static final int L1 = 21930;
    private static final int L2 = 21946;
    private static final int M1 = 2352003;
    private static final int M2 = 21947;
    private static final int N1 = 21998;
    private static final int N2 = 21948;
    private static final int O1 = 16868;
    private static final int O2 = 21949;
    private static final int P1 = 16871;
    private static final int P2 = 21968;
    private static final int Q1 = 16877;
    private static final int Q2 = 21969;
    private static final int R1 = 21358;
    private static final int R2 = 21970;
    private static final int S1 = 134;
    private static final int S2 = 21971;
    private static final int T1 = 25506;
    private static final int T2 = 21972;
    private static final int U1 = 22186;
    private static final int U2 = 21973;
    private static final int V1 = 22203;
    private static final int V2 = 21974;
    private static final int W1 = 30114;
    private static final int W2 = 21975;
    private static final int X1 = 224;
    private static final int X2 = 21976;
    private static final int Y1 = 176;
    private static final int Y2 = 21977;
    private static final int Z1 = 186;
    private static final int Z2 = 21978;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private static final int f55777a2 = 21680;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final int f55778a3 = 4;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private static final int f55780b2 = 21690;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final int f55781b3 = 1685480259;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private static final int f55783c2 = 21682;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final int f55784c3 = 1685485123;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private static final int f55786d2 = 225;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final int f55787d3 = 0;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final int f55789e2 = 159;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final int f55790e3 = 1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private static final int f55791f1 = 8192;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final int f55792f2 = 25188;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final int f55793f3 = 2;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final int f55794g1 = 5760;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final int f55795g2 = 181;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final int f55796g3 = 3;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final int f55797h1 = 8;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private static final int f55798h2 = 28032;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final int f55799h3 = 1482049860;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final int f55800i1 = 440786851;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final int f55801i2 = 25152;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private static final int f55802i3 = 859189832;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final int f55803j1 = 17143;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private static final int f55804j2 = 20529;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final int f55805j3 = 826496599;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static final int f55806k1 = 17026;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private static final int f55807k2 = 20530;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final int f55808k3 = 20;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static final int f55809l1 = 17029;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private static final int f55810l2 = 20532;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final long f55811l3 = 10000000;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private static final int f55812m1 = 408125543;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private static final int f55813m2 = 16980;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f55815n0 = 1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private static final int f55816n1 = 357149030;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private static final int f55817n2 = 16981;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private static final int f55818n3 = 19;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f55819o0 = 2;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private static final int f55820o1 = 290298740;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private static final int f55821o2 = 20533;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final long f55822o3 = 1000;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f55824p1 = 19899;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f55825p2 = 18401;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private static final int f55828q1 = 21419;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private static final int f55829q2 = 18402;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final int f55831r0 = -1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private static final int f55832r1 = 21420;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private static final int f55833r2 = 18407;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int f55835s0 = 0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int f55836s1 = 357149030;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private static final int f55837s2 = 18408;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final int f55838s3 = 21;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final int f55839t0 = 1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private static final int f55840t1 = 2807729;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private static final int f55841t2 = 475249515;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final long f55842t3 = 10000;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final int f55843u0 = 2;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private static final int f55844u1 = 17545;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private static final int f55845u2 = 187;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final int f55848v1 = 524531317;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private static final int f55849v2 = 179;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static final int f55852w1 = 231;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final int f55853w2 = 247;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private static final int f55854w3 = 25;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final int f55856x1 = 163;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final int f55857x2 = 183;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private static final long f55858x3 = 1000;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final int f55860y1 = 160;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final int f55861y2 = 241;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private static final int f55864z1 = 161;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final int f55865z2 = 240;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private static final int f55866z3 = 18;
    private boolean A;

    @q0
    private e B;
    private boolean C;
    private int D;
    private long E;
    private final SparseArray<List<d.a>> F;
    private boolean G;
    private long H;
    private int I;
    private long J;
    private long K;
    private int L;
    private boolean M;
    private long N;
    private long O;
    private long P;
    private boolean Q;
    private int R;
    private long S;
    private long T;
    private int U;
    private int V;
    private int[] W;
    private int X;
    private int Y;
    private int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f55867a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f55868b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f55869c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.extractor.mkv.c f55870d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f55871d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f55872e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f55873e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray<e> f55874f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f55875f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f55876g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f55877g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f55878h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f55879h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q.a f55880i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f55881i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s0 f55882j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f55883j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s0 f55884k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private byte f55885k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final s0 f55886l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f55887l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s0 f55888m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private u f55889m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s0 f55890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s0 f55891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s0 f55892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final s0 f55893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final s0 f55894r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final s0 f55895s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ByteBuffer f55896t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f55897u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f55898v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f55899w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f55900x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f55901y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f55902z;
    private static final String O0 = "A_EAC3";
    private static final String M0 = "A_MPEG/L3";

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final String f55826p3 = "%02d:%02d:%02d,%03d";
    private static final String K0 = "A_AAC";
    private static final String I0 = "A_VORBIS";
    private static final String G0 = "V_MS/VFW/FOURCC";
    private static final String E0 = "V_MPEG4/ISO/AVC";
    private static final String C0 = "V_MPEG4/ISO/ASP";

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final String f55785d1 = "S_HDMV/PGS";
    private static final String A0 = "V_MPEG2";

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f55779b1 = "S_TEXT/WEBVTT";
    private static final String Z0 = "S_TEXT/ASS";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f55859y0 = "V_VP9";
    private static final String X0 = "A_PCM/FLOAT/IEEE";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final String f55851w0 = "webm";
    private static final String V0 = "A_PCM/INT/LIT";

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private static final String f55862y3 = "%02d:%02d:%02d.%03d";
    private static final String T0 = "A_FLAC";
    private static final String R0 = "A_DTS/EXPRESS";

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final String f55846u3 = "%01d:%02d:%02d:%02d";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f55827q0 = "MatroskaExtractor";
    private static final String P0 = "A_TRUEHD";
    private static final String N0 = "A_AC3";
    private static final String L0 = "A_MPEG/L2";
    private static final String J0 = "A_OPUS";
    private static final String H0 = "V_THEORA";
    private static final String F0 = "V_MPEGH/ISO/HEVC";
    private static final String D0 = "V_MPEG4/ISO/AP";

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final String f55788e1 = "S_DVBSUB";
    private static final String B0 = "V_MPEG4/ISO/SP";

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final String f55782c1 = "S_VOBSUB";

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final String f55776a1 = "S_TEXT/SSA";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final String f55863z0 = "V_AV1";
    private static final String Y0 = "S_TEXT/UTF8";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f55855x0 = "V_VP8";
    private static final String W0 = "A_PCM/INT/BIG";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f55847v0 = "matroska";
    private static final String U0 = "A_MS/ACM";
    private static final String S0 = "A_DTS/LOSSLESS";
    private static final String Q0 = "A_DTS";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Deprecated
    public static final x f55823p0 = new androidx.media3.extractor.mkv.e();

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final byte[] f55814m3 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final byte[] f55830q3 = r1.Y0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final byte[] f55834r3 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final byte[] f55850v3 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID C3 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private final class c implements androidx.media3.extractor.mkv.b {
        private c() {
        }

        @Override // androidx.media3.extractor.mkv.b
        public void a(int i10) throws ParserException {
            f.this.q(i10);
        }

        @Override // androidx.media3.extractor.mkv.b
        public void b(int i10, double d10) throws ParserException {
            f.this.t(i10, d10);
        }

        @Override // androidx.media3.extractor.mkv.b
        public void c(int i10, int i11, t tVar) throws IOException {
            f.this.o(i10, i11, tVar);
        }

        @Override // androidx.media3.extractor.mkv.b
        public void d(int i10, long j10) throws ParserException {
            f.this.z(i10, j10);
        }

        @Override // androidx.media3.extractor.mkv.b
        public void e(int i10, String str) throws ParserException {
            f.this.K(i10, str);
        }

        @Override // androidx.media3.extractor.mkv.b
        public void f(int i10, long j10, long j11) throws ParserException {
            f.this.J(i10, j10, j11);
        }

        @Override // androidx.media3.extractor.mkv.b
        public int g(int i10) {
            return f.this.w(i10);
        }

        @Override // androidx.media3.extractor.mkv.b
        public boolean h(int i10) {
            return f.this.B(i10);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private static final class d implements z0, androidx.media3.extractor.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private final androidx.media3.extractor.g f55904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<List<a>> f55905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f55906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f55907d;

        /* JADX INFO: compiled from: MatroskaExtractor.java */
        private static final class a implements Comparable<a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f55908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f55909b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final long f55910c;

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                return Long.compare(this.f55908a, aVar.f55908a);
            }

            public boolean equals(@q0 Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f55908a == aVar.f55908a && this.f55909b == aVar.f55909b && this.f55910c == aVar.f55910c;
            }

            public int hashCode() {
                return Objects.hash(Long.valueOf(this.f55908a), Long.valueOf(this.f55909b), Long.valueOf(this.f55910c));
            }

            private a(long j10, long j11, long j12) {
                this.f55908a = j10;
                this.f55909b = j11;
                this.f55910c = j12;
            }
        }

        public d(SparseArray<List<a>> sparseArray, long j10, int i10, long j11, long j12) {
            this.f55905b = sparseArray;
            this.f55906c = j10;
            this.f55907d = i10;
            this.f55904a = l(sparseArray, j10, i10, j11, j12);
        }

        @q0
        private static androidx.media3.extractor.g l(SparseArray<List<a>> sparseArray, long j10, int i10, long j11, long j12) {
            int i11;
            List<a> list = sparseArray.get(i10);
            if (list == null || list.isEmpty()) {
                return null;
            }
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = list.get(i13);
                jArrCopyOf3[i13] = aVar.f55908a;
                jArrCopyOf[i13] = aVar.f55909b;
            }
            while (true) {
                i11 = size - 1;
                if (i12 >= i11) {
                    break;
                }
                int i14 = i12 + 1;
                iArrCopyOf[i12] = (int) (jArrCopyOf[i14] - jArrCopyOf[i12]);
                jArrCopyOf2[i12] = jArrCopyOf3[i14] - jArrCopyOf3[i12];
                i12 = i14;
            }
            int i15 = i11;
            while (i15 > 0 && jArrCopyOf3[i15] >= j10) {
                i15--;
            }
            iArrCopyOf[i15] = (int) ((j11 + j12) - jArrCopyOf[i15]);
            jArrCopyOf2[i15] = j10 - jArrCopyOf3[i15];
            if (i15 < i11) {
                c0.n("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i16 = i15 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i16);
            }
            return new androidx.media3.extractor.g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            androidx.media3.extractor.g gVar = this.f55904a;
            if (gVar != null) {
                return gVar.b(j10);
            }
            t0 t0Var = t0.f56490c;
            return new s0.a(t0Var, t0Var);
        }

        @Override // androidx.media3.extractor.i
        @q0
        public androidx.media3.extractor.g c() {
            return this.f55904a;
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return e(this.f55907d);
        }

        @Override // androidx.media3.extractor.z0
        public boolean e(int i10) {
            List<a> list = this.f55905b.get(i10);
            return (list == null || list.isEmpty()) ? false : true;
        }

        @Override // androidx.media3.extractor.z0
        public s0.a i(long j10, int i10) {
            int i11;
            int i12;
            List<a> list = this.f55905b.get(i10);
            if ((list == null || list.isEmpty()) && i10 != (i11 = this.f55907d)) {
                list = this.f55905b.get(i11);
            }
            if (list == null || list.isEmpty()) {
                t0 t0Var = t0.f56490c;
                return new s0.a(t0Var, t0Var);
            }
            int iL = r1.l(list, new a(j10, -1L, -1L), true, false);
            if (iL == -1) {
                a aVar = list.get(0);
                t0 t0Var2 = new t0(aVar.f55908a, aVar.f55909b);
                return new s0.a(t0Var2, t0Var2);
            }
            a aVar2 = list.get(iL);
            t0 t0Var3 = new t0(aVar2.f55908a, aVar2.f55909b);
            if (aVar2.f55908a >= j10 || (i12 = iL + 1) >= list.size()) {
                return new s0.a(t0Var3, t0Var3);
            }
            a aVar3 = list.get(i12);
            return new s0.a(t0Var3, new t0(aVar3.f55908a, aVar3.f55909b));
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return this.f55906c;
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    protected static final class e {

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        private static final int f55911d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        private static final int f55912e0 = 50000;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private static final int f55913f0 = 1000;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private static final int f55914g0 = 200;
        public byte[] P;
        public b1 V;
        public boolean X;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55915a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public a1 f55916a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f55917b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public m0 f55918b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f55919c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f55920c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f55921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f55922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55924g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f55925h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f55926i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f55927j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public a1.a f55928k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f55929l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DrmInitData f55930m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f55931n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f55932o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f55933p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f55934q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f55935r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f55936s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f55937t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f55938u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f55939v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f55940w = 0.0f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte[] f55941x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f55942y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f55943z = false;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = 1000;
        public int E = 200;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public float N = -1.0f;
        public float O = -1.0f;
        public int Q = 1;
        public int R = -1;
        public int S = 8000;
        public long T = 0;
        public long U = 0;
        public boolean W = false;
        public boolean Y = true;
        private String Z = "eng";

        protected e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @xc.d({"output"})
        public void g() {
            this.f55916a0.getClass();
        }

        private static long h(List<d.a> list, long j10, long j11, long j12) {
            long j13;
            long j14;
            if (list.isEmpty()) {
                return -9223372036854775807L;
            }
            int iMin = Math.min(list.size(), 20);
            double d10 = 0.0d;
            int i10 = -1;
            for (int i11 = 0; i11 < iMin; i11++) {
                d.a aVar = list.get(i11);
                if (aVar.f55908a > f.f55811l3) {
                    break;
                }
                if (i11 < list.size() - 1) {
                    d.a aVar2 = list.get(i11 + 1);
                    j13 = (aVar2.f55909b + aVar2.f55910c) - (aVar.f55909b + aVar.f55910c);
                    j14 = aVar2.f55908a - aVar.f55908a;
                } else {
                    j13 = (j11 + j12) - (aVar.f55909b + aVar.f55910c);
                    j14 = j10 - aVar.f55908a;
                }
                if (j14 > 0) {
                    double d11 = j13 / j14;
                    if (d11 > d10) {
                        i10 = i11;
                        d10 = d11;
                    }
                }
            }
            if (i10 == -1) {
                return -9223372036854775807L;
            }
            return list.get(i10).f55908a;
        }

        @xc.d({"codecPrivate"})
        private byte[] i(String str) throws ParserException {
            byte[] bArr = this.f55929l;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.a("Missing CodecPrivate for codec " + str, null);
        }

        @q0
        private byte[] j() {
            if (this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f || this.O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.N + 0.5f));
            byteBufferOrder.putShort((short) (this.O + 0.5f));
            byteBufferOrder.putShort((short) this.D);
            byteBufferOrder.putShort((short) this.E);
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(SparseArray<List<d.a>> sparseArray, long j10, long j11, long j12) {
            List<d.a> list;
            if (this.f55922e != 2 || (list = sparseArray.get(this.f55921d)) == null || list.isEmpty()) {
                return;
            }
            long jH = h(list, j10, j11, j12);
            if (jH != -9223372036854775807L) {
                m0 m0Var = this.f55918b0;
                m0Var.getClass();
                g1 g1Var = m0Var.f48324l;
                androidx.media3.extractor.metadata.e eVar = new androidx.media3.extractor.metadata.e(jH);
                g1 g1Var2 = g1Var == null ? new g1(eVar) : g1Var.a(eVar);
                m0.b bVarB = this.f55918b0.b();
                bVarB.s0(g1Var2);
                this.f55918b0 = bVarB.Q();
            }
        }

        private static Pair<String, List<byte[]>> n(androidx.media3.common.util.s0 s0Var) throws ParserException {
            try {
                s0Var.l0(16);
                long J = s0Var.J();
                if (J == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (J == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (J != 826496599) {
                    c0.n("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrF = s0Var.f();
                for (int iG = s0Var.g() + 20; iG < bArrF.length - 4; iG++) {
                    if (bArrF[iG] == 0 && bArrF[iG + 1] == 0 && bArrF[iG + 2] == 1 && bArrF[iG + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrF, iG, bArrF.length)));
                    }
                }
                throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean o(androidx.media3.common.util.s0 s0Var) throws ParserException {
            try {
                int iM = s0Var.M();
                if (iM == 1) {
                    return true;
                }
                if (iM == 65534) {
                    s0Var.j0(24);
                    if (s0Var.N() == f.C3.getMostSignificantBits()) {
                        if (s0Var.N() == f.C3.getLeastSignificantBits()) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> p(byte[] bArr) throws ParserException {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r(boolean z10) {
            return "A_OPUS".equals(this.f55919c) ? z10 : this.f55924g > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:221:0x0437  */
        /* JADX WARN: Removed duplicated region for block: B:226:0x0450  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x0453  */
        /* JADX WARN: Removed duplicated region for block: B:230:0x0462  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x0471  */
        /* JADX WARN: Removed duplicated region for block: B:278:0x053f  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x058e  */
        /* JADX WARN: Removed duplicated region for block: B:302:0x05a8  */
        /* JADX WARN: Removed duplicated region for block: B:303:0x05ab  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x002a  */
        @m({"codecId"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void k(int i10) throws ParserException {
            byte b10;
            int i11;
            List<byte[]> list;
            String str;
            List list2;
            int i12;
            List listP;
            List<byte[]> listSingletonList;
            List<byte[]> list3;
            String str2;
            List<byte[]> listJ;
            List list4;
            List<byte[]> listJ2;
            String str3;
            m0.b bVar;
            int iIntValue;
            int i13;
            androidx.media3.container.a aVarA;
            String str4 = this.f55919c;
            str4.getClass();
            int iH0 = 3;
            String str5 = "audio/raw";
            a0 a0VarA = null;
            switch (str4.hashCode()) {
                case -2095576542:
                    b10 = !str4.equals("V_MPEG4/ISO/AP") ? (byte) -1 : (byte) 0;
                    break;
                case -2095575984:
                    if (str4.equals("V_MPEG4/ISO/SP")) {
                        b10 = 1;
                        break;
                    }
                    break;
                case -1985379776:
                    if (str4.equals("A_MS/ACM")) {
                        b10 = 2;
                        break;
                    }
                    break;
                case -1784763192:
                    if (str4.equals("A_TRUEHD")) {
                        b10 = 3;
                        break;
                    }
                    break;
                case -1730367663:
                    if (str4.equals("A_VORBIS")) {
                        b10 = 4;
                        break;
                    }
                    break;
                case -1482641358:
                    if (str4.equals("A_MPEG/L2")) {
                        b10 = 5;
                        break;
                    }
                    break;
                case -1482641357:
                    if (str4.equals("A_MPEG/L3")) {
                        b10 = 6;
                        break;
                    }
                    break;
                case -1373388978:
                    if (str4.equals("V_MS/VFW/FOURCC")) {
                        b10 = 7;
                        break;
                    }
                    break;
                case -933872740:
                    if (str4.equals("S_DVBSUB")) {
                        b10 = 8;
                        break;
                    }
                    break;
                case -538363189:
                    if (str4.equals("V_MPEG4/ISO/ASP")) {
                        b10 = 9;
                        break;
                    }
                    break;
                case -538363109:
                    if (str4.equals("V_MPEG4/ISO/AVC")) {
                        b10 = 10;
                        break;
                    }
                    break;
                case -425012669:
                    if (str4.equals("S_VOBSUB")) {
                        b10 = com.google.common.base.c.f81822m;
                        break;
                    }
                    break;
                case -356037306:
                    if (str4.equals("A_DTS/LOSSLESS")) {
                        b10 = com.google.common.base.c.f81823n;
                        break;
                    }
                    break;
                case 62923557:
                    if (str4.equals("A_AAC")) {
                        b10 = 13;
                        break;
                    }
                    break;
                case 62923603:
                    if (str4.equals("A_AC3")) {
                        b10 = com.google.common.base.c.f81825p;
                        break;
                    }
                    break;
                case 62927045:
                    if (str4.equals("A_DTS")) {
                        b10 = com.google.common.base.c.f81826q;
                        break;
                    }
                    break;
                case 82318131:
                    if (str4.equals("V_AV1")) {
                        b10 = 16;
                        break;
                    }
                    break;
                case 82338133:
                    if (str4.equals("V_VP8")) {
                        b10 = 17;
                        break;
                    }
                    break;
                case 82338134:
                    if (str4.equals("V_VP9")) {
                        b10 = com.google.common.base.c.f81830u;
                        break;
                    }
                    break;
                case 99146302:
                    if (str4.equals("S_HDMV/PGS")) {
                        b10 = 19;
                        break;
                    }
                    break;
                case 444813526:
                    if (str4.equals("V_THEORA")) {
                        b10 = com.google.common.base.c.f81833x;
                        break;
                    }
                    break;
                case 542569478:
                    if (str4.equals("A_DTS/EXPRESS")) {
                        b10 = com.google.common.base.c.f81834y;
                        break;
                    }
                    break;
                case 635596514:
                    if (str4.equals("A_PCM/FLOAT/IEEE")) {
                        b10 = com.google.common.base.c.f81835z;
                        break;
                    }
                    break;
                case 725948237:
                    if (str4.equals("A_PCM/INT/BIG")) {
                        b10 = com.google.common.base.c.A;
                        break;
                    }
                    break;
                case 725957860:
                    if (str4.equals("A_PCM/INT/LIT")) {
                        b10 = 24;
                        break;
                    }
                    break;
                case 738597099:
                    if (str4.equals("S_TEXT/ASS")) {
                        b10 = com.google.common.base.c.C;
                        break;
                    }
                    break;
                case 738614379:
                    if (str4.equals("S_TEXT/SSA")) {
                        b10 = 26;
                        break;
                    }
                    break;
                case 855502857:
                    if (str4.equals("V_MPEGH/ISO/HEVC")) {
                        b10 = 27;
                        break;
                    }
                    break;
                case 1045209816:
                    if (str4.equals("S_TEXT/WEBVTT")) {
                        b10 = com.google.common.base.c.F;
                        break;
                    }
                    break;
                case 1422270023:
                    if (str4.equals("S_TEXT/UTF8")) {
                        b10 = com.google.common.base.c.G;
                        break;
                    }
                    break;
                case 1809237540:
                    if (str4.equals("V_MPEG2")) {
                        b10 = com.google.common.base.c.H;
                        break;
                    }
                    break;
                case 1950749482:
                    if (str4.equals("A_EAC3")) {
                        b10 = com.google.common.base.c.I;
                        break;
                    }
                    break;
                case 1950789798:
                    if (str4.equals("A_FLAC")) {
                        b10 = 32;
                        break;
                    }
                    break;
                case 1951062397:
                    if (str4.equals("A_OPUS")) {
                        b10 = 33;
                        break;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                case 9:
                    i11 = 0;
                    byte[] bArr = this.f55929l;
                    str5 = "video/mp4v-es";
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str = null;
                    list = listSingletonList;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null && (aVarA = androidx.media3.container.a.a(new androidx.media3.common.util.s0(this.P))) != null) {
                        str = aVarA.f49493c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    int i14 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                        bVar.U(this.Q);
                        bVar.B0(this.S);
                        bVar.t0(iH0);
                    } else if (androidx.media3.common.h1.w(str3)) {
                        if (this.f55936s == 0) {
                            int i15 = this.f55934q;
                            iIntValue = -1;
                            if (i15 == -1) {
                                i15 = this.f55931n;
                            }
                            this.f55934q = i15;
                            int i16 = this.f55935r;
                            if (i16 == -1) {
                                i16 = this.f55932o;
                            }
                            this.f55935r = i16;
                        } else {
                            iIntValue = -1;
                        }
                        float f10 = (this.f55934q == iIntValue || (i13 = this.f55935r) == iIntValue) ? -1.0f : (this.f55932o * r7) / (this.f55931n * i13);
                        if (this.f55943z) {
                            byte[] bArrJ = j();
                            a0.b bVar2 = new a0.b();
                            bVar2.d(this.A);
                            bVar2.c(this.C);
                            bVar2.e(this.B);
                            bVar2.f(bArrJ);
                            bVar2.g(this.f55933p);
                            bVar2.b(this.f55933p);
                            a0VarA = bVar2.a();
                        }
                        if (this.f55917b != null && f.D3.containsKey(this.f55917b)) {
                            iIntValue = ((Integer) f.D3.get(this.f55917b)).intValue();
                        }
                        if (this.f55937t == 0 && Float.compare(this.f55938u, 0.0f) == 0 && Float.compare(this.f55939v, 0.0f) == 0) {
                            if (Float.compare(this.f55940w, 0.0f) != 0) {
                                if (Float.compare(this.f55940w, 90.0f) == 0) {
                                    i11 = 90;
                                } else if (Float.compare(this.f55940w, -180.0f) == 0 || Float.compare(this.f55940w, 180.0f) == 0) {
                                    i11 = w.f117711o3;
                                } else if (Float.compare(this.f55940w, -90.0f) == 0) {
                                    i11 = 270;
                                }
                            }
                            bVar.H0(this.f55931n);
                            bVar.i0(this.f55932o);
                            bVar.v0(f10);
                            bVar.z0(i11);
                            bVar.x0(this.f55941x);
                            bVar.D0(this.f55942y);
                            bVar.W(a0VarA);
                        } else {
                            i11 = iIntValue;
                            bVar.H0(this.f55931n);
                            bVar.i0(this.f55932o);
                            bVar.v0(f10);
                            bVar.z0(i11);
                            bVar.x0(this.f55941x);
                            bVar.D0(this.f55942y);
                            bVar.W(a0VarA);
                        }
                    } else if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                        throw ParserException.a("Unexpected MIME type.", null);
                    }
                    if (this.f55917b != null && !f.D3.containsKey(this.f55917b)) {
                        bVar.m0(this.f55917b);
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 2:
                    i11 = 0;
                    if (o(new androidx.media3.common.util.s0(i(this.f55919c)))) {
                        iH0 = r1.H0(this.R);
                        if (iH0 != 0) {
                            list2 = null;
                            str = null;
                            i12 = -1;
                            list4 = list2;
                            if (this.P != null) {
                                str = aVarA.f49493c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            int i142 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                            bVar = new m0.b();
                            if (!androidx.media3.common.h1.r(str3)) {
                            }
                            if (this.f55917b != null) {
                                bVar.m0(this.f55917b);
                            }
                            bVar.j0(i10);
                            bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                            bVar.A0(str3);
                            bVar.p0(i12);
                            bVar.o0(this.Z);
                            bVar.C0(i142);
                            bVar.l0(list4);
                            bVar.V(str);
                            bVar.d0(this.f55930m);
                            this.f55918b0 = bVar.Q();
                            return;
                        }
                        c0.n("MatroskaExtractor", "Unsupported PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                    } else {
                        c0.n("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    }
                    list = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 3:
                    i11 = 0;
                    this.V = new b1();
                    str5 = "audio/true-hd";
                    list = null;
                    str = null;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 4:
                    i11 = 0;
                    str5 = "audio/vorbis";
                    i12 = 8192;
                    str = null;
                    listP = p(i(this.f55919c));
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 5:
                    i11 = 0;
                    str5 = "audio/mpeg-L2";
                    listP = null;
                    str = null;
                    i12 = 4096;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 6:
                    i11 = 0;
                    str5 = "audio/mpeg";
                    listP = null;
                    str = null;
                    i12 = 4096;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 7:
                    i11 = 0;
                    Pair<String, List<byte[]>> pairN = n(new androidx.media3.common.util.s0(i(this.f55919c)));
                    str5 = (String) pairN.first;
                    listSingletonList = (List) pairN.second;
                    str = null;
                    list = listSingletonList;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    i11 = 0;
                    System.arraycopy(i(this.f55919c), 0, bArr2, 0, 4);
                    k6 k6VarJ = k6.J(bArr2);
                    str = null;
                    str5 = "application/dvbsubs";
                    list = k6VarJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 10:
                    androidx.media3.extractor.d dVarB = androidx.media3.extractor.d.b(new androidx.media3.common.util.s0(i(this.f55919c)));
                    list3 = dVarB.f55287a;
                    this.f55920c0 = dVarB.f55288b;
                    str2 = dVarB.f55298l;
                    str5 = "video/avc";
                    List<byte[]> list5 = list3;
                    str = str2;
                    listJ = list5;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 11:
                    str = null;
                    str5 = "application/vobsub";
                    listJ = k6.J(i(this.f55919c));
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 12:
                    str5 = "audio/vnd.dts.hd";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 13:
                    List<byte[]> listSingletonList2 = Collections.singletonList(i(this.f55919c));
                    a.c cVarF = androidx.media3.extractor.a.f(this.f55929l);
                    this.S = cVarF.f55091a;
                    this.Q = cVarF.f55092b;
                    str = cVarF.f55093c;
                    str5 = "audio/mp4a-latm";
                    listJ = listSingletonList2;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 14:
                    str5 = "audio/ac3";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 15:
                case 21:
                    this.W = true;
                    str5 = "audio/vnd.dts";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 16:
                    byte[] bArr3 = this.f55929l;
                    str5 = "video/av01";
                    listJ2 = bArr3 == null ? null : k6.J(bArr3);
                    str = null;
                    listJ = listJ2;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 17:
                    str5 = "video/x-vnd.on2.vp8";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 18:
                    byte[] bArr4 = this.f55929l;
                    str5 = "video/x-vnd.on2.vp9";
                    listJ2 = bArr4 == null ? null : k6.J(bArr4);
                    str = null;
                    listJ = listJ2;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 19:
                    listJ = null;
                    str = null;
                    str5 = "application/pgs";
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 20:
                    str5 = "video/x-unknown";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 22:
                    if (this.R == 32) {
                        list4 = null;
                        str = null;
                        i11 = 0;
                        i12 = -1;
                        iH0 = 4;
                        if (this.P != null) {
                        }
                        str3 = str5;
                        int i1422222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                        bVar = new m0.b();
                        if (!androidx.media3.common.h1.r(str3)) {
                        }
                        if (this.f55917b != null) {
                        }
                        bVar.j0(i10);
                        bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                        bVar.A0(str3);
                        bVar.p0(i12);
                        bVar.o0(this.Z);
                        bVar.C0(i1422222222222222222222);
                        bVar.l0(list4);
                        bVar.V(str);
                        bVar.d0(this.f55930m);
                        this.f55918b0 = bVar.Q();
                        return;
                    }
                    c0.n("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                    listJ = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 23:
                    int i17 = this.R;
                    if (i17 != 8) {
                        if (i17 == 16) {
                            iH0 = 268435456;
                        } else if (i17 == 24) {
                            iH0 = 1342177280;
                        } else {
                            if (i17 != 32) {
                                c0.n("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                                listJ = null;
                                str = null;
                                str5 = "audio/x-unknown";
                                i11 = 0;
                                list = listJ;
                                i12 = -1;
                                listP = list;
                                iH0 = -1;
                                list4 = listP;
                                if (this.P != null) {
                                }
                                str3 = str5;
                                int i142222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                                bVar = new m0.b();
                                if (!androidx.media3.common.h1.r(str3)) {
                                }
                                if (this.f55917b != null) {
                                }
                                bVar.j0(i10);
                                bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                                bVar.A0(str3);
                                bVar.p0(i12);
                                bVar.o0(this.Z);
                                bVar.C0(i142222222222222222222222);
                                bVar.l0(list4);
                                bVar.V(str);
                                bVar.d0(this.f55930m);
                                this.f55918b0 = bVar.Q();
                                return;
                            }
                            iH0 = 1610612736;
                        }
                    }
                    list2 = null;
                    str = null;
                    i11 = 0;
                    i12 = -1;
                    list4 = list2;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 24:
                    iH0 = r1.H0(this.R);
                    if (iH0 == 0) {
                        c0.n("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                        listJ = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i11 = 0;
                        list = listJ;
                        i12 = -1;
                        listP = list;
                        iH0 = -1;
                        list4 = listP;
                        if (this.P != null) {
                        }
                        str3 = str5;
                        int i14222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                        bVar = new m0.b();
                        if (!androidx.media3.common.h1.r(str3)) {
                        }
                        if (this.f55917b != null) {
                        }
                        bVar.j0(i10);
                        bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                        bVar.A0(str3);
                        bVar.p0(i12);
                        bVar.o0(this.Z);
                        bVar.C0(i14222222222222222222222222);
                        bVar.l0(list4);
                        bVar.V(str);
                        bVar.d0(this.f55930m);
                        this.f55918b0 = bVar.Q();
                        return;
                    }
                    list2 = null;
                    str = null;
                    i11 = 0;
                    i12 = -1;
                    list4 = list2;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 25:
                case 26:
                    str = null;
                    str5 = "text/x-ssa";
                    listJ = k6.M(f.f55830q3, i(this.f55919c));
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 27:
                    l0 l0VarA = l0.a(new androidx.media3.common.util.s0(i(this.f55919c)));
                    list3 = l0VarA.f55555a;
                    this.f55920c0 = l0VarA.f55556b;
                    str2 = l0VarA.f55570p;
                    str5 = "video/hevc";
                    List<byte[]> list52 = list3;
                    str = str2;
                    listJ = list52;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 28:
                    listJ = null;
                    str = null;
                    str5 = "text/vtt";
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 29:
                    listJ = null;
                    str = null;
                    str5 = "application/x-subrip";
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 30:
                    str5 = "video/mpeg2";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 31:
                    str5 = "audio/eac3";
                    listJ = null;
                    str = null;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i142222222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i142222222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 32:
                    str5 = "audio/flac";
                    listJ2 = Collections.singletonList(i(this.f55919c));
                    str = null;
                    listJ = listJ2;
                    i11 = 0;
                    list = listJ;
                    i12 = -1;
                    listP = list;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i1422222222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i1422222222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                case 33:
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(i(this.f55919c));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    arrayList.add(byteBufferAllocate.order(byteOrder).putLong(this.T).array());
                    arrayList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.U).array());
                    str5 = "audio/opus";
                    i12 = f.f55794g1;
                    str = null;
                    i11 = 0;
                    listP = arrayList;
                    iH0 = -1;
                    list4 = listP;
                    if (this.P != null) {
                    }
                    str3 = str5;
                    int i14222222222222222222222222222222222 = (this.Y ? 1 : 0) | (!this.X ? 2 : i11);
                    bVar = new m0.b();
                    if (!androidx.media3.common.h1.r(str3)) {
                    }
                    if (this.f55917b != null) {
                    }
                    bVar.j0(i10);
                    bVar.X(!this.f55915a ? "video/webm" : "video/x-matroska");
                    bVar.A0(str3);
                    bVar.p0(i12);
                    bVar.o0(this.Z);
                    bVar.C0(i14222222222222222222222222222222222);
                    bVar.l0(list4);
                    bVar.V(str);
                    bVar.d0(this.f55930m);
                    this.f55918b0 = bVar.Q();
                    return;
                default:
                    throw ParserException.a("Unrecognized codec identifier.", null);
            }
        }

        @m({"output"})
        public void m() {
            b1 b1Var = this.V;
            if (b1Var != null) {
                b1Var.a(this.f55916a0, this.f55928k);
            }
        }

        public void q() {
            b1 b1Var = this.V;
            if (b1Var != null) {
                b1Var.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", Integer.valueOf(w.f117711o3));
        map.put("htc_video_rotA-270", 270);
        D3 = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public f() {
        this(new androidx.media3.extractor.mkv.a(), 2, q.a.f56755a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean A(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b10 = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b10 = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b10 = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b10 = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b10 = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b10 = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b10 = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b10 = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b10 = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b10 = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b10 = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b10 = 13;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b10 = com.google.common.base.c.f81827r;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b10 = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b10 = com.google.common.base.c.f81830u;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b10 = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b10 = com.google.common.base.c.f81833x;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b10 = com.google.common.base.c.f81834y;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b10 = com.google.common.base.c.f81835z;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b10 = com.google.common.base.c.A;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b10 = com.google.common.base.c.B;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b10 = com.google.common.base.c.C;
                }
                break;
            case 738614379:
                if (str.equals("S_TEXT/SSA")) {
                    b10 = 26;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b10 = 27;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b10 = com.google.common.base.c.F;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b10 = com.google.common.base.c.G;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b10 = com.google.common.base.c.H;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b10 = com.google.common.base.c.I;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b10 = 32;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b10 = 33;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return true;
            default:
                return false;
        }
    }

    private void C() {
        if (this.A) {
            for (int i10 = 0; i10 < this.f55874f.size(); i10++) {
                if (this.f55874f.valueAt(i10).W) {
                    return;
                }
            }
            u uVar = this.f55889m0;
            uVar.getClass();
            uVar.o();
            this.A = false;
        }
    }

    private boolean D(androidx.media3.extractor.q0 q0Var, long j10) {
        if (this.M) {
            this.O = j10;
            q0Var.f56481a = this.N;
            this.M = false;
            return true;
        }
        if (this.C) {
            long j11 = this.O;
            if (j11 != -1) {
                q0Var.f56481a = j11;
                this.O = -1L;
                return true;
            }
        }
        return false;
    }

    public static x E(final q.a aVar) {
        return new x() { // from class: androidx.media3.extractor.mkv.d
            @Override // androidx.media3.extractor.x
            public final s[] e() {
                return f.g(aVar);
            }
        };
    }

    private void F(t tVar, int i10) throws IOException {
        if (this.f55886l.j() >= i10) {
            return;
        }
        if (this.f55886l.b() < i10) {
            androidx.media3.common.util.s0 s0Var = this.f55886l;
            s0Var.d(Math.max(s0Var.b() * 2, i10));
        }
        tVar.readFully(this.f55886l.f(), this.f55886l.j(), i10 - this.f55886l.j());
        this.f55886l.i0(i10);
    }

    private void G() {
        this.f55871d0 = 0;
        this.f55873e0 = 0;
        this.f55875f0 = 0;
        this.f55877g0 = false;
        this.f55879h0 = false;
        this.f55881i0 = false;
        this.f55883j0 = 0;
        this.f55885k0 = (byte) 0;
        this.f55887l0 = false;
        this.f55891o.f0(0);
    }

    private long H(long j10) throws ParserException {
        long j11 = this.f55899w;
        if (j11 != -9223372036854775807L) {
            return r1.o2(j10, j11, 1000L, RoundingMode.DOWN);
        }
        throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void I(String str, long j10, byte[] bArr) {
        byte[] bArrU;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrU = u(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrU = u(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrU = u(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrU, 0, bArr, i10, bArrU.length);
    }

    @m({"#2.output"})
    private int L(t tVar, e eVar, int i10, boolean z10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(eVar.f55919c)) {
            M(tVar, f55814m3, i10);
            int i12 = this.f55873e0;
            G();
            return i12;
        }
        if ("S_TEXT/ASS".equals(eVar.f55919c) || "S_TEXT/SSA".equals(eVar.f55919c)) {
            M(tVar, f55834r3, i10);
            int i13 = this.f55873e0;
            G();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(eVar.f55919c)) {
            M(tVar, f55850v3, i10);
            int i14 = this.f55873e0;
            G();
            return i14;
        }
        if (eVar.W) {
            eVar.f55918b0.getClass();
            if (p.f(tVar, i10)) {
                m0.b bVarB = eVar.f55918b0.b();
                bVarB.A0("audio/vnd.dts.hd");
                eVar.f55918b0 = bVarB.Q();
            }
            eVar.f55916a0.e(eVar.f55918b0);
            eVar.W = false;
            C();
        }
        a1 a1Var = eVar.f55916a0;
        if (!this.f55877g0) {
            if (eVar.f55926i) {
                this.Z &= -1073741825;
                if (!this.f55879h0) {
                    tVar.readFully(this.f55886l.f(), 0, 1);
                    this.f55871d0++;
                    if ((this.f55886l.f()[0] & 128) == 128) {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                    this.f55885k0 = this.f55886l.f()[0];
                    this.f55879h0 = true;
                }
                byte b10 = this.f55885k0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.Z |= 1073741824;
                    if (!this.f55887l0) {
                        tVar.readFully(this.f55893q.f(), 0, 8);
                        this.f55871d0 += 8;
                        this.f55887l0 = true;
                        this.f55886l.f()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f55886l.j0(0);
                        a1Var.a(this.f55886l, 1, 1);
                        this.f55873e0++;
                        this.f55893q.j0(0);
                        a1Var.a(this.f55893q, 8, 1);
                        this.f55873e0 += 8;
                    }
                    if (z11) {
                        if (!this.f55881i0) {
                            tVar.readFully(this.f55886l.f(), 0, 1);
                            this.f55871d0++;
                            this.f55886l.j0(0);
                            this.f55883j0 = this.f55886l.U();
                            this.f55881i0 = true;
                        }
                        int i15 = this.f55883j0 * 4;
                        this.f55886l.f0(i15);
                        tVar.readFully(this.f55886l.f(), 0, i15);
                        this.f55871d0 += i15;
                        short s10 = (short) ((this.f55883j0 / 2) + 1);
                        int i16 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f55896t;
                        if (byteBuffer == null || byteBuffer.capacity() < i16) {
                            this.f55896t = ByteBuffer.allocate(i16);
                        }
                        this.f55896t.position(0);
                        this.f55896t.putShort(s10);
                        int i17 = 0;
                        int i18 = 0;
                        while (true) {
                            i11 = this.f55883j0;
                            if (i17 >= i11) {
                                break;
                            }
                            int iY = this.f55886l.Y();
                            if (i17 % 2 == 0) {
                                this.f55896t.putShort((short) (iY - i18));
                            } else {
                                this.f55896t.putInt(iY - i18);
                            }
                            i17++;
                            i18 = iY;
                        }
                        int i19 = (i10 - this.f55871d0) - i18;
                        if (i11 % 2 == 1) {
                            this.f55896t.putInt(i19);
                        } else {
                            this.f55896t.putShort((short) i19);
                            this.f55896t.putInt(0);
                        }
                        this.f55894r.h0(this.f55896t.array(), i16);
                        a1Var.a(this.f55894r, i16, 1);
                        this.f55873e0 += i16;
                    }
                }
            } else {
                byte[] bArr = eVar.f55927j;
                if (bArr != null) {
                    this.f55891o.h0(bArr, bArr.length);
                }
            }
            if (eVar.r(z10)) {
                this.Z |= 268435456;
                this.f55895s.f0(0);
                int iJ = (this.f55891o.j() + i10) - this.f55871d0;
                this.f55886l.f0(4);
                this.f55886l.f()[0] = (byte) ((iJ >> 24) & 255);
                this.f55886l.f()[1] = (byte) ((iJ >> 16) & 255);
                this.f55886l.f()[2] = (byte) ((iJ >> 8) & 255);
                this.f55886l.f()[3] = (byte) (iJ & 255);
                a1Var.a(this.f55886l, 4, 2);
                this.f55873e0 += 4;
            }
            this.f55877g0 = true;
        }
        int iJ2 = this.f55891o.j() + i10;
        if (!"V_MPEG4/ISO/AVC".equals(eVar.f55919c) && !"V_MPEGH/ISO/HEVC".equals(eVar.f55919c)) {
            if (eVar.V != null) {
                j0.g0(this.f55891o.j() == 0);
                eVar.V.d(tVar);
            }
            while (true) {
                int i20 = this.f55871d0;
                if (i20 >= iJ2) {
                    break;
                }
                int iN = N(tVar, a1Var, iJ2 - i20);
                this.f55871d0 += iN;
                this.f55873e0 += iN;
            }
        } else {
            byte[] bArrF = this.f55884k.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i21 = eVar.f55920c0;
            int i22 = 4 - i21;
            while (this.f55871d0 < iJ2) {
                int i23 = this.f55875f0;
                if (i23 == 0) {
                    O(tVar, bArrF, i22, i21);
                    this.f55871d0 += i21;
                    this.f55884k.j0(0);
                    this.f55875f0 = this.f55884k.Y();
                    this.f55882j.j0(0);
                    a1Var.b(this.f55882j, 4);
                    this.f55873e0 += 4;
                } else {
                    int iN2 = N(tVar, a1Var, i23);
                    this.f55871d0 += iN2;
                    this.f55873e0 += iN2;
                    this.f55875f0 -= iN2;
                }
            }
        }
        if ("A_VORBIS".equals(eVar.f55919c)) {
            this.f55888m.j0(0);
            a1Var.b(this.f55888m, 4);
            this.f55873e0 += 4;
        }
        int i24 = this.f55873e0;
        G();
        return i24;
    }

    private void M(t tVar, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        if (this.f55892p.b() < length) {
            androidx.media3.common.util.s0 s0Var = this.f55892p;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i10);
            s0Var.getClass();
            s0Var.h0(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.f55892p.f(), 0, bArr.length);
        }
        tVar.readFully(this.f55892p.f(), bArr.length, i10);
        this.f55892p.j0(0);
        this.f55892p.i0(length);
    }

    private int N(t tVar, a1 a1Var, int i10) throws IOException {
        int iA = this.f55891o.a();
        if (iA <= 0) {
            return a1Var.f(tVar, i10, false);
        }
        int iMin = Math.min(i10, iA);
        a1Var.b(this.f55891o, iMin);
        return iMin;
    }

    private void O(t tVar, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f55891o.a());
        tVar.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f55891o.w(bArr, i10, iMin);
        }
    }

    public static /* synthetic */ s[] g(q.a aVar) {
        return new s[]{new f(aVar)};
    }

    public static /* synthetic */ s[] h() {
        return new s[]{new f(q.a.f56755a, 2)};
    }

    private void l(int i10) throws ParserException {
        if (this.G) {
            return;
        }
        throw ParserException.a("Element " + i10 + " must be in a Cues", null);
    }

    @xc.d({"currentTrack"})
    private void m(int i10) throws ParserException {
        if (this.B != null) {
            return;
        }
        throw ParserException.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    @xc.d({"extractorOutput"})
    private void n() {
        this.f55889m0.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    @m({"#1.output"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p(e eVar, long j10, int i10, int i11, int i12) {
        int iJ;
        b1 b1Var = eVar.V;
        if (b1Var != null) {
            b1Var.c(eVar.f55916a0, j10, i10, i11, i12, eVar.f55928k);
        } else if ("S_TEXT/UTF8".equals(eVar.f55919c) || "S_TEXT/ASS".equals(eVar.f55919c) || "S_TEXT/SSA".equals(eVar.f55919c) || "S_TEXT/WEBVTT".equals(eVar.f55919c)) {
            if (this.V > 1) {
                c0.n("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else {
                long j11 = this.T;
                if (j11 == -9223372036854775807L) {
                    c0.n("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    I(eVar.f55919c, j11, this.f55892p.f());
                    int iG = this.f55892p.g();
                    while (true) {
                        if (iG >= this.f55892p.j()) {
                            break;
                        }
                        if (this.f55892p.f()[iG] == 0) {
                            this.f55892p.i0(iG);
                            break;
                        }
                        iG++;
                    }
                    a1 a1Var = eVar.f55916a0;
                    androidx.media3.common.util.s0 s0Var = this.f55892p;
                    a1Var.b(s0Var, s0Var.j());
                    iJ = this.f55892p.j() + i11;
                    if ((i10 & 268435456) != 0) {
                        if (this.V > 1) {
                            this.f55895s.f0(0);
                        } else {
                            int iJ2 = this.f55895s.j();
                            eVar.f55916a0.a(this.f55895s, iJ2, 2);
                            iJ += iJ2;
                        }
                    }
                    eVar.f55916a0.g(j10, i10, iJ, i12, eVar.f55928k);
                }
            }
            iJ = i11;
            if ((i10 & 268435456) != 0) {
            }
            eVar.f55916a0.g(j10, i10, iJ, i12, eVar.f55928k);
        } else {
            iJ = i11;
            if ((i10 & 268435456) != 0) {
            }
            eVar.f55916a0.g(j10, i10, iJ, i12, eVar.f55928k);
        }
        this.Q = true;
    }

    private static int[] r(@q0 int[] iArr, int i10) {
        return iArr == null ? new int[i10] : iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int s() {
        int i10 = this.f55873e0;
        G();
        return i10;
    }

    private static byte[] u(long j10, String str, long j11) {
        j0.d(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return r1.Y0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    @androidx.annotation.i
    protected boolean B(int i10) {
        return i10 == 357149030 || i10 == f55848v1 || i10 == f55841t2 || i10 == G1;
    }

    @androidx.annotation.i
    protected void J(int i10, long j10, long j11) throws ParserException {
        n();
        if (i10 == 160) {
            this.f55868b0 = false;
            this.f55869c0 = 0L;
            return;
        }
        if (i10 == 174) {
            e eVar = new e();
            this.B = eVar;
            eVar.f55915a = this.f55902z;
            return;
        }
        if (i10 == 183) {
            if (this.C) {
                return;
            }
            l(i10);
            this.I = -1;
            this.J = -1L;
            this.K = -1L;
            return;
        }
        if (i10 == 187) {
            if (this.C) {
                return;
            }
            l(i10);
            this.H = -9223372036854775807L;
            return;
        }
        if (i10 == f55824p1) {
            this.D = -1;
            this.E = -1L;
            return;
        }
        if (i10 == f55821o2) {
            v(i10).f55926i = true;
            return;
        }
        if (i10 == P2) {
            v(i10).f55943z = true;
            return;
        }
        if (i10 == f55812m1) {
            long j12 = this.f55898v;
            if (j12 != -1 && j12 != j10) {
                throw ParserException.a("Multiple Segment elements not supported", null);
            }
            this.f55898v = j10;
            this.f55897u = j11;
            return;
        }
        if (i10 == f55841t2) {
            if (this.C) {
                return;
            }
            this.G = true;
        } else if (i10 == f55848v1 && !this.C) {
            if (this.f55876g && this.N != -1) {
                this.M = true;
            } else {
                this.f55889m0.t(new s0.b(this.f55901y));
                this.C = true;
            }
        }
    }

    @androidx.annotation.i
    protected void K(int i10, String str) throws ParserException {
        if (i10 == 134) {
            v(i10).f55919c = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == R1) {
                v(i10).f55917b = str;
                return;
            } else {
                if (i10 != A2) {
                    return;
                }
                v(i10).Z = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.f55902z = Objects.equals(str, "webm");
            return;
        }
        throw ParserException.a("DocType " + str + " not supported", null);
    }

    @Override // androidx.media3.extractor.s
    @androidx.annotation.i
    public void a(long j10, long j11) {
        this.P = -9223372036854775807L;
        this.R = 0;
        this.f55870d.reset();
        this.f55872e.e();
        G();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        for (int i10 = 0; i10 < this.f55874f.size(); i10++) {
            this.f55874f.valueAt(i10).q();
        }
    }

    @Override // androidx.media3.extractor.s
    public final int d(t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        this.Q = false;
        boolean zA = true;
        while (zA && !this.Q) {
            zA = this.f55870d.a(tVar);
            if (zA && D(q0Var, tVar.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f55874f.size(); i10++) {
            e eVarValueAt = this.f55874f.valueAt(i10);
            eVarValueAt.g();
            eVarValueAt.m();
        }
        return -1;
    }

    @Override // androidx.media3.extractor.s
    public final boolean e(t tVar) throws IOException {
        return new g().b(tVar);
    }

    @Override // androidx.media3.extractor.s
    public final void f(u uVar) {
        if (this.f55878h) {
            uVar = new androidx.media3.extractor.text.s(uVar, this.f55880i);
        }
        this.f55889m0 = uVar;
    }

    @androidx.annotation.i
    protected void o(int i10, int i11, t tVar) throws IOException {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        long j10;
        int i20;
        int i21;
        int i22;
        int i23 = 1;
        int i24 = 2;
        int i25 = 0;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.R != 2) {
                    return;
                }
                y(this.f55874f.get(this.X), this.f55867a0, tVar, i11);
                return;
            }
            if (i10 == Q1) {
                x(v(i10), tVar, i11);
                return;
            }
            if (i10 == f55817n2) {
                m(i10);
                byte[] bArr = new byte[i11];
                this.B.f55927j = bArr;
                tVar.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == f55829q2) {
                byte[] bArr2 = new byte[i11];
                tVar.readFully(bArr2, 0, i11);
                v(i10).f55928k = new a1.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == f55828q1) {
                Arrays.fill(this.f55890n.f(), (byte) 0);
                tVar.readFully(this.f55890n.f(), 4 - i11, i11);
                this.f55890n.j0(0);
                this.D = (int) this.f55890n.W();
                return;
            }
            if (i10 == T1) {
                m(i10);
                byte[] bArr3 = new byte[i11];
                this.B.f55929l = bArr3;
                tVar.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != D2) {
                throw ParserException.a("Unexpected id: " + i10, null);
            }
            m(i10);
            byte[] bArr4 = new byte[i11];
            this.B.f55941x = bArr4;
            tVar.readFully(bArr4, 0, i11);
            return;
        }
        int i26 = 8;
        if (this.R == 0) {
            this.X = (int) this.f55872e.d(tVar, false, true, 8);
            this.Y = this.f55872e.b();
            this.T = -9223372036854775807L;
            this.R = 1;
            this.f55886l.f0(0);
        }
        e eVar = this.f55874f.get(this.X);
        if (eVar == null) {
            tVar.r(i11 - this.Y);
            this.R = 0;
            return;
        }
        eVar.g();
        if (this.R == 1) {
            F(tVar, 3);
            int i27 = (this.f55886l.f()[2] & 6) >> 1;
            if (i27 == 0) {
                this.V = 1;
                int[] iArrR = r(this.W, 1);
                this.W = iArrR;
                iArrR[0] = (i11 - this.Y) - 3;
            } else {
                F(tVar, 4);
                int i28 = (this.f55886l.f()[3] & 255) + 1;
                this.V = i28;
                int[] iArrR2 = r(this.W, i28);
                this.W = iArrR2;
                if (i27 == 2) {
                    int i29 = (i11 - this.Y) - 4;
                    int i30 = this.V;
                    Arrays.fill(iArrR2, 0, i30, i29 / i30);
                } else {
                    if (i27 != 1) {
                        if (i27 != 3) {
                            throw ParserException.a("Unexpected lacing value: " + i27, null);
                        }
                        int i31 = 0;
                        int i32 = 0;
                        int i33 = 4;
                        while (true) {
                            int i34 = this.V - i23;
                            if (i31 >= i34) {
                                i13 = i24;
                                i14 = i23;
                                i15 = i25;
                                this.W[i34] = ((i11 - this.Y) - i33) - i32;
                                break;
                            }
                            this.W[i31] = i25;
                            int i35 = i33 + 1;
                            F(tVar, i35);
                            int i36 = i25;
                            if (this.f55886l.f()[i33] == 0) {
                                throw ParserException.a("No valid varint length mask found", null);
                            }
                            int i37 = i36;
                            while (true) {
                                if (i37 >= i26) {
                                    i16 = i24;
                                    i17 = i23;
                                    i18 = i26;
                                    i19 = i31;
                                    j10 = 0;
                                    i33 = i35;
                                    break;
                                }
                                i18 = i26;
                                int i38 = i23 << (7 - i37);
                                i16 = i24;
                                if ((this.f55886l.f()[i33] & i38) != 0) {
                                    int i39 = i35 + i37;
                                    F(tVar, i39);
                                    int i40 = this.f55886l.f()[i33] & 255 & (~i38);
                                    int i41 = i23;
                                    int i42 = i37;
                                    j10 = i40;
                                    while (i35 < i39) {
                                        j10 = (j10 << i18) | ((long) (this.f55886l.f()[i35] & 255));
                                        i35++;
                                        i31 = i31;
                                        i41 = i41;
                                    }
                                    i17 = i41;
                                    i19 = i31;
                                    if (i19 > 0) {
                                        j10 -= (1 << ((i42 * 7) + 6)) - 1;
                                    }
                                    i33 = i39;
                                } else {
                                    i37++;
                                    i24 = i16;
                                    i26 = i18;
                                }
                            }
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                break;
                            }
                            int i43 = (int) j10;
                            int[] iArr = this.W;
                            if (i19 != 0) {
                                i43 += iArr[i19 - 1];
                            }
                            iArr[i19] = i43;
                            i32 += i43;
                            i31 = i19 + 1;
                            i25 = i36;
                            i24 = i16;
                            i26 = i18;
                            i23 = i17;
                        }
                        throw ParserException.a("EBML lacing sample size out of range.", null);
                    }
                    int i44 = 0;
                    int i45 = 0;
                    int i46 = 4;
                    while (true) {
                        i20 = this.V - 1;
                        if (i44 >= i20) {
                            break;
                        }
                        this.W[i44] = 0;
                        while (true) {
                            i21 = i46 + 1;
                            F(tVar, i21);
                            int i47 = this.f55886l.f()[i46] & 255;
                            int[] iArr2 = this.W;
                            i22 = iArr2[i44] + i47;
                            iArr2[i44] = i22;
                            if (i47 != 255) {
                                break;
                            } else {
                                i46 = i21;
                            }
                        }
                        i45 += i22;
                        i44++;
                        i46 = i21;
                    }
                    this.W[i20] = ((i11 - this.Y) - i46) - i45;
                }
            }
            i13 = 2;
            i14 = 1;
            i15 = 0;
            this.S = this.P + H((this.f55886l.f()[i15] << 8) | (this.f55886l.f()[i14] & 255));
            this.Z = (eVar.f55922e == i14 || (i10 == 163 && (this.f55886l.f()[i13] & 128) == 128)) ? 1 : i15;
            this.R = i13;
            this.U = i15;
            i12 = 163;
        } else {
            i12 = 163;
        }
        if (i10 == i12) {
            while (true) {
                int i48 = this.U;
                if (i48 >= this.V) {
                    this.R = 0;
                    return;
                }
                int iL = L(tVar, eVar, this.W[i48], false);
                e eVar2 = eVar;
                p(eVar2, this.S + ((long) ((this.U * eVar.f55923f) / 1000)), this.Z, iL, 0);
                this.U++;
                eVar = eVar2;
            }
        } else {
            while (true) {
                int i49 = this.U;
                if (i49 >= this.V) {
                    return;
                }
                int[] iArr3 = this.W;
                iArr3[i49] = L(tVar, eVar, iArr3[i49], true);
                this.U++;
            }
        }
    }

    @androidx.annotation.i
    protected void q(int i10) throws ParserException {
        int i11;
        n();
        if (i10 == 160) {
            if (this.R != 2) {
                return;
            }
            e eVar = this.f55874f.get(this.X);
            eVar.g();
            if (this.f55869c0 > 0 && "A_OPUS".equals(eVar.f55919c)) {
                androidx.media3.common.util.s0 s0Var = this.f55895s;
                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f55869c0).array();
                s0Var.getClass();
                s0Var.h0(bArrArray, bArrArray.length);
            }
            int i12 = 0;
            for (int i13 = 0; i13 < this.V; i13++) {
                i12 += this.W[i13];
            }
            int i14 = 0;
            while (i14 < this.V) {
                long j10 = this.S + ((long) ((eVar.f55923f * i14) / 1000));
                int i15 = this.Z;
                if (i14 == 0 && !this.f55868b0) {
                    i15 |= 1;
                }
                int i16 = this.W[i14];
                int i17 = i12 - i16;
                p(eVar, j10, i15, i16, i17);
                i14++;
                i12 = i17;
            }
            this.R = 0;
            return;
        }
        if (i10 == 174) {
            e eVar2 = this.B;
            eVar2.getClass();
            String str = eVar2.f55919c;
            if (str == null) {
                throw ParserException.a("CodecId is missing in TrackEntry element", null);
            }
            if (A(str)) {
                eVar2.k(eVar2.f55921d);
                eVar2.f55916a0 = this.f55889m0.b(eVar2.f55921d, eVar2.f55922e);
                this.f55874f.put(eVar2.f55921d, eVar2);
            }
            this.B = null;
            return;
        }
        if (i10 == 183) {
            if (this.C) {
                return;
            }
            l(i10);
            if (this.H == -9223372036854775807L || (i11 = this.I) == -1 || this.J == -1) {
                return;
            }
            List<d.a> arrayList = this.F.get(i11);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.F.put(this.I, arrayList);
            }
            arrayList.add(new d.a(this.H, this.f55898v + this.J, this.K));
            return;
        }
        if (i10 == f55824p1) {
            int i18 = this.D;
            if (i18 != -1) {
                long j11 = this.E;
                if (j11 != -1) {
                    if (i18 == f55841t2) {
                        this.N = j11;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == f55801i2) {
            m(i10);
            e eVar3 = this.B;
            if (eVar3.f55926i) {
                a1.a aVar = eVar3.f55928k;
                if (aVar == null) {
                    throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                eVar3.f55930m = new DrmInitData(new DrmInitData.SchemeData(z.f49291s2, null, "video/webm", aVar.f55100b));
                return;
            }
            return;
        }
        if (i10 == f55798h2) {
            m(i10);
            e eVar4 = this.B;
            if (eVar4.f55926i && eVar4.f55927j != null) {
                throw ParserException.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f55899w == -9223372036854775807L) {
                this.f55899w = 1000000L;
            }
            long j12 = this.f55900x;
            if (j12 != -9223372036854775807L) {
                this.f55901y = H(j12);
                return;
            }
            return;
        }
        if (i10 != G1) {
            if (i10 == f55841t2 && !this.C) {
                int i19 = 0;
                while (true) {
                    if (i19 >= this.F.size()) {
                        break;
                    }
                    if (this.F.valueAt(i19).isEmpty()) {
                        i19++;
                    } else {
                        if (this.f55901y == -9223372036854775807L) {
                            break;
                        }
                        for (int i20 = 0; i20 < this.F.size(); i20++) {
                            Collections.sort(this.F.valueAt(i20));
                        }
                        this.f55889m0.t(new d(this.F, this.f55901y, this.L, this.f55898v, this.f55897u));
                    }
                }
                this.f55889m0.t(new s0.b(this.f55901y));
                this.C = true;
                this.G = false;
                for (int i21 = 0; i21 < this.f55874f.size(); i21++) {
                    e eVarValueAt = this.f55874f.valueAt(i21);
                    eVarValueAt.l(this.F, this.f55901y, this.f55898v, this.f55897u);
                    if (!eVarValueAt.W) {
                        eVarValueAt.g();
                        a1 a1Var = eVarValueAt.f55916a0;
                        m0 m0Var = eVarValueAt.f55918b0;
                        m0Var.getClass();
                        a1Var.e(m0Var);
                    }
                }
                C();
                return;
            }
            return;
        }
        if (this.f55874f.size() == 0) {
            throw ParserException.a("No valid tracks were found", null);
        }
        boolean z10 = !this.f55876g || this.N == -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        for (int i26 = 0; i26 < this.f55874f.size(); i26++) {
            e eVarValueAt2 = this.f55874f.valueAt(i26);
            int i27 = eVarValueAt2.f55922e;
            if (i27 == 2) {
                if (eVarValueAt2.Y) {
                    i22 = eVarValueAt2.f55921d;
                }
                if (i23 == -1) {
                    i23 = eVarValueAt2.f55921d;
                }
            } else if (i27 == 1) {
                if (eVarValueAt2.Y) {
                    i24 = eVarValueAt2.f55921d;
                }
                if (i25 == -1) {
                    i25 = eVarValueAt2.f55921d;
                }
            }
            if (z10) {
                eVarValueAt2.g();
                if (!eVarValueAt2.W) {
                    a1 a1Var2 = eVarValueAt2.f55916a0;
                    m0 m0Var2 = eVarValueAt2.f55918b0;
                    m0Var2.getClass();
                    a1Var2.e(m0Var2);
                }
            }
        }
        if (i22 != -1) {
            this.L = i22;
        } else if (i23 != -1) {
            this.L = i23;
        } else if (i24 != -1) {
            this.L = i24;
        } else if (i25 != -1) {
            this.L = i25;
        } else {
            this.L = this.f55874f.size() > 0 ? this.f55874f.valueAt(0).f55921d : -1;
        }
        if (z10) {
            C();
        }
    }

    @Override // androidx.media3.extractor.s
    public final void release() {
    }

    @androidx.annotation.i
    protected void t(int i10, double d10) throws ParserException {
        if (i10 == 181) {
            v(i10).S = (int) d10;
            return;
        }
        if (i10 == f55844u1) {
            this.f55900x = (long) d10;
            return;
        }
        switch (i10) {
            case Q2 /* 21969 */:
                v(i10).F = (float) d10;
                break;
            case R2 /* 21970 */:
                v(i10).G = (float) d10;
                break;
            case S2 /* 21971 */:
                v(i10).H = (float) d10;
                break;
            case T2 /* 21972 */:
                v(i10).I = (float) d10;
                break;
            case U2 /* 21973 */:
                v(i10).J = (float) d10;
                break;
            case V2 /* 21974 */:
                v(i10).K = (float) d10;
                break;
            case W2 /* 21975 */:
                v(i10).L = (float) d10;
                break;
            case X2 /* 21976 */:
                v(i10).M = (float) d10;
                break;
            case Y2 /* 21977 */:
                v(i10).N = (float) d10;
                break;
            case Z2 /* 21978 */:
                v(i10).O = (float) d10;
                break;
            default:
                switch (i10) {
                    case E2 /* 30323 */:
                        v(i10).f55938u = (float) d10;
                        break;
                    case F2 /* 30324 */:
                        v(i10).f55939v = (float) d10;
                        break;
                    case G2 /* 30325 */:
                        v(i10).f55940w = (float) d10;
                        break;
                }
                break;
        }
    }

    protected e v(int i10) throws ParserException {
        m(i10);
        return this.B;
    }

    @androidx.annotation.i
    protected int w(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case I1 /* 215 */:
            case f55852w1 /* 231 */:
            case D1 /* 238 */:
            case 240:
            case f55861y2 /* 241 */:
            case f55853w2 /* 247 */:
            case F1 /* 251 */:
            case P1 /* 16871 */:
            case f55813m2 /* 16980 */:
            case f55809l1 /* 17029 */:
            case f55803j1 /* 17143 */:
            case f55825p2 /* 18401 */:
            case f55837s2 /* 18408 */:
            case f55804j2 /* 20529 */:
            case f55807k2 /* 20530 */:
            case f55832r1 /* 21420 */:
            case H2 /* 21432 */:
            case f55777a2 /* 21680 */:
            case f55783c2 /* 21682 */:
            case f55780b2 /* 21690 */:
            case L1 /* 21930 */:
            case K2 /* 21938 */:
            case J2 /* 21945 */:
            case L2 /* 21946 */:
            case M2 /* 21947 */:
            case N2 /* 21948 */:
            case O2 /* 21949 */:
            case N1 /* 21998 */:
            case U1 /* 22186 */:
            case V1 /* 22203 */:
            case f55792f2 /* 25188 */:
            case W1 /* 30114 */:
            case C2 /* 30321 */:
            case M1 /* 2352003 */:
            case f55840t1 /* 2807729 */:
                return 2;
            case 134:
            case 17026:
            case R1 /* 21358 */:
            case A2 /* 2274716 */:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case f55786d2 /* 225 */:
            case O1 /* 16868 */:
            case f55833r2 /* 18407 */:
            case f55824p1 /* 19899 */:
            case f55810l2 /* 20532 */:
            case f55821o2 /* 20533 */:
            case I2 /* 21936 */:
            case P2 /* 21968 */:
            case f55801i2 /* 25152 */:
            case f55798h2 /* 28032 */:
            case B1 /* 30113 */:
            case B2 /* 30320 */:
            case f55820o1 /* 290298740 */:
            case 357149030:
            case G1 /* 374648427 */:
            case f55812m1 /* 408125543 */:
            case f55800i1 /* 440786851 */:
            case f55841t2 /* 475249515 */:
            case f55848v1 /* 524531317 */:
                return 1;
            case 161:
            case 163:
            case 165:
            case Q1 /* 16877 */:
            case f55817n2 /* 16981 */:
            case f55829q2 /* 18402 */:
            case f55828q1 /* 21419 */:
            case T1 /* 25506 */:
            case D2 /* 30322 */:
                return 4;
            case 181:
            case f55844u1 /* 17545 */:
            case Q2 /* 21969 */:
            case R2 /* 21970 */:
            case S2 /* 21971 */:
            case T2 /* 21972 */:
            case U2 /* 21973 */:
            case V2 /* 21974 */:
            case W2 /* 21975 */:
            case X2 /* 21976 */:
            case Y2 /* 21977 */:
            case Z2 /* 21978 */:
            case E2 /* 30323 */:
            case F2 /* 30324 */:
            case G2 /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    protected void x(e eVar, t tVar, int i10) throws IOException {
        if (eVar.f55925h != f55784c3 && eVar.f55925h != f55781b3) {
            tVar.r(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        eVar.P = bArr;
        tVar.readFully(bArr, 0, i10);
    }

    protected void y(e eVar, int i10, t tVar, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(eVar.f55919c)) {
            tVar.r(i11);
        } else {
            this.f55895s.f0(i11);
            tVar.readFully(this.f55895s.f(), 0, i11);
        }
    }

    @androidx.annotation.i
    protected void z(int i10, long j10) throws ParserException {
        if (i10 == 240) {
            if (this.C) {
                return;
            }
            l(i10);
            if (this.K == -1) {
                this.K = j10;
                return;
            }
            return;
        }
        if (i10 == f55861y2) {
            if (this.C) {
                return;
            }
            l(i10);
            if (this.J == -1) {
                this.J = j10;
                return;
            }
            return;
        }
        if (i10 == f55804j2) {
            if (j10 == 0) {
                return;
            }
            throw ParserException.a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == f55807k2) {
            if (j10 == 1) {
                return;
            }
            throw ParserException.a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                int i11 = (int) j10;
                if (i11 == 1) {
                    v(i10).f55922e = 2;
                    return;
                }
                if (i11 == 2) {
                    v(i10).f55922e = 1;
                    return;
                }
                if (i11 == 17) {
                    v(i10).f55922e = 3;
                    return;
                } else if (i11 != 33) {
                    v(i10).f55922e = -1;
                    return;
                } else {
                    v(i10).f55922e = 5;
                    return;
                }
            case 136:
                v(i10).Y = j10 == 1;
                return;
            case 155:
                this.T = H(j10);
                return;
            case 159:
                v(i10).Q = (int) j10;
                return;
            case 176:
                v(i10).f55931n = (int) j10;
                return;
            case 179:
                if (this.C) {
                    return;
                }
                l(i10);
                this.H = H(j10);
                return;
            case 186:
                v(i10).f55932o = (int) j10;
                return;
            case I1 /* 215 */:
                v(i10).f55921d = (int) j10;
                return;
            case f55852w1 /* 231 */:
                this.P = H(j10);
                return;
            case D1 /* 238 */:
                this.f55867a0 = (int) j10;
                return;
            case f55853w2 /* 247 */:
                if (this.C) {
                    return;
                }
                l(i10);
                this.I = (int) j10;
                return;
            case F1 /* 251 */:
                this.f55868b0 = true;
                return;
            case P1 /* 16871 */:
                v(i10).f55925h = (int) j10;
                return;
            case f55813m2 /* 16980 */:
                if (j10 == 3) {
                    return;
                }
                throw ParserException.a("ContentCompAlgo " + j10 + " not supported", null);
            case f55809l1 /* 17029 */:
                if (j10 < 1 || j10 > 2) {
                    throw ParserException.a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case f55803j1 /* 17143 */:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.a("EBMLReadVersion " + j10 + " not supported", null);
            case f55825p2 /* 18401 */:
                if (j10 == 5) {
                    return;
                }
                throw ParserException.a("ContentEncAlgo " + j10 + " not supported", null);
            case f55837s2 /* 18408 */:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.a("AESSettingsCipherMode " + j10 + " not supported", null);
            case f55832r1 /* 21420 */:
                this.E = j10 + this.f55898v;
                return;
            case H2 /* 21432 */:
                int i12 = (int) j10;
                m(i10);
                if (i12 == 0) {
                    this.B.f55942y = 0;
                    return;
                }
                if (i12 == 1) {
                    this.B.f55942y = 2;
                    return;
                } else if (i12 == 3) {
                    this.B.f55942y = 1;
                    return;
                } else {
                    if (i12 != 15) {
                        return;
                    }
                    this.B.f55942y = 3;
                    return;
                }
            case f55777a2 /* 21680 */:
                v(i10).f55934q = (int) j10;
                return;
            case f55783c2 /* 21682 */:
                v(i10).f55936s = (int) j10;
                return;
            case f55780b2 /* 21690 */:
                v(i10).f55935r = (int) j10;
                return;
            case L1 /* 21930 */:
                v(i10).X = j10 == 1;
                return;
            case K2 /* 21938 */:
                m(i10);
                e eVar = this.B;
                eVar.f55943z = true;
                eVar.f55933p = (int) j10;
                return;
            case N1 /* 21998 */:
                v(i10).f55924g = (int) j10;
                return;
            case U1 /* 22186 */:
                v(i10).T = j10;
                return;
            case V1 /* 22203 */:
                v(i10).U = j10;
                return;
            case f55792f2 /* 25188 */:
                v(i10).R = (int) j10;
                return;
            case W1 /* 30114 */:
                this.f55869c0 = j10;
                return;
            case C2 /* 30321 */:
                m(i10);
                int i13 = (int) j10;
                if (i13 == 0) {
                    this.B.f55937t = 0;
                    return;
                }
                if (i13 == 1) {
                    this.B.f55937t = 1;
                    return;
                } else if (i13 == 2) {
                    this.B.f55937t = 2;
                    return;
                } else {
                    if (i13 != 3) {
                        return;
                    }
                    this.B.f55937t = 3;
                    return;
                }
            case M1 /* 2352003 */:
                v(i10).f55923f = (int) j10;
                return;
            case f55840t1 /* 2807729 */:
                this.f55899w = j10;
                return;
            default:
                switch (i10) {
                    case J2 /* 21945 */:
                        m(i10);
                        int i14 = (int) j10;
                        if (i14 == 1) {
                            this.B.C = 2;
                            return;
                        } else {
                            if (i14 != 2) {
                                return;
                            }
                            this.B.C = 1;
                            return;
                        }
                    case L2 /* 21946 */:
                        m(i10);
                        int iP = a0.p((int) j10);
                        if (iP != -1) {
                            this.B.B = iP;
                            return;
                        }
                        return;
                    case M2 /* 21947 */:
                        m(i10);
                        this.B.f55943z = true;
                        int iO = a0.o((int) j10);
                        if (iO != -1) {
                            this.B.A = iO;
                            return;
                        }
                        return;
                    case N2 /* 21948 */:
                        v(i10).D = (int) j10;
                        return;
                    case O2 /* 21949 */:
                        v(i10).E = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    @Deprecated
    public f(int i10) {
        this(new androidx.media3.extractor.mkv.a(), i10 | 2, q.a.f56755a);
    }

    public f(q.a aVar) {
        this(new androidx.media3.extractor.mkv.a(), 0, aVar);
    }

    public f(q.a aVar, int i10) {
        this(new androidx.media3.extractor.mkv.a(), i10, aVar);
    }

    f(androidx.media3.extractor.mkv.c cVar, int i10, q.a aVar) {
        this.f55898v = -1L;
        this.f55899w = -9223372036854775807L;
        this.f55900x = -9223372036854775807L;
        this.f55901y = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -9223372036854775807L;
        this.f55870d = cVar;
        cVar.b(new c());
        this.f55880i = aVar;
        this.F = new SparseArray<>();
        this.f55876g = (i10 & 1) == 0;
        this.f55878h = (i10 & 2) == 0;
        this.f55872e = new h();
        this.f55874f = new SparseArray<>();
        this.f55886l = new androidx.media3.common.util.s0(4);
        this.f55888m = new androidx.media3.common.util.s0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f55890n = new androidx.media3.common.util.s0(4);
        this.f55882j = new androidx.media3.common.util.s0(androidx.media3.container.h.F);
        this.f55884k = new androidx.media3.common.util.s0(4);
        this.f55891o = new androidx.media3.common.util.s0();
        this.f55892p = new androidx.media3.common.util.s0();
        this.f55893q = new androidx.media3.common.util.s0(8);
        this.f55894r = new androidx.media3.common.util.s0();
        this.f55895s = new androidx.media3.common.util.s0();
        this.W = new int[1];
        this.A = true;
    }
}