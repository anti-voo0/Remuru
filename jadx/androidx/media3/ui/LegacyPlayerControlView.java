package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.r1;
import androidx.media3.ui.c1;
import androidx.media3.ui.u0;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class LegacyPlayerControlView extends FrameLayout {
    public static final int J2 = 5000;
    public static final int K2 = 0;
    public static final int L2 = 200;
    public static final int M2 = 100;
    private static final int N2 = 1000;
    private final Drawable A;
    private boolean A2;
    private final Drawable B;
    private long B2;
    private final float C;
    private long[] C2;
    private final float D;
    private boolean[] D2;
    private final String E;
    private long[] E2;
    private final String F;
    private boolean[] F2;

    @androidx.annotation.q0
    private m1 G;
    private long G2;

    @androidx.annotation.q0
    private c H;
    private long H2;
    private boolean I;
    private long I2;
    private boolean L;
    private boolean M;
    private boolean Q;
    private int Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f57884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<d> f57885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f57892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f57893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private final TextView f57895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private final TextView f57896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private final c1 f57897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final StringBuilder f57898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Formatter f57899p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f57900p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f57901p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f57902p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o4.b f57903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final o4.d f57904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f57905s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f57906t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Drawable f57907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Drawable f57908v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Drawable f57909w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private boolean f57910w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f57911x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f57912x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f57913y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f57914y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String f57915z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f57916z2;

    private final class b implements m1.g, c1.a, View.OnClickListener {
        private b() {
        }

        @Override // androidx.media3.ui.c1.a
        public void H(c1 c1Var, long j10, boolean z10) {
            LegacyPlayerControlView.this.f57900p0 = false;
            if (z10 || LegacyPlayerControlView.this.G == null) {
                return;
            }
            LegacyPlayerControlView legacyPlayerControlView = LegacyPlayerControlView.this;
            legacyPlayerControlView.N(legacyPlayerControlView.G, j10);
        }

        @Override // androidx.media3.common.m1.g
        public void M(m1 m1Var, m1.f fVar) {
            if (fVar.c(4, 5)) {
                LegacyPlayerControlView.this.h0();
            }
            if (fVar.c(4, 5, 7)) {
                LegacyPlayerControlView.this.i0();
            }
            if (fVar.a(8)) {
                LegacyPlayerControlView.this.j0();
            }
            if (fVar.a(9)) {
                LegacyPlayerControlView.this.k0();
            }
            if (fVar.c(8, 9, 11, 0, 13)) {
                LegacyPlayerControlView.this.g0();
            }
            if (fVar.c(11, 0)) {
                LegacyPlayerControlView.this.l0();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m1 m1Var = LegacyPlayerControlView.this.G;
            if (m1Var == null) {
                return;
            }
            if (LegacyPlayerControlView.this.f57887d == view) {
                m1Var.Q1();
                return;
            }
            if (LegacyPlayerControlView.this.f57886c == view) {
                m1Var.x1();
                return;
            }
            if (LegacyPlayerControlView.this.f57890g == view) {
                if (m1Var.getPlaybackState() != 4) {
                    m1Var.X0();
                    return;
                }
                return;
            }
            if (LegacyPlayerControlView.this.f57891h == view) {
                m1Var.D2();
                return;
            }
            if (LegacyPlayerControlView.this.f57888e == view) {
                r1.b1(m1Var);
                return;
            }
            if (LegacyPlayerControlView.this.f57889f == view) {
                r1.a1(m1Var);
            } else if (LegacyPlayerControlView.this.f57892i == view) {
                m1Var.setRepeatMode(androidx.media3.common.util.t0.a(m1Var.getRepeatMode(), LegacyPlayerControlView.this.f57902p2));
            } else if (LegacyPlayerControlView.this.f57893j == view) {
                m1Var.q0(!m1Var.z2());
            }
        }

        @Override // androidx.media3.ui.c1.a
        public void v(c1 c1Var, long j10) {
            LegacyPlayerControlView.this.f57900p0 = true;
            if (LegacyPlayerControlView.this.f57896m != null) {
                LegacyPlayerControlView.this.f57896m.setText(r1.R0(LegacyPlayerControlView.this.f57898o, LegacyPlayerControlView.this.f57899p, j10));
            }
        }

        @Override // androidx.media3.ui.c1.a
        public void y(c1 c1Var, long j10) {
            if (LegacyPlayerControlView.this.f57896m != null) {
                LegacyPlayerControlView.this.f57896m.setText(r1.R0(LegacyPlayerControlView.this.f57898o, LegacyPlayerControlView.this.f57899p, j10));
            }
        }
    }

    public interface c {
        void a(long j10, long j11);
    }

    public interface d {
        void v(int i10);
    }

    static {
        androidx.media3.common.e1.a("media3.ui");
    }

    public LegacyPlayerControlView(Context context) {
        this(context, null);
    }

    private static int B(TypedArray typedArray, int i10) {
        return typedArray.getInt(u0.m.A, i10);
    }

    private void G() {
        removeCallbacks(this.f57906t);
        if (this.f57901p1 <= 0) {
            this.B2 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i10 = this.f57901p1;
        this.B2 = jUptimeMillis + ((long) i10);
        if (this.I) {
            postDelayed(this.f57906t, i10);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static boolean H(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    private void K() {
        View view;
        View view2;
        boolean zW2 = r1.w2(this.G, this.M);
        if (zW2 && (view2 = this.f57888e) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (zW2 || (view = this.f57889f) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void L() {
        View view;
        View view2;
        boolean zW2 = r1.w2(this.G, this.M);
        if (zW2 && (view2 = this.f57888e) != null) {
            view2.requestFocus();
        } else {
            if (zW2 || (view = this.f57889f) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void M(m1 m1Var, int i10, long j10) {
        m1Var.W1(i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(m1 m1Var, long j10) {
        int iS2;
        o4 o4VarN1 = m1Var.N1();
        if (this.Q && !o4VarN1.z()) {
            int iY = o4VarN1.y();
            iS2 = 0;
            while (true) {
                long jQ2 = r1.Q2(o4VarN1.x(iS2, this.f57904r, 0L).f48532m);
                if (j10 < jQ2) {
                    break;
                }
                if (iS2 == iY - 1) {
                    j10 = jQ2;
                    break;
                } else {
                    j10 -= jQ2;
                    iS2++;
                }
            }
        } else {
            iS2 = m1Var.s2();
        }
        m1Var.W1(iS2, j10);
        i0();
    }

    private void e0() {
        h0();
        g0();
        j0();
        k0();
        l0();
    }

    private void f0(boolean z10, boolean z11, @androidx.annotation.q0 View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        view.setAlpha(z11 ? this.C : this.D);
        view.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        boolean zB0;
        boolean zB02;
        boolean zB03;
        boolean zB04;
        boolean zB05;
        if (I() && this.I) {
            m1 m1Var = this.G;
            if (m1Var != null) {
                zB0 = m1Var.b0(5);
                zB03 = m1Var.b0(7);
                zB04 = m1Var.b0(11);
                zB05 = m1Var.b0(12);
                zB02 = m1Var.b0(9);
            } else {
                zB0 = false;
                zB02 = false;
                zB03 = false;
                zB04 = false;
                zB05 = false;
            }
            f0(this.f57914y2, zB03, this.f57886c);
            f0(this.f57910w2, zB04, this.f57891h);
            f0(this.f57912x2, zB05, this.f57890g);
            f0(this.f57916z2, zB02, this.f57887d);
            c1 c1Var = this.f57897n;
            if (c1Var != null) {
                c1Var.setEnabled(zB0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        boolean z10;
        boolean z11;
        if (I() && this.I) {
            boolean zW2 = r1.w2(this.G, this.M);
            View view = this.f57888e;
            if (view != null) {
                z10 = !zW2 && view.isFocused();
                z11 = !zW2 && this.f57888e.isAccessibilityFocused();
                this.f57888e.setVisibility(zW2 ? 0 : 8);
            } else {
                z10 = false;
                z11 = false;
            }
            View view2 = this.f57889f;
            if (view2 != null) {
                z10 |= zW2 && view2.isFocused();
                z11 |= zW2 && this.f57889f.isAccessibilityFocused();
                this.f57889f.setVisibility(zW2 ? 8 : 0);
            }
            if (z10) {
                L();
            }
            if (z11) {
                K();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        long jH2;
        long jW0;
        if (I() && this.I) {
            m1 m1Var = this.G;
            if (m1Var != null) {
                jH2 = m1Var.h2() + this.G2;
                jW0 = m1Var.W0() + this.G2;
            } else {
                jH2 = 0;
                jW0 = 0;
            }
            boolean z10 = jH2 != this.H2;
            boolean z11 = jW0 != this.I2;
            this.H2 = jH2;
            this.I2 = jW0;
            TextView textView = this.f57896m;
            if (textView != null && !this.f57900p0 && z10) {
                textView.setText(r1.R0(this.f57898o, this.f57899p, jH2));
            }
            c1 c1Var = this.f57897n;
            if (c1Var != null) {
                c1Var.b(jH2);
                this.f57897n.d(jW0);
            }
            c cVar = this.H;
            if (cVar != null && (z10 || z11)) {
                cVar.a(jH2, jW0);
            }
            removeCallbacks(this.f57905s);
            int playbackState = m1Var == null ? 1 : m1Var.getPlaybackState();
            if (m1Var == null || !m1Var.l()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f57905s, 1000L);
                return;
            }
            c1 c1Var2 = this.f57897n;
            long jMin = Math.min(c1Var2 != null ? c1Var2.e() : 1000L, 1000 - (jH2 % 1000));
            float f10 = m1Var.d().f48274a;
            postDelayed(this.f57905s, r1.y(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.Q1, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        ImageView imageView;
        if (I() && this.I && (imageView = this.f57892i) != null) {
            if (this.f57902p2 == 0) {
                f0(false, false, imageView);
                return;
            }
            m1 m1Var = this.G;
            if (m1Var == null) {
                f0(true, false, imageView);
                this.f57892i.setImageDrawable(this.f57907u);
                this.f57892i.setContentDescription(this.f57911x);
                return;
            }
            f0(true, true, imageView);
            int repeatMode = m1Var.getRepeatMode();
            if (repeatMode == 0) {
                this.f57892i.setImageDrawable(this.f57907u);
                this.f57892i.setContentDescription(this.f57911x);
            } else if (repeatMode == 1) {
                this.f57892i.setImageDrawable(this.f57908v);
                this.f57892i.setContentDescription(this.f57913y);
            } else if (repeatMode == 2) {
                this.f57892i.setImageDrawable(this.f57909w);
                this.f57892i.setContentDescription(this.f57915z);
            }
            this.f57892i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        ImageView imageView;
        if (I() && this.I && (imageView = this.f57893j) != null) {
            m1 m1Var = this.G;
            if (!this.A2) {
                f0(false, false, imageView);
                return;
            }
            if (m1Var == null) {
                f0(true, false, imageView);
                this.f57893j.setImageDrawable(this.B);
                this.f57893j.setContentDescription(this.F);
            } else {
                f0(true, true, imageView);
                this.f57893j.setImageDrawable(m1Var.z2() ? this.A : this.B);
                this.f57893j.setContentDescription(m1Var.z2() ? this.E : this.F);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        int i10;
        o4.d dVar;
        long j10;
        m1 m1Var = this.G;
        if (m1Var == null) {
            return;
        }
        boolean z10 = true;
        this.Q = this.L && x(m1Var.N1(), this.f57904r);
        long j11 = 0;
        this.G2 = 0L;
        o4 o4VarN1 = m1Var.N1();
        if (o4VarN1.z()) {
            i10 = 0;
        } else {
            int iS2 = m1Var.s2();
            boolean z11 = this.Q;
            int i11 = z11 ? 0 : iS2;
            int iY = z11 ? o4VarN1.y() - 1 : iS2;
            i10 = 0;
            long j12 = 0;
            while (true) {
                if (i11 > iY) {
                    break;
                }
                if (i11 == iS2) {
                    this.G2 = r1.Q2(j12);
                }
                o4VarN1.w(i11, this.f57904r);
                o4.d dVar2 = this.f57904r;
                if (dVar2.f48532m == -9223372036854775807L) {
                    com.google.common.base.j0.g0(this.Q ^ z10);
                    break;
                }
                int i12 = dVar2.f48533n;
                while (true) {
                    dVar = this.f57904r;
                    if (i12 <= dVar.f48534o) {
                        o4VarN1.n(i12, this.f57903q, false);
                        androidx.media3.common.b bVar = this.f57903q.f48505g;
                        int i13 = bVar.f47795e;
                        int i14 = bVar.f47792b;
                        while (i13 < i14) {
                            long jH = this.f57903q.h(i13);
                            if (jH == Long.MIN_VALUE) {
                                j10 = j11;
                                long j13 = this.f57903q.f48502d;
                                if (j13 == -9223372036854775807L) {
                                    i13++;
                                    j11 = j10;
                                } else {
                                    jH = j13;
                                }
                            } else {
                                j10 = j11;
                            }
                            long j14 = jH + this.f57903q.f48503e;
                            if (j14 >= j10) {
                                long[] jArr = this.C2;
                                if (i10 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.C2 = Arrays.copyOf(jArr, length);
                                    this.D2 = Arrays.copyOf(this.D2, length);
                                }
                                this.C2[i10] = r1.Q2(j12 + j14);
                                this.D2[i10] = this.f57903q.t(i13);
                                i10++;
                            }
                            i13++;
                            j11 = j10;
                        }
                        i12++;
                    }
                }
                j12 += dVar.f48532m;
                i11++;
                j11 = j11;
                z10 = true;
            }
            j11 = j12;
        }
        long jQ2 = r1.Q2(j11);
        TextView textView = this.f57895l;
        if (textView != null) {
            textView.setText(r1.R0(this.f57898o, this.f57899p, jQ2));
        }
        c1 c1Var = this.f57897n;
        if (c1Var != null) {
            c1Var.h(jQ2);
            int length2 = this.E2.length;
            int i15 = i10 + length2;
            long[] jArr2 = this.C2;
            if (i15 > jArr2.length) {
                this.C2 = Arrays.copyOf(jArr2, i15);
                this.D2 = Arrays.copyOf(this.D2, i15);
            }
            System.arraycopy(this.E2, 0, this.C2, i10, length2);
            System.arraycopy(this.F2, 0, this.D2, i10, length2);
            this.f57897n.f(this.C2, this.D2, i15);
        }
        i0();
    }

    private static boolean x(o4 o4Var, o4.d dVar) {
        if (o4Var.y() > 100) {
            return false;
        }
        int iY = o4Var.y();
        for (int i10 = 0; i10 < iY; i10++) {
            if (o4Var.x(i10, dVar, 0L).f48532m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public int A() {
        return this.f57902p2;
    }

    public boolean C() {
        return this.A2;
    }

    public int D() {
        return this.f57901p1;
    }

    public boolean E() {
        View view = this.f57894k;
        return view != null && view.getVisibility() == 0;
    }

    public void F() {
        if (I()) {
            setVisibility(8);
            Iterator<d> it = this.f57885b.iterator();
            while (it.hasNext()) {
                it.next().v(getVisibility());
            }
            removeCallbacks(this.f57905s);
            removeCallbacks(this.f57906t);
            this.B2 = -9223372036854775807L;
        }
    }

    public boolean I() {
        return getVisibility() == 0;
    }

    public void J(d dVar) {
        this.f57885b.remove(dVar);
    }

    public void O(@androidx.annotation.q0 long[] jArr, @androidx.annotation.q0 boolean[] zArr) {
        if (jArr == null) {
            this.E2 = new long[0];
            this.F2 = new boolean[0];
        } else {
            zArr.getClass();
            com.google.common.base.j0.d(jArr.length == zArr.length);
            this.E2 = jArr;
            this.F2 = zArr;
        }
        l0();
    }

    public void P(@androidx.annotation.q0 m1 m1Var) {
        com.google.common.base.j0.g0(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.j0.d(m1Var == null || m1Var.O1() == Looper.getMainLooper());
        m1 m1Var2 = this.G;
        if (m1Var2 == m1Var) {
            return;
        }
        if (m1Var2 != null) {
            m1Var2.H1(this.f57884a);
        }
        this.G = m1Var;
        if (m1Var != null) {
            m1Var.L1(this.f57884a);
        }
        e0();
    }

    public void Q(@androidx.annotation.q0 c cVar) {
        this.H = cVar;
    }

    public void R(int i10) {
        this.f57902p2 = i10;
        m1 m1Var = this.G;
        if (m1Var != null) {
            int repeatMode = m1Var.getRepeatMode();
            if (i10 == 0 && repeatMode != 0) {
                this.G.setRepeatMode(0);
            } else if (i10 == 1 && repeatMode == 2) {
                this.G.setRepeatMode(1);
            } else if (i10 == 2 && repeatMode == 1) {
                this.G.setRepeatMode(2);
            }
        }
        j0();
    }

    public void S(boolean z10) {
        this.f57912x2 = z10;
        g0();
    }

    @Deprecated
    public void T(boolean z10) {
        this.L = z10;
        l0();
    }

    public void U(boolean z10) {
        this.f57916z2 = z10;
        g0();
    }

    public void V(boolean z10) {
        this.M = z10;
        h0();
    }

    public void W(boolean z10) {
        this.f57914y2 = z10;
        g0();
    }

    public void X(boolean z10) {
        this.f57910w2 = z10;
        g0();
    }

    public void Y(boolean z10) {
        this.A2 = z10;
        k0();
    }

    public void Z(int i10) {
        this.f57901p1 = i10;
        if (I()) {
            G();
        }
    }

    public void a0(boolean z10) {
        View view = this.f57894k;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    public void b0(int i10) {
        this.Q1 = r1.x(i10, 16, 1000);
    }

    public void c0(@androidx.annotation.q0 View.OnClickListener onClickListener) {
        View view = this.f57894k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            f0(E(), onClickListener != null, this.f57894k);
        }
    }

    public void d0() {
        if (!I()) {
            setVisibility(0);
            Iterator<d> it = this.f57885b.iterator();
            while (it.hasNext()) {
                it.next().v(getVisibility());
            }
            e0();
            L();
            K();
        }
        G();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return y(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f57906t);
        } else if (motionEvent.getAction() == 1) {
            G();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I = true;
        long j10 = this.B2;
        if (j10 != -9223372036854775807L) {
            long jUptimeMillis = j10 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                F();
            } else {
                postDelayed(this.f57906t, jUptimeMillis);
            }
        } else if (I()) {
            G();
        }
        e0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I = false;
        removeCallbacks(this.f57905s);
        removeCallbacks(this.f57906t);
    }

    public void w(d dVar) {
        dVar.getClass();
        this.f57885b.add(dVar);
    }

    public boolean y(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        m1 m1Var = this.G;
        if (m1Var == null || !H(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (m1Var.getPlaybackState() == 4) {
                return true;
            }
            m1Var.X0();
            return true;
        }
        if (keyCode == 89) {
            m1Var.D2();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            r1.d1(m1Var, this.M);
            return true;
        }
        if (keyCode == 87) {
            m1Var.Q1();
            return true;
        }
        if (keyCode == 88) {
            m1Var.x1();
            return true;
        }
        if (keyCode == 126) {
            r1.b1(m1Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        r1.a1(m1Var);
        return true;
    }

    @androidx.annotation.q0
    public m1 z() {
        return this.G;
    }

    public LegacyPlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LegacyPlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public LegacyPlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, @androidx.annotation.q0 AttributeSet attributeSet2) {
        Context context2;
        super(context, attributeSet, i10);
        int resourceId = u0.i.f58409a;
        this.M = true;
        this.f57901p1 = 5000;
        this.f57902p2 = 0;
        this.Q1 = 200;
        this.B2 = -9223372036854775807L;
        this.f57910w2 = true;
        this.f57912x2 = true;
        this.f57914y2 = true;
        this.f57916z2 = true;
        this.A2 = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, u0.m.f58524r, i10, 0);
            try {
                this.f57901p1 = typedArrayObtainStyledAttributes.getInt(u0.m.L, this.f57901p1);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58542x, resourceId);
                this.f57902p2 = typedArrayObtainStyledAttributes.getInt(u0.m.A, this.f57902p2);
                this.f57910w2 = typedArrayObtainStyledAttributes.getBoolean(u0.m.J, this.f57910w2);
                this.f57912x2 = typedArrayObtainStyledAttributes.getBoolean(u0.m.G, this.f57912x2);
                this.f57914y2 = typedArrayObtainStyledAttributes.getBoolean(u0.m.I, this.f57914y2);
                this.f57916z2 = typedArrayObtainStyledAttributes.getBoolean(u0.m.H, this.f57916z2);
                this.A2 = typedArrayObtainStyledAttributes.getBoolean(u0.m.K, this.A2);
                b0(typedArrayObtainStyledAttributes.getInt(u0.m.M, this.Q1));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f57885b = new CopyOnWriteArrayList<>();
        this.f57903q = new o4.b();
        this.f57904r = new o4.d();
        StringBuilder sb2 = new StringBuilder();
        this.f57898o = sb2;
        this.f57899p = new Formatter(sb2, Locale.getDefault());
        this.C2 = new long[0];
        this.D2 = new boolean[0];
        this.E2 = new long[0];
        this.F2 = new boolean[0];
        b bVar = new b();
        this.f57884a = bVar;
        this.f57905s = new Runnable() { // from class: androidx.media3.ui.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f58223a.i0();
            }
        };
        this.f57906t = new Runnable() { // from class: androidx.media3.ui.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f58225a.F();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        c1 c1Var = (c1) findViewById(u0.g.M);
        View viewFindViewById = findViewById(u0.g.N);
        if (c1Var != null) {
            this.f57897n = c1Var;
            context2 = context;
        } else if (viewFindViewById != null) {
            context2 = context;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, 0);
            defaultTimeBar.setId(u0.g.M);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.f57897n = defaultTimeBar;
        } else {
            context2 = context;
            this.f57897n = null;
        }
        this.f57895l = (TextView) findViewById(u0.g.f58395p);
        this.f57896m = (TextView) findViewById(u0.g.K);
        c1 c1Var2 = this.f57897n;
        if (c1Var2 != null) {
            c1Var2.g(bVar);
        }
        View viewFindViewById2 = findViewById(u0.g.H);
        this.f57888e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(bVar);
        }
        View viewFindViewById3 = findViewById(u0.g.G);
        this.f57889f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(bVar);
        }
        View viewFindViewById4 = findViewById(u0.g.L);
        this.f57886c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(bVar);
        }
        View viewFindViewById5 = findViewById(u0.g.C);
        this.f57887d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(bVar);
        }
        View viewFindViewById6 = findViewById(u0.g.P);
        this.f57891h = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(bVar);
        }
        View viewFindViewById7 = findViewById(u0.g.f58400t);
        this.f57890g = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(u0.g.O);
        this.f57892i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(u0.g.T);
        this.f57893j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        View viewFindViewById8 = findViewById(u0.g.f58370c0);
        this.f57894k = viewFindViewById8;
        a0(false);
        f0(false, false, viewFindViewById8);
        Resources resources = context2.getResources();
        this.C = resources.getInteger(u0.h.f58408b) / 100.0f;
        this.D = resources.getInteger(u0.h.f58407a) / 100.0f;
        this.f57907u = resources.getDrawable(u0.e.Q, context2.getTheme());
        this.f57908v = resources.getDrawable(u0.e.R, context2.getTheme());
        this.f57909w = resources.getDrawable(u0.e.P, context2.getTheme());
        this.A = resources.getDrawable(u0.e.U, context2.getTheme());
        this.B = resources.getDrawable(u0.e.T, context2.getTheme());
        this.f57911x = resources.getString(u0.k.f58436p);
        this.f57913y = resources.getString(u0.k.f58437q);
        this.f57915z = resources.getString(u0.k.f58435o);
        this.E = resources.getString(u0.k.f58443w);
        this.F = resources.getString(u0.k.f58442v);
        this.H2 = -9223372036854775807L;
        this.I2 = -9223372036854775807L;
    }
}