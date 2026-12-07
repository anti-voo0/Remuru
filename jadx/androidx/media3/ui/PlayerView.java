package androidx.media3.ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.a;
import androidx.media3.common.b5;
import androidx.media3.common.c5;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.r1;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerControlView;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.u0;
import com.google.common.collect.k6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerView extends FrameLayout implements androidx.media3.common.c {
    private static final int A2 = 3;
    private static final int B2 = 4;

    @androidx.media3.common.util.h1
    public static final int L = 0;

    @androidx.media3.common.util.h1
    public static final int M = 1;

    @androidx.media3.common.util.h1
    public static final int Q = 2;

    @androidx.media3.common.util.h1
    public static final int Q1 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f57997p0 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f57998p1 = 1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f57999p2 = 1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f58000w2 = 2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final int f58001x2 = 0;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final int f58002y2 = 1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final int f58003z2 = 2;
    private int A;
    private boolean B;

    @androidx.annotation.q0
    private androidx.media3.common.g0<? super PlaybackException> C;

    @androidx.annotation.q0
    private CharSequence D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f58004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final AspectRatioFrameLayout f58005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f58008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final i f58009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f58010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final ImageView f58011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final SubtitleView f58012i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private final View f58013j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private final TextView f58014k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private final PlayerControlView f58015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private final FrameLayout f58016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private final FrameLayout f58017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Handler f58018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private final Class<?> f58019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private final Method f58020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    private final Object f58021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    private m1 f58022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f58023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private e f58024u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private PlayerControlView.m f58025v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private f f58026w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f58027x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f58028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private Drawable f58029z;

    @androidx.annotation.x0(34)
    private static class b {
        private b() {
        }

        public static void a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    private final class d implements m1.g, View.OnClickListener, PlayerControlView.m, PlayerControlView.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o4.b f58030a = new o4.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f58031b;

        public d() {
        }

        @Override // androidx.media3.common.m1.g
        public void R(x4 x4Var) {
            m1 m1Var = PlayerView.this.f58022s;
            m1Var.getClass();
            o4 o4VarN1 = m1Var.b0(17) ? m1Var.N1() : o4.f48490a;
            if (o4VarN1.z()) {
                this.f58031b = null;
            } else if (!m1Var.b0(30) || m1Var.W().d()) {
                Object obj = this.f58031b;
                if (obj != null) {
                    int i10 = o4VarN1.i(obj);
                    if (i10 != -1) {
                        if (m1Var.s2() == o4VarN1.n(i10, this.f58030a, false).f48501c) {
                            return;
                        }
                    }
                    this.f58031b = null;
                }
            } else {
                this.f58031b = o4VarN1.n(m1Var.x0(), this.f58030a, true).f48500b;
            }
            PlayerView.this.g1(false);
        }

        @Override // androidx.media3.common.m1.g
        public void U(boolean z10, int i10) {
            PlayerView.this.c1();
            PlayerView.this.e1();
        }

        @Override // androidx.media3.common.m1.g
        public void X(m1.k kVar, m1.k kVar2, int i10) {
            if (PlayerView.this.Z() && PlayerView.this.G) {
                PlayerView.this.U();
            }
        }

        @Override // androidx.media3.common.m1.g
        public void a(b5 b5Var) {
            if (b5Var.equals(b5.f47838h) || PlayerView.this.f58022s == null || PlayerView.this.f58022s.getPlaybackState() == 1) {
                return;
            }
            PlayerView.this.b1();
        }

        @Override // androidx.media3.common.m1.g
        public void b0(int i10) {
            PlayerView.this.c1();
            PlayerView.this.f1();
            PlayerView.this.e1();
        }

        @Override // androidx.media3.common.m1.g
        public void f0() {
            if (PlayerView.this.f58006c != null) {
                PlayerView.this.f58006c.setVisibility(4);
                if (PlayerView.this.Q()) {
                    PlayerView.this.V();
                } else {
                    PlayerView.this.S();
                }
            }
        }

        @Override // androidx.media3.common.m1.g
        public void l0(int i10, int i11) {
            if (Build.VERSION.SDK_INT == 34 && (PlayerView.this.f58007d instanceof SurfaceView) && PlayerView.this.I) {
                i iVar = PlayerView.this.f58009f;
                iVar.getClass();
                Handler handler = PlayerView.this.f58018o;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f58007d;
                final PlayerView playerView = PlayerView.this;
                iVar.e(handler, surfaceView, new Runnable() { // from class: androidx.media3.ui.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.a1();
        }

        @Override // androidx.media3.ui.PlayerControlView.m
        public void v(int i10) {
            PlayerView.this.d1();
            if (PlayerView.this.f58024u != null) {
                PlayerView.this.f58024u.a(i10);
            }
        }

        @Override // androidx.media3.common.m1.g
        public void x(androidx.media3.common.text.e eVar) {
            if (PlayerView.this.f58012i != null) {
                PlayerView.this.f58012i.h(eVar.f48737a);
            }
        }

        @Override // androidx.media3.ui.PlayerControlView.d
        public void y(boolean z10) {
            if (PlayerView.this.f58026w != null) {
                PlayerView.this.f58026w.a(z10);
            }
        }
    }

    public interface e {
        void a(int i10);
    }

    public interface f {
        void a(boolean z10);
    }

    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.x0(34)
    static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        SurfaceSyncGroup f58033a;

        private i() {
        }

        public static /* synthetic */ void a(i iVar, SurfaceView surfaceView, Runnable runnable) {
            iVar.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupA = r0.a("exo-sync-b-334901521");
            iVar.f58033a = surfaceSyncGroupA;
            com.google.common.base.j0.g0(surfaceSyncGroupA.add(rootSurfaceControl, new androidx.camera.camera2.internal.p()));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(s0.a());
        }

        public static /* synthetic */ void b() {
        }

        private static /* synthetic */ void c() {
        }

        public void d() {
            SurfaceSyncGroup surfaceSyncGroup = this.f58033a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f58033a = null;
            }
        }

        public void e(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.t0
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.i.a(this.f58242a, surfaceView, runnable);
                }
            });
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    private void A() {
        View view = this.f58006c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void A0(m1 m1Var) {
        Class<?> cls = this.f58019p;
        if (cls == null || !cls.isAssignableFrom(m1Var.getClass())) {
            return;
        }
        try {
            Method method = this.f58020q;
            method.getClass();
            Object obj = this.f58021r;
            obj.getClass();
            method.invoke(m1Var, obj);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void B(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(r1.w0(context, resources, u0.e.f58312a));
        imageView.setBackgroundColor(resources.getColor(u0.c.f58282d, null));
    }

    private static void G0(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.e(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q() {
        m1 m1Var = this.f58022s;
        return m1Var != null && this.f58021r != null && m1Var.b0(30) && m1Var.W().e(4);
    }

    private boolean R() {
        m1 m1Var = this.f58022s;
        return m1Var != null && m1Var.b0(30) && m1Var.W().e(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        V();
        ImageView imageView = this.f58010g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    private void T() {
        ImageView imageView = this.f58011h;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f58011h.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        ImageView imageView = this.f58010g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    private boolean V0() {
        m1 m1Var = this.f58022s;
        if (m1Var == null) {
            return true;
        }
        int playbackState = m1Var.getPlaybackState();
        if (!this.F) {
            return false;
        }
        if (this.f58022s.b0(17) && this.f58022s.N1().z()) {
            return false;
        }
        if (playbackState != 1 && playbackState != 4) {
            m1 m1Var2 = this.f58022s;
            m1Var2.getClass();
            if (m1Var2.p0()) {
                return false;
            }
        }
        return true;
    }

    @SuppressLint({"InlinedApi"})
    private boolean X(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    private void X0(boolean z10) {
        if (j1()) {
            this.f58015l.S0(z10 ? 0 : this.E);
            this.f58015l.X0();
        }
    }

    private boolean Y() {
        Drawable drawable;
        ImageView imageView = this.f58010g;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    private void Y0() {
        ImageView imageView = this.f58010g;
        if (imageView != null) {
            imageView.setVisibility(0);
            h1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Z() {
        m1 m1Var = this.f58022s;
        return m1Var != null && m1Var.b0(16) && this.f58022s.w() && this.f58022s.p0();
    }

    @androidx.media3.common.util.h1
    public static void Z0(m1 m1Var, @androidx.annotation.q0 PlayerView playerView, @androidx.annotation.q0 PlayerView playerView2) {
        if (playerView == playerView2) {
            return;
        }
        if (playerView2 != null) {
            playerView2.D0(m1Var);
        }
        if (playerView != null) {
            playerView.D0(null);
        }
    }

    private void a0(boolean z10) {
        if (!(Z() && this.G) && j1()) {
            boolean z11 = this.f58015l.r0() && this.f58015l.i0() <= 0;
            boolean zV0 = V0();
            if (z10 || z11 || zV0) {
                X0(zV0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        if (!j1() || this.f58022s == null) {
            return;
        }
        if (!this.f58015l.r0()) {
            a0(true);
        } else if (this.H) {
            this.f58015l.k0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1() {
        m1 m1Var = this.f58022s;
        b5 b5VarY1 = m1Var != null ? m1Var.Y1() : b5.f47838h;
        int i10 = b5VarY1.f47842a;
        int i11 = b5VarY1.f47843b;
        b0(this.f58005b, this.f58008e ? 0.0f : (i11 == 0 || i10 == 0) ? 0.0f : (i10 * b5VarY1.f47845d) / i11);
    }

    public static /* synthetic */ void c(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.y0(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.R()) {
            return;
        }
        playerView.Y0();
        playerView.A();
    }

    private void c0(final Bitmap bitmap) {
        this.f58018o.post(new Runnable() { // from class: androidx.media3.ui.k0
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.c(this.f58226a, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c1() {
        boolean z10;
        if (this.f58013j != null) {
            m1 m1Var = this.f58022s;
            if (m1Var == null || m1Var.getPlaybackState() != 2) {
                z10 = false;
            } else {
                int i10 = this.A;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.f58022s.p0())) {
                }
            }
            this.f58013j.setVisibility(z10 ? 0 : 8);
        }
    }

    public static /* synthetic */ Object d(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.c0((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d1() {
        PlayerControlView playerControlView = this.f58015l;
        if (playerControlView == null || !this.f58023t) {
            setContentDescription(null);
        } else if (playerControlView.r0()) {
            setContentDescription(this.H ? getResources().getString(u0.k.f58427g) : null);
        } else {
            setContentDescription(getResources().getString(u0.k.f58441u));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        if (Z() && this.G) {
            U();
        } else {
            a0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1() {
        androidx.media3.common.g0<? super PlaybackException> g0Var;
        TextView textView = this.f58014k;
        if (textView != null) {
            CharSequence charSequence = this.D;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f58014k.setVisibility(0);
                return;
            }
            m1 m1Var = this.f58022s;
            PlaybackException playbackExceptionE = m1Var != null ? m1Var.e() : null;
            if (playbackExceptionE == null || (g0Var = this.C) == null) {
                this.f58014k.setVisibility(8);
            } else {
                this.f58014k.setText((CharSequence) g0Var.a(playbackExceptionE).second);
                this.f58014k.setVisibility(0);
            }
        }
    }

    private boolean g0(@androidx.annotation.q0 m1 m1Var) {
        byte[] bArr;
        if (m1Var == null || !m1Var.b0(18) || (bArr = m1Var.E2().f47942k) == null) {
            return false;
        }
        return s0(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1(boolean z10) {
        m1 m1Var = this.f58022s;
        boolean z11 = false;
        boolean z12 = (m1Var == null || !m1Var.b0(30) || m1Var.W().d()) ? false : true;
        if (!this.B && (!z12 || z10)) {
            T();
            A();
            S();
        }
        if (z12) {
            boolean zR = R();
            boolean zQ = Q();
            if (!zR && !zQ) {
                A();
                S();
            }
            View view = this.f58006c;
            if (view != null && view.getVisibility() == 4 && Y()) {
                z11 = true;
            }
            if (zQ && !zR && z11) {
                A();
                Y0();
            } else if (zR && !zQ && z11) {
                S();
            }
            if (zR || zQ || !i1() || !(g0(m1Var) || s0(this.f58029z))) {
                T();
            }
        }
    }

    private void h1() {
        Drawable drawable;
        ImageView imageView = this.f58010g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f58028y == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f58010g.getVisibility() == 0) {
            b0(this.f58005b, width);
        }
        this.f58010g.setScaleType(scaleType);
    }

    private boolean i1() {
        if (this.f58027x == 0) {
            return false;
        }
        this.f58011h.getClass();
        return true;
    }

    @xc.e(expression = {"controller"}, result = true)
    private boolean j1() {
        if (!this.f58023t) {
            return false;
        }
        this.f58015l.getClass();
        return true;
    }

    private boolean s0(@androidx.annotation.q0 Drawable drawable) {
        if (this.f58011h != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f58027x == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                b0(this.f58005b, width);
                this.f58011h.setScaleType(scaleType);
                this.f58011h.setImageDrawable(drawable);
                this.f58011h.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private void y0(Drawable drawable) {
        ImageView imageView = this.f58010g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        h1();
    }

    private void z(m1 m1Var) {
        Class<?> cls = this.f58019p;
        if (cls == null || !cls.isAssignableFrom(m1Var.getClass())) {
            return;
        }
        try {
            Method method = this.f58020q;
            method.getClass();
            method.invoke(m1Var, null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @androidx.media3.common.util.h1
    public void B0(boolean z10) {
        if (this.B != z10) {
            this.B = z10;
            g1(false);
        }
    }

    @androidx.media3.common.util.h1
    public boolean C(KeyEvent keyEvent) {
        return j1() && this.f58015l.a0(keyEvent);
    }

    @androidx.media3.common.util.h1
    public void C0(@androidx.annotation.q0 c5 c5Var) {
        this.f58015l.getClass();
        this.f58015l.E0(c5Var);
    }

    @androidx.media3.common.util.h1
    public int D() {
        return this.f58027x;
    }

    public void D0(@androidx.annotation.q0 m1 m1Var) {
        com.google.common.base.j0.g0(Looper.myLooper() == Looper.getMainLooper());
        com.google.common.base.j0.d(m1Var == null || m1Var.O1() == Looper.getMainLooper());
        m1 m1Var2 = this.f58022s;
        if (m1Var2 == m1Var) {
            return;
        }
        if (m1Var2 != null) {
            m1Var2.H1(this.f58004a);
            if (m1Var2.b0(27)) {
                View view = this.f58007d;
                if (view instanceof TextureView) {
                    m1Var2.y0((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    m1Var2.v2((SurfaceView) view);
                }
            }
            z(m1Var2);
        }
        SubtitleView subtitleView = this.f58012i;
        if (subtitleView != null) {
            subtitleView.h(null);
        }
        this.f58022s = m1Var;
        if (j1()) {
            this.f58015l.H0(m1Var);
        }
        c1();
        f1();
        g1(true);
        if (m1Var == null) {
            U();
            return;
        }
        if (m1Var.b0(27)) {
            View view2 = this.f58007d;
            if (view2 instanceof TextureView) {
                m1Var.R1((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                m1Var.J((SurfaceView) view2);
            }
            if (!m1Var.b0(30) || m1Var.W().g(2, false)) {
                b1();
            }
        }
        if (this.f58012i != null && m1Var.b0(28)) {
            this.f58012i.h(m1Var.F1().f48737a);
        }
        m1Var.L1(this.f58004a);
        A0(m1Var);
        a0(false);
    }

    @androidx.media3.common.util.h1
    public boolean E() {
        return this.F;
    }

    @androidx.media3.common.util.h1
    public void E0(int i10) {
        this.f58015l.getClass();
        this.f58015l.J0(i10);
    }

    @androidx.media3.common.util.h1
    public boolean F() {
        return this.H;
    }

    @androidx.media3.common.util.h1
    public void F0(int i10) {
        this.f58005b.getClass();
        this.f58005b.e(i10);
    }

    @androidx.media3.common.util.h1
    public int G() {
        return this.E;
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public Drawable H() {
        return this.f58029z;
    }

    @androidx.media3.common.util.h1
    public void H0(int i10) {
        if (this.A != i10) {
            this.A = i10;
            c1();
        }
    }

    @androidx.media3.common.util.h1
    public int I() {
        return this.f58028y;
    }

    @androidx.media3.common.util.h1
    public void I0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.K0(z10);
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public FrameLayout J() {
        return this.f58017n;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public void J0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.L0(z10);
    }

    @androidx.annotation.q0
    public m1 K() {
        return this.f58022s;
    }

    @androidx.media3.common.util.h1
    public void K0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.M0(z10);
    }

    @androidx.media3.common.util.h1
    public int L() {
        this.f58005b.getClass();
        return this.f58005b.b();
    }

    @androidx.media3.common.util.h1
    public void L0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.N0(z10);
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public SubtitleView M() {
        return this.f58012i;
    }

    @androidx.media3.common.util.h1
    public void M0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.O0(z10);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public boolean N() {
        return this.f58027x != 0;
    }

    @androidx.media3.common.util.h1
    public void N0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.P0(z10);
    }

    public boolean O() {
        return this.f58023t;
    }

    @androidx.media3.common.util.h1
    public void O0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.Q0(z10);
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public View P() {
        return this.f58007d;
    }

    @androidx.media3.common.util.h1
    public void P0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.R0(z10);
    }

    @androidx.media3.common.util.h1
    public void Q0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.T0(z10);
    }

    @androidx.media3.common.util.h1
    public void R0(@androidx.annotation.l int i10) {
        View view = this.f58006c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    @androidx.media3.common.util.h1
    public void S0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.V0(z10);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public void T0(boolean z10) {
        f0(!z10 ? 1 : 0);
    }

    @androidx.media3.common.util.h1
    public void U() {
        PlayerControlView playerControlView = this.f58015l;
        if (playerControlView != null) {
            playerControlView.k0();
        }
    }

    public void U0(boolean z10) {
        boolean z11 = true;
        com.google.common.base.j0.g0((z10 && this.f58015l == null) ? false : true);
        if (!z10 && !hasOnClickListeners()) {
            z11 = false;
        }
        setClickable(z11);
        if (this.f58023t == z10) {
            return;
        }
        this.f58023t = z10;
        if (j1()) {
            this.f58015l.H0(this.f58022s);
        } else {
            PlayerControlView playerControlView = this.f58015l;
            if (playerControlView != null) {
                playerControlView.k0();
                this.f58015l.H0(null);
            }
        }
        d1();
    }

    @androidx.media3.common.util.h1
    public boolean W() {
        PlayerControlView playerControlView = this.f58015l;
        return playerControlView != null && playerControlView.r0();
    }

    @androidx.media3.common.util.h1
    public void W0() {
        X0(V0());
    }

    @Override // androidx.media3.common.c
    public List<androidx.media3.common.a> a() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f58017n;
        if (frameLayout != null) {
            a.C0426a c0426a = new a.C0426a(frameLayout, 4);
            c0426a.b("Transparent overlay does not impact viewability");
            arrayList.add(c0426a.a());
        }
        PlayerControlView playerControlView = this.f58015l;
        if (playerControlView != null) {
            arrayList.add(new a.C0426a(playerControlView, 1).a());
        }
        return k6.z(arrayList);
    }

    @Override // androidx.media3.common.c
    public ViewGroup b() {
        FrameLayout frameLayout = this.f58016m;
        com.google.common.base.j0.F(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    @androidx.media3.common.util.h1
    protected void b0(@androidx.annotation.q0 AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.c(f10);
        }
    }

    public void d0() {
        View view = this.f58007d;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        i iVar;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34 && (iVar = this.f58009f) != null && this.I) {
            iVar.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        m1 m1Var = this.f58022s;
        if (m1Var != null && m1Var.b0(16) && this.f58022s.w()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zX = X(keyEvent.getKeyCode());
        if (zX && j1() && !this.f58015l.r0()) {
            a0(true);
            return true;
        }
        if (C(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            a0(true);
            return true;
        }
        if (zX && j1()) {
            a0(true);
        }
        return false;
    }

    public void e0() {
        View view = this.f58007d;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @androidx.media3.common.util.h1
    public void f0(int i10) {
        com.google.common.base.j0.g0(i10 == 0 || this.f58011h != null);
        if (this.f58027x != i10) {
            this.f58027x = i10;
            g1(false);
        }
    }

    @androidx.media3.common.util.h1
    public void h0(@androidx.annotation.q0 AspectRatioFrameLayout.b bVar) {
        this.f58005b.getClass();
        this.f58005b.d(bVar);
    }

    @androidx.media3.common.util.h1
    public void i0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.C0(z10);
    }

    @androidx.media3.common.util.h1
    public void j0(boolean z10) {
        this.F = z10;
    }

    @androidx.media3.common.util.h1
    public void k0(boolean z10) {
        this.G = z10;
    }

    @androidx.media3.common.util.h1
    public void l0(boolean z10) {
        this.f58015l.getClass();
        this.H = z10;
        d1();
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public void m0(@androidx.annotation.q0 PlayerControlView.d dVar) {
        this.f58015l.getClass();
        this.f58026w = null;
        this.f58015l.F0(dVar);
    }

    @androidx.media3.common.util.h1
    public void n0(int i10) {
        this.f58015l.getClass();
        this.E = i10;
        if (this.f58015l.r0()) {
            W0();
        }
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public void o0(@androidx.annotation.q0 PlayerControlView.m mVar) {
        this.f58015l.getClass();
        PlayerControlView.m mVar2 = this.f58025v;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f58015l.z0(mVar2);
        }
        this.f58025v = mVar;
        if (mVar != null) {
            this.f58015l.Y(mVar);
            p0(null);
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!j1() || this.f58022s == null) {
            return false;
        }
        a0(true);
        return true;
    }

    public void p0(@androidx.annotation.q0 e eVar) {
        this.f58024u = eVar;
        if (eVar != null) {
            o0(null);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        a1();
        return super.performClick();
    }

    @androidx.media3.common.util.h1
    public void q0(@androidx.annotation.q0 CharSequence charSequence) {
        com.google.common.base.j0.g0(this.f58014k != null);
        this.D = charSequence;
        f1();
    }

    @androidx.media3.common.util.h1
    public void r0(@androidx.annotation.q0 Drawable drawable) {
        if (this.f58029z != drawable) {
            this.f58029z = drawable;
            g1(false);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f58007d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    @androidx.media3.common.util.h1
    public void t0(boolean z10) {
        this.I = z10;
    }

    public void u0(@androidx.annotation.q0 androidx.media3.common.g0<? super PlaybackException> g0Var) {
        if (this.C != g0Var) {
            this.C = g0Var;
            f1();
        }
    }

    @androidx.media3.common.util.h1
    public void v0(@androidx.annotation.q0 long[] jArr, @androidx.annotation.q0 boolean[] zArr) {
        this.f58015l.getClass();
        this.f58015l.D0(jArr, zArr);
    }

    public void w0(@androidx.annotation.q0 f fVar) {
        this.f58015l.getClass();
        this.f58026w = fVar;
        this.f58015l.F0(this.f58004a);
    }

    @androidx.media3.common.util.h1
    public void x0(boolean z10) {
        this.f58015l.getClass();
        this.f58015l.d1(z10);
    }

    @androidx.media3.common.util.h1
    public void z0(int i10) {
        com.google.common.base.j0.g0(this.f58010g != null);
        if (this.f58028y != i10) {
            this.f58028y = i10;
            h1();
        }
    }

    public PlayerView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z14;
        boolean z15;
        a aVar;
        boolean z16;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i20;
        super(context, attributeSet, i10);
        d dVar = new d();
        this.f58004a = dVar;
        this.f58018o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f58005b = null;
            this.f58006c = null;
            this.f58007d = null;
            this.f58008e = false;
            this.f58009f = null;
            this.f58010g = null;
            this.f58011h = null;
            this.f58012i = null;
            this.f58013j = null;
            this.f58014k = null;
            this.f58015l = null;
            this.f58016m = null;
            this.f58017n = null;
            this.f58019p = null;
            this.f58020q = null;
            this.f58021r = null;
            ImageView imageView = new ImageView(context);
            B(context, getResources(), imageView);
            addView(imageView);
            return;
        }
        int i21 = u0.i.f58414f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, u0.m.H0, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(u0.m.f58547y1);
                int color = typedArrayObtainStyledAttributes.getColor(u0.m.f58547y1, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(u0.m.f58487e1, i21);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(u0.m.G1, true);
                int i22 = typedArrayObtainStyledAttributes.getInt(u0.m.L0, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(u0.m.R0, 0);
                int i23 = typedArrayObtainStyledAttributes.getInt(u0.m.X0, 0);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(u0.m.H1, true);
                int i24 = typedArrayObtainStyledAttributes.getInt(u0.m.B1, 1);
                int i25 = typedArrayObtainStyledAttributes.getInt(u0.m.f58505k1, 0);
                i11 = typedArrayObtainStyledAttributes.getInt(u0.m.f58535u1, 5000);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(u0.m.W0, true);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(u0.m.M0, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(u0.m.f58526r1, 0);
                this.B = typedArrayObtainStyledAttributes.getBoolean(u0.m.Y0, this.B);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(u0.m.V0, true);
                typedArrayObtainStyledAttributes.recycle();
                i14 = resourceId2;
                z11 = z19;
                z14 = zHasValue;
                i15 = i25;
                z13 = z21;
                i12 = resourceId;
                z10 = z18;
                z12 = z20;
                z15 = z17;
                i17 = i23;
                i19 = i22;
                i18 = color;
                i16 = i24;
                i13 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i11 = 5000;
            i12 = i21;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 1;
            i17 = 0;
            i18 = 0;
            i19 = 1;
            z14 = false;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i12, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(u0.g.f58387l);
        this.f58005b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.e(i15);
        }
        View viewFindViewById = findViewById(u0.g.U);
        this.f58006c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i18);
        }
        if (aspectRatioFrameLayout != null && i16 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i16 == 2) {
                this.f58007d = new TextureView(context);
            } else if (i16 == 3) {
                try {
                    this.f58007d = (View) Class.forName("androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView").getConstructor(Context.class).newInstance(context);
                    z16 = true;
                    this.f58007d.setLayoutParams(layoutParams);
                    this.f58007d.setOnClickListener(dVar);
                    this.f58007d.setClickable(false);
                    aspectRatioFrameLayout.addView(this.f58007d, 0);
                    aVar = null;
                } catch (Exception e10) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                }
            } else if (i16 != 4) {
                SurfaceView surfaceView = new SurfaceView(context);
                if (Build.VERSION.SDK_INT >= 34) {
                    surfaceView.setSurfaceLifecycle(2);
                }
                this.f58007d = surfaceView;
            } else {
                try {
                    this.f58007d = (View) Class.forName("androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView").getConstructor(Context.class).newInstance(context);
                } catch (Exception e11) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                }
            }
            z16 = false;
            this.f58007d.setLayoutParams(layoutParams);
            this.f58007d.setOnClickListener(dVar);
            this.f58007d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f58007d, 0);
            aVar = null;
        } else {
            aVar = null;
            this.f58007d = null;
            z16 = false;
        }
        this.f58008e = z16;
        this.f58009f = Build.VERSION.SDK_INT == 34 ? new i() : null;
        this.f58016m = (FrameLayout) findViewById(u0.g.f58371d);
        this.f58017n = (FrameLayout) findViewById(u0.g.F);
        this.f58010g = (ImageView) findViewById(u0.g.f58404x);
        this.f58028y = i17;
        try {
            cls = ExoPlayer.class;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: androidx.media3.ui.j0
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    PlayerView.d(this.f58224a, obj, method2, objArr);
                    return null;
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f58019p = cls;
        this.f58020q = method;
        this.f58021r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(u0.g.f58373e);
        this.f58011h = imageView2;
        this.f58027x = (!z15 || i19 == 0 || imageView2 == null) ? 0 : i19;
        if (i14 != 0) {
            this.f58029z = androidx.core.content.e.getDrawable(getContext(), i14);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(u0.g.X);
        this.f58012i = subtitleView;
        if (subtitleView != null) {
            subtitleView.n();
            subtitleView.o();
        }
        View viewFindViewById2 = findViewById(u0.g.f58381i);
        this.f58013j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.A = i13;
        TextView textView = (TextView) findViewById(u0.g.f58397q);
        this.f58014k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(u0.g.f58389m);
        View viewFindViewById3 = findViewById(u0.g.f58391n);
        if (playerControlView != null) {
            this.f58015l = playerControlView;
            i20 = 0;
        } else if (viewFindViewById3 != null) {
            i20 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f58015l = playerControlView2;
            playerControlView2.setId(u0.g.f58389m);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i20 = 0;
            this.f58015l = null;
        }
        PlayerControlView playerControlView3 = this.f58015l;
        this.E = playerControlView3 != null ? i11 : i20;
        this.H = z11;
        this.F = z12;
        this.G = z13;
        this.f58023t = (!z10 || playerControlView3 == null) ? i20 : 1;
        if (playerControlView3 != null) {
            playerControlView3.l0();
            this.f58015l.Y(this.f58004a);
        }
        if (z10) {
            setClickable(true);
        }
        d1();
    }
}