package androidx.media3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.c5;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.r4;
import androidx.media3.common.t4;
import androidx.media3.common.util.r1;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerControlView;
import androidx.media3.ui.c1;
import androidx.media3.ui.u0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.k6;
import com.google.common.util.concurrent.t1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class PlayerControlView extends FrameLayout {

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final int f57918m3 = 5000;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final int f57919n3 = 0;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final int f57920o3 = 200;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final int f57921p3 = 100;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final String f57922q3 = "PlayerControlView";

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final int f57923r3 = 1000;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final float[] f57924s3;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final int f57925t3 = 0;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final int f57926u3 = 1;

    @androidx.annotation.q0
    private final ImageView A;
    private final Drawable A2;

    @androidx.annotation.q0
    private final ImageView B;
    private final Drawable B2;

    @androidx.annotation.q0
    private final ImageView C;
    private final String C2;

    @androidx.annotation.q0
    private final ImageView D;
    private final String D2;

    @androidx.annotation.q0
    private final ImageView E;
    private final String E2;

    @androidx.annotation.q0
    private final ImageView F;
    private final Drawable F2;

    @androidx.annotation.q0
    private final View G;
    private final Drawable G2;

    @androidx.annotation.q0
    private final View H;
    private final float H2;

    @androidx.annotation.q0
    private final View I;
    private final float I2;
    private final String J2;
    private final String K2;

    @androidx.annotation.q0
    private final TextView L;
    private final Drawable L2;

    @androidx.annotation.q0
    private final TextView M;
    private final Drawable M2;
    private final String N2;
    private final String O2;
    private final Drawable P2;

    @androidx.annotation.q0
    private final c1 Q;
    private final o4.b Q1;
    private final Drawable Q2;
    private final String R2;
    private final String S2;

    @androidx.annotation.q0
    private m1 T2;

    @androidx.annotation.q0
    private f U2;

    @androidx.annotation.q0
    private d V2;
    private boolean W2;
    private boolean X2;
    private boolean Y2;
    private boolean Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f57927a;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private boolean f57928a3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f57929b;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private boolean f57930b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f57931c;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private int f57932c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f57933d;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private boolean f57934d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final Class<?> f57935e;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private int f57936e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final Method f57937f;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private int f57938f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final Method f57939g;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private long[] f57940g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final Class<?> f57941h;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private boolean[] f57942h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final Method f57943i;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private long[] f57944i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private final Method f57945j;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private boolean[] f57946j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArrayList<m> f57947k;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private long f57948k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RecyclerView f57949l;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private boolean f57950l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final h f57951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f57952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final j f57953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f57954p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final StringBuilder f57955p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final Formatter f57956p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final o4.d f57957p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d1 f57958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final PopupWindow f57959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f57960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f57961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f57962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f57963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57964w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private final Runnable f57965w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f57966x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final Drawable f57967x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private final TextView f57968y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final Drawable f57969y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private final TextView f57970z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private final Drawable f57971z2;

    class a implements com.google.common.util.concurrent.e1<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f57972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f57973b;

        a(View view, ViewGroup viewGroup) {
            this.f57972a = view;
            this.f57973b = viewGroup;
        }

        @Override // com.google.common.util.concurrent.e1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(View view) {
            ViewGroup.LayoutParams layoutParams = this.f57972a.getLayoutParams();
            if (layoutParams == null) {
                throw new IllegalStateException("The media route button placeholder missing layout params.");
            }
            view.setId(u0.g.f58406z);
            view.setLayoutParams(layoutParams);
            int iIndexOfChild = this.f57973b.indexOfChild(this.f57972a);
            this.f57973b.removeView(this.f57972a);
            this.f57973b.addView(view, iIndexOfChild);
            view.setVisibility(0);
            PlayerControlView.this.f57927a.W(view, true);
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable th) {
            this.f57972a.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends l {
        private b() {
            super();
        }

        public static /* synthetic */ void h(b bVar, View view) {
            if (PlayerControlView.this.T2 == null || !PlayerControlView.this.T2.b0(29)) {
                return;
            }
            t4 t4VarK0 = PlayerControlView.this.T2.k0();
            m1 m1Var = PlayerControlView.this.T2;
            r1.o(m1Var);
            m1Var.O0(t4VarK0.M().N(1).E0(1, false).K());
            PlayerControlView.this.f57951m.d(1, PlayerControlView.this.getResources().getString(u0.k.I));
            PlayerControlView.this.f57959r.dismiss();
        }

        private boolean i(t4 t4Var) {
            for (int i10 = 0; i10 < this.f57995a.size(); i10++) {
                if (t4Var.H.containsKey(this.f57995a.get(i10).f57992a.d())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void c(List<k> list) {
            this.f57995a = list;
            m1 m1Var = PlayerControlView.this.T2;
            m1Var.getClass();
            t4 t4VarK0 = m1Var.k0();
            if (list.isEmpty()) {
                PlayerControlView.this.f57951m.d(1, PlayerControlView.this.getResources().getString(u0.k.J));
                return;
            }
            if (!i(t4VarK0)) {
                PlayerControlView.this.f57951m.d(1, PlayerControlView.this.getResources().getString(u0.k.I));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = list.get(i10);
                if (kVar.a()) {
                    PlayerControlView.this.f57951m.d(1, kVar.f57994c);
                    return;
                }
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void e(i iVar) {
            iVar.f57989a.setText(u0.k.I);
            m1 m1Var = PlayerControlView.this.T2;
            m1Var.getClass();
            iVar.f57990b.setVisibility(i(m1Var.k0()) ? 4 : 0);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.b.h(this.f58232a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void g(String str) {
            PlayerControlView.this.f57951m.d(1, str);
        }

        /* synthetic */ b(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    private final class c implements m1.g, c1.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.c1.a
        public void H(c1 c1Var, long j10, boolean z10) {
            PlayerControlView.this.f57930b3 = false;
            if (PlayerControlView.this.T2 != null) {
                if (!z10) {
                    PlayerControlView playerControlView = PlayerControlView.this;
                    playerControlView.B0(playerControlView.T2, j10);
                }
                PlayerControlView playerControlView2 = PlayerControlView.this;
                if (playerControlView2.q0(playerControlView2.T2)) {
                    try {
                        Method method = PlayerControlView.this.f57937f;
                        method.getClass();
                        method.invoke(PlayerControlView.this.T2, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        throw new RuntimeException(e10);
                    }
                } else {
                    PlayerControlView playerControlView3 = PlayerControlView.this;
                    if (playerControlView3.p0(playerControlView3.T2)) {
                        try {
                            Method method2 = PlayerControlView.this.f57943i;
                            method2.getClass();
                            method2.invoke(PlayerControlView.this.T2, Boolean.FALSE);
                        } catch (IllegalAccessException | InvocationTargetException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                }
            }
            PlayerControlView.this.f57927a.U();
        }

        @Override // androidx.media3.common.m1.g
        public void M(m1 m1Var, m1.f fVar) {
            if (fVar.c(4, 5, 13)) {
                PlayerControlView.this.f1();
            }
            if (fVar.c(4, 5, 7, 13)) {
                PlayerControlView.this.h1();
            }
            if (fVar.c(8, 13)) {
                PlayerControlView.this.i1();
            }
            if (fVar.c(9, 13)) {
                PlayerControlView.this.m1();
            }
            if (fVar.c(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.e1();
            }
            if (fVar.c(11, 0, 13)) {
                PlayerControlView.this.n1();
            }
            if (fVar.c(12, 13)) {
                PlayerControlView.this.g1();
            }
            if (fVar.c(2, 13)) {
                PlayerControlView.this.o1();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m1 m1Var = PlayerControlView.this.T2;
            if (m1Var == null) {
                return;
            }
            PlayerControlView.this.f57927a.U();
            if (PlayerControlView.this.f57962u == view) {
                if (m1Var.b0(9)) {
                    m1Var.Q1();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f57961t == view) {
                if (m1Var.b0(7)) {
                    m1Var.x1();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f57964w == view) {
                if (m1Var.getPlaybackState() == 4 || !m1Var.b0(12)) {
                    return;
                }
                m1Var.X0();
                return;
            }
            if (PlayerControlView.this.f57966x == view) {
                if (m1Var.b0(11)) {
                    m1Var.D2();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f57963v == view) {
                r1.d1(m1Var, PlayerControlView.this.Z2);
                return;
            }
            if (PlayerControlView.this.A == view) {
                if (m1Var.b0(15)) {
                    m1Var.setRepeatMode(androidx.media3.common.util.t0.a(m1Var.getRepeatMode(), PlayerControlView.this.f57938f3));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.B == view) {
                if (m1Var.b0(14)) {
                    m1Var.q0(!m1Var.z2());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.G == view) {
                PlayerControlView.this.f57927a.T();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.b0(playerControlView.f57951m, PlayerControlView.this.G);
                return;
            }
            if (PlayerControlView.this.H == view) {
                PlayerControlView.this.f57927a.T();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.b0(playerControlView2.f57952n, PlayerControlView.this.H);
            } else if (PlayerControlView.this.I == view) {
                PlayerControlView.this.f57927a.T();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.b0(playerControlView3.f57954p, PlayerControlView.this.I);
            } else if (PlayerControlView.this.D == view) {
                PlayerControlView.this.f57927a.T();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.b0(playerControlView4.f57953o, PlayerControlView.this.D);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.f57950l3) {
                PlayerControlView.this.f57927a.U();
            }
        }

        @Override // androidx.media3.ui.c1.a
        public void v(c1 c1Var, long j10) {
            PlayerControlView.this.f57930b3 = true;
            if (PlayerControlView.this.M != null) {
                PlayerControlView.this.M.setText(r1.R0(PlayerControlView.this.f57955p0, PlayerControlView.this.f57956p1, j10));
            }
            PlayerControlView.this.f57927a.T();
            if (PlayerControlView.this.T2 != null && PlayerControlView.this.f57934d3) {
                PlayerControlView playerControlView = PlayerControlView.this;
                if (playerControlView.q0(playerControlView.T2)) {
                    try {
                        Method method = PlayerControlView.this.f57937f;
                        method.getClass();
                        method.invoke(PlayerControlView.this.T2, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        throw new RuntimeException(e10);
                    }
                } else {
                    PlayerControlView playerControlView2 = PlayerControlView.this;
                    if (playerControlView2.p0(playerControlView2.T2)) {
                        try {
                            Method method2 = PlayerControlView.this.f57943i;
                            method2.getClass();
                            method2.invoke(PlayerControlView.this.T2, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e11) {
                            throw new RuntimeException(e11);
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder("Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=");
                        m1 m1Var = PlayerControlView.this.T2;
                        m1Var.getClass();
                        sb2.append(m1Var.getClass());
                        androidx.media3.common.util.c0.n("PlayerControlView", sb2.toString());
                    }
                }
            }
            PlayerControlView playerControlView3 = PlayerControlView.this;
            if (playerControlView3.t0(playerControlView3.T2)) {
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.B0(playerControlView4.T2, j10);
            }
        }

        @Override // androidx.media3.ui.c1.a
        public void y(c1 c1Var, long j10) {
            if (PlayerControlView.this.M != null) {
                PlayerControlView.this.M.setText(r1.R0(PlayerControlView.this.f57955p0, PlayerControlView.this.f57956p1, j10));
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.t0(playerControlView.T2)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.B0(playerControlView2.T2, j10);
            }
        }

        /* synthetic */ c(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    @Deprecated
    public interface d {
        void y(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f57977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f57978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57979c;

        public e(String[] strArr, float[] fArr) {
            this.f57977a = strArr;
            this.f57978b = fArr;
        }

        public static /* synthetic */ void a(e eVar, int i10, View view) {
            if (i10 != eVar.f57979c) {
                PlayerControlView.this.G0(eVar.f57978b[i10]);
            }
            PlayerControlView.this.f57959r.dismiss();
        }

        public String b() {
            return this.f57977a[this.f57979c];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, final int i10) {
            String[] strArr = this.f57977a;
            if (i10 < strArr.length) {
                iVar.f57989a.setText(strArr[i10]);
            }
            if (i10 == this.f57979c) {
                iVar.itemView.setSelected(true);
                iVar.f57990b.setVisibility(0);
            } else {
                iVar.itemView.setSelected(false);
                iVar.f57990b.setVisibility(4);
            }
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.e.a(this.f58233a, i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(u0.i.f58417i, viewGroup, false));
        }

        public void e(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f57978b;
                if (i10 >= fArr.length) {
                    this.f57979c = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.f57977a.length;
        }
    }

    public interface f {
        void a(long j10, long j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g extends RecyclerView.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f57981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f57982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f57983c;

        public g(View view) {
            super(view);
            this.f57981a = (TextView) view.findViewById(u0.g.f58405y);
            this.f57982b = (TextView) view.findViewById(u0.g.V);
            this.f57983c = (ImageView) view.findViewById(u0.g.f58403w);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlayerControlView.g gVar = this.f58235a;
                    PlayerControlView.this.y0(gVar.getBindingAdapterPosition());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class h extends RecyclerView.h<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f57985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f57986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Drawable[] f57987c;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f57985a = strArr;
            this.f57986b = new String[strArr.length];
            this.f57987c = drawableArr;
        }

        private boolean e(int i10) {
            if (PlayerControlView.this.T2 == null) {
                return false;
            }
            if (i10 == 0) {
                return PlayerControlView.this.T2.b0(13);
            }
            if (i10 != 1) {
                return true;
            }
            return PlayerControlView.this.T2.b0(30) && PlayerControlView.this.T2.b0(29);
        }

        public boolean a() {
            return e(1) || e(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(g gVar, int i10) {
            if (e(i10)) {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            } else {
                gVar.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
            }
            gVar.f57981a.setText(this.f57985a[i10]);
            if (this.f57986b[i10] == null) {
                gVar.f57982b.setVisibility(8);
            } else {
                gVar.f57982b.setText(this.f57986b[i10]);
            }
            if (this.f57987c[i10] == null) {
                gVar.f57983c.setVisibility(8);
            } else {
                gVar.f57983c.setImageDrawable(this.f57987c[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return PlayerControlView.this.new g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(u0.i.f58416h, viewGroup, false));
        }

        public void d(int i10, String str) {
            this.f57986b[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.f57985a.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long getItemId(int i10) {
            return i10;
        }
    }

    private static class i extends RecyclerView.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f57989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f57990b;

        public i(View view) {
            super(view);
            this.f57989a = (TextView) view.findViewById(u0.g.Y);
            this.f57990b = view.findViewById(u0.g.f58385k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class j extends l {
        private j() {
            super();
        }

        public static /* synthetic */ void h(j jVar, View view) {
            if (PlayerControlView.this.T2 == null || !PlayerControlView.this.T2.b0(29)) {
                return;
            }
            PlayerControlView.this.T2.O0(PlayerControlView.this.T2.k0().M().N(3).Y(-3).q0(null).u0(0).K());
            PlayerControlView.this.f57959r.dismiss();
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void c(List<k> list) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    break;
                }
                if (list.get(i10).a()) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            if (PlayerControlView.this.D != null) {
                ImageView imageView = PlayerControlView.this.D;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z10 ? playerControlView.L2 : playerControlView.M2);
                PlayerControlView.this.D.setContentDescription(z10 ? PlayerControlView.this.N2 : PlayerControlView.this.O2);
            }
            this.f57995a = list;
        }

        @Override // androidx.media3.ui.PlayerControlView.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(i iVar, int i10) {
            super.onBindViewHolder(iVar, i10);
            if (i10 > 0) {
                iVar.f57990b.setVisibility(this.f57995a.get(i10 + (-1)).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void e(i iVar) {
            boolean z10;
            iVar.f57989a.setText(u0.k.J);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f57995a.size()) {
                    z10 = true;
                    break;
                } else {
                    if (this.f57995a.get(i10).a()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f57990b.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.j.h(this.f58236a, view);
                }
            });
        }

        @Override // androidx.media3.ui.PlayerControlView.l
        public void g(String str) {
        }

        /* synthetic */ j(PlayerControlView playerControlView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x4.a f57992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f57994c;

        /* JADX WARN: Multi-variable type inference failed */
        public k(x4 x4Var, int i10, int i11, String str) {
            this.f57992a = (x4.a) x4Var.c().get(i10);
            this.f57993b = i11;
            this.f57994c = str;
        }

        public boolean a() {
            return this.f57992a.l(this.f57993b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class l extends RecyclerView.h<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected List<k> f57995a = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void a(l lVar, m1 m1Var, q4 q4Var, k kVar, View view) {
            lVar.getClass();
            if (m1Var.b0(29)) {
                m1Var.O0(m1Var.k0().M().i0(new r4(q4Var, k6.J(Integer.valueOf(kVar.f57993b)))).E0(kVar.f57992a.g(), false).K());
                lVar.g(kVar.f57994c);
                PlayerControlView.this.f57959r.dismiss();
            }
        }

        protected void b() {
            this.f57995a = Collections.EMPTY_LIST;
        }

        public abstract void c(List<k> list);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: d */
        public void onBindViewHolder(i iVar, int i10) {
            final m1 m1Var = PlayerControlView.this.T2;
            if (m1Var == null) {
                return;
            }
            if (i10 == 0) {
                e(iVar);
                return;
            }
            final k kVar = this.f57995a.get(i10 - 1);
            final q4 q4VarD = kVar.f57992a.d();
            boolean z10 = m1Var.k0().H.get(q4VarD) != null && kVar.a();
            iVar.f57989a.setText(kVar.f57994c);
            iVar.f57990b.setVisibility(z10 ? 0 : 4);
            iVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.l.a(this.f58237a, m1Var, q4VarD, kVar, view);
                }
            });
        }

        protected abstract void e(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public i onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(u0.i.f58417i, viewGroup, false));
        }

        protected abstract void g(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            if (this.f57995a.isEmpty()) {
                return 0;
            }
            return this.f57995a.size() + 1;
        }
    }

    @Deprecated
    public interface m {
        void v(int i10);
    }

    static {
        androidx.media3.common.e1.a("media3.ui");
        f57924s3 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0(m1 m1Var, long j10) {
        if (this.f57928a3) {
            if (m1Var.b0(17) && m1Var.b0(10)) {
                o4 o4VarN1 = m1Var.N1();
                int iY = o4VarN1.y();
                int i10 = 0;
                while (true) {
                    long jQ2 = r1.Q2(o4VarN1.x(i10, this.f57957p2, 0L).f48532m);
                    if (j10 < jQ2) {
                        break;
                    }
                    if (i10 == iY - 1) {
                        j10 = jQ2;
                        break;
                    } else {
                        j10 -= jQ2;
                        i10++;
                    }
                }
                m1Var.W1(i10, j10);
            }
        } else if (m1Var.b0(5)) {
            m1Var.seekTo(j10);
        }
        h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(float f10) {
        m1 m1Var = this.T2;
        if (m1Var == null || !m1Var.b0(13)) {
            return;
        }
        m1 m1Var2 = this.T2;
        m1Var2.c(m1Var2.d().e(f10));
    }

    private static boolean Z(m1 m1Var, o4.d dVar) {
        o4 o4VarN1;
        int iY;
        if (!m1Var.b0(17) || (iY = (o4VarN1 = m1Var.N1()).y()) <= 1 || iY > 100) {
            return false;
        }
        for (int i10 = 0; i10 < iY; i10++) {
            if (o4VarN1.x(i10, dVar, 0L).f48532m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private void Z0(boolean z10, @androidx.annotation.q0 View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.H2 : this.I2);
    }

    private void a1() {
        m1 m1Var = this.T2;
        int iH0 = (int) ((m1Var != null ? m1Var.H0() : 15000L) / 1000);
        TextView textView = this.f57968y;
        if (textView != null) {
            textView.setText(String.valueOf(iH0));
        }
        View view = this.f57964w;
        if (view != null) {
            view.setContentDescription(this.f57929b.getQuantityString(u0.j.f58419a, iH0, Integer.valueOf(iH0)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(RecyclerView.h<?> hVar, View view) {
        this.f57949l.f2(hVar);
        l1();
        this.f57950l3 = false;
        this.f57959r.dismiss();
        this.f57950l3 = true;
        this.f57959r.showAsDropDown(view, (getWidth() - this.f57959r.getWidth()) - this.f57960s, (-this.f57959r.getHeight()) - this.f57960s);
    }

    private void b1(@androidx.annotation.q0 ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (z10) {
            imageView.setImageDrawable(this.P2);
            imageView.setContentDescription(this.R2);
        } else {
            imageView.setImageDrawable(this.Q2);
            imageView.setContentDescription(this.S2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private k6<k> c0(x4 x4Var, int i10) {
        k6.a aVar = new k6.a();
        k6 k6VarC = x4Var.c();
        for (int i11 = 0; i11 < k6VarC.size(); i11++) {
            x4.a aVar2 = (x4.a) k6VarC.get(i11);
            if (aVar2.g() == i10) {
                for (int i12 = 0; i12 < aVar2.f49183a; i12++) {
                    if (aVar2.n(i12, false)) {
                        androidx.media3.common.m0 m0VarE = aVar2.e(i12);
                        if ((m0VarE.f48317e & 2) == 0) {
                            aVar.j(new k(x4Var, i11, i12, this.f57958q.a(m0VarE)));
                        }
                    }
                }
            }
        }
        return aVar.e();
    }

    private static void c1(@androidx.annotation.q0 View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        boolean zB0;
        boolean zB02;
        boolean zB03;
        boolean zB04;
        boolean zB05;
        if (u0() && this.X2) {
            m1 m1Var = this.T2;
            if (m1Var != null) {
                zB0 = (this.Y2 && Z(m1Var, this.f57957p2)) ? m1Var.b0(10) : m1Var.b0(5);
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
            if (zB04) {
                j1();
            }
            if (zB05) {
                a1();
            }
            Z0(zB03, this.f57961t);
            Z0(zB04, this.f57966x);
            Z0(zB05, this.f57964w);
            Z0(zB02, this.f57962u);
            c1 c1Var = this.Q;
            if (c1Var != null) {
                c1Var.setEnabled(zB0);
            }
        }
    }

    private static int f0(TypedArray typedArray, int i10) {
        return typedArray.getInt(u0.m.f58501j0, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1() {
        if (u0() && this.X2 && this.f57963v != null) {
            boolean zW2 = r1.w2(this.T2, this.Z2);
            Drawable drawable = zW2 ? this.f57967x2 : this.f57969y2;
            int i10 = zW2 ? u0.k.f58432l : u0.k.f58431k;
            this.f57963v.setImageDrawable(drawable);
            this.f57963v.setContentDescription(this.f57929b.getString(i10));
            Z0(r1.t2(this.T2), this.f57963v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        m1 m1Var = this.T2;
        if (m1Var == null) {
            return;
        }
        this.f57952n.e(m1Var.d().f48274a);
        this.f57951m.d(0, this.f57952n.b());
        k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1() {
        long jH2;
        long jW0;
        if (u0() && this.X2) {
            m1 m1Var = this.T2;
            if (m1Var == null || !m1Var.b0(16)) {
                jH2 = 0;
                jW0 = 0;
            } else {
                jH2 = m1Var.h2() + this.f57948k3;
                jW0 = m1Var.W0() + this.f57948k3;
            }
            TextView textView = this.M;
            if (textView != null && !this.f57930b3) {
                textView.setText(r1.R0(this.f57955p0, this.f57956p1, jH2));
            }
            c1 c1Var = this.Q;
            if (c1Var != null) {
                c1Var.b(jH2);
                this.Q.d(t0(m1Var) ? jH2 : jW0);
            }
            f fVar = this.U2;
            if (fVar != null) {
                fVar.a(jH2, jW0);
            }
            removeCallbacks(this.f57965w2);
            int playbackState = m1Var == null ? 1 : m1Var.getPlaybackState();
            if (m1Var == null || !m1Var.l()) {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(this.f57965w2, 1000L);
                return;
            }
            c1 c1Var2 = this.Q;
            long jMin = Math.min(c1Var2 != null ? c1Var2.e() : 1000L, 1000 - (jH2 % 1000));
            float f10 = m1Var.d().f48274a;
            postDelayed(this.f57965w2, r1.y(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.f57936e3, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1() {
        ImageView imageView;
        if (u0() && this.X2 && (imageView = this.A) != null) {
            if (this.f57938f3 == 0) {
                Z0(false, imageView);
                return;
            }
            m1 m1Var = this.T2;
            if (m1Var == null || !m1Var.b0(15)) {
                Z0(false, this.A);
                this.A.setImageDrawable(this.f57971z2);
                this.A.setContentDescription(this.C2);
                return;
            }
            Z0(true, this.A);
            int repeatMode = m1Var.getRepeatMode();
            if (repeatMode == 0) {
                this.A.setImageDrawable(this.f57971z2);
                this.A.setContentDescription(this.C2);
            } else if (repeatMode == 1) {
                this.A.setImageDrawable(this.A2);
                this.A.setContentDescription(this.D2);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                this.A.setImageDrawable(this.B2);
                this.A.setContentDescription(this.E2);
            }
        }
    }

    private void j1() {
        m1 m1Var = this.T2;
        int iF2 = (int) ((m1Var != null ? m1Var.F2() : 5000L) / 1000);
        TextView textView = this.f57970z;
        if (textView != null) {
            textView.setText(String.valueOf(iF2));
        }
        View view = this.f57966x;
        if (view != null) {
            view.setContentDescription(this.f57929b.getQuantityString(u0.j.f58420b, iF2, Integer.valueOf(iF2)));
        }
    }

    private void k1() {
        Z0(this.f57951m.a(), this.G);
    }

    private void l1() {
        this.f57949l.measure(0, 0);
        this.f57959r.setWidth(Math.min(this.f57949l.getMeasuredWidth(), getWidth() - (this.f57960s * 2)));
        this.f57959r.setHeight(Math.min(getHeight() - (this.f57960s * 2), this.f57949l.getMeasuredHeight()));
    }

    private void m0() {
        j jVar = this.f57953o;
        jVar.getClass();
        List<k> list = Collections.EMPTY_LIST;
        jVar.f57995a = list;
        b bVar = this.f57954p;
        bVar.getClass();
        bVar.f57995a = list;
        m1 m1Var = this.T2;
        if (m1Var != null && m1Var.b0(30) && this.T2.b0(29)) {
            x4 x4VarW = this.T2.W();
            this.f57954p.c(c0(x4VarW, 1));
            if (this.f57927a.B(this.D)) {
                this.f57953o.c(c0(x4VarW, 3));
            } else {
                this.f57953o.c(k6.I());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1() {
        ImageView imageView;
        if (u0() && this.X2 && (imageView = this.B) != null) {
            m1 m1Var = this.T2;
            if (!this.f57927a.B(imageView)) {
                Z0(false, this.B);
                return;
            }
            if (m1Var == null || !m1Var.b0(14)) {
                Z0(false, this.B);
                this.B.setImageDrawable(this.G2);
                this.B.setContentDescription(this.K2);
            } else {
                Z0(true, this.B);
                this.B.setImageDrawable(m1Var.z2() ? this.F2 : this.G2);
                this.B.setContentDescription(m1Var.z2() ? this.J2 : this.K2);
            }
        }
    }

    private static void n0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n1() {
        int i10;
        long jN1;
        o4.d dVar;
        long j10;
        m1 m1Var = this.T2;
        if (m1Var == null) {
            return;
        }
        boolean z10 = true;
        this.f57928a3 = this.Y2 && Z(m1Var, this.f57957p2);
        long j11 = 0;
        this.f57948k3 = 0L;
        o4 o4VarN1 = m1Var.b0(17) ? m1Var.N1() : o4.f48490a;
        long j12 = -9223372036854775807L;
        if (!o4VarN1.z()) {
            int iS2 = m1Var.s2();
            boolean z11 = this.f57928a3;
            int i11 = z11 ? 0 : iS2;
            int iY = z11 ? o4VarN1.y() - 1 : iS2;
            i10 = 0;
            long j13 = 0;
            while (true) {
                if (i11 > iY) {
                    break;
                }
                if (i11 == iS2) {
                    this.f57948k3 = r1.Q2(j13);
                }
                o4VarN1.w(i11, this.f57957p2);
                o4.d dVar2 = this.f57957p2;
                long j14 = j11;
                if (dVar2.f48532m == j12) {
                    com.google.common.base.j0.g0(this.f57928a3 ^ z10);
                    break;
                }
                int i12 = dVar2.f48533n;
                while (true) {
                    dVar = this.f57957p2;
                    if (i12 <= dVar.f48534o) {
                        o4VarN1.n(i12, this.Q1, false);
                        androidx.media3.common.b bVar = this.Q1.f48505g;
                        int i13 = bVar.f47795e;
                        int i14 = bVar.f47792b;
                        while (i13 < i14) {
                            long jH = this.Q1.h(i13);
                            if (jH == Long.MIN_VALUE) {
                                j10 = j12;
                                long j15 = this.Q1.f48502d;
                                if (j15 == j10) {
                                    i13++;
                                    j12 = j10;
                                } else {
                                    jH = j15;
                                }
                            } else {
                                j10 = j12;
                            }
                            long j16 = jH + this.Q1.f48503e;
                            if (j16 >= j14) {
                                long[] jArr = this.f57940g3;
                                if (i10 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f57940g3 = Arrays.copyOf(jArr, length);
                                    this.f57942h3 = Arrays.copyOf(this.f57942h3, length);
                                }
                                this.f57940g3[i10] = r1.Q2(j13 + j16);
                                this.f57942h3[i10] = this.Q1.t(i13);
                                i10++;
                            }
                            i13++;
                            j12 = j10;
                        }
                        i12++;
                    }
                }
                j13 += dVar.f48532m;
                i11++;
                j11 = j14;
                z10 = true;
            }
            jN1 = j13;
        } else if (m1Var.b0(16)) {
            long jW0 = m1Var.w0();
            if (jW0 != -9223372036854775807L) {
                jN1 = r1.N1(jW0);
                i10 = 0;
            } else {
                i10 = 0;
                jN1 = 0;
            }
        }
        long jQ2 = r1.Q2(jN1);
        TextView textView = this.L;
        if (textView != null) {
            textView.setText(r1.R0(this.f57955p0, this.f57956p1, jQ2));
        }
        c1 c1Var = this.Q;
        if (c1Var != null) {
            c1Var.h(jQ2);
            int length2 = this.f57944i3.length;
            int i15 = i10 + length2;
            long[] jArr2 = this.f57940g3;
            if (i15 > jArr2.length) {
                this.f57940g3 = Arrays.copyOf(jArr2, i15);
                this.f57942h3 = Arrays.copyOf(this.f57942h3, i15);
            }
            System.arraycopy(this.f57944i3, 0, this.f57940g3, i10, length2);
            System.arraycopy(this.f57946j3, 0, this.f57942h3, i10, length2);
            this.Q.f(this.f57940g3, this.f57942h3, i15);
        }
        h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o1() {
        m0();
        Z0(this.f57953o.getItemCount() > 0, this.D);
        k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xc.e(expression = {"#1"}, result = true)
    public boolean p0(@androidx.annotation.q0 m1 m1Var) {
        Class<?> cls;
        return (m1Var == null || (cls = this.f57941h) == null || !cls.isAssignableFrom(m1Var.getClass())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xc.e(expression = {"#1"}, result = true)
    public boolean q0(@androidx.annotation.q0 m1 m1Var) {
        Class<?> cls;
        return (m1Var == null || (cls = this.f57935e) == null || !cls.isAssignableFrom(m1Var.getClass())) ? false : true;
    }

    @SuppressLint({"InlinedApi"})
    private static boolean s0(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xc.e(expression = {"#1"}, result = true)
    public boolean t0(@androidx.annotation.q0 m1 m1Var) {
        try {
            if (q0(m1Var)) {
                Method method = this.f57939g;
                method.getClass();
                Object objInvoke = method.invoke(m1Var, null);
                objInvoke.getClass();
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            if (!p0(m1Var)) {
                return false;
            }
            Method method2 = this.f57945j;
            method2.getClass();
            Object objInvoke2 = method2.invoke(m1Var, null);
            objInvoke2.getClass();
            return ((Boolean) objInvoke2).booleanValue();
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e11) {
            e = e11;
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(View view) {
        d1(!this.W2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f57959r.isShowing()) {
            l1();
            this.f57959r.update(view, (getWidth() - this.f57959r.getWidth()) - this.f57960s, (-this.f57959r.getHeight()) - this.f57960s, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(int i10) {
        if (i10 == 0) {
            e eVar = this.f57952n;
            View view = this.G;
            view.getClass();
            b0(eVar, view);
            return;
        }
        if (i10 != 1) {
            this.f57959r.dismiss();
            return;
        }
        b bVar = this.f57954p;
        View view2 = this.G;
        view2.getClass();
        b0(bVar, view2);
    }

    void A0() {
        ImageView imageView = this.f57963v;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void C0(boolean z10) {
        this.f57927a.V(z10);
    }

    public void D0(@androidx.annotation.q0 long[] jArr, @androidx.annotation.q0 boolean[] zArr) {
        if (jArr == null) {
            this.f57944i3 = new long[0];
            this.f57946j3 = new boolean[0];
        } else {
            zArr.getClass();
            com.google.common.base.j0.d(jArr.length == zArr.length);
            this.f57944i3 = jArr;
            this.f57946j3 = zArr;
        }
        n1();
    }

    public void E0(@androidx.annotation.q0 c5 c5Var) {
        View viewFindViewById = findViewById(u0.g.f58406z);
        if (viewFindViewById == null) {
            throw new IllegalStateException("The media route button placeholder is missing.");
        }
        if (c5Var == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            throw new IllegalStateException("The media route button placeholder has no parent view.");
        }
        t1 t1VarA = c5Var.a(viewGroup);
        a aVar = new a(viewFindViewById, viewGroup);
        Handler handler = this.f57931c;
        Objects.requireNonNull(handler);
        com.google.common.util.concurrent.h1.c(t1VarA, aVar, new androidx.emoji2.text.a(handler));
    }

    @Deprecated
    public void F0(@androidx.annotation.q0 d dVar) {
        this.V2 = dVar;
        c1(this.E, dVar != null);
        c1(this.F, dVar != null);
    }

    public void H0(@androidx.annotation.q0 m1 m1Var) {
        com.google.common.base.j0.g0(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.j0.d(m1Var == null || m1Var.O1() == Looper.getMainLooper());
        m1 m1Var2 = this.T2;
        if (m1Var2 == m1Var) {
            return;
        }
        if (m1Var2 != null) {
            m1Var2.H1(this.f57933d);
        }
        this.T2 = m1Var;
        if (m1Var != null) {
            m1Var.L1(this.f57933d);
        }
        Y0();
    }

    public void I0(@androidx.annotation.q0 f fVar) {
        this.U2 = fVar;
    }

    public void J0(int i10) {
        this.f57938f3 = i10;
        m1 m1Var = this.T2;
        if (m1Var != null && m1Var.b0(15)) {
            int repeatMode = this.T2.getRepeatMode();
            if (i10 == 0 && repeatMode != 0) {
                this.T2.setRepeatMode(0);
            } else if (i10 == 1 && repeatMode == 2) {
                this.T2.setRepeatMode(1);
            } else if (i10 == 2 && repeatMode == 1) {
                this.T2.setRepeatMode(2);
            }
        }
        this.f57927a.W(this.A, i10 != 0);
        i1();
    }

    public void K0(boolean z10) {
        this.f57927a.W(this.f57964w, z10);
        e1();
    }

    @Deprecated
    public void L0(boolean z10) {
        this.Y2 = z10;
        n1();
    }

    public void M0(boolean z10) {
        this.f57927a.W(this.f57962u, z10);
        e1();
    }

    public void N0(boolean z10) {
        this.Z2 = z10;
        f1();
    }

    public void O0(boolean z10) {
        this.f57927a.W(this.f57961t, z10);
        e1();
    }

    public void P0(boolean z10) {
        this.f57927a.W(this.f57966x, z10);
        e1();
    }

    public void Q0(boolean z10) {
        this.f57927a.W(this.B, z10);
        m1();
    }

    public void R0(boolean z10) {
        this.f57927a.W(this.D, z10);
    }

    public void S0(int i10) {
        this.f57932c3 = i10;
        if (r0()) {
            this.f57927a.U();
        }
    }

    public void T0(boolean z10) {
        this.f57927a.W(this.C, z10);
    }

    public void U0(int i10) {
        this.f57936e3 = r1.x(i10, 16, 1000);
    }

    public void V0(boolean z10) {
        this.f57934d3 = z10;
    }

    public void W0(@androidx.annotation.q0 View.OnClickListener onClickListener) {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            Z0(onClickListener != null, this.C);
        }
    }

    public void X0() {
        this.f57927a.Z();
    }

    @Deprecated
    public void Y(m mVar) {
        mVar.getClass();
        this.f57947k.add(mVar);
    }

    void Y0() {
        f1();
        e1();
        i1();
        m1();
        o1();
        g1();
        n1();
    }

    public boolean a0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        m1 m1Var = this.T2;
        if (m1Var == null || !s0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (m1Var.getPlaybackState() == 4 || !m1Var.b0(12)) {
                return true;
            }
            m1Var.X0();
            return true;
        }
        if (keyCode == 89 && m1Var.b0(11)) {
            m1Var.D2();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            r1.d1(m1Var, this.Z2);
            return true;
        }
        if (keyCode == 87) {
            if (!m1Var.b0(9)) {
                return true;
            }
            m1Var.Q1();
            return true;
        }
        if (keyCode == 88) {
            if (!m1Var.b0(7)) {
                return true;
            }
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
    public m1 d0() {
        return this.T2;
    }

    public void d1(boolean z10) {
        if (this.W2 == z10) {
            return;
        }
        this.W2 = z10;
        b1(this.E, z10);
        b1(this.F, z10);
        d dVar = this.V2;
        if (dVar != null) {
            dVar.y(z10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public int e0() {
        return this.f57938f3;
    }

    public boolean g0() {
        return this.f57927a.B(this.B);
    }

    public boolean h0() {
        return this.f57927a.B(this.D);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public int i0() {
        return this.f57932c3;
    }

    public boolean j0() {
        return this.f57927a.B(this.C);
    }

    public void k0() {
        this.f57927a.D();
    }

    public void l0() {
        this.f57927a.G();
    }

    public boolean o0() {
        return this.f57927a.J();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f57927a.M();
        this.X2 = true;
        if (r0()) {
            this.f57927a.U();
        }
        Y0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f57927a.N();
        this.X2 = false;
        removeCallbacks(this.f57965w2);
        this.f57927a.T();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f57927a.O(z10, i10, i11, i12, i13);
    }

    public boolean r0() {
        return this.f57927a.K();
    }

    public boolean u0() {
        return getVisibility() == 0;
    }

    void v0() {
        Iterator<m> it = this.f57947k.iterator();
        while (it.hasNext()) {
            it.next().v(getVisibility());
        }
    }

    @Deprecated
    public void z0(m mVar) {
        this.f57947k.remove(mVar);
    }

    public PlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0635  */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.media3.ui.c1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.os.Handler$Callback, android.view.View, android.view.ViewGroup, android.widget.TextView, androidx.media3.ui.PlayerControlView$a] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PlayerControlView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, @androidx.annotation.q0 AttributeSet attributeSet2) throws Throwable {
        final PlayerControlView playerControlView;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i24;
        boolean z14;
        boolean z15;
        boolean z16;
        int i25;
        int i26;
        boolean z17;
        String str;
        String str2;
        Method method;
        int i27;
        Method method2;
        Method method3;
        Method method4;
        Class<?> cls;
        Method method5;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        c1 c1Var;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        final PlayerControlView playerControlView2;
        int i34;
        int i35;
        int i36;
        int i37;
        ?? r92;
        c1 c1Var2;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        View view;
        ImageView imageView6;
        View view2;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        super(context, attributeSet, i10);
        Class cls2 = Boolean.TYPE;
        int i38 = u0.i.f58413e;
        int i39 = u0.e.f58341o0;
        int i40 = u0.e.f58339n0;
        int i41 = u0.e.f58333k0;
        int i42 = u0.e.f58359x0;
        int i43 = u0.e.f58343p0;
        int i44 = u0.e.f58361y0;
        int i45 = u0.e.f58331j0;
        int i46 = u0.e.f58329i0;
        int i47 = u0.e.f58347r0;
        int i48 = u0.e.f58349s0;
        int i49 = u0.e.f58345q0;
        int i50 = u0.e.f58357w0;
        int i51 = u0.e.f58355v0;
        int i52 = u0.e.B0;
        int resourceId = u0.e.A0;
        int i53 = u0.e.C0;
        this.Z2 = true;
        this.f57932c3 = 5000;
        this.f57938f3 = 0;
        this.f57936e3 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, u0.m.P, i10, 0);
            try {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(u0.m.W, i38);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58480c0, i39);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58477b0, i40);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58474a0, i41);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(u0.m.X, i42);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58489f0, i43);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58504k0, i44);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(u0.m.Z, i45);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(u0.m.Y, i46);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58495h0, i47);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58498i0, i48);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58492g0, i49);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58549z0, i50);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58546y0, i51);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(u0.m.B0, i52);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(u0.m.A0, resourceId);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(u0.m.G0, i53);
                playerControlView = this;
                try {
                    playerControlView.f57932c3 = typedArrayObtainStyledAttributes.getInt(u0.m.f58540w0, playerControlView.f57932c3);
                    playerControlView.f57938f3 = typedArrayObtainStyledAttributes.getInt(u0.m.f58501j0, playerControlView.f57938f3);
                    boolean z18 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58531t0, true);
                    boolean z19 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58522q0, true);
                    z11 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58528s0, true);
                    boolean z20 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58525r0, true);
                    boolean z21 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58534u0, false);
                    boolean z22 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58537v0, false);
                    boolean z23 = typedArrayObtainStyledAttributes.getBoolean(u0.m.f58543x0, false);
                    playerControlView.f57934d3 = typedArrayObtainStyledAttributes.getBoolean(u0.m.D0, false);
                    playerControlView.U0(typedArrayObtainStyledAttributes.getInt(u0.m.C0, playerControlView.f57936e3));
                    boolean z24 = typedArrayObtainStyledAttributes.getBoolean(u0.m.S, true);
                    typedArrayObtainStyledAttributes.recycle();
                    z17 = z24;
                    i26 = resourceId11;
                    i16 = resourceId5;
                    i17 = resourceId9;
                    i18 = resourceId6;
                    i19 = resourceId10;
                    i20 = resourceId7;
                    i21 = resourceId8;
                    z12 = z18;
                    z16 = z21;
                    z13 = z19;
                    z10 = z20;
                    i13 = resourceId12;
                    i14 = resourceId4;
                    i15 = resourceId3;
                    i12 = resourceId2;
                    z14 = z23;
                    i24 = resourceId13;
                    i22 = resourceId16;
                    i11 = resourceId15;
                    i25 = resourceId17;
                    z15 = z22;
                    i23 = resourceId14;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            playerControlView = this;
            i11 = i51;
            i12 = i38;
            i13 = i48;
            i14 = i40;
            i15 = i39;
            i16 = i41;
            i17 = i45;
            i18 = i42;
            i19 = i46;
            i20 = i43;
            i21 = i44;
            i22 = i52;
            i23 = i50;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i24 = i49;
            z14 = false;
            z15 = false;
            z16 = false;
            i25 = i53;
            i26 = i47;
            z17 = true;
        }
        LayoutInflater.from(context).inflate(i12, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        playerControlView.f57933d = new c(playerControlView, null);
        playerControlView.f57947k = new CopyOnWriteArrayList<>();
        playerControlView.Q1 = new o4.b();
        playerControlView.f57957p2 = new o4.d();
        StringBuilder sb2 = new StringBuilder();
        playerControlView.f57955p0 = sb2;
        int i54 = i25;
        playerControlView.f57956p1 = new Formatter(sb2, Locale.getDefault());
        playerControlView.f57940g3 = new long[0];
        playerControlView.f57942h3 = new boolean[0];
        playerControlView.f57944i3 = new long[0];
        playerControlView.f57946j3 = new boolean[0];
        playerControlView.f57965w2 = new Runnable() { // from class: androidx.media3.ui.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f58228a.h1();
            }
        };
        try {
            Class[] clsArr = {cls2};
            str2 = "setScrubbingModeEnabled";
            try {
                method = ExoPlayer.class.getMethod(str2, clsArr);
                str = "isScrubbingModeEnabled";
                try {
                    i27 = i15;
                    method2 = ExoPlayer.class.getMethod(str, null);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    i27 = i15;
                    method2 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                str = "isScrubbingModeEnabled";
                method = null;
                i27 = i15;
                method2 = null;
                Method method6 = method;
                playerControlView.f57935e = ExoPlayer.class;
                playerControlView.f57937f = method6;
                playerControlView.f57939g = method2;
                cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
                method4 = cls.getMethod(str2, cls2);
                method3 = null;
                method5 = cls.getMethod(str, null);
                playerControlView.f57941h = cls;
                playerControlView.f57943i = method4;
                playerControlView.f57945j = method5;
                playerControlView.L = (TextView) playerControlView.findViewById(u0.g.f58395p);
                playerControlView.M = (TextView) playerControlView.findViewById(u0.g.K);
                imageView = (ImageView) playerControlView.findViewById(u0.g.W);
                playerControlView.D = imageView;
                if (imageView != null) {
                }
                ImageView imageView10 = (ImageView) playerControlView.findViewById(u0.g.f58402v);
                playerControlView.E = imageView10;
                n0(imageView10, new View.OnClickListener() { // from class: androidx.media3.ui.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.f58229a.w0(view3);
                    }
                });
                ImageView imageView11 = (ImageView) playerControlView.findViewById(u0.g.B);
                playerControlView.F = imageView11;
                n0(imageView11, new View.OnClickListener() { // from class: androidx.media3.ui.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.f58229a.w0(view3);
                    }
                });
                viewFindViewById = playerControlView.findViewById(u0.g.R);
                playerControlView.G = viewFindViewById;
                if (viewFindViewById != null) {
                }
                viewFindViewById2 = playerControlView.findViewById(u0.g.J);
                playerControlView.H = viewFindViewById2;
                if (viewFindViewById2 != null) {
                }
                viewFindViewById3 = playerControlView.findViewById(u0.g.f58375f);
                playerControlView.I = viewFindViewById3;
                if (viewFindViewById3 != null) {
                }
                c1Var = (c1) playerControlView.findViewById(u0.g.M);
                View viewFindViewById4 = playerControlView.findViewById(u0.g.N);
                if (c1Var == null) {
                }
                c1Var2 = playerControlView2.Q;
                if (c1Var2 != null) {
                }
                playerControlView2.f57931c = r1.K(r92);
                Resources resources = context.getResources();
                playerControlView2.f57929b = resources;
                imageView2 = (ImageView) playerControlView2.findViewById(u0.g.I);
                playerControlView2.f57963v = imageView2;
                if (imageView2 != null) {
                }
                imageView3 = (ImageView) playerControlView2.findViewById(u0.g.L);
                playerControlView2.f57961t = imageView3;
                if (imageView3 != null) {
                }
                imageView4 = (ImageView) playerControlView2.findViewById(u0.g.C);
                playerControlView2.f57962u = imageView4;
                if (imageView4 != null) {
                }
                Typeface typefaceJ = androidx.core.content.res.i.j(context, u0.f.f58364a);
                imageView5 = (ImageView) playerControlView2.findViewById(u0.g.P);
                TextView textView = (TextView) playerControlView2.findViewById(u0.g.Q);
                if (imageView5 == null) {
                }
                view = playerControlView2.f57966x;
                if (view != null) {
                }
                imageView6 = (ImageView) playerControlView2.findViewById(u0.g.f58400t);
                TextView textView2 = (TextView) playerControlView2.findViewById(u0.g.f58401u);
                if (imageView6 == null) {
                }
                view2 = playerControlView2.f57964w;
                if (view2 != null) {
                }
                imageView7 = (ImageView) playerControlView2.findViewById(u0.g.O);
                playerControlView2.A = imageView7;
                if (imageView7 != null) {
                }
                imageView8 = (ImageView) playerControlView2.findViewById(u0.g.T);
                playerControlView2.B = imageView8;
                if (imageView8 != null) {
                }
                playerControlView2.H2 = resources.getInteger(u0.h.f58408b) / 100.0f;
                playerControlView2.I2 = resources.getInteger(u0.h.f58407a) / 100.0f;
                imageView9 = (ImageView) playerControlView2.findViewById(u0.g.f58370c0);
                playerControlView2.C = imageView9;
                if (imageView9 == null) {
                }
                g0 g0Var = new g0(playerControlView2);
                playerControlView2.f57927a = g0Var;
                g0Var.V(z17);
                h hVar = playerControlView2.new h(new String[]{resources.getString(u0.k.f58433m), resources.getString(u0.k.K)}, new Drawable[]{resources.getDrawable(u0.e.f58363z0, context.getTheme()), resources.getDrawable(u0.e.f58323f0, context.getTheme())});
                playerControlView2.f57951m = hVar;
                playerControlView2.f57960s = resources.getDimensionPixelSize(u0.d.f58302q);
                RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(u0.i.f58415g, r92);
                playerControlView2.f57949l = recyclerView;
                recyclerView.f2(hVar);
                recyclerView.p2(new LinearLayoutManager(playerControlView2.getContext()));
                PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                playerControlView2.f57959r = popupWindow;
                popupWindow.setOnDismissListener(playerControlView2.f57933d);
                playerControlView2.f57950l3 = true;
                playerControlView2.f57958q = new androidx.media3.ui.h(playerControlView2.getResources());
                playerControlView2.L2 = resources.getDrawable(i37, context.getTheme());
                playerControlView2.M2 = resources.getDrawable(i32, context.getTheme());
                playerControlView2.N2 = resources.getString(u0.k.f58422b);
                playerControlView2.O2 = resources.getString(u0.k.f58421a);
                playerControlView2.f57953o = new j(playerControlView2, r92);
                playerControlView2.f57954p = new b(playerControlView2, r92);
                playerControlView2.f57952n = playerControlView2.new e(resources.getStringArray(u0.a.f58246a), f57924s3);
                playerControlView2.f57967x2 = resources.getDrawable(i30, context.getTheme());
                playerControlView2.f57969y2 = resources.getDrawable(i31, context.getTheme());
                playerControlView2.P2 = resources.getDrawable(i36, context.getTheme());
                playerControlView2.Q2 = resources.getDrawable(i34, context.getTheme());
                playerControlView2.f57971z2 = resources.getDrawable(i28, context.getTheme());
                playerControlView2.A2 = resources.getDrawable(i33, context.getTheme());
                playerControlView2.B2 = resources.getDrawable(i24, context.getTheme());
                playerControlView2.F2 = resources.getDrawable(i23, context.getTheme());
                playerControlView2.G2 = resources.getDrawable(i35, context.getTheme());
                playerControlView2.R2 = resources.getString(u0.k.f58426f);
                playerControlView2.S2 = resources.getString(u0.k.f58425e);
                playerControlView2.C2 = resources.getString(u0.k.f58436p);
                playerControlView2.D2 = resources.getString(u0.k.f58437q);
                playerControlView2.E2 = resources.getString(u0.k.f58435o);
                playerControlView2.J2 = resources.getString(u0.k.f58443w);
                playerControlView2.K2 = resources.getString(u0.k.f58442v);
                g0Var.W((ViewGroup) playerControlView2.findViewById(u0.g.f58379h), true);
                g0Var.W(playerControlView2.f57964w, z13);
                g0Var.W(playerControlView2.f57966x, z12);
                g0Var.W(imageView3, z11);
                g0Var.W(imageView4, z10);
                g0Var.W(imageView8, z16);
                g0Var.W(playerControlView2.D, z15);
                g0Var.W(imageView9, z14);
                g0Var.W(imageView7, playerControlView2.f57938f3 == 0);
                playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.n
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i55, int i56, int i57, int i58, int i59, int i60, int i61, int i62) {
                        this.f58231a.x0(view3, i55, i56, i57, i58, i59, i60, i61, i62);
                    }
                });
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused3) {
            str = "isScrubbingModeEnabled";
            str2 = "setScrubbingModeEnabled";
        }
        Method method62 = method;
        playerControlView.f57935e = ExoPlayer.class;
        playerControlView.f57937f = method62;
        playerControlView.f57939g = method2;
        try {
            cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
            try {
                method4 = cls.getMethod(str2, cls2);
                method3 = null;
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                method3 = null;
                method4 = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            method3 = null;
            method4 = null;
            cls = null;
        }
        try {
            method5 = cls.getMethod(str, null);
        } catch (ClassNotFoundException | NoSuchMethodException unused6) {
            method5 = method3;
        }
        playerControlView.f57941h = cls;
        playerControlView.f57943i = method4;
        playerControlView.f57945j = method5;
        playerControlView.L = (TextView) playerControlView.findViewById(u0.g.f58395p);
        playerControlView.M = (TextView) playerControlView.findViewById(u0.g.K);
        imageView = (ImageView) playerControlView.findViewById(u0.g.W);
        playerControlView.D = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(playerControlView.f57933d);
        }
        ImageView imageView102 = (ImageView) playerControlView.findViewById(u0.g.f58402v);
        playerControlView.E = imageView102;
        n0(imageView102, new View.OnClickListener() { // from class: androidx.media3.ui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f58229a.w0(view3);
            }
        });
        ImageView imageView112 = (ImageView) playerControlView.findViewById(u0.g.B);
        playerControlView.F = imageView112;
        n0(imageView112, new View.OnClickListener() { // from class: androidx.media3.ui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f58229a.w0(view3);
            }
        });
        viewFindViewById = playerControlView.findViewById(u0.g.R);
        playerControlView.G = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(playerControlView.f57933d);
        }
        viewFindViewById2 = playerControlView.findViewById(u0.g.J);
        playerControlView.H = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(playerControlView.f57933d);
        }
        viewFindViewById3 = playerControlView.findViewById(u0.g.f58375f);
        playerControlView.I = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(playerControlView.f57933d);
        }
        c1Var = (c1) playerControlView.findViewById(u0.g.M);
        View viewFindViewById42 = playerControlView.findViewById(u0.g.N);
        if (c1Var == null) {
            playerControlView.Q = c1Var;
            int i55 = i27;
            i28 = i26;
            i29 = i54;
            i30 = i55;
            int i56 = resourceId;
            i31 = i14;
            i32 = i56;
            i33 = i13;
            playerControlView2 = playerControlView;
            i34 = i19;
            i35 = i11;
            r92 = method3;
            i36 = i17;
            i37 = i22;
        } else if (viewFindViewById42 != null) {
            int i57 = i27;
            i28 = i26;
            i29 = i54;
            i30 = i57;
            int i58 = resourceId;
            i31 = i14;
            i32 = i58;
            i33 = i13;
            i34 = i19;
            i35 = i11;
            playerControlView2 = this;
            r92 = method3;
            i36 = i17;
            i37 = i22;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, u0.l.B);
            defaultTimeBar.setId(u0.g.M);
            defaultTimeBar.setLayoutParams(viewFindViewById42.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById42.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById42);
            viewGroup.removeView(viewFindViewById42);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            playerControlView2.Q = defaultTimeBar;
        } else {
            int i59 = i27;
            i28 = i26;
            i29 = i54;
            i30 = i59;
            int i60 = resourceId;
            i31 = i14;
            i32 = i60;
            i33 = i13;
            playerControlView2 = playerControlView;
            i34 = i19;
            i35 = i11;
            ?? r93 = method3;
            i36 = i17;
            i37 = i22;
            playerControlView2.Q = r93;
            r92 = r93;
        }
        c1Var2 = playerControlView2.Q;
        if (c1Var2 != null) {
            c1Var2.g(playerControlView2.f57933d);
        }
        playerControlView2.f57931c = r1.K(r92);
        Resources resources2 = context.getResources();
        playerControlView2.f57929b = resources2;
        imageView2 = (ImageView) playerControlView2.findViewById(u0.g.I);
        playerControlView2.f57963v = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(playerControlView2.f57933d);
        }
        imageView3 = (ImageView) playerControlView2.findViewById(u0.g.L);
        playerControlView2.f57961t = imageView3;
        if (imageView3 != null) {
            imageView3.setImageDrawable(resources2.getDrawable(i20, context.getTheme()));
            imageView3.setOnClickListener(playerControlView2.f57933d);
        }
        imageView4 = (ImageView) playerControlView2.findViewById(u0.g.C);
        playerControlView2.f57962u = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(resources2.getDrawable(i16, context.getTheme()));
            imageView4.setOnClickListener(playerControlView2.f57933d);
        }
        Typeface typefaceJ2 = androidx.core.content.res.i.j(context, u0.f.f58364a);
        imageView5 = (ImageView) playerControlView2.findViewById(u0.g.P);
        TextView textView3 = (TextView) playerControlView2.findViewById(u0.g.Q);
        if (imageView5 == null) {
            imageView5.setImageDrawable(resources2.getDrawable(i21, context.getTheme()));
            playerControlView2.f57966x = imageView5;
            playerControlView2.f57970z = r92;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceJ2);
            playerControlView2.f57970z = textView3;
            playerControlView2.f57966x = textView3;
        } else {
            playerControlView2.f57970z = r92;
            playerControlView2.f57966x = r92;
        }
        view = playerControlView2.f57966x;
        if (view != null) {
            view.setOnClickListener(playerControlView2.f57933d);
        }
        imageView6 = (ImageView) playerControlView2.findViewById(u0.g.f58400t);
        TextView textView22 = (TextView) playerControlView2.findViewById(u0.g.f58401u);
        if (imageView6 == null) {
            imageView6.setImageDrawable(resources2.getDrawable(i18, context.getTheme()));
            playerControlView2.f57964w = imageView6;
            playerControlView2.f57968y = r92;
        } else if (textView22 != null) {
            textView22.setTypeface(typefaceJ2);
            playerControlView2.f57968y = textView22;
            playerControlView2.f57964w = textView22;
        } else {
            playerControlView2.f57968y = r92;
            playerControlView2.f57964w = r92;
        }
        view2 = playerControlView2.f57964w;
        if (view2 != null) {
            view2.setOnClickListener(playerControlView2.f57933d);
        }
        imageView7 = (ImageView) playerControlView2.findViewById(u0.g.O);
        playerControlView2.A = imageView7;
        if (imageView7 != null) {
            imageView7.setOnClickListener(playerControlView2.f57933d);
        }
        imageView8 = (ImageView) playerControlView2.findViewById(u0.g.T);
        playerControlView2.B = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(playerControlView2.f57933d);
        }
        playerControlView2.H2 = resources2.getInteger(u0.h.f58408b) / 100.0f;
        playerControlView2.I2 = resources2.getInteger(u0.h.f58407a) / 100.0f;
        imageView9 = (ImageView) playerControlView2.findViewById(u0.g.f58370c0);
        playerControlView2.C = imageView9;
        if (imageView9 == null) {
            imageView9.setImageDrawable(resources2.getDrawable(i29, context.getTheme()));
            playerControlView2.Z0(false, imageView9);
        }
        g0 g0Var2 = new g0(playerControlView2);
        playerControlView2.f57927a = g0Var2;
        g0Var2.V(z17);
        h hVar2 = playerControlView2.new h(new String[]{resources2.getString(u0.k.f58433m), resources2.getString(u0.k.K)}, new Drawable[]{resources2.getDrawable(u0.e.f58363z0, context.getTheme()), resources2.getDrawable(u0.e.f58323f0, context.getTheme())});
        playerControlView2.f57951m = hVar2;
        playerControlView2.f57960s = resources2.getDimensionPixelSize(u0.d.f58302q);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(u0.i.f58415g, r92);
        playerControlView2.f57949l = recyclerView2;
        recyclerView2.f2(hVar2);
        recyclerView2.p2(new LinearLayoutManager(playerControlView2.getContext()));
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        playerControlView2.f57959r = popupWindow2;
        popupWindow2.setOnDismissListener(playerControlView2.f57933d);
        playerControlView2.f57950l3 = true;
        playerControlView2.f57958q = new androidx.media3.ui.h(playerControlView2.getResources());
        playerControlView2.L2 = resources2.getDrawable(i37, context.getTheme());
        playerControlView2.M2 = resources2.getDrawable(i32, context.getTheme());
        playerControlView2.N2 = resources2.getString(u0.k.f58422b);
        playerControlView2.O2 = resources2.getString(u0.k.f58421a);
        playerControlView2.f57953o = new j(playerControlView2, r92);
        playerControlView2.f57954p = new b(playerControlView2, r92);
        playerControlView2.f57952n = playerControlView2.new e(resources2.getStringArray(u0.a.f58246a), f57924s3);
        playerControlView2.f57967x2 = resources2.getDrawable(i30, context.getTheme());
        playerControlView2.f57969y2 = resources2.getDrawable(i31, context.getTheme());
        playerControlView2.P2 = resources2.getDrawable(i36, context.getTheme());
        playerControlView2.Q2 = resources2.getDrawable(i34, context.getTheme());
        playerControlView2.f57971z2 = resources2.getDrawable(i28, context.getTheme());
        playerControlView2.A2 = resources2.getDrawable(i33, context.getTheme());
        playerControlView2.B2 = resources2.getDrawable(i24, context.getTheme());
        playerControlView2.F2 = resources2.getDrawable(i23, context.getTheme());
        playerControlView2.G2 = resources2.getDrawable(i35, context.getTheme());
        playerControlView2.R2 = resources2.getString(u0.k.f58426f);
        playerControlView2.S2 = resources2.getString(u0.k.f58425e);
        playerControlView2.C2 = resources2.getString(u0.k.f58436p);
        playerControlView2.D2 = resources2.getString(u0.k.f58437q);
        playerControlView2.E2 = resources2.getString(u0.k.f58435o);
        playerControlView2.J2 = resources2.getString(u0.k.f58443w);
        playerControlView2.K2 = resources2.getString(u0.k.f58442v);
        g0Var2.W((ViewGroup) playerControlView2.findViewById(u0.g.f58379h), true);
        g0Var2.W(playerControlView2.f57964w, z13);
        g0Var2.W(playerControlView2.f57966x, z12);
        g0Var2.W(imageView3, z11);
        g0Var2.W(imageView4, z10);
        g0Var2.W(imageView8, z16);
        g0Var2.W(playerControlView2.D, z15);
        g0Var2.W(imageView9, z14);
        g0Var2.W(imageView7, playerControlView2.f57938f3 == 0);
        playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.n
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i552, int i562, int i572, int i582, int i592, int i602, int i61, int i62) {
                this.f58231a.x0(view3, i552, i562, i572, i582, i592, i602, i61, i62);
            }
        });
    }
}