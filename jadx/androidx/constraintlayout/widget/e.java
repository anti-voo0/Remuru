package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.h;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static final int A = 0;
    private static final int A0 = 28;
    private static final int A1 = 80;
    public static final int B = 1;
    private static final int B0 = 29;
    private static final int B1 = 81;
    public static final int C = 0;
    private static final int C0 = 30;
    private static final int C1 = 82;
    public static final int D = 1;
    private static final int D0 = 31;
    private static final int D1 = 83;
    public static final int E = 0;
    private static final int E0 = 32;
    private static final int E1 = 84;
    public static final int F = 4;
    private static final int F0 = 33;
    private static final int F1 = 85;
    public static final int G = 8;
    private static final int G0 = 34;
    private static final int G1 = 86;
    public static final int H = 1;
    private static final int H0 = 35;
    private static final int H1 = 87;
    public static final int I = 2;
    private static final int I0 = 36;
    private static final int I1 = 88;
    public static final int J = 3;
    private static final int J0 = 37;
    private static final int J1 = 89;
    public static final int K = 4;
    private static final int K0 = 38;
    private static final int K1 = 90;
    public static final int L = 5;
    private static final int L0 = 39;
    private static final int L1 = 91;
    public static final int M = 6;
    private static final int M0 = 40;
    private static final int M1 = 92;
    public static final int N = 7;
    private static final int N0 = 41;
    private static final int N1 = 93;
    public static final int O = 8;
    private static final int O0 = 42;
    private static final int O1 = 94;
    public static final int P = 0;
    private static final int P0 = 43;
    private static final int P1 = 95;
    public static final int Q = 1;
    private static final int Q0 = 44;
    private static final int Q1 = 96;
    public static final int R = 0;
    private static final int R0 = 45;
    private static final int R1 = 97;
    public static final int S = 1;
    private static final int S0 = 46;
    private static final int S1 = 98;
    public static final int T = 2;
    private static final int T0 = 47;
    private static final int T1 = 99;
    private static final boolean U = false;
    private static final int U0 = 48;
    private static final int V0 = 49;
    private static final int W = 1;
    private static final int W0 = 50;
    private static final int X0 = 51;
    private static final int Y0 = 52;
    private static final int Z = 1;
    private static final int Z0 = 53;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final int f41095a0 = 2;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final int f41096a1 = 54;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final int f41097b0 = 3;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final int f41098b1 = 55;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int f41099c0 = 4;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final int f41100c1 = 56;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int f41101d0 = 5;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final int f41102d1 = 57;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final int f41103e0 = 6;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final int f41104e1 = 58;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final int f41105f0 = 7;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private static final int f41106f1 = 59;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final int f41107g0 = 8;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final int f41108g1 = 60;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f41109h0 = 9;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final int f41110h1 = 61;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f41112i0 = 10;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final int f41113i1 = 62;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int f41115j0 = 11;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final int f41116j1 = 63;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f41117k = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final int f41118k0 = 12;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static final int f41119k1 = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f41120l = -2;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final int f41121l0 = 13;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static final int f41122l1 = 65;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f41123m = -3;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int f41124m0 = 14;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private static final int f41125m1 = 66;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f41126n = -4;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f41127n0 = 15;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private static final int f41128n1 = 67;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f41129o = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final int f41130o0 = 16;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private static final int f41131o1 = 68;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f41132p = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f41133p0 = 17;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f41134p1 = 69;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f41135q = 2;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final int f41136q0 = 18;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private static final int f41137q1 = 70;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f41138r = 3;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final int f41139r0 = 19;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private static final int f41140r1 = 71;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f41141s = 4;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final int f41142s0 = 20;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int f41143s1 = 72;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f41144t = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final int f41145t0 = 21;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private static final int f41146t1 = 73;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f41147u = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final int f41148u0 = 22;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private static final int f41149u1 = 74;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f41150v = -2;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final int f41151v0 = 23;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final int f41152v1 = 75;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f41153w = 1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final int f41154w0 = 24;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static final int f41155w1 = 76;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f41156x = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final int f41157x0 = 25;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final int f41158x1 = 77;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f41159y = 2;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final int f41160y0 = 26;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final int f41161y1 = 78;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f41162z = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final int f41163z0 = 27;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private static final int f41164z1 = 79;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f41166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41167c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f41168d = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41169e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.a> f41170f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41171g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap<Integer, a> f41172h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f41111i = "ConstraintSet";
    private static final String W1 = "parent";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f41114j = "XML parser error must be within a Constraint ";
    private static final String V1 = "ratio";
    private static final String U1 = "weight";
    private static final int[] V = {0, 4, 8};
    private static SparseIntArray X = new SparseIntArray();
    private static SparseIntArray Y = new SparseIntArray();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f41174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f41175c = new d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f41176d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b f41177e = new b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C0325e f41178f = new C0325e();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.a> f41179g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        C0324a f41180h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintSet.java */
        static class C0324a {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private static final int f41181m = 4;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private static final int f41182n = 10;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private static final int f41183o = 10;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private static final int f41184p = 5;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int[] f41185a = new int[10];

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int[] f41186b = new int[10];

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f41187c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int[] f41188d = new int[10];

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            float[] f41189e = new float[10];

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f41190f = 0;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int[] f41191g = new int[5];

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            String[] f41192h = new String[5];

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            int f41193i = 0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int[] f41194j = new int[4];

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            boolean[] f41195k = new boolean[4];

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f41196l = 0;

            C0324a() {
            }

            void a(int i10, float f10) {
                int i11 = this.f41190f;
                int[] iArr = this.f41188d;
                if (i11 >= iArr.length) {
                    this.f41188d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f41189e;
                    this.f41189e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f41188d;
                int i12 = this.f41190f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f41189e;
                this.f41190f = i12 + 1;
                fArr2[i12] = f10;
            }

            void b(int i10, int i11) {
                int i12 = this.f41187c;
                int[] iArr = this.f41185a;
                if (i12 >= iArr.length) {
                    this.f41185a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f41186b;
                    this.f41186b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f41185a;
                int i13 = this.f41187c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f41186b;
                this.f41187c = i13 + 1;
                iArr4[i13] = i11;
            }

            void c(int i10, String str) {
                int i11 = this.f41193i;
                int[] iArr = this.f41191g;
                if (i11 >= iArr.length) {
                    this.f41191g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f41192h;
                    this.f41192h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f41191g;
                int i12 = this.f41193i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f41192h;
                this.f41193i = i12 + 1;
                strArr2[i12] = str;
            }

            void d(int i10, boolean z10) {
                int i11 = this.f41196l;
                int[] iArr = this.f41194j;
                if (i11 >= iArr.length) {
                    this.f41194j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f41195k;
                    this.f41195k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f41194j;
                int i12 = this.f41196l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f41195k;
                this.f41196l = i12 + 1;
                zArr2[i12] = z10;
            }

            void e(a aVar) {
                for (int i10 = 0; i10 < this.f41187c; i10++) {
                    e.V0(aVar, this.f41185a[i10], this.f41186b[i10]);
                }
                for (int i11 = 0; i11 < this.f41190f; i11++) {
                    e.U0(aVar, this.f41188d[i11], this.f41189e[i11]);
                }
                for (int i12 = 0; i12 < this.f41193i; i12++) {
                    e.W0(aVar, this.f41191g[i12], this.f41192h[i12]);
                }
                for (int i13 = 0; i13 < this.f41196l; i13++) {
                    e.X0(aVar, this.f41194j[i13], this.f41195k[i13]);
                }
            }

            @SuppressLint({"LogConditional"})
            void f(String str) {
                for (int i10 = 0; i10 < this.f41187c; i10++) {
                    int i11 = this.f41185a[i10];
                    int i12 = this.f41186b[i10];
                }
                for (int i13 = 0; i13 < this.f41190f; i13++) {
                    int i14 = this.f41188d[i13];
                    float f10 = this.f41189e[i13];
                }
                for (int i15 = 0; i15 < this.f41193i; i15++) {
                    int i16 = this.f41191g[i15];
                    String str2 = this.f41192h[i15];
                }
                for (int i17 = 0; i17 < this.f41196l; i17++) {
                    int i18 = this.f41194j[i17];
                    boolean z10 = this.f41195k[i17];
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(int i10, ConstraintLayout.LayoutParams layoutParams) {
            this.f41173a = i10;
            b bVar = this.f41177e;
            bVar.f41250j = layoutParams.f40931e;
            bVar.f41252k = layoutParams.f40933f;
            bVar.f41254l = layoutParams.f40935g;
            bVar.f41256m = layoutParams.f40937h;
            bVar.f41258n = layoutParams.f40939i;
            bVar.f41260o = layoutParams.f40941j;
            bVar.f41262p = layoutParams.f40943k;
            bVar.f41264q = layoutParams.f40945l;
            bVar.f41266r = layoutParams.f40947m;
            bVar.f41267s = layoutParams.f40949n;
            bVar.f41268t = layoutParams.f40951o;
            bVar.f41269u = layoutParams.f40959s;
            bVar.f41270v = layoutParams.f40961t;
            bVar.f41271w = layoutParams.f40963u;
            bVar.f41272x = layoutParams.f40965v;
            bVar.f41273y = layoutParams.G;
            bVar.f41274z = layoutParams.H;
            bVar.A = layoutParams.I;
            bVar.B = layoutParams.f40953p;
            bVar.C = layoutParams.f40955q;
            bVar.D = layoutParams.f40957r;
            bVar.E = layoutParams.X;
            bVar.F = layoutParams.Y;
            bVar.G = layoutParams.Z;
            bVar.f41246h = layoutParams.f40927c;
            bVar.f41242f = layoutParams.f40923a;
            bVar.f41244g = layoutParams.f40925b;
            bVar.f41238d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            bVar.f41240e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            bVar.H = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            bVar.I = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            bVar.J = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            bVar.K = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            bVar.N = layoutParams.D;
            bVar.V = layoutParams.M;
            bVar.W = layoutParams.L;
            bVar.Y = layoutParams.O;
            bVar.X = layoutParams.N;
            bVar.f41259n0 = layoutParams.f40924a0;
            bVar.f41261o0 = layoutParams.f40926b0;
            bVar.Z = layoutParams.P;
            bVar.f41233a0 = layoutParams.Q;
            bVar.f41235b0 = layoutParams.T;
            bVar.f41237c0 = layoutParams.U;
            bVar.f41239d0 = layoutParams.R;
            bVar.f41241e0 = layoutParams.S;
            bVar.f41243f0 = layoutParams.V;
            bVar.f41245g0 = layoutParams.W;
            bVar.f41257m0 = layoutParams.f40928c0;
            bVar.P = layoutParams.f40969x;
            bVar.R = layoutParams.f40971z;
            bVar.O = layoutParams.f40967w;
            bVar.Q = layoutParams.f40970y;
            bVar.T = layoutParams.A;
            bVar.S = layoutParams.B;
            bVar.U = layoutParams.C;
            bVar.f41265q0 = layoutParams.f40930d0;
            bVar.L = layoutParams.getMarginEnd();
            this.f41177e.M = layoutParams.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(int i10, Constraints.LayoutParams layoutParams) {
            k(i10, layoutParams);
            this.f41175c.f41304d = layoutParams.V0;
            C0325e c0325e = this.f41178f;
            c0325e.f41319b = layoutParams.Y0;
            c0325e.f41320c = layoutParams.Z0;
            c0325e.f41321d = layoutParams.f41018a1;
            c0325e.f41322e = layoutParams.f41019b1;
            c0325e.f41323f = layoutParams.f41020c1;
            c0325e.f41324g = layoutParams.f41021d1;
            c0325e.f41325h = layoutParams.f41022e1;
            c0325e.f41327j = layoutParams.f41023f1;
            c0325e.f41328k = layoutParams.f41024g1;
            c0325e.f41329l = layoutParams.f41025h1;
            c0325e.f41331n = layoutParams.X0;
            c0325e.f41330m = layoutParams.W0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(ConstraintHelper constraintHelper, int i10, Constraints.LayoutParams layoutParams) {
            l(i10, layoutParams);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f41177e;
                bVar.f41251j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f41247h0 = barrier.U();
                this.f41177e.f41253k0 = barrier.z();
                this.f41177e.f41249i0 = barrier.T();
            }
        }

        private androidx.constraintlayout.widget.a n(String str, a.EnumC0322a enumC0322a) {
            if (!this.f41179g.containsKey(str)) {
                androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a(str, enumC0322a);
                this.f41179g.put(str, aVar);
                return aVar;
            }
            androidx.constraintlayout.widget.a aVar2 = this.f41179g.get(str);
            if (aVar2.j() == enumC0322a) {
                return aVar2;
            }
            throw new IllegalArgumentException("ConstraintAttribute is already a " + aVar2.j().name());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(String str, int i10) {
            n(str, a.EnumC0322a.COLOR_TYPE).s(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(String str, float f10) {
            n(str, a.EnumC0322a.FLOAT_TYPE).t(f10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(String str, int i10) {
            n(str, a.EnumC0322a.INT_TYPE).u(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(String str, String str2) {
            n(str, a.EnumC0322a.STRING_TYPE).v(str2);
        }

        public void h(a aVar) {
            C0324a c0324a = this.f41180h;
            if (c0324a != null) {
                c0324a.e(aVar);
            }
        }

        public void i(ConstraintLayout.LayoutParams layoutParams) {
            b bVar = this.f41177e;
            layoutParams.f40931e = bVar.f41250j;
            layoutParams.f40933f = bVar.f41252k;
            layoutParams.f40935g = bVar.f41254l;
            layoutParams.f40937h = bVar.f41256m;
            layoutParams.f40939i = bVar.f41258n;
            layoutParams.f40941j = bVar.f41260o;
            layoutParams.f40943k = bVar.f41262p;
            layoutParams.f40945l = bVar.f41264q;
            layoutParams.f40947m = bVar.f41266r;
            layoutParams.f40949n = bVar.f41267s;
            layoutParams.f40951o = bVar.f41268t;
            layoutParams.f40959s = bVar.f41269u;
            layoutParams.f40961t = bVar.f41270v;
            layoutParams.f40963u = bVar.f41271w;
            layoutParams.f40965v = bVar.f41272x;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bVar.H;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bVar.I;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = bVar.J;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bVar.K;
            layoutParams.A = bVar.T;
            layoutParams.B = bVar.S;
            layoutParams.f40969x = bVar.P;
            layoutParams.f40971z = bVar.R;
            layoutParams.G = bVar.f41273y;
            layoutParams.H = bVar.f41274z;
            layoutParams.f40953p = bVar.B;
            layoutParams.f40955q = bVar.C;
            layoutParams.f40957r = bVar.D;
            layoutParams.I = bVar.A;
            layoutParams.X = bVar.E;
            layoutParams.Y = bVar.F;
            layoutParams.M = bVar.V;
            layoutParams.L = bVar.W;
            layoutParams.O = bVar.Y;
            layoutParams.N = bVar.X;
            layoutParams.f40924a0 = bVar.f41259n0;
            layoutParams.f40926b0 = bVar.f41261o0;
            layoutParams.P = bVar.Z;
            layoutParams.Q = bVar.f41233a0;
            layoutParams.T = bVar.f41235b0;
            layoutParams.U = bVar.f41237c0;
            layoutParams.R = bVar.f41239d0;
            layoutParams.S = bVar.f41241e0;
            layoutParams.V = bVar.f41243f0;
            layoutParams.W = bVar.f41245g0;
            layoutParams.Z = bVar.G;
            layoutParams.f40927c = bVar.f41246h;
            layoutParams.f40923a = bVar.f41242f;
            layoutParams.f40925b = bVar.f41244g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = bVar.f41238d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = bVar.f41240e;
            String str = bVar.f41257m0;
            if (str != null) {
                layoutParams.f40928c0 = str;
            }
            layoutParams.f40930d0 = bVar.f41265q0;
            layoutParams.setMarginStart(bVar.M);
            layoutParams.setMarginEnd(this.f41177e.L);
            layoutParams.e();
        }

        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f41177e.a(this.f41177e);
            aVar.f41176d.a(this.f41176d);
            aVar.f41175c.a(this.f41175c);
            aVar.f41178f.a(this.f41178f);
            aVar.f41173a = this.f41173a;
            aVar.f41180h = this.f41180h;
            return aVar;
        }

        public void o(String str) {
            C0324a c0324a = this.f41180h;
            if (c0324a != null) {
                c0324a.f(str);
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {
        private static final int A0 = 7;
        private static final int A1 = 82;
        private static final int B0 = 8;
        private static final int B1 = 83;
        private static final int C0 = 9;
        private static final int C1 = 84;
        private static final int D0 = 10;
        private static final int D1 = 85;
        private static final int E0 = 11;
        private static final int E1 = 86;
        private static final int F0 = 12;
        private static final int F1 = 87;
        private static final int G0 = 13;
        private static final int G1 = 88;
        private static final int H0 = 14;
        private static final int H1 = 89;
        private static final int I0 = 15;
        private static final int I1 = 90;
        private static final int J0 = 16;
        private static final int J1 = 91;
        private static final int K0 = 17;
        private static final int L0 = 18;
        private static final int M0 = 19;
        private static final int N0 = 20;
        private static final int O0 = 21;
        private static final int P0 = 22;
        private static final int Q0 = 23;
        private static final int R0 = 24;
        private static final int S0 = 25;
        private static final int T0 = 26;
        private static final int U0 = 27;
        private static final int V0 = 28;
        private static final int W0 = 29;
        private static final int X0 = 30;
        private static final int Y0 = 31;
        private static final int Z0 = 32;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        private static final int f41197a1 = 33;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        private static final int f41198b1 = 34;

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private static final int f41199c1 = 35;

        /* JADX INFO: renamed from: d1, reason: collision with root package name */
        private static final int f41200d1 = 36;

        /* JADX INFO: renamed from: e1, reason: collision with root package name */
        private static final int f41201e1 = 37;

        /* JADX INFO: renamed from: f1, reason: collision with root package name */
        private static final int f41202f1 = 38;

        /* JADX INFO: renamed from: g1, reason: collision with root package name */
        private static final int f41203g1 = 39;

        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        private static final int f41204h1 = 40;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        private static final int f41205i1 = 41;

        /* JADX INFO: renamed from: j1, reason: collision with root package name */
        private static final int f41206j1 = 42;

        /* JADX INFO: renamed from: k1, reason: collision with root package name */
        private static final int f41207k1 = 61;

        /* JADX INFO: renamed from: l1, reason: collision with root package name */
        private static final int f41208l1 = 62;

        /* JADX INFO: renamed from: m1, reason: collision with root package name */
        private static final int f41209m1 = 63;

        /* JADX INFO: renamed from: n1, reason: collision with root package name */
        private static final int f41210n1 = 69;

        /* JADX INFO: renamed from: o1, reason: collision with root package name */
        private static final int f41211o1 = 70;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        private static final int f41212p1 = 71;

        /* JADX INFO: renamed from: q1, reason: collision with root package name */
        private static final int f41213q1 = 72;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public static final int f41214r0 = -1;

        /* JADX INFO: renamed from: r1, reason: collision with root package name */
        private static final int f41215r1 = 73;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public static final int f41216s0 = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: s1, reason: collision with root package name */
        private static final int f41217s1 = 74;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        private static SparseIntArray f41218t0 = null;

        /* JADX INFO: renamed from: t1, reason: collision with root package name */
        private static final int f41219t1 = 75;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        private static final int f41220u0 = 1;

        /* JADX INFO: renamed from: u1, reason: collision with root package name */
        private static final int f41221u1 = 76;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private static final int f41222v0 = 2;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        private static final int f41223v1 = 77;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        private static final int f41224w0 = 3;

        /* JADX INFO: renamed from: w1, reason: collision with root package name */
        private static final int f41225w1 = 78;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        private static final int f41226x0 = 4;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private static final int f41227x1 = 79;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private static final int f41228y0 = 5;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        private static final int f41229y1 = 80;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private static final int f41230z0 = 6;

        /* JADX INFO: renamed from: z1, reason: collision with root package name */
        private static final int f41231z1 = 81;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f41238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41240e;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int[] f41253k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public String f41255l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public String f41257m0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41232a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f41234b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f41236c = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f41242f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f41244g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f41246h = -1.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f41248i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f41250j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f41252k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f41254l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f41256m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f41258n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f41260o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f41262p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f41264q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f41266r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f41267s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f41268t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f41269u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f41270v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f41271w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f41272x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f41273y = 0.5f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f41274z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f41233a0 = 0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f41235b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f41237c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f41239d0 = 0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f41241e0 = 0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public float f41243f0 = 1.0f;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public float f41245g0 = 1.0f;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f41247h0 = -1;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f41249i0 = 0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f41251j0 = -1;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public boolean f41259n0 = false;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f41261o0 = false;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public boolean f41263p0 = true;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public int f41265q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f41218t0 = sparseIntArray;
            sparseIntArray.append(h.c.Vb, 24);
            f41218t0.append(h.c.Wb, 25);
            f41218t0.append(h.c.Yb, 28);
            f41218t0.append(h.c.Zb, 29);
            f41218t0.append(h.c.f41659ec, 35);
            f41218t0.append(h.c.f41643dc, 34);
            f41218t0.append(h.c.Cb, 4);
            f41218t0.append(h.c.Bb, 3);
            f41218t0.append(h.c.f41943xb, 1);
            f41218t0.append(h.c.f41794nc, 6);
            f41218t0.append(h.c.f41809oc, 7);
            f41218t0.append(h.c.Jb, 17);
            f41218t0.append(h.c.Kb, 18);
            f41218t0.append(h.c.Lb, 19);
            f41218t0.append(h.c.f41883tb, 90);
            f41218t0.append(h.c.f41658eb, 26);
            f41218t0.append(h.c.f41598ac, 31);
            f41218t0.append(h.c.f41613bc, 32);
            f41218t0.append(h.c.Ib, 10);
            f41218t0.append(h.c.Hb, 9);
            f41218t0.append(h.c.f41869sc, 13);
            f41218t0.append(h.c.f41914vc, 16);
            f41218t0.append(h.c.f41884tc, 14);
            f41218t0.append(h.c.f41839qc, 11);
            f41218t0.append(h.c.f41899uc, 15);
            f41218t0.append(h.c.f41854rc, 12);
            f41218t0.append(h.c.f41704hc, 38);
            f41218t0.append(h.c.Tb, 37);
            f41218t0.append(h.c.Sb, 39);
            f41218t0.append(h.c.f41689gc, 40);
            f41218t0.append(h.c.Rb, 20);
            f41218t0.append(h.c.f41674fc, 36);
            f41218t0.append(h.c.Gb, 5);
            f41218t0.append(h.c.Ub, 91);
            f41218t0.append(h.c.f41628cc, 91);
            f41218t0.append(h.c.Xb, 91);
            f41218t0.append(h.c.Ab, 91);
            f41218t0.append(h.c.f41928wb, 91);
            f41218t0.append(h.c.f41703hb, 23);
            f41218t0.append(h.c.f41733jb, 27);
            f41218t0.append(h.c.f41763lb, 30);
            f41218t0.append(h.c.f41778mb, 8);
            f41218t0.append(h.c.f41718ib, 33);
            f41218t0.append(h.c.f41748kb, 2);
            f41218t0.append(h.c.f41673fb, 22);
            f41218t0.append(h.c.f41688gb, 21);
            f41218t0.append(h.c.f41719ic, 41);
            f41218t0.append(h.c.Mb, 42);
            f41218t0.append(h.c.f41913vb, 87);
            f41218t0.append(h.c.f41898ub, 88);
            f41218t0.append(h.c.f41944xc, f41221u1);
            f41218t0.append(h.c.Db, 61);
            f41218t0.append(h.c.Fb, 62);
            f41218t0.append(h.c.Eb, 63);
            f41218t0.append(h.c.f41779mc, 69);
            f41218t0.append(h.c.Qb, 70);
            f41218t0.append(h.c.f41838qb, 71);
            f41218t0.append(h.c.f41808ob, 72);
            f41218t0.append(h.c.f41823pb, 73);
            f41218t0.append(h.c.f41853rb, 74);
            f41218t0.append(h.c.f41793nb, 75);
            f41218t0.append(h.c.f41749kc, 84);
            f41218t0.append(h.c.f41764lc, 86);
            f41218t0.append(h.c.f41749kc, 83);
            f41218t0.append(h.c.Pb, 85);
            f41218t0.append(h.c.f41719ic, 87);
            f41218t0.append(h.c.Mb, 88);
            f41218t0.append(h.c.f41905v3, 89);
            f41218t0.append(h.c.f41883tb, 90);
        }

        public void a(b bVar) {
            this.f41232a = bVar.f41232a;
            this.f41238d = bVar.f41238d;
            this.f41234b = bVar.f41234b;
            this.f41240e = bVar.f41240e;
            this.f41242f = bVar.f41242f;
            this.f41244g = bVar.f41244g;
            this.f41246h = bVar.f41246h;
            this.f41248i = bVar.f41248i;
            this.f41250j = bVar.f41250j;
            this.f41252k = bVar.f41252k;
            this.f41254l = bVar.f41254l;
            this.f41256m = bVar.f41256m;
            this.f41258n = bVar.f41258n;
            this.f41260o = bVar.f41260o;
            this.f41262p = bVar.f41262p;
            this.f41264q = bVar.f41264q;
            this.f41266r = bVar.f41266r;
            this.f41267s = bVar.f41267s;
            this.f41268t = bVar.f41268t;
            this.f41269u = bVar.f41269u;
            this.f41270v = bVar.f41270v;
            this.f41271w = bVar.f41271w;
            this.f41272x = bVar.f41272x;
            this.f41273y = bVar.f41273y;
            this.f41274z = bVar.f41274z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f41233a0 = bVar.f41233a0;
            this.f41235b0 = bVar.f41235b0;
            this.f41237c0 = bVar.f41237c0;
            this.f41239d0 = bVar.f41239d0;
            this.f41241e0 = bVar.f41241e0;
            this.f41243f0 = bVar.f41243f0;
            this.f41245g0 = bVar.f41245g0;
            this.f41247h0 = bVar.f41247h0;
            this.f41249i0 = bVar.f41249i0;
            this.f41251j0 = bVar.f41251j0;
            this.f41257m0 = bVar.f41257m0;
            int[] iArr = bVar.f41253k0;
            if (iArr == null || bVar.f41255l0 != null) {
                this.f41253k0 = null;
            } else {
                this.f41253k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f41255l0 = bVar.f41255l0;
            this.f41259n0 = bVar.f41259n0;
            this.f41261o0 = bVar.f41261o0;
            this.f41263p0 = bVar.f41263p0;
            this.f41265q0 = bVar.f41265q0;
        }

        public void b(s sVar, StringBuilder sb2) {
            Field[] declaredFields = getClass().getDeclaredFields();
            sb2.append("\n");
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object objY = sVar.Y(num.intValue());
                                sb2.append("    ");
                                sb2.append(name);
                                sb2.append(" = \"");
                                sb2.append(objY == null ? num : objY);
                                sb2.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f10 = (Float) obj;
                            if (f10.floatValue() != -1.0f) {
                                sb2.append("    ");
                                sb2.append(name);
                                sb2.append(" = \"");
                                sb2.append(f10);
                                sb2.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException unused) {
                    }
                }
            }
        }

        void c(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.f41642db);
            this.f41234b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f41218t0.get(index);
                switch (i11) {
                    case 1:
                        this.f41266r = e.A0(typedArrayObtainStyledAttributes, index, this.f41266r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f41264q = e.A0(typedArrayObtainStyledAttributes, index, this.f41264q);
                        break;
                    case 4:
                        this.f41262p = e.A0(typedArrayObtainStyledAttributes, index, this.f41262p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f41272x = e.A0(typedArrayObtainStyledAttributes, index, this.f41272x);
                        break;
                    case 10:
                        this.f41271w = e.A0(typedArrayObtainStyledAttributes, index, this.f41271w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f41242f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f41242f);
                        break;
                    case 18:
                        this.f41244g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f41244g);
                        break;
                    case 19:
                        this.f41246h = typedArrayObtainStyledAttributes.getFloat(index, this.f41246h);
                        break;
                    case 20:
                        this.f41273y = typedArrayObtainStyledAttributes.getFloat(index, this.f41273y);
                        break;
                    case 21:
                        this.f41240e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f41240e);
                        break;
                    case 22:
                        this.f41238d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f41238d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f41250j = e.A0(typedArrayObtainStyledAttributes, index, this.f41250j);
                        break;
                    case 25:
                        this.f41252k = e.A0(typedArrayObtainStyledAttributes, index, this.f41252k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f41254l = e.A0(typedArrayObtainStyledAttributes, index, this.f41254l);
                        break;
                    case 29:
                        this.f41256m = e.A0(typedArrayObtainStyledAttributes, index, this.f41256m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f41269u = e.A0(typedArrayObtainStyledAttributes, index, this.f41269u);
                        break;
                    case 32:
                        this.f41270v = e.A0(typedArrayObtainStyledAttributes, index, this.f41270v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f41260o = e.A0(typedArrayObtainStyledAttributes, index, this.f41260o);
                        break;
                    case 35:
                        this.f41258n = e.A0(typedArrayObtainStyledAttributes, index, this.f41258n);
                        break;
                    case 36:
                        this.f41274z = typedArrayObtainStyledAttributes.getFloat(index, this.f41274z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        e.D0(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        e.D0(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = e.A0(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f41243f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f41245g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        break;
                                    case 72:
                                        this.f41247h0 = typedArrayObtainStyledAttributes.getInt(index, this.f41247h0);
                                        break;
                                    case 73:
                                        this.f41249i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f41249i0);
                                        break;
                                    case 74:
                                        this.f41255l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f41263p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f41263p0);
                                        break;
                                    case f41221u1 /* 76 */:
                                        this.f41265q0 = typedArrayObtainStyledAttributes.getInt(index, this.f41265q0);
                                        break;
                                    case f41223v1 /* 77 */:
                                        this.f41267s = e.A0(typedArrayObtainStyledAttributes, index, this.f41267s);
                                        break;
                                    case 78:
                                        this.f41268t = e.A0(typedArrayObtainStyledAttributes, index, this.f41268t);
                                        break;
                                    case 79:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.f41233a0 = typedArrayObtainStyledAttributes.getInt(index, this.f41233a0);
                                        break;
                                    case 83:
                                        this.f41237c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f41237c0);
                                        break;
                                    case 84:
                                        this.f41235b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f41235b0);
                                        break;
                                    case 85:
                                        this.f41241e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f41241e0);
                                        break;
                                    case 86:
                                        this.f41239d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f41239d0);
                                        break;
                                    case 87:
                                        this.f41259n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f41259n0);
                                        break;
                                    case 88:
                                        this.f41261o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f41261o0);
                                        break;
                                    case 89:
                                        this.f41257m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f41248i = typedArrayObtainStyledAttributes.getBoolean(index, this.f41248i);
                                        break;
                                    case 91:
                                        Integer.toHexString(index);
                                        f41218t0.get(index);
                                        break;
                                    default:
                                        Integer.toHexString(index);
                                        f41218t0.get(index);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {
        private static final int A = 9;
        private static final int B = 10;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f41275o = -2;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f41276p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f41277q = -3;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static SparseIntArray f41278r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final int f41279s = 1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final int f41280t = 2;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final int f41281u = 3;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final int f41282v = 4;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final int f41283w = 5;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final int f41284x = 6;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int f41285y = 7;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int f41286z = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41287a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41288b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f41289c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f41290d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f41291e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f41292f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f41293g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f41294h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f41295i = Float.NaN;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f41296j = Float.NaN;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f41297k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f41298l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f41299m = -3;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f41300n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f41278r = sparseIntArray;
            sparseIntArray.append(h.c.Nc, 1);
            f41278r.append(h.c.Pc, 2);
            f41278r.append(h.c.Tc, 3);
            f41278r.append(h.c.Mc, 4);
            f41278r.append(h.c.Lc, 5);
            f41278r.append(h.c.Kc, 6);
            f41278r.append(h.c.Oc, 7);
            f41278r.append(h.c.Sc, 8);
            f41278r.append(h.c.Rc, 9);
            f41278r.append(h.c.Qc, 10);
        }

        public void a(c cVar) {
            this.f41287a = cVar.f41287a;
            this.f41288b = cVar.f41288b;
            this.f41290d = cVar.f41290d;
            this.f41291e = cVar.f41291e;
            this.f41292f = cVar.f41292f;
            this.f41295i = cVar.f41295i;
            this.f41293g = cVar.f41293g;
            this.f41294h = cVar.f41294h;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Jc);
            this.f41287a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f41278r.get(index)) {
                    case 1:
                        this.f41295i = typedArrayObtainStyledAttributes.getFloat(index, this.f41295i);
                        break;
                    case 2:
                        this.f41291e = typedArrayObtainStyledAttributes.getInt(index, this.f41291e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f41290d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f41290d = androidx.constraintlayout.core.motion.utils.d.f39140o[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f41292f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f41288b = e.A0(typedArrayObtainStyledAttributes, index, this.f41288b);
                        break;
                    case 6:
                        this.f41289c = typedArrayObtainStyledAttributes.getInteger(index, this.f41289c);
                        break;
                    case 7:
                        this.f41293g = typedArrayObtainStyledAttributes.getFloat(index, this.f41293g);
                        break;
                    case 8:
                        this.f41297k = typedArrayObtainStyledAttributes.getInteger(index, this.f41297k);
                        break;
                    case 9:
                        this.f41296j = typedArrayObtainStyledAttributes.getFloat(index, this.f41296j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f41300n = resourceId;
                            if (resourceId != -1) {
                                this.f41299m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f41298l = string;
                            if (string.indexOf("/") > 0) {
                                this.f41300n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f41299m = -2;
                            } else {
                                this.f41299m = -1;
                            }
                        } else {
                            this.f41299m = typedArrayObtainStyledAttributes.getInteger(index, this.f41300n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41301a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41302b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f41303c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f41304d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f41305e = Float.NaN;

        public void a(d dVar) {
            this.f41301a = dVar.f41301a;
            this.f41302b = dVar.f41302b;
            this.f41304d = dVar.f41304d;
            this.f41305e = dVar.f41305e;
            this.f41303c = dVar.f41303c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.re);
            this.f41301a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.te) {
                    this.f41304d = typedArrayObtainStyledAttributes.getFloat(index, this.f41304d);
                } else if (index == h.c.se) {
                    this.f41302b = typedArrayObtainStyledAttributes.getInt(index, this.f41302b);
                    this.f41302b = e.V[this.f41302b];
                } else if (index == h.c.we) {
                    this.f41303c = typedArrayObtainStyledAttributes.getInt(index, this.f41303c);
                } else if (index == h.c.ve) {
                    this.f41305e = typedArrayObtainStyledAttributes.getFloat(index, this.f41305e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0325e {
        private static final int A = 12;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static SparseIntArray f41306o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f41307p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f41308q = 2;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f41309r = 3;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final int f41310s = 4;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final int f41311t = 5;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final int f41312u = 6;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final int f41313v = 7;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final int f41314w = 8;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final int f41315x = 9;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final int f41316y = 10;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final int f41317z = 11;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41318a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f41319b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f41320c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f41321d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f41322e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f41323f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f41324g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f41325h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f41326i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f41327j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f41328k = 0.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f41329l = 0.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f41330m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f41331n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f41306o = sparseIntArray;
            sparseIntArray.append(h.c.Ye, 1);
            f41306o.append(h.c.Ze, 2);
            f41306o.append(h.c.af, 3);
            f41306o.append(h.c.We, 4);
            f41306o.append(h.c.Xe, 5);
            f41306o.append(h.c.Se, 6);
            f41306o.append(h.c.Te, 7);
            f41306o.append(h.c.Ue, 8);
            f41306o.append(h.c.Ve, 9);
            f41306o.append(h.c.bf, 10);
            f41306o.append(h.c.cf, 11);
            f41306o.append(h.c.df, 12);
        }

        public void a(C0325e c0325e) {
            this.f41318a = c0325e.f41318a;
            this.f41319b = c0325e.f41319b;
            this.f41320c = c0325e.f41320c;
            this.f41321d = c0325e.f41321d;
            this.f41322e = c0325e.f41322e;
            this.f41323f = c0325e.f41323f;
            this.f41324g = c0325e.f41324g;
            this.f41325h = c0325e.f41325h;
            this.f41326i = c0325e.f41326i;
            this.f41327j = c0325e.f41327j;
            this.f41328k = c0325e.f41328k;
            this.f41329l = c0325e.f41329l;
            this.f41330m = c0325e.f41330m;
            this.f41331n = c0325e.f41331n;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Re);
            this.f41318a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f41306o.get(index)) {
                    case 1:
                        this.f41319b = typedArrayObtainStyledAttributes.getFloat(index, this.f41319b);
                        break;
                    case 2:
                        this.f41320c = typedArrayObtainStyledAttributes.getFloat(index, this.f41320c);
                        break;
                    case 3:
                        this.f41321d = typedArrayObtainStyledAttributes.getFloat(index, this.f41321d);
                        break;
                    case 4:
                        this.f41322e = typedArrayObtainStyledAttributes.getFloat(index, this.f41322e);
                        break;
                    case 5:
                        this.f41323f = typedArrayObtainStyledAttributes.getFloat(index, this.f41323f);
                        break;
                    case 6:
                        this.f41324g = typedArrayObtainStyledAttributes.getDimension(index, this.f41324g);
                        break;
                    case 7:
                        this.f41325h = typedArrayObtainStyledAttributes.getDimension(index, this.f41325h);
                        break;
                    case 8:
                        this.f41327j = typedArrayObtainStyledAttributes.getDimension(index, this.f41327j);
                        break;
                    case 9:
                        this.f41328k = typedArrayObtainStyledAttributes.getDimension(index, this.f41328k);
                        break;
                    case 10:
                        this.f41329l = typedArrayObtainStyledAttributes.getDimension(index, this.f41329l);
                        break;
                    case 11:
                        this.f41330m = true;
                        this.f41331n = typedArrayObtainStyledAttributes.getDimension(index, this.f41331n);
                        break;
                    case 12:
                        this.f41326i = e.A0(typedArrayObtainStyledAttributes, index, this.f41326i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    class f {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f41332o = "       ";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Writer f41333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ConstraintLayout f41334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Context f41335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41337e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f41338f = "'left'";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f41339g = "'right'";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f41340h = "'baseline'";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final String f41341i = "'bottom'";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final String f41342j = "'top'";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final String f41343k = "'start'";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final String f41344l = "'end'";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        HashMap<Integer, String> f41345m = new HashMap<>();

        f(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
            this.f41333a = writer;
            this.f41334b = constraintLayout;
            this.f41335c = constraintLayout.getContext();
            this.f41336d = i10;
        }

        private void e(String str, int i10, int i11, float f10, int i12, int i13, boolean z10) throws IOException {
            if (i10 != 0) {
                if (i10 == -2) {
                    this.f41333a.write("       " + str + ": 'wrap'\n");
                    return;
                }
                if (i10 == -1) {
                    this.f41333a.write("       " + str + ": 'parent'\n");
                    return;
                }
                this.f41333a.write("       " + str + ": " + i10 + ",\n");
                return;
            }
            if (i13 == -1 && i12 == -1) {
                if (i11 == 1) {
                    this.f41333a.write("       " + str + ": '???????????',\n");
                    return;
                }
                if (i11 != 2) {
                    return;
                }
                this.f41333a.write("       " + str + ": '" + f10 + "%',\n");
                return;
            }
            if (i11 == 0) {
                Writer writer = this.f41333a;
                StringBuilder sbA = androidx.constraintlayout.widget.f.a("       ", str, ": {'spread' ,", i12, ", ");
                sbA.append(i13);
                sbA.append("}\n");
                writer.write(sbA.toString());
                return;
            }
            if (i11 == 1) {
                Writer writer2 = this.f41333a;
                StringBuilder sbA2 = androidx.constraintlayout.widget.f.a("       ", str, ": {'wrap' ,", i12, ", ");
                sbA2.append(i13);
                sbA2.append("}\n");
                writer2.write(sbA2.toString());
                return;
            }
            if (i11 != 2) {
                return;
            }
            this.f41333a.write("       " + str + ": {'" + f10 + "'% ," + i12 + ", " + i13 + "}\n");
        }

        private void f(int i10, int i11, int i12, float f10) throws IOException {
            j("'orientation'", i10);
            j("'guideBegin'", i11);
            j("'guideEnd'", i12);
            h("'guidePercent'", f10);
        }

        String a(int i10) {
            if (this.f41345m.containsKey(Integer.valueOf(i10))) {
                return android.support.v4.media.c.a(new StringBuilder("'"), this.f41345m.get(Integer.valueOf(i10)), "'");
            }
            if (i10 == 0) {
                return "'parent'";
            }
            String strB = b(i10);
            this.f41345m.put(Integer.valueOf(i10), strB);
            return "'" + strB + "'";
        }

        String b(int i10) {
            try {
                if (i10 != -1) {
                    return this.f41335c.getResources().getResourceEntryName(i10);
                }
                StringBuilder sb2 = new StringBuilder("unknown");
                int i11 = this.f41337e + 1;
                this.f41337e = i11;
                sb2.append(i11);
                return sb2.toString();
            } catch (Exception unused) {
                StringBuilder sb3 = new StringBuilder("unknown");
                int i12 = this.f41337e + 1;
                this.f41337e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        void c(int i10, float f10, int i11) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f41333a.write("       circle");
            this.f41333a.write(":[");
            this.f41333a.write(a(i10));
            this.f41333a.write(", " + f10);
            this.f41333a.write(i11 + "]");
        }

        void d(String str, int i10, String str2, int i11, int i12) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(":[");
            this.f41333a.write(a(i10));
            this.f41333a.write(" , ");
            this.f41333a.write(str2);
            if (i11 != 0) {
                this.f41333a.write(" , " + i11);
            }
            this.f41333a.write("],\n");
        }

        void g() throws IOException {
            this.f41333a.write("\n'ConstraintSet':{\n");
            for (Integer num : e.this.f41172h.keySet()) {
                a aVar = (a) e.this.f41172h.get(num);
                String strA = a(num.intValue());
                this.f41333a.write(strA + ":{\n");
                b bVar = aVar.f41177e;
                e("height", bVar.f41240e, bVar.f41233a0, bVar.f41245g0, bVar.f41241e0, bVar.f41237c0, bVar.f41261o0);
                e("width", bVar.f41238d, bVar.Z, bVar.f41243f0, bVar.f41239d0, bVar.f41235b0, bVar.f41259n0);
                d("'left'", bVar.f41250j, "'left'", bVar.H, bVar.O);
                d("'left'", bVar.f41252k, "'right'", bVar.H, bVar.O);
                d("'right'", bVar.f41254l, "'left'", bVar.I, bVar.Q);
                d("'right'", bVar.f41256m, "'right'", bVar.I, bVar.Q);
                d("'baseline'", bVar.f41266r, "'baseline'", -1, bVar.U);
                d("'baseline'", bVar.f41267s, "'top'", -1, bVar.U);
                d("'baseline'", bVar.f41268t, "'bottom'", -1, bVar.U);
                d("'top'", bVar.f41260o, "'bottom'", bVar.J, bVar.P);
                d("'top'", bVar.f41258n, "'top'", bVar.J, bVar.P);
                d("'bottom'", bVar.f41264q, "'bottom'", bVar.K, bVar.R);
                d("'bottom'", bVar.f41262p, "'top'", bVar.K, bVar.R);
                d("'start'", bVar.f41270v, "'start'", bVar.M, bVar.T);
                d("'start'", bVar.f41269u, "'end'", bVar.M, bVar.T);
                d("'end'", bVar.f41271w, "'start'", bVar.L, bVar.S);
                d("'end'", bVar.f41272x, "'end'", bVar.L, bVar.S);
                i("'horizontalBias'", bVar.f41273y, 0.5f);
                i("'verticalBias'", bVar.f41274z, 0.5f);
                c(bVar.B, bVar.D, bVar.C);
                f(bVar.G, bVar.f41242f, bVar.f41244g, bVar.f41246h);
                k("'dimensionRatio'", bVar.A);
                j("'barrierMargin'", bVar.f41249i0);
                j("'type'", bVar.f41251j0);
                k("'ReferenceId'", bVar.f41255l0);
                m("'mBarrierAllowsGoneWidgets'", bVar.f41263p0, true);
                j("'WrapBehavior'", bVar.f41265q0);
                h("'verticalWeight'", bVar.V);
                h("'horizontalWeight'", bVar.W);
                j("'horizontalChainStyle'", bVar.X);
                j("'verticalChainStyle'", bVar.Y);
                j("'barrierDirection'", bVar.f41247h0);
                int[] iArr = bVar.f41253k0;
                if (iArr != null) {
                    n("'ReferenceIds'", iArr);
                }
                this.f41333a.write("}\n");
            }
            this.f41333a.write("}\n");
        }

        void h(String str, float f10) throws IOException {
            if (f10 == -1.0f) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(": " + f10);
            this.f41333a.write(",\n");
        }

        void i(String str, float f10, float f11) throws IOException {
            if (f10 == f11) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(": " + f10);
            this.f41333a.write(",\n");
        }

        void j(String str, int i10) throws IOException {
            if (i10 == 0 || i10 == -1) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(":");
            this.f41333a.write(", " + i10);
            this.f41333a.write("\n");
        }

        void k(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(":");
            this.f41333a.write(", ".concat(str2));
            this.f41333a.write("\n");
        }

        void l(String str, boolean z10) throws IOException {
            if (z10) {
                this.f41333a.write("       " + str);
                this.f41333a.write(": " + z10);
                this.f41333a.write(",\n");
            }
        }

        void m(String str, boolean z10, boolean z11) throws IOException {
            if (z10 == z11) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(": " + z10);
            this.f41333a.write(",\n");
        }

        void n(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.f41333a.write("       " + str);
            this.f41333a.write(": ");
            int i10 = 0;
            while (i10 < iArr.length) {
                Writer writer = this.f41333a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "[" : ", ");
                sb2.append(a(iArr[i10]));
                writer.write(sb2.toString());
                i10++;
            }
            this.f41333a.write("],\n");
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    class g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f41347o = "\n       ";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Writer f41348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ConstraintLayout f41349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Context f41350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41351d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41352e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f41353f = "'left'";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f41354g = "'right'";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f41355h = "'baseline'";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final String f41356i = "'bottom'";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final String f41357j = "'top'";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final String f41358k = "'start'";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final String f41359l = "'end'";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        HashMap<Integer, String> f41360m = new HashMap<>();

        g(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
            this.f41348a = writer;
            this.f41349b = constraintLayout;
            this.f41350c = constraintLayout.getContext();
            this.f41351d = i10;
        }

        private void c(String str, int i10, int i11) throws IOException {
            if (i10 != i11) {
                if (i10 == -2) {
                    this.f41348a.write("\n       " + str + "=\"wrap_content\"");
                    return;
                }
                if (i10 == -1) {
                    this.f41348a.write("\n       " + str + "=\"match_parent\"");
                    return;
                }
                this.f41348a.write("\n       " + str + "=\"" + i10 + "dp\"");
            }
        }

        private void d(String str, boolean z10, boolean z11) throws IOException {
            if (z10 != z11) {
                this.f41348a.write("\n       " + str + "=\"" + z10 + "dp\"");
            }
        }

        private void g(String str, int i10, int i11) throws IOException {
            if (i10 != i11) {
                this.f41348a.write("\n       " + str + "=\"" + i10 + "dp\"");
            }
        }

        private void h(String str, int i10, String[] strArr, int i11) throws IOException {
            if (i10 != i11) {
                Writer writer = this.f41348a;
                StringBuilder sbA = androidx.appcompat.view.g.a("\n       ", str, "=\"");
                sbA.append(strArr[i10]);
                sbA.append("\"");
                writer.write(sbA.toString());
            }
        }

        String a(int i10) {
            if (this.f41360m.containsKey(Integer.valueOf(i10))) {
                return android.support.v4.media.c.a(new StringBuilder("@+id/"), this.f41360m.get(Integer.valueOf(i10)), "");
            }
            if (i10 == 0) {
                return "parent";
            }
            String strB = b(i10);
            this.f41360m.put(Integer.valueOf(i10), strB);
            return "@+id/" + strB + "";
        }

        String b(int i10) {
            try {
                if (i10 != -1) {
                    return this.f41350c.getResources().getResourceEntryName(i10);
                }
                StringBuilder sb2 = new StringBuilder("unknown");
                int i11 = this.f41352e + 1;
                this.f41352e = i11;
                sb2.append(i11);
                return sb2.toString();
            } catch (Exception unused) {
                StringBuilder sb3 = new StringBuilder("unknown");
                int i12 = this.f41352e + 1;
                this.f41352e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        void e(int i10, float f10, int i11) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f41348a.write("circle");
            this.f41348a.write(":[");
            this.f41348a.write(a(i10));
            this.f41348a.write(", " + f10);
            this.f41348a.write(i11 + "]");
        }

        void f(String str, int i10, String str2, int i11, int i12) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f41348a.write("\n       " + str);
            this.f41348a.write(":[");
            this.f41348a.write(a(i10));
            this.f41348a.write(" , ");
            this.f41348a.write(str2);
            if (i11 != 0) {
                this.f41348a.write(" , " + i11);
            }
            this.f41348a.write("],\n");
        }

        void i() throws IOException {
            this.f41348a.write("\n<ConstraintSet>\n");
            for (Integer num : e.this.f41172h.keySet()) {
                a aVar = (a) e.this.f41172h.get(num);
                String strA = a(num.intValue());
                this.f41348a.write("  <Constraint");
                this.f41348a.write("\n       android:id=\"" + strA + "\"");
                b bVar = aVar.f41177e;
                c("android:layout_width", bVar.f41238d, -5);
                c("android:layout_height", bVar.f41240e, -5);
                j("app:layout_constraintGuide_begin", bVar.f41242f, -1.0f);
                j("app:layout_constraintGuide_end", bVar.f41244g, -1.0f);
                j("app:layout_constraintGuide_percent", bVar.f41246h, -1.0f);
                j("app:layout_constraintHorizontal_bias", bVar.f41273y, 0.5f);
                j("app:layout_constraintVertical_bias", bVar.f41274z, 0.5f);
                m("app:layout_constraintDimensionRatio", bVar.A, null);
                o("app:layout_constraintCircle", bVar.B);
                j("app:layout_constraintCircleRadius", bVar.C, 0.0f);
                j("app:layout_constraintCircleAngle", bVar.D, 0.0f);
                j("android:orientation", bVar.G, -1.0f);
                j("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                j("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                j("app:layout_constraintHorizontal_chainStyle", bVar.X, 0.0f);
                j("app:layout_constraintVertical_chainStyle", bVar.Y, 0.0f);
                j("app:barrierDirection", bVar.f41247h0, -1.0f);
                j("app:barrierMargin", bVar.f41249i0, 0.0f);
                g("app:layout_marginLeft", bVar.H, 0);
                g("app:layout_goneMarginLeft", bVar.O, Integer.MIN_VALUE);
                g("app:layout_marginRight", bVar.I, 0);
                g("app:layout_goneMarginRight", bVar.Q, Integer.MIN_VALUE);
                g("app:layout_marginStart", bVar.M, 0);
                g("app:layout_goneMarginStart", bVar.T, Integer.MIN_VALUE);
                g("app:layout_marginEnd", bVar.L, 0);
                g("app:layout_goneMarginEnd", bVar.S, Integer.MIN_VALUE);
                g("app:layout_marginTop", bVar.J, 0);
                g("app:layout_goneMarginTop", bVar.P, Integer.MIN_VALUE);
                g("app:layout_marginBottom", bVar.K, 0);
                g("app:layout_goneMarginBottom", bVar.R, Integer.MIN_VALUE);
                g("app:goneBaselineMargin", bVar.U, Integer.MIN_VALUE);
                g("app:baselineMargin", bVar.N, 0);
                d("app:layout_constrainedWidth", bVar.f41259n0, false);
                d("app:layout_constrainedHeight", bVar.f41261o0, false);
                d("app:barrierAllowsGoneWidgets", bVar.f41263p0, true);
                j("app:layout_wrapBehaviorInParent", bVar.f41265q0, 0.0f);
                o("app:baselineToBaseline", bVar.f41266r);
                o("app:baselineToBottom", bVar.f41268t);
                o("app:baselineToTop", bVar.f41267s);
                o("app:layout_constraintBottom_toBottomOf", bVar.f41264q);
                o("app:layout_constraintBottom_toTopOf", bVar.f41262p);
                o("app:layout_constraintEnd_toEndOf", bVar.f41272x);
                o("app:layout_constraintEnd_toStartOf", bVar.f41271w);
                o("app:layout_constraintLeft_toLeftOf", bVar.f41250j);
                o("app:layout_constraintLeft_toRightOf", bVar.f41252k);
                o("app:layout_constraintRight_toLeftOf", bVar.f41254l);
                o("app:layout_constraintRight_toRightOf", bVar.f41256m);
                o("app:layout_constraintStart_toEndOf", bVar.f41269u);
                o("app:layout_constraintStart_toStartOf", bVar.f41270v);
                o("app:layout_constraintTop_toBottomOf", bVar.f41260o);
                o("app:layout_constraintTop_toTopOf", bVar.f41258n);
                String[] strArr = {"spread", "wrap", "percent"};
                h("app:layout_constraintHeight_default", bVar.f41233a0, strArr, 0);
                j("app:layout_constraintHeight_percent", bVar.f41245g0, 1.0f);
                g("app:layout_constraintHeight_min", bVar.f41241e0, 0);
                g("app:layout_constraintHeight_max", bVar.f41237c0, 0);
                d("android:layout_constrainedHeight", bVar.f41261o0, false);
                h("app:layout_constraintWidth_default", bVar.Z, strArr, 0);
                j("app:layout_constraintWidth_percent", bVar.f41243f0, 1.0f);
                g("app:layout_constraintWidth_min", bVar.f41239d0, 0);
                g("app:layout_constraintWidth_max", bVar.f41235b0, 0);
                d("android:layout_constrainedWidth", bVar.f41259n0, false);
                j("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                j("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                k("app:layout_constraintHorizontal_chainStyle", bVar.X);
                k("app:layout_constraintVertical_chainStyle", bVar.Y);
                h("app:barrierDirection", bVar.f41247h0, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                m("app:layout_constraintTag", bVar.f41257m0, null);
                int[] iArr = bVar.f41253k0;
                if (iArr != null) {
                    n("'ReferenceIds'", iArr);
                }
                this.f41348a.write(" />\n");
            }
            this.f41348a.write("</ConstraintSet>\n");
        }

        void j(String str, float f10, float f11) throws IOException {
            if (f10 == f11) {
                return;
            }
            this.f41348a.write("\n       " + str);
            this.f41348a.write("=\"" + f10 + "\"");
        }

        void k(String str, int i10) throws IOException {
            if (i10 == 0 || i10 == -1) {
                return;
            }
            this.f41348a.write("\n       " + str + "=\"" + i10 + "\"\n");
        }

        void l(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.f41348a.write(str);
            this.f41348a.write(":");
            this.f41348a.write(", ".concat(str2));
            this.f41348a.write("\n");
        }

        void m(String str, String str2, String str3) throws IOException {
            if (str2 == null || str2.equals(str3)) {
                return;
            }
            this.f41348a.write("\n       " + str);
            this.f41348a.write("=\"" + str2 + "\"");
        }

        void n(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.f41348a.write("\n       " + str);
            this.f41348a.write(":");
            int i10 = 0;
            while (i10 < iArr.length) {
                Writer writer = this.f41348a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "[" : ", ");
                sb2.append(a(iArr[i10]));
                writer.write(sb2.toString());
                i10++;
            }
            this.f41348a.write("],\n");
        }

        void o(String str, int i10) throws IOException {
            if (i10 == -1) {
                return;
            }
            this.f41348a.write("\n       " + str);
            this.f41348a.write("=\"" + a(i10) + "\"");
        }
    }

    static {
        X.append(h.c.R0, 25);
        X.append(h.c.S0, 26);
        X.append(h.c.U0, 29);
        X.append(h.c.V0, 30);
        X.append(h.c.f41602b1, 36);
        X.append(h.c.f41587a1, 35);
        X.append(h.c.f41946y0, 4);
        X.append(h.c.f41932x0, 3);
        X.append(h.c.f41872t0, 1);
        X.append(h.c.f41902v0, 91);
        X.append(h.c.f41887u0, 92);
        X.append(h.c.f41738k1, 6);
        X.append(h.c.f41753l1, 7);
        X.append(h.c.F0, 17);
        X.append(h.c.G0, 18);
        X.append(h.c.H0, 19);
        X.append(h.c.f41812p0, 99);
        X.append(h.c.f41781n, 27);
        X.append(h.c.W0, 32);
        X.append(h.c.X0, 33);
        X.append(h.c.E0, 10);
        X.append(h.c.D0, 9);
        X.append(h.c.f41813p1, 13);
        X.append(h.c.f41858s1, 16);
        X.append(h.c.f41828q1, 14);
        X.append(h.c.f41783n1, 11);
        X.append(h.c.f41843r1, 15);
        X.append(h.c.f41798o1, 12);
        X.append(h.c.f41648e1, 40);
        X.append(h.c.P0, 39);
        X.append(h.c.O0, 41);
        X.append(h.c.f41632d1, 42);
        X.append(h.c.N0, 20);
        X.append(h.c.f41617c1, 37);
        X.append(h.c.C0, 5);
        X.append(h.c.Q0, 87);
        X.append(h.c.Z0, 87);
        X.append(h.c.T0, 87);
        X.append(h.c.f41917w0, 87);
        X.append(h.c.f41857s0, 87);
        X.append(h.c.f41856s, 24);
        X.append(h.c.f41886u, 28);
        X.append(h.c.K, 31);
        X.append(h.c.L, 8);
        X.append(h.c.f41871t, 34);
        X.append(h.c.f41901v, 2);
        X.append(h.c.f41826q, 23);
        X.append(h.c.f41841r, 21);
        X.append(h.c.f41663f1, 95);
        X.append(h.c.I0, 96);
        X.append(h.c.f41811p, 22);
        X.append(h.c.A, 43);
        X.append(h.c.N, 44);
        X.append(h.c.I, 45);
        X.append(h.c.J, 46);
        X.append(h.c.H, 60);
        X.append(h.c.F, 47);
        X.append(h.c.G, 48);
        X.append(h.c.B, 49);
        X.append(h.c.C, 50);
        X.append(h.c.D, 51);
        X.append(h.c.E, 52);
        X.append(h.c.M, 53);
        X.append(h.c.f41678g1, 54);
        X.append(h.c.J0, 55);
        X.append(h.c.f41693h1, 56);
        X.append(h.c.K0, 57);
        X.append(h.c.f41708i1, 58);
        X.append(h.c.L0, 59);
        X.append(h.c.f41960z0, 61);
        X.append(h.c.B0, 62);
        X.append(h.c.A0, 63);
        X.append(h.c.P, 64);
        X.append(h.c.E1, 65);
        X.append(h.c.W, 66);
        X.append(h.c.F1, 67);
        X.append(h.c.f41918w1, 79);
        X.append(h.c.f41796o, 38);
        X.append(h.c.f41903v1, 68);
        X.append(h.c.f41723j1, 69);
        X.append(h.c.M0, 70);
        X.append(h.c.f41888u1, 97);
        X.append(h.c.T, 71);
        X.append(h.c.R, 72);
        X.append(h.c.S, 73);
        X.append(h.c.U, 74);
        X.append(h.c.Q, 75);
        X.append(h.c.f41933x1, f41155w1);
        X.append(h.c.Y0, f41158x1);
        X.append(h.c.G1, 78);
        X.append(h.c.f41842r0, 80);
        X.append(h.c.f41827q0, 81);
        X.append(h.c.f41961z1, 82);
        X.append(h.c.D1, 83);
        X.append(h.c.C1, 84);
        X.append(h.c.B1, 85);
        X.append(h.c.A1, 86);
        Y.append(h.c.J5, 6);
        Y.append(h.c.J5, 7);
        Y.append(h.c.f41620c4, 27);
        Y.append(h.c.N5, 13);
        Y.append(h.c.Q5, 16);
        Y.append(h.c.O5, 14);
        Y.append(h.c.L5, 11);
        Y.append(h.c.P5, 15);
        Y.append(h.c.M5, 12);
        Y.append(h.c.C5, 40);
        Y.append(h.c.f41907v5, 39);
        Y.append(h.c.f41892u5, 41);
        Y.append(h.c.B5, 42);
        Y.append(h.c.f41877t5, 20);
        Y.append(h.c.A5, 37);
        Y.append(h.c.f41742k5, 5);
        Y.append(h.c.f41922w5, 87);
        Y.append(h.c.f41965z5, 87);
        Y.append(h.c.f41937x5, 87);
        Y.append(h.c.f41697h5, 87);
        Y.append(h.c.f41682g5, 87);
        Y.append(h.c.f41696h4, 24);
        Y.append(h.c.f41726j4, 28);
        Y.append(h.c.f41964z4, 31);
        Y.append(h.c.A4, 8);
        Y.append(h.c.f41711i4, 34);
        Y.append(h.c.f41741k4, 2);
        Y.append(h.c.f41666f4, 23);
        Y.append(h.c.f41681g4, 21);
        Y.append(h.c.D5, 95);
        Y.append(h.c.f41802o5, 96);
        Y.append(h.c.f41651e4, 22);
        Y.append(h.c.f41816p4, 43);
        Y.append(h.c.C4, 44);
        Y.append(h.c.f41936x4, 45);
        Y.append(h.c.f41950y4, 46);
        Y.append(h.c.f41921w4, 60);
        Y.append(h.c.f41891u4, 47);
        Y.append(h.c.f41906v4, 48);
        Y.append(h.c.f41831q4, 49);
        Y.append(h.c.f41846r4, 50);
        Y.append(h.c.f41861s4, 51);
        Y.append(h.c.f41876t4, 52);
        Y.append(h.c.B4, 53);
        Y.append(h.c.E5, 54);
        Y.append(h.c.f41817p5, 55);
        Y.append(h.c.F5, 56);
        Y.append(h.c.f41832q5, 57);
        Y.append(h.c.G5, 58);
        Y.append(h.c.f41847r5, 59);
        Y.append(h.c.f41727j5, 62);
        Y.append(h.c.f41712i5, 63);
        Y.append(h.c.E4, 64);
        Y.append(h.c.f41637d6, 65);
        Y.append(h.c.K4, 66);
        Y.append(h.c.f41653e6, 67);
        Y.append(h.c.U5, 79);
        Y.append(h.c.f41635d4, 38);
        Y.append(h.c.V5, 98);
        Y.append(h.c.T5, 68);
        Y.append(h.c.H5, 69);
        Y.append(h.c.f41862s5, 70);
        Y.append(h.c.I4, 71);
        Y.append(h.c.G4, 72);
        Y.append(h.c.H4, 73);
        Y.append(h.c.J4, 74);
        Y.append(h.c.F4, 75);
        Y.append(h.c.W5, f41155w1);
        Y.append(h.c.f41951y5, f41158x1);
        Y.append(h.c.f41668f6, 78);
        Y.append(h.c.f41667f5, 80);
        Y.append(h.c.f41652e5, 81);
        Y.append(h.c.Y5, 82);
        Y.append(h.c.f41622c6, 83);
        Y.append(h.c.f41607b6, 84);
        Y.append(h.c.f41592a6, 85);
        Y.append(h.c.Z5, 86);
        Y.append(h.c.S5, 97);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int A0(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void D0(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            E0(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (!(obj instanceof ConstraintLayout.LayoutParams)) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = i13;
                    layoutParams.f40924a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = i13;
                    layoutParams.f40926b0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f41238d = i13;
                    bVar.f41259n0 = z10;
                    return;
                } else {
                    bVar.f41240e = i13;
                    bVar.f41261o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C0324a) {
                a.C0324a c0324a = (a.C0324a) obj;
                if (i11 == 0) {
                    c0324a.b(23, i13);
                    c0324a.d(80, z10);
                    return;
                } else {
                    c0324a.b(21, i13);
                    c0324a.d(81, z10);
                    return;
                }
            }
            return;
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (!(obj instanceof ConstraintLayout.LayoutParams)) {
        }
    }

    static void E0(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    F0(layoutParams, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0324a) {
                        ((a.C0324a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.M = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i10 == 0) {
                            bVar.f41238d = 0;
                            bVar.W = f10;
                            return;
                        } else {
                            bVar.f41240e = 0;
                            bVar.V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C0324a) {
                        a.C0324a c0324a = (a.C0324a) obj;
                        if (i10 == 0) {
                            c0324a.b(23, 0);
                            c0324a.a(39, f10);
                            return;
                        } else {
                            c0324a.b(21, 0);
                            c0324a.a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.V = fMax;
                            layoutParams3.P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.W = fMax;
                            layoutParams3.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i10 == 0) {
                            bVar2.f41238d = 0;
                            bVar2.f41243f0 = fMax;
                            bVar2.Z = 2;
                            return;
                        } else {
                            bVar2.f41240e = 0;
                            bVar2.f41245g0 = fMax;
                            bVar2.f41233a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C0324a) {
                        a.C0324a c0324a2 = (a.C0324a) obj;
                        if (i10 == 0) {
                            c0324a2.b(23, 0);
                            c0324a2.b(54, 2);
                        } else {
                            c0324a2.b(21, 0);
                            c0324a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    static void F0(ConstraintLayout.LayoutParams layoutParams, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.I = str;
        layoutParams.J = fAbs;
        layoutParams.K = i10;
    }

    private void J0(a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            K0(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != h.c.f41796o && h.c.K != index && h.c.L != index) {
                aVar.f41176d.f41287a = true;
                aVar.f41177e.f41234b = true;
                aVar.f41175c.f41301a = true;
                aVar.f41178f.f41318a = true;
            }
            switch (X.get(index)) {
                case 1:
                    b bVar = aVar.f41177e;
                    bVar.f41266r = A0(typedArray, index, bVar.f41266r);
                    break;
                case 2:
                    b bVar2 = aVar.f41177e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = aVar.f41177e;
                    bVar3.f41264q = A0(typedArray, index, bVar3.f41264q);
                    break;
                case 4:
                    b bVar4 = aVar.f41177e;
                    bVar4.f41262p = A0(typedArray, index, bVar4.f41262p);
                    break;
                case 5:
                    aVar.f41177e.A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f41177e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = aVar.f41177e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = aVar.f41177e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = aVar.f41177e;
                    bVar8.f41272x = A0(typedArray, index, bVar8.f41272x);
                    break;
                case 10:
                    b bVar9 = aVar.f41177e;
                    bVar9.f41271w = A0(typedArray, index, bVar9.f41271w);
                    break;
                case 11:
                    b bVar10 = aVar.f41177e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = aVar.f41177e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = aVar.f41177e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = aVar.f41177e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = aVar.f41177e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = aVar.f41177e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = aVar.f41177e;
                    bVar16.f41242f = typedArray.getDimensionPixelOffset(index, bVar16.f41242f);
                    break;
                case 18:
                    b bVar17 = aVar.f41177e;
                    bVar17.f41244g = typedArray.getDimensionPixelOffset(index, bVar17.f41244g);
                    break;
                case 19:
                    b bVar18 = aVar.f41177e;
                    bVar18.f41246h = typedArray.getFloat(index, bVar18.f41246h);
                    break;
                case 20:
                    b bVar19 = aVar.f41177e;
                    bVar19.f41273y = typedArray.getFloat(index, bVar19.f41273y);
                    break;
                case 21:
                    b bVar20 = aVar.f41177e;
                    bVar20.f41240e = typedArray.getLayoutDimension(index, bVar20.f41240e);
                    break;
                case 22:
                    d dVar = aVar.f41175c;
                    dVar.f41302b = typedArray.getInt(index, dVar.f41302b);
                    d dVar2 = aVar.f41175c;
                    dVar2.f41302b = V[dVar2.f41302b];
                    break;
                case 23:
                    b bVar21 = aVar.f41177e;
                    bVar21.f41238d = typedArray.getLayoutDimension(index, bVar21.f41238d);
                    break;
                case 24:
                    b bVar22 = aVar.f41177e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = aVar.f41177e;
                    bVar23.f41250j = A0(typedArray, index, bVar23.f41250j);
                    break;
                case 26:
                    b bVar24 = aVar.f41177e;
                    bVar24.f41252k = A0(typedArray, index, bVar24.f41252k);
                    break;
                case 27:
                    b bVar25 = aVar.f41177e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = aVar.f41177e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = aVar.f41177e;
                    bVar27.f41254l = A0(typedArray, index, bVar27.f41254l);
                    break;
                case 30:
                    b bVar28 = aVar.f41177e;
                    bVar28.f41256m = A0(typedArray, index, bVar28.f41256m);
                    break;
                case 31:
                    b bVar29 = aVar.f41177e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = aVar.f41177e;
                    bVar30.f41269u = A0(typedArray, index, bVar30.f41269u);
                    break;
                case 33:
                    b bVar31 = aVar.f41177e;
                    bVar31.f41270v = A0(typedArray, index, bVar31.f41270v);
                    break;
                case 34:
                    b bVar32 = aVar.f41177e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = aVar.f41177e;
                    bVar33.f41260o = A0(typedArray, index, bVar33.f41260o);
                    break;
                case 36:
                    b bVar34 = aVar.f41177e;
                    bVar34.f41258n = A0(typedArray, index, bVar34.f41258n);
                    break;
                case 37:
                    b bVar35 = aVar.f41177e;
                    bVar35.f41274z = typedArray.getFloat(index, bVar35.f41274z);
                    break;
                case 38:
                    aVar.f41173a = typedArray.getResourceId(index, aVar.f41173a);
                    break;
                case 39:
                    b bVar36 = aVar.f41177e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = aVar.f41177e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = aVar.f41177e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = aVar.f41177e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    break;
                case 43:
                    d dVar3 = aVar.f41175c;
                    dVar3.f41304d = typedArray.getFloat(index, dVar3.f41304d);
                    break;
                case 44:
                    C0325e c0325e = aVar.f41178f;
                    c0325e.f41330m = true;
                    c0325e.f41331n = typedArray.getDimension(index, c0325e.f41331n);
                    break;
                case 45:
                    C0325e c0325e2 = aVar.f41178f;
                    c0325e2.f41320c = typedArray.getFloat(index, c0325e2.f41320c);
                    break;
                case 46:
                    C0325e c0325e3 = aVar.f41178f;
                    c0325e3.f41321d = typedArray.getFloat(index, c0325e3.f41321d);
                    break;
                case 47:
                    C0325e c0325e4 = aVar.f41178f;
                    c0325e4.f41322e = typedArray.getFloat(index, c0325e4.f41322e);
                    break;
                case 48:
                    C0325e c0325e5 = aVar.f41178f;
                    c0325e5.f41323f = typedArray.getFloat(index, c0325e5.f41323f);
                    break;
                case 49:
                    C0325e c0325e6 = aVar.f41178f;
                    c0325e6.f41324g = typedArray.getDimension(index, c0325e6.f41324g);
                    break;
                case 50:
                    C0325e c0325e7 = aVar.f41178f;
                    c0325e7.f41325h = typedArray.getDimension(index, c0325e7.f41325h);
                    break;
                case 51:
                    C0325e c0325e8 = aVar.f41178f;
                    c0325e8.f41327j = typedArray.getDimension(index, c0325e8.f41327j);
                    break;
                case 52:
                    C0325e c0325e9 = aVar.f41178f;
                    c0325e9.f41328k = typedArray.getDimension(index, c0325e9.f41328k);
                    break;
                case 53:
                    C0325e c0325e10 = aVar.f41178f;
                    c0325e10.f41329l = typedArray.getDimension(index, c0325e10.f41329l);
                    break;
                case 54:
                    b bVar40 = aVar.f41177e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = aVar.f41177e;
                    bVar41.f41233a0 = typedArray.getInt(index, bVar41.f41233a0);
                    break;
                case 56:
                    b bVar42 = aVar.f41177e;
                    bVar42.f41235b0 = typedArray.getDimensionPixelSize(index, bVar42.f41235b0);
                    break;
                case 57:
                    b bVar43 = aVar.f41177e;
                    bVar43.f41237c0 = typedArray.getDimensionPixelSize(index, bVar43.f41237c0);
                    break;
                case 58:
                    b bVar44 = aVar.f41177e;
                    bVar44.f41239d0 = typedArray.getDimensionPixelSize(index, bVar44.f41239d0);
                    break;
                case 59:
                    b bVar45 = aVar.f41177e;
                    bVar45.f41241e0 = typedArray.getDimensionPixelSize(index, bVar45.f41241e0);
                    break;
                case 60:
                    C0325e c0325e11 = aVar.f41178f;
                    c0325e11.f41319b = typedArray.getFloat(index, c0325e11.f41319b);
                    break;
                case 61:
                    b bVar46 = aVar.f41177e;
                    bVar46.B = A0(typedArray, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = aVar.f41177e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = aVar.f41177e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = aVar.f41176d;
                    cVar.f41288b = A0(typedArray, index, cVar.f41288b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f41176d.f41290d = typedArray.getString(index);
                    } else {
                        aVar.f41176d.f41290d = androidx.constraintlayout.core.motion.utils.d.f39140o[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f41176d.f41292f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f41176d;
                    cVar2.f41295i = typedArray.getFloat(index, cVar2.f41295i);
                    break;
                case 68:
                    d dVar4 = aVar.f41175c;
                    dVar4.f41305e = typedArray.getFloat(index, dVar4.f41305e);
                    break;
                case 69:
                    aVar.f41177e.f41243f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f41177e.f41245g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    b bVar49 = aVar.f41177e;
                    bVar49.f41247h0 = typedArray.getInt(index, bVar49.f41247h0);
                    break;
                case 73:
                    b bVar50 = aVar.f41177e;
                    bVar50.f41249i0 = typedArray.getDimensionPixelSize(index, bVar50.f41249i0);
                    break;
                case 74:
                    aVar.f41177e.f41255l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f41177e;
                    bVar51.f41263p0 = typedArray.getBoolean(index, bVar51.f41263p0);
                    break;
                case f41155w1 /* 76 */:
                    c cVar3 = aVar.f41176d;
                    cVar3.f41291e = typedArray.getInt(index, cVar3.f41291e);
                    break;
                case f41158x1 /* 77 */:
                    aVar.f41177e.f41257m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f41175c;
                    dVar5.f41303c = typedArray.getInt(index, dVar5.f41303c);
                    break;
                case 79:
                    c cVar4 = aVar.f41176d;
                    cVar4.f41293g = typedArray.getFloat(index, cVar4.f41293g);
                    break;
                case 80:
                    b bVar52 = aVar.f41177e;
                    bVar52.f41259n0 = typedArray.getBoolean(index, bVar52.f41259n0);
                    break;
                case 81:
                    b bVar53 = aVar.f41177e;
                    bVar53.f41261o0 = typedArray.getBoolean(index, bVar53.f41261o0);
                    break;
                case 82:
                    c cVar5 = aVar.f41176d;
                    cVar5.f41289c = typedArray.getInteger(index, cVar5.f41289c);
                    break;
                case 83:
                    C0325e c0325e12 = aVar.f41178f;
                    c0325e12.f41326i = A0(typedArray, index, c0325e12.f41326i);
                    break;
                case 84:
                    c cVar6 = aVar.f41176d;
                    cVar6.f41297k = typedArray.getInteger(index, cVar6.f41297k);
                    break;
                case 85:
                    c cVar7 = aVar.f41176d;
                    cVar7.f41296j = typedArray.getFloat(index, cVar7.f41296j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f41176d.f41300n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f41176d;
                        if (cVar8.f41300n != -1) {
                            cVar8.f41299m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f41176d.f41298l = typedArray.getString(index);
                        if (aVar.f41176d.f41298l.indexOf("/") > 0) {
                            aVar.f41176d.f41300n = typedArray.getResourceId(index, -1);
                            aVar.f41176d.f41299m = -2;
                        } else {
                            aVar.f41176d.f41299m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f41176d;
                        cVar9.f41299m = typedArray.getInteger(index, cVar9.f41300n);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    X.get(index);
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Integer.toHexString(index);
                    X.get(index);
                    break;
                case 91:
                    b bVar54 = aVar.f41177e;
                    bVar54.f41267s = A0(typedArray, index, bVar54.f41267s);
                    break;
                case 92:
                    b bVar55 = aVar.f41177e;
                    bVar55.f41268t = A0(typedArray, index, bVar55.f41268t);
                    break;
                case 93:
                    b bVar56 = aVar.f41177e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = aVar.f41177e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    D0(aVar.f41177e, typedArray, index, 0);
                    break;
                case 96:
                    D0(aVar.f41177e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f41177e;
                    bVar58.f41265q0 = typedArray.getInt(index, bVar58.f41265q0);
                    break;
            }
        }
        b bVar59 = aVar.f41177e;
        if (bVar59.f41255l0 != null) {
            bVar59.f41253k0 = null;
        }
    }

    private static void K0(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C0324a c0324a = new a.C0324a();
        aVar.f41180h = c0324a;
        aVar.f41176d.f41287a = false;
        aVar.f41177e.f41234b = false;
        aVar.f41175c.f41301a = false;
        aVar.f41178f.f41318a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (Y.get(index)) {
                case 2:
                    c0324a.b(2, typedArray.getDimensionPixelSize(index, aVar.f41177e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Integer.toHexString(index);
                    X.get(index);
                    break;
                case 5:
                    c0324a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    c0324a.b(6, typedArray.getDimensionPixelOffset(index, aVar.f41177e.E));
                    break;
                case 7:
                    c0324a.b(7, typedArray.getDimensionPixelOffset(index, aVar.f41177e.F));
                    break;
                case 8:
                    c0324a.b(8, typedArray.getDimensionPixelSize(index, aVar.f41177e.L));
                    break;
                case 11:
                    c0324a.b(11, typedArray.getDimensionPixelSize(index, aVar.f41177e.R));
                    break;
                case 12:
                    c0324a.b(12, typedArray.getDimensionPixelSize(index, aVar.f41177e.S));
                    break;
                case 13:
                    c0324a.b(13, typedArray.getDimensionPixelSize(index, aVar.f41177e.O));
                    break;
                case 14:
                    c0324a.b(14, typedArray.getDimensionPixelSize(index, aVar.f41177e.Q));
                    break;
                case 15:
                    c0324a.b(15, typedArray.getDimensionPixelSize(index, aVar.f41177e.T));
                    break;
                case 16:
                    c0324a.b(16, typedArray.getDimensionPixelSize(index, aVar.f41177e.P));
                    break;
                case 17:
                    c0324a.b(17, typedArray.getDimensionPixelOffset(index, aVar.f41177e.f41242f));
                    break;
                case 18:
                    c0324a.b(18, typedArray.getDimensionPixelOffset(index, aVar.f41177e.f41244g));
                    break;
                case 19:
                    c0324a.a(19, typedArray.getFloat(index, aVar.f41177e.f41246h));
                    break;
                case 20:
                    c0324a.a(20, typedArray.getFloat(index, aVar.f41177e.f41273y));
                    break;
                case 21:
                    c0324a.b(21, typedArray.getLayoutDimension(index, aVar.f41177e.f41240e));
                    break;
                case 22:
                    c0324a.b(22, V[typedArray.getInt(index, aVar.f41175c.f41302b)]);
                    break;
                case 23:
                    c0324a.b(23, typedArray.getLayoutDimension(index, aVar.f41177e.f41238d));
                    break;
                case 24:
                    c0324a.b(24, typedArray.getDimensionPixelSize(index, aVar.f41177e.H));
                    break;
                case 27:
                    c0324a.b(27, typedArray.getInt(index, aVar.f41177e.G));
                    break;
                case 28:
                    c0324a.b(28, typedArray.getDimensionPixelSize(index, aVar.f41177e.I));
                    break;
                case 31:
                    c0324a.b(31, typedArray.getDimensionPixelSize(index, aVar.f41177e.M));
                    break;
                case 34:
                    c0324a.b(34, typedArray.getDimensionPixelSize(index, aVar.f41177e.J));
                    break;
                case 37:
                    c0324a.a(37, typedArray.getFloat(index, aVar.f41177e.f41274z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f41173a);
                    aVar.f41173a = resourceId;
                    c0324a.b(38, resourceId);
                    break;
                case 39:
                    c0324a.a(39, typedArray.getFloat(index, aVar.f41177e.W));
                    break;
                case 40:
                    c0324a.a(40, typedArray.getFloat(index, aVar.f41177e.V));
                    break;
                case 41:
                    c0324a.b(41, typedArray.getInt(index, aVar.f41177e.X));
                    break;
                case 42:
                    c0324a.b(42, typedArray.getInt(index, aVar.f41177e.Y));
                    break;
                case 43:
                    c0324a.a(43, typedArray.getFloat(index, aVar.f41175c.f41304d));
                    break;
                case 44:
                    c0324a.d(44, true);
                    c0324a.a(44, typedArray.getDimension(index, aVar.f41178f.f41331n));
                    break;
                case 45:
                    c0324a.a(45, typedArray.getFloat(index, aVar.f41178f.f41320c));
                    break;
                case 46:
                    c0324a.a(46, typedArray.getFloat(index, aVar.f41178f.f41321d));
                    break;
                case 47:
                    c0324a.a(47, typedArray.getFloat(index, aVar.f41178f.f41322e));
                    break;
                case 48:
                    c0324a.a(48, typedArray.getFloat(index, aVar.f41178f.f41323f));
                    break;
                case 49:
                    c0324a.a(49, typedArray.getDimension(index, aVar.f41178f.f41324g));
                    break;
                case 50:
                    c0324a.a(50, typedArray.getDimension(index, aVar.f41178f.f41325h));
                    break;
                case 51:
                    c0324a.a(51, typedArray.getDimension(index, aVar.f41178f.f41327j));
                    break;
                case 52:
                    c0324a.a(52, typedArray.getDimension(index, aVar.f41178f.f41328k));
                    break;
                case 53:
                    c0324a.a(53, typedArray.getDimension(index, aVar.f41178f.f41329l));
                    break;
                case 54:
                    c0324a.b(54, typedArray.getInt(index, aVar.f41177e.Z));
                    break;
                case 55:
                    c0324a.b(55, typedArray.getInt(index, aVar.f41177e.f41233a0));
                    break;
                case 56:
                    c0324a.b(56, typedArray.getDimensionPixelSize(index, aVar.f41177e.f41235b0));
                    break;
                case 57:
                    c0324a.b(57, typedArray.getDimensionPixelSize(index, aVar.f41177e.f41237c0));
                    break;
                case 58:
                    c0324a.b(58, typedArray.getDimensionPixelSize(index, aVar.f41177e.f41239d0));
                    break;
                case 59:
                    c0324a.b(59, typedArray.getDimensionPixelSize(index, aVar.f41177e.f41241e0));
                    break;
                case 60:
                    c0324a.a(60, typedArray.getFloat(index, aVar.f41178f.f41319b));
                    break;
                case 62:
                    c0324a.b(62, typedArray.getDimensionPixelSize(index, aVar.f41177e.C));
                    break;
                case 63:
                    c0324a.a(63, typedArray.getFloat(index, aVar.f41177e.D));
                    break;
                case 64:
                    c0324a.b(64, A0(typedArray, index, aVar.f41176d.f41288b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c0324a.c(65, typedArray.getString(index));
                    } else {
                        c0324a.c(65, androidx.constraintlayout.core.motion.utils.d.f39140o[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0324a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c0324a.a(67, typedArray.getFloat(index, aVar.f41176d.f41295i));
                    break;
                case 68:
                    c0324a.a(68, typedArray.getFloat(index, aVar.f41175c.f41305e));
                    break;
                case 69:
                    c0324a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0324a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    break;
                case 72:
                    c0324a.b(72, typedArray.getInt(index, aVar.f41177e.f41247h0));
                    break;
                case 73:
                    c0324a.b(73, typedArray.getDimensionPixelSize(index, aVar.f41177e.f41249i0));
                    break;
                case 74:
                    c0324a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    c0324a.d(75, typedArray.getBoolean(index, aVar.f41177e.f41263p0));
                    break;
                case f41155w1 /* 76 */:
                    c0324a.b(f41155w1, typedArray.getInt(index, aVar.f41176d.f41291e));
                    break;
                case f41158x1 /* 77 */:
                    c0324a.c(f41158x1, typedArray.getString(index));
                    break;
                case 78:
                    c0324a.b(78, typedArray.getInt(index, aVar.f41175c.f41303c));
                    break;
                case 79:
                    c0324a.a(79, typedArray.getFloat(index, aVar.f41176d.f41293g));
                    break;
                case 80:
                    c0324a.d(80, typedArray.getBoolean(index, aVar.f41177e.f41259n0));
                    break;
                case 81:
                    c0324a.d(81, typedArray.getBoolean(index, aVar.f41177e.f41261o0));
                    break;
                case 82:
                    c0324a.b(82, typedArray.getInteger(index, aVar.f41176d.f41289c));
                    break;
                case 83:
                    c0324a.b(83, A0(typedArray, index, aVar.f41178f.f41326i));
                    break;
                case 84:
                    c0324a.b(84, typedArray.getInteger(index, aVar.f41176d.f41297k));
                    break;
                case 85:
                    c0324a.a(85, typedArray.getFloat(index, aVar.f41176d.f41296j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f41176d.f41300n = typedArray.getResourceId(index, -1);
                        c0324a.b(89, aVar.f41176d.f41300n);
                        c cVar = aVar.f41176d;
                        if (cVar.f41300n != -1) {
                            cVar.f41299m = -2;
                            c0324a.b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f41176d.f41298l = typedArray.getString(index);
                        c0324a.c(90, aVar.f41176d.f41298l);
                        if (aVar.f41176d.f41298l.indexOf("/") > 0) {
                            aVar.f41176d.f41300n = typedArray.getResourceId(index, -1);
                            c0324a.b(89, aVar.f41176d.f41300n);
                            aVar.f41176d.f41299m = -2;
                            c0324a.b(88, -2);
                        } else {
                            aVar.f41176d.f41299m = -1;
                            c0324a.b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f41176d;
                        cVar2.f41299m = typedArray.getInteger(index, cVar2.f41300n);
                        c0324a.b(88, aVar.f41176d.f41299m);
                    }
                    break;
                case 87:
                    Integer.toHexString(index);
                    X.get(index);
                    break;
                case 93:
                    c0324a.b(93, typedArray.getDimensionPixelSize(index, aVar.f41177e.N));
                    break;
                case 94:
                    c0324a.b(94, typedArray.getDimensionPixelSize(index, aVar.f41177e.U));
                    break;
                case 95:
                    D0(c0324a, typedArray, index, 0);
                    break;
                case 96:
                    D0(c0324a, typedArray, index, 1);
                    break;
                case 97:
                    c0324a.b(97, typedArray.getInt(index, aVar.f41177e.f41265q0));
                    break;
                case 98:
                    if (MotionLayout.Y3) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f41173a);
                        aVar.f41173a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f41174b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f41174b = typedArray.getString(index);
                    } else {
                        aVar.f41173a = typedArray.getResourceId(index, aVar.f41173a);
                    }
                    break;
                case 99:
                    c0324a.d(99, typedArray.getBoolean(index, aVar.f41177e.f41248i));
                    break;
            }
        }
    }

    private String K1(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    private static String[] L1(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c10 = charArray[i11];
            if (c10 == ',' && !z10) {
                arrayList.add(new String(charArray, i10, i11 - i10));
                i10 = i11 + 1;
            } else if (c10 == '\"') {
                z10 = !z10;
            }
        }
        arrayList.add(new String(charArray, i10, charArray.length - i10));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void U0(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f41177e.f41246h = f10;
            return;
        }
        if (i10 == 20) {
            aVar.f41177e.f41273y = f10;
            return;
        }
        if (i10 == 37) {
            aVar.f41177e.f41274z = f10;
            return;
        }
        if (i10 == 60) {
            aVar.f41178f.f41319b = f10;
            return;
        }
        if (i10 == 63) {
            aVar.f41177e.D = f10;
            return;
        }
        if (i10 == 79) {
            aVar.f41176d.f41293g = f10;
            return;
        }
        if (i10 == 85) {
            aVar.f41176d.f41296j = f10;
            return;
        }
        if (i10 == 39) {
            aVar.f41177e.W = f10;
            return;
        }
        if (i10 == 40) {
            aVar.f41177e.V = f10;
            return;
        }
        switch (i10) {
            case 43:
                aVar.f41175c.f41304d = f10;
                break;
            case 44:
                C0325e c0325e = aVar.f41178f;
                c0325e.f41331n = f10;
                c0325e.f41330m = true;
                break;
            case 45:
                aVar.f41178f.f41320c = f10;
                break;
            case 46:
                aVar.f41178f.f41321d = f10;
                break;
            case 47:
                aVar.f41178f.f41322e = f10;
                break;
            case 48:
                aVar.f41178f.f41323f = f10;
                break;
            case 49:
                aVar.f41178f.f41324g = f10;
                break;
            case 50:
                aVar.f41178f.f41325h = f10;
                break;
            case 51:
                aVar.f41178f.f41327j = f10;
                break;
            case 52:
                aVar.f41178f.f41328k = f10;
                break;
            case 53:
                aVar.f41178f.f41329l = f10;
                break;
            default:
                switch (i10) {
                    case 67:
                        aVar.f41176d.f41295i = f10;
                        break;
                    case 68:
                        aVar.f41175c.f41305e = f10;
                        break;
                    case 69:
                        aVar.f41177e.f41243f0 = f10;
                        break;
                    case 70:
                        aVar.f41177e.f41245g0 = f10;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V0(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f41177e.E = i11;
            return;
        }
        if (i10 == 7) {
            aVar.f41177e.F = i11;
            return;
        }
        if (i10 == 8) {
            aVar.f41177e.L = i11;
            return;
        }
        if (i10 == 27) {
            aVar.f41177e.G = i11;
            return;
        }
        if (i10 == 28) {
            aVar.f41177e.I = i11;
            return;
        }
        if (i10 == 41) {
            aVar.f41177e.X = i11;
            return;
        }
        if (i10 == 42) {
            aVar.f41177e.Y = i11;
            return;
        }
        if (i10 == 61) {
            aVar.f41177e.B = i11;
            return;
        }
        if (i10 == 62) {
            aVar.f41177e.C = i11;
            return;
        }
        if (i10 == 72) {
            aVar.f41177e.f41247h0 = i11;
            return;
        }
        if (i10 == 73) {
            aVar.f41177e.f41249i0 = i11;
            return;
        }
        if (i10 == 88) {
            aVar.f41176d.f41299m = i11;
            return;
        }
        if (i10 == 89) {
            aVar.f41176d.f41300n = i11;
            return;
        }
        switch (i10) {
            case 2:
                aVar.f41177e.K = i11;
                break;
            case 11:
                aVar.f41177e.R = i11;
                break;
            case 12:
                aVar.f41177e.S = i11;
                break;
            case 13:
                aVar.f41177e.O = i11;
                break;
            case 14:
                aVar.f41177e.Q = i11;
                break;
            case 15:
                aVar.f41177e.T = i11;
                break;
            case 16:
                aVar.f41177e.P = i11;
                break;
            case 17:
                aVar.f41177e.f41242f = i11;
                break;
            case 18:
                aVar.f41177e.f41244g = i11;
                break;
            case 31:
                aVar.f41177e.M = i11;
                break;
            case 34:
                aVar.f41177e.J = i11;
                break;
            case 38:
                aVar.f41173a = i11;
                break;
            case 64:
                aVar.f41176d.f41288b = i11;
                break;
            case 66:
                aVar.f41176d.f41292f = i11;
                break;
            case f41155w1 /* 76 */:
                aVar.f41176d.f41291e = i11;
                break;
            case 78:
                aVar.f41175c.f41303c = i11;
                break;
            case 93:
                aVar.f41177e.N = i11;
                break;
            case 94:
                aVar.f41177e.U = i11;
                break;
            case 97:
                aVar.f41177e.f41265q0 = i11;
                break;
            default:
                switch (i10) {
                    case 21:
                        aVar.f41177e.f41240e = i11;
                        break;
                    case 22:
                        aVar.f41175c.f41302b = i11;
                        break;
                    case 23:
                        aVar.f41177e.f41238d = i11;
                        break;
                    case 24:
                        aVar.f41177e.H = i11;
                        break;
                    default:
                        switch (i10) {
                            case 54:
                                aVar.f41177e.Z = i11;
                                break;
                            case 55:
                                aVar.f41177e.f41233a0 = i11;
                                break;
                            case 56:
                                aVar.f41177e.f41235b0 = i11;
                                break;
                            case 57:
                                aVar.f41177e.f41237c0 = i11;
                                break;
                            case 58:
                                aVar.f41177e.f41239d0 = i11;
                                break;
                            case 59:
                                aVar.f41177e.f41241e0 = i11;
                                break;
                            default:
                                switch (i10) {
                                    case 82:
                                        aVar.f41176d.f41289c = i11;
                                        break;
                                    case 83:
                                        aVar.f41178f.f41326i = i11;
                                        break;
                                    case 84:
                                        aVar.f41176d.f41297k = i11;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W0(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.f41177e.A = str;
            return;
        }
        if (i10 == 65) {
            aVar.f41176d.f41290d = str;
            return;
        }
        if (i10 == 74) {
            b bVar = aVar.f41177e;
            bVar.f41255l0 = str;
            bVar.f41253k0 = null;
        } else if (i10 == f41158x1) {
            aVar.f41177e.f41257m0 = str;
        } else {
            if (i10 != 90) {
                return;
            }
            aVar.f41176d.f41298l = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void X0(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f41178f.f41330m = z10;
            return;
        }
        if (i10 == 75) {
            aVar.f41177e.f41263p0 = z10;
        } else if (i10 == 80) {
            aVar.f41177e.f41259n0 = z10;
        } else {
            if (i10 != 81) {
                return;
            }
            aVar.f41177e.f41261o0 = z10;
        }
    }

    private int[] Z(View view, String str) {
        int iIntValue;
        Object objQ;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = h.b.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objQ = ((ConstraintLayout) view.getParent()).q(0, strTrim)) != null && (objQ instanceof Integer)) {
                iIntValue = ((Integer) objQ).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    private void d0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14, int i15, int i16) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            i0(iArr[0]).f41177e.W = fArr[0];
        }
        i0(iArr[0]).f41177e.X = i14;
        L(iArr[0], i15, i10, i11, -1);
        for (int i17 = 1; i17 < iArr.length; i17++) {
            int i18 = i17 - 1;
            L(iArr[i17], i15, iArr[i18], i16, -1);
            L(iArr[i18], i16, iArr[i17], i15, -1);
            if (fArr != null) {
                i0(iArr[i17]).f41177e.W = fArr[i17];
            }
        }
        L(iArr[iArr.length - 1], i16, i12, i13, -1);
    }

    private void h(a.EnumC0322a enumC0322a, String... strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (this.f41170f.containsKey(strArr[i10])) {
                androidx.constraintlayout.widget.a aVar = this.f41170f.get(strArr[i10]);
                if (aVar != null && aVar.j() != enumC0322a) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + aVar.j().name());
                }
            } else {
                String str = strArr[i10];
                this.f41170f.put(str, new androidx.constraintlayout.widget.a(str, enumC0322a));
            }
        }
    }

    private a h0(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? h.c.f41605b4 : h.c.f41766m);
        J0(aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a i0(int i10) {
        if (!this.f41172h.containsKey(Integer.valueOf(i10))) {
            this.f41172h.put(Integer.valueOf(i10), new a());
        }
        return this.f41172h.get(Integer.valueOf(i10));
    }

    static String m0(int i10) {
        for (Field field : e.class.getDeclaredFields()) {
            if (field.getName().contains("_") && field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if (field.getInt(null) == i10) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException unused) {
                    continue;
                }
            }
        }
        return "UNKNOWN";
    }

    static String p0(Context context, int i10, XmlPullParser xmlPullParser) {
        return ".(" + androidx.constraintlayout.motion.widget.c.i(context, i10) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    public static a w(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, h.c.f41605b4);
        K0(aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public void A(int i10, int i11) {
        if (i11 == 0) {
            x(i10, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            x(i10, i11, 7, 0, i11, 6, 0, 0.5f);
        }
    }

    public void A1(int i10, float f10, float f11) {
        C0325e c0325e = i0(i10).f41178f;
        c0325e.f41327j = f10;
        c0325e.f41328k = f11;
    }

    public void B(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 6, i11, i12, i13);
        L(i10, 7, i14, i15, i16);
        a aVar = this.f41172h.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f41177e.f41273y = f10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean B0(String... strArr) {
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            for (String str2 : this.f41168d) {
                if (str2.equals(str)) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    public void B1(int i10, float f10) {
        i0(i10).f41178f.f41327j = f10;
    }

    public void C(int i10, int i11) {
        if (i11 == 0) {
            x(i10, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            x(i10, i11, 4, 0, i11, 3, 0, 0.5f);
        }
    }

    public void C0(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                String str2 = strArrSplit[i10];
            } else {
                aVar.p(strArrSplit2[0], Color.parseColor(strArrSplit2[1]));
            }
        }
    }

    public void C1(int i10, float f10) {
        i0(i10).f41178f.f41328k = f10;
    }

    public void D(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 3, i11, i12, i13);
        L(i10, 4, i14, i15, i16);
        a aVar = this.f41172h.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f41177e.f41274z = f10;
        }
    }

    public void D1(int i10, float f10) {
        i0(i10).f41178f.f41329l = f10;
    }

    public void E(int i10) {
        this.f41172h.remove(Integer.valueOf(i10));
    }

    public void E1(boolean z10) {
        this.f41165a = z10;
    }

    public void F(int i10, int i11) {
        a aVar;
        if (!this.f41172h.containsKey(Integer.valueOf(i10)) || (aVar = this.f41172h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        switch (i11) {
            case 1:
                b bVar = aVar.f41177e;
                bVar.f41252k = -1;
                bVar.f41250j = -1;
                bVar.H = -1;
                bVar.O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.f41177e;
                bVar2.f41256m = -1;
                bVar2.f41254l = -1;
                bVar2.I = -1;
                bVar2.Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.f41177e;
                bVar3.f41260o = -1;
                bVar3.f41258n = -1;
                bVar3.J = 0;
                bVar3.P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.f41177e;
                bVar4.f41262p = -1;
                bVar4.f41264q = -1;
                bVar4.K = 0;
                bVar4.R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.f41177e;
                bVar5.f41266r = -1;
                bVar5.f41267s = -1;
                bVar5.f41268t = -1;
                bVar5.N = 0;
                bVar5.U = Integer.MIN_VALUE;
                return;
            case 6:
                b bVar6 = aVar.f41177e;
                bVar6.f41269u = -1;
                bVar6.f41270v = -1;
                bVar6.M = 0;
                bVar6.T = Integer.MIN_VALUE;
                return;
            case 7:
                b bVar7 = aVar.f41177e;
                bVar7.f41271w = -1;
                bVar7.f41272x = -1;
                bVar7.L = 0;
                bVar7.S = Integer.MIN_VALUE;
                return;
            case 8:
                b bVar8 = aVar.f41177e;
                bVar8.D = -1.0f;
                bVar8.C = -1;
                bVar8.B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void F1(int i10, float f10) {
        i0(i10).f41177e.f41274z = f10;
    }

    public void G(Context context, int i10) {
        H((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void G0(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                String str2 = strArrSplit[i10];
            } else {
                aVar.q(strArrSplit2[0], Float.parseFloat(strArrSplit2[1]));
            }
        }
    }

    public void G1(int i10, int i11) {
        i0(i10).f41177e.Y = i11;
    }

    public void H(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f41172h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f41171g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f41172h.containsKey(Integer.valueOf(id2))) {
                this.f41172h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f41172h.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f41179g = androidx.constraintlayout.widget.a.d(this.f41170f, childAt);
                aVar.k(id2, layoutParams);
                aVar.f41175c.f41302b = childAt.getVisibility();
                aVar.f41175c.f41304d = childAt.getAlpha();
                aVar.f41178f.f41319b = childAt.getRotation();
                aVar.f41178f.f41320c = childAt.getRotationX();
                aVar.f41178f.f41321d = childAt.getRotationY();
                aVar.f41178f.f41322e = childAt.getScaleX();
                aVar.f41178f.f41323f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    C0325e c0325e = aVar.f41178f;
                    c0325e.f41324g = pivotX;
                    c0325e.f41325h = pivotY;
                }
                aVar.f41178f.f41327j = childAt.getTranslationX();
                aVar.f41178f.f41328k = childAt.getTranslationY();
                aVar.f41178f.f41329l = childAt.getTranslationZ();
                C0325e c0325e2 = aVar.f41178f;
                if (c0325e2.f41330m) {
                    c0325e2.f41331n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f41177e.f41263p0 = barrier.S();
                    aVar.f41177e.f41253k0 = barrier.z();
                    aVar.f41177e.f41247h0 = barrier.U();
                    aVar.f41177e.f41249i0 = barrier.T();
                }
            }
        }
    }

    public void H0(a aVar, String str) {
        String[] strArrSplit = str.split(",");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].split("=");
            if (strArrSplit2.length != 2) {
                String str2 = strArrSplit[i10];
            } else {
                aVar.q(strArrSplit2[0], Integer.decode(strArrSplit2[1]).intValue());
            }
        }
    }

    public void H1(int i10, float f10) {
        i0(i10).f41177e.V = f10;
    }

    public void I(e eVar) {
        this.f41172h.clear();
        for (Integer num : eVar.f41172h.keySet()) {
            a aVar = eVar.f41172h.get(num);
            if (aVar != null) {
                this.f41172h.put(num, aVar.clone());
            }
        }
    }

    public void I0(a aVar, String str) {
        String[] strArrL1 = L1(str);
        for (int i10 = 0; i10 < strArrL1.length; i10++) {
            String[] strArrSplit = strArrL1[i10].split("=");
            String str2 = strArrL1[i10];
            aVar.s(strArrSplit[0], strArrSplit[1]);
        }
    }

    public void I1(int i10, int i11) {
        i0(i10).f41175c.f41302b = i11;
    }

    public void J(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f41172h.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraints.getChildAt(i10);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f41171g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f41172h.containsKey(Integer.valueOf(id2))) {
                this.f41172h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f41172h.get(Integer.valueOf(id2));
            if (aVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar.m((ConstraintHelper) childAt, id2, layoutParams);
                }
                aVar.l(id2, layoutParams);
            }
        }
    }

    public void J1(int i10, int i11) {
        i0(i10).f41175c.f41303c = i11;
    }

    public void K(int i10, int i11, int i12, int i13) {
        if (!this.f41172h.containsKey(Integer.valueOf(i10))) {
            this.f41172h.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f41172h.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f41177e;
                    bVar.f41250j = i12;
                    bVar.f41252k = -1;
                    return;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("left to "), K1(i13), " undefined"));
                    }
                    b bVar2 = aVar.f41177e;
                    bVar2.f41252k = i12;
                    bVar2.f41250j = -1;
                    return;
                }
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f41177e;
                    bVar3.f41254l = i12;
                    bVar3.f41256m = -1;
                    return;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar4 = aVar.f41177e;
                    bVar4.f41256m = i12;
                    bVar4.f41254l = -1;
                    return;
                }
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f41177e;
                    bVar5.f41258n = i12;
                    bVar5.f41260o = -1;
                    bVar5.f41266r = -1;
                    bVar5.f41267s = -1;
                    bVar5.f41268t = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                }
                b bVar6 = aVar.f41177e;
                bVar6.f41260o = i12;
                bVar6.f41258n = -1;
                bVar6.f41266r = -1;
                bVar6.f41267s = -1;
                bVar6.f41268t = -1;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f41177e;
                    bVar7.f41264q = i12;
                    bVar7.f41262p = -1;
                    bVar7.f41266r = -1;
                    bVar7.f41267s = -1;
                    bVar7.f41268t = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                }
                b bVar8 = aVar.f41177e;
                bVar8.f41262p = i12;
                bVar8.f41264q = -1;
                bVar8.f41266r = -1;
                bVar8.f41267s = -1;
                bVar8.f41268t = -1;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f41177e;
                    bVar9.f41266r = i12;
                    bVar9.f41264q = -1;
                    bVar9.f41262p = -1;
                    bVar9.f41258n = -1;
                    bVar9.f41260o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f41177e;
                    bVar10.f41267s = i12;
                    bVar10.f41264q = -1;
                    bVar10.f41262p = -1;
                    bVar10.f41258n = -1;
                    bVar10.f41260o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                }
                b bVar11 = aVar.f41177e;
                bVar11.f41268t = i12;
                bVar11.f41264q = -1;
                bVar11.f41262p = -1;
                bVar11.f41258n = -1;
                bVar11.f41260o = -1;
                return;
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f41177e;
                    bVar12.f41270v = i12;
                    bVar12.f41269u = -1;
                    return;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar13 = aVar.f41177e;
                    bVar13.f41269u = i12;
                    bVar13.f41270v = -1;
                    return;
                }
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f41177e;
                    bVar14.f41272x = i12;
                    bVar14.f41271w = -1;
                    return;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar15 = aVar.f41177e;
                    bVar15.f41271w = i12;
                    bVar15.f41272x = -1;
                    return;
                }
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(K1(i11));
                sb2.append(" to ");
                throw new IllegalArgumentException(android.support.v4.media.c.a(sb2, K1(i13), " unknown"));
        }
    }

    public void L(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f41172h.containsKey(Integer.valueOf(i10))) {
            this.f41172h.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f41172h.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f41177e;
                    bVar.f41250j = i12;
                    bVar.f41252k = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("Left to "), K1(i13), " undefined"));
                    }
                    b bVar2 = aVar.f41177e;
                    bVar2.f41252k = i12;
                    bVar2.f41250j = -1;
                }
                aVar.f41177e.H = i14;
                return;
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f41177e;
                    bVar3.f41254l = i12;
                    bVar3.f41256m = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar4 = aVar.f41177e;
                    bVar4.f41256m = i12;
                    bVar4.f41254l = -1;
                }
                aVar.f41177e.I = i14;
                return;
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f41177e;
                    bVar5.f41258n = i12;
                    bVar5.f41260o = -1;
                    bVar5.f41266r = -1;
                    bVar5.f41267s = -1;
                    bVar5.f41268t = -1;
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar6 = aVar.f41177e;
                    bVar6.f41260o = i12;
                    bVar6.f41258n = -1;
                    bVar6.f41266r = -1;
                    bVar6.f41267s = -1;
                    bVar6.f41268t = -1;
                }
                aVar.f41177e.J = i14;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f41177e;
                    bVar7.f41264q = i12;
                    bVar7.f41262p = -1;
                    bVar7.f41266r = -1;
                    bVar7.f41267s = -1;
                    bVar7.f41268t = -1;
                } else {
                    if (i13 != 3) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar8 = aVar.f41177e;
                    bVar8.f41262p = i12;
                    bVar8.f41264q = -1;
                    bVar8.f41266r = -1;
                    bVar8.f41267s = -1;
                    bVar8.f41268t = -1;
                }
                aVar.f41177e.K = i14;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f41177e;
                    bVar9.f41266r = i12;
                    bVar9.f41264q = -1;
                    bVar9.f41262p = -1;
                    bVar9.f41258n = -1;
                    bVar9.f41260o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f41177e;
                    bVar10.f41267s = i12;
                    bVar10.f41264q = -1;
                    bVar10.f41262p = -1;
                    bVar10.f41258n = -1;
                    bVar10.f41260o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                }
                b bVar11 = aVar.f41177e;
                bVar11.f41268t = i12;
                bVar11.f41264q = -1;
                bVar11.f41262p = -1;
                bVar11.f41258n = -1;
                bVar11.f41260o = -1;
                return;
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f41177e;
                    bVar12.f41270v = i12;
                    bVar12.f41269u = -1;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar13 = aVar.f41177e;
                    bVar13.f41269u = i12;
                    bVar13.f41270v = -1;
                }
                aVar.f41177e.M = i14;
                return;
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f41177e;
                    bVar14.f41272x = i12;
                    bVar14.f41271w = -1;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K1(i13), " undefined"));
                    }
                    b bVar15 = aVar.f41177e;
                    bVar15.f41271w = i12;
                    bVar15.f41272x = -1;
                }
                aVar.f41177e.L = i14;
                return;
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(K1(i11));
                sb2.append(" to ");
                throw new IllegalArgumentException(android.support.v4.media.c.a(sb2, K1(i13), " unknown"));
        }
    }

    public void L0(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f41171g && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f41172h.containsKey(Integer.valueOf(id2))) {
                this.f41172h.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f41172h.get(Integer.valueOf(id2));
            if (aVar != null) {
                if (!aVar.f41177e.f41234b) {
                    aVar.k(id2, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f41177e.f41253k0 = ((ConstraintHelper) childAt).z();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f41177e.f41263p0 = barrier.S();
                            aVar.f41177e.f41247h0 = barrier.U();
                            aVar.f41177e.f41249i0 = barrier.T();
                        }
                    }
                    aVar.f41177e.f41234b = true;
                }
                d dVar = aVar.f41175c;
                if (!dVar.f41301a) {
                    dVar.f41302b = childAt.getVisibility();
                    aVar.f41175c.f41304d = childAt.getAlpha();
                    aVar.f41175c.f41301a = true;
                }
                C0325e c0325e = aVar.f41178f;
                if (!c0325e.f41318a) {
                    c0325e.f41318a = true;
                    c0325e.f41319b = childAt.getRotation();
                    aVar.f41178f.f41320c = childAt.getRotationX();
                    aVar.f41178f.f41321d = childAt.getRotationY();
                    aVar.f41178f.f41322e = childAt.getScaleX();
                    aVar.f41178f.f41323f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        C0325e c0325e2 = aVar.f41178f;
                        c0325e2.f41324g = pivotX;
                        c0325e2.f41325h = pivotY;
                    }
                    aVar.f41178f.f41327j = childAt.getTranslationX();
                    aVar.f41178f.f41328k = childAt.getTranslationY();
                    aVar.f41178f.f41329l = childAt.getTranslationZ();
                    C0325e c0325e3 = aVar.f41178f;
                    if (c0325e3.f41330m) {
                        c0325e3.f41331n = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void M(int i10, int i11, int i12, float f10) {
        b bVar = i0(i10).f41177e;
        bVar.B = i11;
        bVar.C = i12;
        bVar.D = f10;
    }

    public void M0(e eVar) {
        for (Integer num : eVar.f41172h.keySet()) {
            num.getClass();
            a aVar = eVar.f41172h.get(num);
            if (!this.f41172h.containsKey(num)) {
                this.f41172h.put(num, new a());
            }
            a aVar2 = this.f41172h.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f41177e;
                if (!bVar.f41234b) {
                    bVar.a(aVar.f41177e);
                }
                d dVar = aVar2.f41175c;
                if (!dVar.f41301a) {
                    dVar.a(aVar.f41175c);
                }
                C0325e c0325e = aVar2.f41178f;
                if (!c0325e.f41318a) {
                    c0325e.a(aVar.f41178f);
                }
                c cVar = aVar2.f41176d;
                if (!cVar.f41287a) {
                    cVar.a(aVar.f41176d);
                }
                for (String str : aVar.f41179g.keySet()) {
                    if (!aVar2.f41179g.containsKey(str)) {
                        aVar2.f41179g.put(str, aVar.f41179g.get(str));
                    }
                }
            }
        }
    }

    public void M1(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((i10 & 1) == 1) {
            new g(writer, constraintLayout, i10).i();
        } else {
            new f(writer, constraintLayout, i10).g();
        }
        writer.write("\n---------------------------------------------\n");
    }

    public void N(int i10, int i11) {
        i0(i10).f41177e.f41233a0 = i11;
    }

    public void N0(String str) {
        this.f41170f.remove(str);
    }

    public void O(int i10, int i11) {
        i0(i10).f41177e.Z = i11;
    }

    public void O0(int i10) {
        a aVar;
        if (!this.f41172h.containsKey(Integer.valueOf(i10)) || (aVar = this.f41172h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        b bVar = aVar.f41177e;
        int i11 = bVar.f41252k;
        int i12 = bVar.f41254l;
        if (i11 != -1 || i12 != -1) {
            if (i11 == -1 || i12 == -1) {
                int i13 = bVar.f41256m;
                if (i13 != -1) {
                    L(i11, 2, i13, 2, 0);
                } else {
                    int i14 = bVar.f41250j;
                    if (i14 != -1) {
                        L(i12, 1, i14, 1, 0);
                    }
                }
            } else {
                L(i11, 2, i12, 1, 0);
                L(i12, 1, i11, 2, 0);
            }
            F(i10, 1);
            F(i10, 2);
            return;
        }
        int i15 = bVar.f41269u;
        int i16 = bVar.f41271w;
        if (i15 != -1 || i16 != -1) {
            if (i15 != -1 && i16 != -1) {
                L(i15, 7, i16, 6, 0);
                L(i16, 6, i11, 7, 0);
            } else if (i16 != -1) {
                int i17 = bVar.f41256m;
                if (i17 != -1) {
                    L(i11, 7, i17, 7, 0);
                } else {
                    int i18 = bVar.f41250j;
                    if (i18 != -1) {
                        L(i16, 6, i18, 6, 0);
                    }
                }
            }
        }
        F(i10, 6);
        F(i10, 7);
    }

    public void P(int i10, int i11) {
        i0(i10).f41177e.f41240e = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void P0(int i10) {
        if (this.f41172h.containsKey(Integer.valueOf(i10))) {
            a aVar = this.f41172h.get(Integer.valueOf(i10));
            if (aVar == null) {
                return;
            }
            b bVar = aVar.f41177e;
            int i11 = bVar.f41260o;
            int i12 = bVar.f41262p;
            if (i11 != -1 || i12 != -1) {
                if (i11 == -1 || i12 == -1) {
                    int i13 = bVar.f41264q;
                    if (i13 != -1) {
                        L(i11, 4, i13, 4, 0);
                    } else {
                        int i14 = bVar.f41258n;
                        if (i14 != -1) {
                            L(i12, 3, i14, 3, 0);
                        }
                    }
                } else {
                    L(i11, 4, i12, 3, 0);
                    L(i12, 3, i11, 4, 0);
                }
            }
        }
        F(i10, 3);
        F(i10, 4);
    }

    public void Q(int i10, int i11) {
        i0(i10).f41177e.f41237c0 = i11;
    }

    public void Q0(int i10, float f10) {
        i0(i10).f41175c.f41304d = f10;
    }

    public void R(int i10, int i11) {
        i0(i10).f41177e.f41235b0 = i11;
    }

    public void R0(int i10, boolean z10) {
        i0(i10).f41178f.f41330m = z10;
    }

    public void S(int i10, int i11) {
        i0(i10).f41177e.f41241e0 = i11;
    }

    public void S0(int i10, int i11) {
        i0(i10).f41177e.f41251j0 = i11;
    }

    public void T(int i10, int i11) {
        i0(i10).f41177e.f41239d0 = i11;
    }

    public void T0(int i10, String str, int i11) {
        i0(i10).p(str, i11);
    }

    public void U(int i10, float f10) {
        i0(i10).f41177e.f41245g0 = f10;
    }

    public void V(int i10, float f10) {
        i0(i10).f41177e.f41243f0 = f10;
    }

    public void W(int i10, int i11) {
        i0(i10).f41177e.f41238d = i11;
    }

    public void X(int i10, boolean z10) {
        i0(i10).f41177e.f41261o0 = z10;
    }

    public void Y(int i10, boolean z10) {
        i0(i10).f41177e.f41259n0 = z10;
    }

    public void Y0(int i10, String str) {
        i0(i10).f41177e.A = str;
    }

    public void Z0(int i10, int i11) {
        i0(i10).f41177e.E = i11;
    }

    public void a0(int i10, int i11) {
        b bVar = i0(i10).f41177e;
        bVar.f41232a = true;
        bVar.G = i11;
    }

    public void a1(int i10, int i11) {
        i0(i10).f41177e.F = i11;
    }

    public void b0(int i10, int i11, int i12, int... iArr) {
        b bVar = i0(i10).f41177e;
        bVar.f41251j0 = 1;
        bVar.f41247h0 = i11;
        bVar.f41249i0 = i12;
        bVar.f41232a = false;
        bVar.f41253k0 = iArr;
    }

    public void b1(int i10, float f10) {
        i0(i10).f41178f.f41331n = f10;
        i0(i10).f41178f.f41330m = true;
    }

    public void c0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        d0(i10, i11, i12, i13, iArr, fArr, i14, 1, 2);
    }

    public void c1(int i10, String str, float f10) {
        i0(i10).q(str, f10);
    }

    public void d1(boolean z10) {
        this.f41171g = z10;
    }

    public void e0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        d0(i10, i11, i12, i13, iArr, fArr, i14, 6, 7);
    }

    public void e1(int i10, int i11, int i12) {
        a aVarI0 = i0(i10);
        switch (i11) {
            case 1:
                aVarI0.f41177e.O = i12;
                return;
            case 2:
                aVarI0.f41177e.Q = i12;
                return;
            case 3:
                aVarI0.f41177e.P = i12;
                return;
            case 4:
                aVarI0.f41177e.R = i12;
                return;
            case 5:
                aVarI0.f41177e.U = i12;
                return;
            case 6:
                aVarI0.f41177e.T = i12;
                return;
            case 7:
                aVarI0.f41177e.S = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void f0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            i0(iArr[0]).f41177e.V = fArr[0];
        }
        i0(iArr[0]).f41177e.Y = i14;
        L(iArr[0], 3, i10, i11, 0);
        for (int i15 = 1; i15 < iArr.length; i15++) {
            int i16 = i15 - 1;
            L(iArr[i15], 3, iArr[i16], 4, 0);
            L(iArr[i16], 4, iArr[i15], 3, 0);
            if (fArr != null) {
                i0(iArr[i15]).f41177e.V = fArr[i15];
            }
        }
        L(iArr[iArr.length - 1], 4, i12, i13, 0);
    }

    public void f1(int i10, int i11) {
        i0(i10).f41177e.f41242f = i11;
        i0(i10).f41177e.f41244g = -1;
        i0(i10).f41177e.f41246h = -1.0f;
    }

    public void g0(s sVar, int... iArr) {
        HashSet hashSet;
        Set<Integer> setKeySet = this.f41172h.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int i10 : iArr) {
                hashSet.add(Integer.valueOf(i10));
            }
        } else {
            hashSet = new HashSet(setKeySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb2 = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            a aVar = this.f41172h.get(num);
            if (aVar != null) {
                sb2.append("<Constraint id=");
                sb2.append(num);
                sb2.append(" \n");
                aVar.f41177e.b(sVar, sb2);
                sb2.append("/>\n");
            }
        }
        System.out.println(sb2.toString());
    }

    public void g1(int i10, int i11) {
        i0(i10).f41177e.f41244g = i11;
        i0(i10).f41177e.f41242f = -1;
        i0(i10).f41177e.f41246h = -1.0f;
    }

    public void h1(int i10, float f10) {
        i0(i10).f41177e.f41246h = f10;
        i0(i10).f41177e.f41244g = -1;
        i0(i10).f41177e.f41242f = -1;
    }

    public void i(String... strArr) {
        h(a.EnumC0322a.COLOR_TYPE, strArr);
    }

    public void i1(int i10, float f10) {
        i0(i10).f41177e.f41273y = f10;
    }

    public void j(String... strArr) {
        h(a.EnumC0322a.FLOAT_TYPE, strArr);
    }

    public boolean j0(int i10) {
        return i0(i10).f41178f.f41330m;
    }

    public void j1(int i10, int i11) {
        i0(i10).f41177e.X = i11;
    }

    public void k(String... strArr) {
        h(a.EnumC0322a.INT_TYPE, strArr);
    }

    public a k0(int i10) {
        if (this.f41172h.containsKey(Integer.valueOf(i10))) {
            return this.f41172h.get(Integer.valueOf(i10));
        }
        return null;
    }

    public void k1(int i10, float f10) {
        i0(i10).f41177e.W = f10;
    }

    public void l(String... strArr) {
        h(a.EnumC0322a.STRING_TYPE, strArr);
    }

    public HashMap<String, androidx.constraintlayout.widget.a> l0() {
        return this.f41170f;
    }

    public void l1(int i10, String str, int i11) {
        i0(i10).r(str, i11);
    }

    public void m(int i10, int i11, int i12) {
        L(i10, 1, i11, i11 == 0 ? 1 : 2, 0);
        L(i10, 2, i12, i12 == 0 ? 2 : 1, 0);
        if (i11 != 0) {
            L(i11, 2, i10, 1, 0);
        }
        if (i12 != 0) {
            L(i12, 1, i10, 2, 0);
        }
    }

    public void m1(int i10, int i11) {
        if (i11 < 0 || i11 > 3) {
            return;
        }
        i0(i10).f41177e.f41265q0 = i11;
    }

    public void n(int i10, int i11, int i12) {
        L(i10, 6, i11, i11 == 0 ? 6 : 7, 0);
        L(i10, 7, i12, i12 == 0 ? 7 : 6, 0);
        if (i11 != 0) {
            L(i11, 7, i10, 6, 0);
        }
        if (i12 != 0) {
            L(i12, 6, i10, 7, 0);
        }
    }

    public int n0(int i10) {
        return i0(i10).f41177e.f41240e;
    }

    public void n1(int i10, int i11, int i12) {
        a aVarI0 = i0(i10);
        switch (i11) {
            case 1:
                aVarI0.f41177e.H = i12;
                return;
            case 2:
                aVarI0.f41177e.I = i12;
                return;
            case 3:
                aVarI0.f41177e.J = i12;
                return;
            case 4:
                aVarI0.f41177e.K = i12;
                return;
            case 5:
                aVarI0.f41177e.N = i12;
                return;
            case 6:
                aVarI0.f41177e.M = i12;
                return;
            case 7:
                aVarI0.f41177e.L = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o(int i10, int i11, int i12) {
        L(i10, 3, i11, i11 == 0 ? 3 : 4, 0);
        L(i10, 4, i12, i12 == 0 ? 4 : 3, 0);
        if (i11 != 0) {
            L(i11, 4, i10, 3, 0);
        }
        if (i12 != 0) {
            L(i12, 3, i10, 4, 0);
        }
    }

    public int[] o0() {
        Integer[] numArr = (Integer[]) this.f41172h.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public void o1(int i10, int... iArr) {
        i0(i10).f41177e.f41253k0 = iArr;
    }

    public void p(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f41172h.containsKey(Integer.valueOf(id2))) {
                androidx.constraintlayout.motion.widget.c.k(childAt);
            } else {
                if (this.f41171g && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f41172h.containsKey(Integer.valueOf(id2)) && (aVar = this.f41172h.get(Integer.valueOf(id2))) != null) {
                    androidx.constraintlayout.widget.a.r(childAt, aVar.f41179g);
                }
            }
        }
    }

    public void p1(int i10, float f10) {
        i0(i10).f41178f.f41319b = f10;
    }

    public void q(e eVar) {
        for (a aVar : eVar.f41172h.values()) {
            if (aVar.f41180h != null) {
                if (aVar.f41174b == null) {
                    aVar.f41180h.e(k0(aVar.f41173a));
                } else {
                    Iterator<Integer> it = this.f41172h.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarK0 = k0(it.next().intValue());
                        String str = aVarK0.f41177e.f41257m0;
                        if (str != null && aVar.f41174b.matches(str)) {
                            aVar.f41180h.e(aVarK0);
                            aVarK0.f41179g.putAll((HashMap) aVar.f41179g.clone());
                        }
                    }
                }
            }
        }
    }

    public a q0(int i10) {
        return i0(i10);
    }

    public void q1(int i10, float f10) {
        i0(i10).f41178f.f41320c = f10;
    }

    public void r(ConstraintLayout constraintLayout) {
        t(constraintLayout, true);
        constraintLayout.P(null);
        constraintLayout.requestLayout();
    }

    public int[] r0(int i10) {
        int[] iArr = i0(i10).f41177e.f41253k0;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public void r1(int i10, float f10) {
        i0(i10).f41178f.f41321d = f10;
    }

    public void s(ConstraintHelper constraintHelper, androidx.constraintlayout.core.widgets.e eVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        a aVar;
        int id2 = constraintHelper.getId();
        if (this.f41172h.containsKey(Integer.valueOf(id2)) && (aVar = this.f41172h.get(Integer.valueOf(id2))) != null && (eVar instanceof androidx.constraintlayout.core.widgets.j)) {
            constraintHelper.E(aVar, (androidx.constraintlayout.core.widgets.j) eVar, layoutParams, sparseArray);
        }
    }

    public String[] s0() {
        String[] strArr = this.f41168d;
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public void s1(int i10, float f10) {
        i0(i10).f41178f.f41322e = f10;
    }

    void t(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f41172h.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f41172h.containsKey(Integer.valueOf(id2))) {
                androidx.constraintlayout.motion.widget.c.k(childAt);
            } else {
                if (this.f41171g && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && this.f41172h.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = this.f41172h.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f41177e.f41251j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.Y(aVar.f41177e.f41247h0);
                            barrier.X(aVar.f41177e.f41249i0);
                            barrier.V(aVar.f41177e.f41263p0);
                            b bVar = aVar.f41177e;
                            int[] iArr = bVar.f41253k0;
                            if (iArr != null) {
                                barrier.J(iArr);
                            } else {
                                String str = bVar.f41255l0;
                                if (str != null) {
                                    bVar.f41253k0 = Z(barrier, str);
                                    barrier.J(aVar.f41177e.f41253k0);
                                }
                            }
                        }
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        layoutParams.e();
                        aVar.i(layoutParams);
                        if (z10) {
                            androidx.constraintlayout.widget.a.r(childAt, aVar.f41179g);
                        }
                        childAt.setLayoutParams(layoutParams);
                        d dVar = aVar.f41175c;
                        if (dVar.f41303c == 0) {
                            childAt.setVisibility(dVar.f41302b);
                        }
                        childAt.setAlpha(aVar.f41175c.f41304d);
                        childAt.setRotation(aVar.f41178f.f41319b);
                        childAt.setRotationX(aVar.f41178f.f41320c);
                        childAt.setRotationY(aVar.f41178f.f41321d);
                        childAt.setScaleX(aVar.f41178f.f41322e);
                        childAt.setScaleY(aVar.f41178f.f41323f);
                        C0325e c0325e = aVar.f41178f;
                        if (c0325e.f41326i != -1) {
                            if (((View) childAt.getParent()).findViewById(aVar.f41178f.f41326i) != null) {
                                float bottom = (r4.getBottom() + r4.getTop()) / 2.0f;
                                float right = (r4.getRight() + r4.getLeft()) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - childAt.getLeft());
                                    childAt.setPivotY(bottom - childAt.getTop());
                                }
                            }
                        } else {
                            if (!Float.isNaN(c0325e.f41324g)) {
                                childAt.setPivotX(aVar.f41178f.f41324g);
                            }
                            if (!Float.isNaN(aVar.f41178f.f41325h)) {
                                childAt.setPivotY(aVar.f41178f.f41325h);
                            }
                        }
                        childAt.setTranslationX(aVar.f41178f.f41327j);
                        childAt.setTranslationY(aVar.f41178f.f41328k);
                        childAt.setTranslationZ(aVar.f41178f.f41329l);
                        C0325e c0325e2 = aVar.f41178f;
                        if (c0325e2.f41330m) {
                            childAt.setElevation(c0325e2.f41331n);
                        }
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f41172h.get(num);
            if (aVar2 != null) {
                if (aVar2.f41177e.f41251j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar2 = aVar2.f41177e;
                    int[] iArr2 = bVar2.f41253k0;
                    if (iArr2 != null) {
                        barrier2.J(iArr2);
                    } else {
                        String str2 = bVar2.f41255l0;
                        if (str2 != null) {
                            bVar2.f41253k0 = Z(barrier2, str2);
                            barrier2.J(aVar2.f41177e.f41253k0);
                        }
                    }
                    barrier2.Y(aVar2.f41177e.f41247h0);
                    barrier2.X(aVar2.f41177e.f41249i0);
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.Q();
                    aVar2.i(layoutParamsGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
                }
                if (aVar2.f41177e.f41232a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.i(layoutParamsGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).u(constraintLayout);
            }
        }
    }

    public int t0(int i10) {
        return i0(i10).f41175c.f41302b;
    }

    public void t1(int i10, float f10) {
        i0(i10).f41178f.f41323f = f10;
    }

    public void u(int i10, ConstraintLayout.LayoutParams layoutParams) {
        a aVar;
        if (!this.f41172h.containsKey(Integer.valueOf(i10)) || (aVar = this.f41172h.get(Integer.valueOf(i10))) == null) {
            return;
        }
        aVar.i(layoutParams);
    }

    public int u0(int i10) {
        return i0(i10).f41175c.f41303c;
    }

    public void u1(String str) {
        this.f41168d = str.split(",");
        int i10 = 0;
        while (true) {
            String[] strArr = this.f41168d;
            if (i10 >= strArr.length) {
                return;
            }
            strArr[i10] = strArr[i10].trim();
            i10++;
        }
    }

    public void v(ConstraintLayout constraintLayout) {
        t(constraintLayout, false);
        constraintLayout.P(null);
    }

    public int v0(int i10) {
        return i0(i10).f41177e.f41238d;
    }

    public void v1(String... strArr) {
        this.f41168d = strArr;
        int i10 = 0;
        while (true) {
            String[] strArr2 = this.f41168d;
            if (i10 >= strArr2.length) {
                return;
            }
            strArr2[i10] = strArr2[i10].trim();
            i10++;
        }
    }

    public boolean w0() {
        return this.f41171g;
    }

    public void w1(int i10, String str, String str2) {
        i0(i10).s(str, str2);
    }

    public void x(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        if (i13 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i16 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i12 == 1 || i12 == 2) {
            L(i10, 1, i11, i12, i13);
            L(i10, 2, i14, i15, i16);
            a aVar = this.f41172h.get(Integer.valueOf(i10));
            if (aVar != null) {
                aVar.f41177e.f41273y = f10;
                return;
            }
            return;
        }
        if (i12 == 6 || i12 == 7) {
            L(i10, 6, i11, i12, i13);
            L(i10, 7, i14, i15, i16);
            a aVar2 = this.f41172h.get(Integer.valueOf(i10));
            if (aVar2 != null) {
                aVar2.f41177e.f41273y = f10;
                return;
            }
            return;
        }
        L(i10, 3, i11, i12, i13);
        L(i10, 4, i14, i15, i16);
        a aVar3 = this.f41172h.get(Integer.valueOf(i10));
        if (aVar3 != null) {
            aVar3.f41177e.f41274z = f10;
        }
    }

    public boolean x0() {
        return this.f41165a;
    }

    public void x1(int i10, float f10, float f11) {
        C0325e c0325e = i0(i10).f41178f;
        c0325e.f41325h = f11;
        c0325e.f41324g = f10;
    }

    public void y(int i10, int i11) {
        if (i11 == 0) {
            x(i10, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            x(i10, i11, 2, 0, i11, 1, 0, 0.5f);
        }
    }

    public void y0(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarH0 = h0(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarH0.f41177e.f41232a = true;
                    }
                    this.f41172h.put(Integer.valueOf(aVarH0.f41173a), aVarH0);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public void y1(int i10, float f10) {
        i0(i10).f41178f.f41324g = f10;
    }

    public void z(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 1, i11, i12, i13);
        L(i10, 2, i14, i15, i16);
        a aVar = this.f41172h.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f41177e.f41273y = f10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c8, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z0(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarH0 = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    switch (xmlPullParser.getName()) {
                        case "Constraint":
                            aVarH0 = h0(context, Xml.asAttributeSet(xmlPullParser), false);
                            break;
                        case "ConstraintOverride":
                            aVarH0 = h0(context, Xml.asAttributeSet(xmlPullParser), true);
                            break;
                        case "Guideline":
                            aVarH0 = h0(context, Xml.asAttributeSet(xmlPullParser), false);
                            b bVar = aVarH0.f41177e;
                            bVar.f41232a = true;
                            bVar.f41234b = true;
                            break;
                        case "Barrier":
                            aVarH0 = h0(context, Xml.asAttributeSet(xmlPullParser), false);
                            aVarH0.f41177e.f41251j0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarH0 == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarH0.f41175c.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (aVarH0 == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarH0.f41178f.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (aVarH0 == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarH0.f41177e.c(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (aVarH0 == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            aVarH0.f41176d.b(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarH0 == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.a.q(context, xmlPullParser, aVarH0.f41179g);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.f41172h.put(Integer.valueOf(aVarH0.f41173a), aVarH0);
                        aVarH0 = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public void z1(int i10, float f10) {
        i0(i10).f41178f.f41325h = f10;
    }
}