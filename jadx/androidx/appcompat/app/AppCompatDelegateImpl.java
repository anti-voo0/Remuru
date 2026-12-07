package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.j2;
import androidx.appcompat.widget.k2;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.w0;
import androidx.appcompat.widget.w1;
import androidx.collection.o3;
import androidx.core.content.res.i;
import androidx.core.view.d1;
import androidx.core.view.i0;
import androidx.core.view.l2;
import androidx.core.view.n2;
import androidx.core.view.y1;
import androidx.lifecycle.d0;
import com.google.android.material.internal.g0;
import d.a;
import java.lang.Thread;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY})
class AppCompatDelegateImpl extends androidx.appcompat.app.f implements h.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static boolean f1630d3;
    final androidx.appcompat.app.c A;
    boolean A2;
    ActionBar B;
    private boolean B2;
    MenuInflater C;
    private PanelFeatureState[] C2;
    private CharSequence D;
    private PanelFeatureState D2;
    private n0 E;
    private boolean E2;
    private j F;
    private boolean F2;
    private u G;
    private boolean G2;
    androidx.appcompat.view.b H;
    boolean H2;
    ActionBarContextView I;
    private Configuration I2;
    private int J2;
    private int K2;
    PopupWindow L;
    private int L2;
    Runnable M;
    private boolean M2;
    private r N2;
    private r O2;
    boolean P2;
    l2 Q;
    private boolean Q1;
    int Q2;
    private final Runnable R2;
    private boolean S2;
    private Rect T2;
    private Rect U2;
    private androidx.appcompat.app.r V2;
    private androidx.appcompat.app.s W2;
    private boolean X;
    private OnBackInvokedDispatcher X2;
    private boolean Y;
    private OnBackInvokedCallback Y2;
    ViewGroup Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f1632p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f1633p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f1634p2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final Object f1635w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    boolean f1636w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final Context f1637x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    boolean f1638x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Window f1639y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    boolean f1640y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p f1641z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    boolean f1642z2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    static final String f1631e3 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
    private static final o3<String, Integer> Z2 = new o3<>();

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final boolean f1627a3 = false;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final int[] f1628b3 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final boolean f1629c3 = !"robolectric".equals(Build.FINGERPRINT);

    protected static final class PanelFeatureState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f1649g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f1650h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f1651i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.h f1652j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.f f1653k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f1654l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f1655m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f1656n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f1657o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1658p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f1659q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f1660r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f1661s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Bundle f1662t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Bundle f1663u;

        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1664a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f1665b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Bundle f1666c;

            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f1664a = parcel.readInt();
                boolean z10 = parcel.readInt() == 1;
                savedState.f1665b = z10;
                if (z10) {
                    savedState.f1666c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f1664a);
                parcel.writeInt(this.f1665b ? 1 : 0);
                if (this.f1665b) {
                    parcel.writeBundle(this.f1666c);
                }
            }
        }

        PanelFeatureState(int i10) {
            this.f1643a = i10;
        }

        void a() {
            Bundle bundle;
            androidx.appcompat.view.menu.h hVar = this.f1652j;
            if (hVar == null || (bundle = this.f1662t) == null) {
                return;
            }
            hVar.V(bundle);
            this.f1662t = null;
        }

        public void b() {
            androidx.appcompat.view.menu.h hVar = this.f1652j;
            if (hVar != null) {
                hVar.T(this.f1653k);
            }
            this.f1653k = null;
        }

        androidx.appcompat.view.menu.p c(o.a aVar) {
            if (this.f1652j == null) {
                return null;
            }
            if (this.f1653k == null) {
                androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(this.f1654l, a.j.f95885q);
                this.f1653k = fVar;
                fVar.j(aVar);
                this.f1652j.b(this.f1653k);
            }
            return this.f1653k.n(this.f1649g);
        }

        public boolean d() {
            if (this.f1650h == null) {
                return false;
            }
            return this.f1651i != null || this.f1653k.a().getCount() > 0;
        }

        void e(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.f1643a = savedState.f1664a;
            this.f1661s = savedState.f1665b;
            this.f1662t = savedState.f1666c;
            this.f1650h = null;
            this.f1649g = null;
        }

        Parcelable f() {
            SavedState savedState = new SavedState();
            savedState.f1664a = this.f1643a;
            savedState.f1665b = this.f1657o;
            if (this.f1652j != null) {
                Bundle bundle = new Bundle();
                savedState.f1666c = bundle;
                this.f1652j.X(bundle);
            }
            return savedState;
        }

        void g(androidx.appcompat.view.menu.h hVar) {
            androidx.appcompat.view.menu.f fVar;
            androidx.appcompat.view.menu.h hVar2 = this.f1652j;
            if (hVar == hVar2) {
                return;
            }
            if (hVar2 != null) {
                hVar2.T(this.f1653k);
            }
            this.f1652j = hVar;
            if (hVar == null || (fVar = this.f1653k) == null) {
                return;
            }
            hVar.b(fVar);
        }

        void h(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(a.b.f95517c, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(a.b.f95636x2, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(a.l.P3, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f1654l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(a.m.S0);
            this.f1644b = typedArrayObtainStyledAttributes.getResourceId(a.m.B2, 0);
            this.f1648f = typedArrayObtainStyledAttributes.getResourceId(a.m.U0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    class a implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f1667a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f1667a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            return (th instanceof Resources.NotFoundException) && (message = th.getMessage()) != null && (message.contains("drawable") || message.contains("Drawable"));
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@o0 Thread thread, @o0 Throwable th) {
            if (!a(th)) {
                this.f1667a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f1667a.uncaughtException(thread, notFoundException);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.Q2 & 1) != 0) {
                appCompatDelegateImpl.A0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.Q2 & 4096) != 0) {
                appCompatDelegateImpl2.A0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.P2 = false;
            appCompatDelegateImpl3.Q2 = 0;
        }
    }

    class c implements d1 {
        c() {
        }

        @Override // androidx.core.view.d1
        public androidx.core.view.o3 onApplyWindowInsets(View view, androidx.core.view.o3 o3Var) {
            int iR = o3Var.r();
            int iX1 = AppCompatDelegateImpl.this.x1(o3Var, null);
            if (iR != iX1) {
                o3Var = o3Var.D(o3Var.p(), iX1, o3Var.q(), o3Var.o());
            }
            return y1.l1(view, o3Var);
        }
    }

    class d implements w0.a {
        d() {
        }

        @Override // androidx.appcompat.widget.w0.a
        public void a(Rect rect) {
            rect.top = AppCompatDelegateImpl.this.x1(null, rect);
        }
    }

    class e implements ContentFrameLayout.a {
        e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.y0();
        }
    }

    class f implements Runnable {

        class a extends n2 {
            a() {
            }

            @Override // androidx.core.view.n2, androidx.core.view.m2
            public void b(View view) {
                AppCompatDelegateImpl.this.I.setAlpha(1.0f);
                AppCompatDelegateImpl.this.Q.t(null);
                AppCompatDelegateImpl.this.Q = null;
            }

            @Override // androidx.core.view.n2, androidx.core.view.m2
            public void c(View view) {
                AppCompatDelegateImpl.this.I.setVisibility(0);
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.L.showAtLocation(appCompatDelegateImpl.I, 55, 0, 0);
            AppCompatDelegateImpl.this.B0();
            if (!AppCompatDelegateImpl.this.n1()) {
                AppCompatDelegateImpl.this.I.setAlpha(1.0f);
                AppCompatDelegateImpl.this.I.setVisibility(0);
                return;
            }
            AppCompatDelegateImpl.this.I.setAlpha(0.0f);
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            l2 l2VarH = y1.h(appCompatDelegateImpl2.I);
            l2VarH.b(1.0f);
            appCompatDelegateImpl2.Q = l2VarH;
            AppCompatDelegateImpl.this.Q.t(new a());
        }
    }

    class g extends n2 {
        g() {
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void b(View view) {
            AppCompatDelegateImpl.this.I.setAlpha(1.0f);
            AppCompatDelegateImpl.this.Q.t(null);
            AppCompatDelegateImpl.this.Q = null;
        }

        @Override // androidx.core.view.n2, androidx.core.view.m2
        public void c(View view) {
            AppCompatDelegateImpl.this.I.setVisibility(0);
            if (AppCompatDelegateImpl.this.I.getParent() instanceof View) {
                y1.C1((View) AppCompatDelegateImpl.this.I.getParent());
            }
        }
    }

    private class h implements a.b {
        h() {
        }

        @Override // androidx.appcompat.app.a.b
        public Drawable a() {
            w1 w1VarF = w1.F(d(), null, new int[]{a.b.E1});
            Drawable drawableH = w1VarF.h(0);
            w1VarF.I();
            return drawableH;
        }

        @Override // androidx.appcompat.app.a.b
        public void b(Drawable drawable, int i10) {
            ActionBar actionBarC = AppCompatDelegateImpl.this.C();
            if (actionBarC != null) {
                actionBarC.l0(drawable);
                actionBarC.i0(i10);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public void c(int i10) {
            ActionBar actionBarC = AppCompatDelegateImpl.this.C();
            if (actionBarC != null) {
                actionBarC.i0(i10);
            }
        }

        @Override // androidx.appcompat.app.a.b
        public Context d() {
            return AppCompatDelegateImpl.this.G0();
        }

        @Override // androidx.appcompat.app.a.b
        public boolean e() {
            ActionBar actionBarC = AppCompatDelegateImpl.this.C();
            return (actionBarC == null || (actionBarC.p() & 4) == 0) ? false : true;
        }
    }

    interface i {
        boolean a(int i10);

        @q0
        View onCreatePanelView(int i10);
    }

    private final class j implements o.a {
        j() {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public void b(@o0 androidx.appcompat.view.menu.h hVar, boolean z10) {
            AppCompatDelegateImpl.this.s0(hVar);
        }

        @Override // androidx.appcompat.view.menu.o.a
        public boolean c(@o0 androidx.appcompat.view.menu.h hVar) {
            Window.Callback callback = AppCompatDelegateImpl.this.f1639y.getCallback();
            if (callback == null) {
                return true;
            }
            callback.onMenuOpened(108, hVar);
            return true;
        }
    }

    class k implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b.a f1677a;

        class a extends n2 {
            a() {
            }

            @Override // androidx.core.view.n2, androidx.core.view.m2
            public void b(View view) {
                AppCompatDelegateImpl.this.I.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.L;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.I.getParent() instanceof View) {
                    y1.C1((View) AppCompatDelegateImpl.this.I.getParent());
                }
                AppCompatDelegateImpl.this.I.y();
                AppCompatDelegateImpl.this.Q.t(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.Q = null;
                y1.C1(appCompatDelegateImpl2.Z);
            }
        }

        public k(b.a aVar) {
            this.f1677a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f1677a.a(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f1677a.b(bVar, menuItem);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            y1.C1(AppCompatDelegateImpl.this.Z);
            return this.f1677a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public void d(androidx.appcompat.view.b bVar) {
            this.f1677a.d(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.L != null) {
                appCompatDelegateImpl.f1639y.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.M);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.I != null) {
                appCompatDelegateImpl2.B0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                l2 l2VarH = y1.h(appCompatDelegateImpl3.I);
                l2VarH.b(0.0f);
                appCompatDelegateImpl3.Q = l2VarH;
                AppCompatDelegateImpl.this.Q.t(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.c cVar = appCompatDelegateImpl4.A;
            if (cVar != null) {
                cVar.onSupportActionModeFinished(appCompatDelegateImpl4.H);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.H = null;
            y1.C1(appCompatDelegateImpl5.Z);
            AppCompatDelegateImpl.this.v1();
        }
    }

    @x0(21)
    static class l {
        private l() {
        }

        @androidx.annotation.u
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @androidx.annotation.u
        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @x0(24)
    static class m {
        private m() {
        }

        @androidx.annotation.u
        static void a(@o0 Configuration configuration, @o0 Configuration configuration2, @o0 Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        @androidx.annotation.u
        static androidx.core.os.p b(Configuration configuration) {
            return androidx.core.os.p.c(configuration.getLocales().toLanguageTags());
        }

        @androidx.annotation.u
        public static void c(androidx.core.os.p pVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(pVar.m()));
        }

        @androidx.annotation.u
        static void d(Configuration configuration, androidx.core.os.p pVar) {
            configuration.setLocales(LocaleList.forLanguageTags(pVar.m()));
        }
    }

    @x0(26)
    static class n {
        private n() {
        }

        static void a(@o0 Configuration configuration, @o0 Configuration configuration2, @o0 Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    @x0(33)
    static class o {
        private o() {
        }

        @androidx.annotation.u
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @androidx.annotation.u
        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    appCompatDelegateImpl.W0();
                }
            };
            androidx.appcompat.app.j.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @androidx.annotation.u
        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.j.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.i.a(obj2));
        }
    }

    class p extends androidx.appcompat.view.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i f1680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1683e;

        p(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1682d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1682d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f1681c = true;
                callback.onContentChanged();
            } finally {
                this.f1681c = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f1683e = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f1683e = false;
            }
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f1682d ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.z0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.Z0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(@q0 i iVar) {
            this.f1680b = iVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(AppCompatDelegateImpl.this.f1637x, callback);
            androidx.appcompat.view.b bVarI0 = AppCompatDelegateImpl.this.i0(aVar);
            if (bVarI0 != null) {
                return aVar.e(bVarI0);
            }
            return null;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1681c) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.h)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            i iVar = this.f1680b;
            return (iVar == null || (viewOnCreatePanelView = iVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            AppCompatDelegateImpl.this.c1(i10);
            return true;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f1683e) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                AppCompatDelegateImpl.this.d1(i10);
            }
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.h hVar = menu instanceof androidx.appcompat.view.menu.h ? (androidx.appcompat.view.menu.h) menu : null;
            if (i10 == 0 && hVar == null) {
                return false;
            }
            if (hVar != null) {
                hVar.j0(true);
            }
            i iVar = this.f1680b;
            if (iVar != null) {
                iVar.a(i10);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (hVar != null) {
                hVar.j0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        @x0(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.h hVar = AppCompatDelegateImpl.this.M0(0, true).f1652j;
            if (hVar != null) {
                super.onProvideKeyboardShortcuts(list, hVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.j, android.view.Window.Callback
        @x0(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (AppCompatDelegateImpl.this.I() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    private class q extends r {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f1685c;

        q(@o0 Context context) {
            super();
            this.f1685c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        public int c() {
            return l.a(this.f1685c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        public void e() {
            AppCompatDelegateImpl.this.h();
        }
    }

    @c1({c1.a.LIBRARY})
    @m1
    abstract class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f1687a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                r.this.e();
            }
        }

        r() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f1687a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f1637x.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1687a = null;
            }
        }

        @q0
        abstract IntentFilter b();

        abstract int c();

        boolean d() {
            return this.f1687a != null;
        }

        abstract void e();

        void f() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f1687a == null) {
                this.f1687a = new a();
            }
            AppCompatDelegateImpl.this.f1637x.registerReceiver(this.f1687a, intentFilterB);
        }
    }

    private class s extends r {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z f1690c;

        s(@o0 z zVar) {
            super();
            this.f1690c = zVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        public int c() {
            return this.f1690c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.r
        public void e() {
            AppCompatDelegateImpl.this.h();
        }
    }

    private class t extends ContentFrameLayout {
        public t(Context context) {
            super(context, null);
        }

        private boolean j(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.z0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !j((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.u0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(e.a.b(getContext(), i10));
        }
    }

    private final class u implements o.a {
        u() {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public void b(@o0 androidx.appcompat.view.menu.h hVar, boolean z10) {
            androidx.appcompat.view.menu.h hVarG = hVar.G();
            boolean z11 = hVarG != hVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z11) {
                hVar = hVarG;
            }
            PanelFeatureState panelFeatureStateE0 = appCompatDelegateImpl.E0(hVar);
            if (panelFeatureStateE0 != null) {
                if (!z11) {
                    AppCompatDelegateImpl.this.v0(panelFeatureStateE0, z10);
                } else {
                    AppCompatDelegateImpl.this.r0(panelFeatureStateE0.f1643a, panelFeatureStateE0, hVarG);
                    AppCompatDelegateImpl.this.v0(panelFeatureStateE0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.o.a
        public boolean c(@o0 androidx.appcompat.view.menu.h hVar) {
            Window.Callback callback;
            if (hVar != hVar.G()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f1636w2 || (callback = appCompatDelegateImpl.f1639y.getCallback()) == null || AppCompatDelegateImpl.this.H2) {
                return true;
            }
            callback.onMenuOpened(108, hVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.c cVar) {
        this(activity, null, cVar, activity);
    }

    private void C0() {
        if (this.Y) {
            return;
        }
        this.Z = x0();
        CharSequence charSequenceO0 = O0();
        if (!TextUtils.isEmpty(charSequenceO0)) {
            n0 n0Var = this.E;
            if (n0Var != null) {
                n0Var.i(charSequenceO0);
            } else {
                ActionBar actionBar = this.B;
                if (actionBar != null) {
                    actionBar.B0(charSequenceO0);
                } else {
                    TextView textView = this.f1632p0;
                    if (textView != null) {
                        textView.setText(charSequenceO0);
                    }
                }
            }
        }
        n0();
        this.Y = true;
        PanelFeatureState panelFeatureStateM0 = M0(0, false);
        if (this.H2 || panelFeatureStateM0.f1652j != null) {
            return;
        }
        U0(108);
    }

    private void D0() {
        if (this.f1639y == null) {
            Object obj = this.f1635w;
            if (obj instanceof Activity) {
                o0(((Activity) obj).getWindow());
            }
        }
        if (this.f1639y == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @o0
    private static Configuration F0(@o0 Configuration configuration, @q0 Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            m.a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & g0.f79620a;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & g0.f79620a)) {
                configuration3.screenLayout |= i33 & g0.f79620a;
            }
            n.a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    private int H0(Context context) {
        if (!this.M2 && (this.f1635w instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1635w.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.L2 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.L2 = 0;
            }
        }
        this.M2 = true;
        return this.L2;
    }

    private r I0(@o0 Context context) {
        if (this.O2 == null) {
            this.O2 = new q(context);
        }
        return this.O2;
    }

    private r K0(@o0 Context context) {
        if (this.N2 == null) {
            this.N2 = new s(z.a(context));
        }
        return this.N2;
    }

    private void Q0() {
        C0();
        if (this.f1636w2 && this.B == null) {
            Object obj = this.f1635w;
            if (obj instanceof Activity) {
                this.B = new a0((Activity) this.f1635w, this.f1638x2);
            } else if (obj instanceof Dialog) {
                this.B = new a0((Dialog) this.f1635w);
            }
            ActionBar actionBar = this.B;
            if (actionBar != null) {
                actionBar.X(this.S2);
            }
        }
    }

    private boolean R0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f1651i;
        if (view != null) {
            panelFeatureState.f1650h = view;
            return true;
        }
        if (panelFeatureState.f1652j == null) {
            return false;
        }
        if (this.G == null) {
            this.G = new u();
        }
        View view2 = (View) panelFeatureState.c(this.G);
        panelFeatureState.f1650h = view2;
        return view2 != null;
    }

    private boolean S0(PanelFeatureState panelFeatureState) {
        panelFeatureState.h(G0());
        panelFeatureState.f1649g = new t(panelFeatureState.f1654l);
        panelFeatureState.f1645c = 81;
        return true;
    }

    private boolean T0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f1637x;
        int i10 = panelFeatureState.f1643a;
        if ((i10 == 0 || i10 == 108) && this.E != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(a.b.f95559j, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(a.b.f95565k, typedValue, true);
            } else {
                theme.resolveAttribute(a.b.f95565k, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.h hVar = new androidx.appcompat.view.menu.h(context);
        hVar.Y(this);
        panelFeatureState.g(hVar);
        return true;
    }

    private void U0(int i10) {
        this.Q2 = (1 << i10) | this.Q2;
        if (this.P2) {
            return;
        }
        y1.w1(this.f1639y.getDecorView(), this.R2);
        this.P2 = true;
    }

    private boolean Y0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM0 = M0(i10, true);
        if (panelFeatureStateM0.f1657o) {
            return false;
        }
        return i1(panelFeatureStateM0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b1(int i10, KeyEvent keyEvent) {
        boolean zI1;
        AudioManager audioManager;
        n0 n0Var;
        if (this.H != null) {
            return false;
        }
        boolean zG = true;
        PanelFeatureState panelFeatureStateM0 = M0(i10, true);
        if (i10 != 0 || (n0Var = this.E) == null || !n0Var.a() || ViewConfiguration.get(this.f1637x).hasPermanentMenuKey()) {
            boolean z10 = panelFeatureStateM0.f1657o;
            if (z10 || panelFeatureStateM0.f1656n) {
                v0(panelFeatureStateM0, true);
                zG = z10;
            } else if (panelFeatureStateM0.f1655m) {
                if (panelFeatureStateM0.f1660r) {
                    panelFeatureStateM0.f1655m = false;
                    zI1 = i1(panelFeatureStateM0, keyEvent);
                } else {
                    zI1 = true;
                }
                if (zI1) {
                    f1(panelFeatureStateM0, keyEvent);
                }
            } else {
                zG = false;
            }
        } else if (this.E.d()) {
            zG = this.E.g();
        } else if (!this.H2 && i1(panelFeatureStateM0, keyEvent)) {
            zG = this.E.c();
        }
        if (zG && (audioManager = (AudioManager) this.f1637x.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zG;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f1(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f1657o || this.H2) {
            return;
        }
        if (panelFeatureState.f1643a == 0 && (this.f1637x.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f1639y.getCallback();
        if (callback != null && !callback.onMenuOpened(panelFeatureState.f1643a, panelFeatureState.f1652j)) {
            v0(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1637x.getSystemService("window");
        if (windowManager == null || !i1(panelFeatureState, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = panelFeatureState.f1649g;
        if (viewGroup != null && !panelFeatureState.f1659q) {
            View view = panelFeatureState.f1651i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i10 = -1;
            }
            panelFeatureState.f1656n = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f1646d, panelFeatureState.f1647e, 1002, 8519680, -3);
            layoutParams2.gravity = panelFeatureState.f1645c;
            layoutParams2.windowAnimations = panelFeatureState.f1648f;
            windowManager.addView(panelFeatureState.f1649g, layoutParams2);
            panelFeatureState.f1657o = true;
            if (panelFeatureState.f1643a != 0) {
                v1();
                return;
            }
            return;
        }
        if (viewGroup == null) {
            S0(panelFeatureState);
            if (panelFeatureState.f1649g == null) {
                return;
            }
        } else if (panelFeatureState.f1659q && viewGroup.getChildCount() > 0) {
            panelFeatureState.f1649g.removeAllViews();
        }
        if (!R0(panelFeatureState) || !panelFeatureState.d()) {
            panelFeatureState.f1659q = true;
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f1650h.getLayoutParams();
        if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
        }
        panelFeatureState.f1649g.setBackgroundResource(panelFeatureState.f1644b);
        ViewParent parent = panelFeatureState.f1650h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(panelFeatureState.f1650h);
        }
        panelFeatureState.f1649g.addView(panelFeatureState.f1650h, layoutParams3);
        if (!panelFeatureState.f1650h.hasFocus()) {
            panelFeatureState.f1650h.requestFocus();
        }
        i10 = -2;
        panelFeatureState.f1656n = false;
        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f1646d, panelFeatureState.f1647e, 1002, 8519680, -3);
        layoutParams22.gravity = panelFeatureState.f1645c;
        layoutParams22.windowAnimations = panelFeatureState.f1648f;
        windowManager.addView(panelFeatureState.f1649g, layoutParams22);
        panelFeatureState.f1657o = true;
        if (panelFeatureState.f1643a != 0) {
        }
    }

    private boolean h1(PanelFeatureState panelFeatureState, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.h hVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f1655m || i1(panelFeatureState, keyEvent)) && (hVar = panelFeatureState.f1652j) != null) {
            zPerformShortcut = hVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.E == null) {
            v0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean i1(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        n0 n0Var;
        n0 n0Var2;
        n0 n0Var3;
        n0 n0Var4;
        if (!this.H2) {
            if (panelFeatureState.f1655m) {
                return true;
            }
            PanelFeatureState panelFeatureState2 = this.D2;
            if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
                v0(panelFeatureState2, false);
            }
            Window.Callback callback = this.f1639y.getCallback();
            if (callback != null) {
                panelFeatureState.f1651i = callback.onCreatePanelView(panelFeatureState.f1643a);
            }
            int i10 = panelFeatureState.f1643a;
            boolean z10 = i10 == 0 || i10 == 108;
            if (z10 && (n0Var4 = this.E) != null) {
                n0Var4.j();
            }
            if (panelFeatureState.f1651i == null && (!z10 || !(this.B instanceof w))) {
                androidx.appcompat.view.menu.h hVar = panelFeatureState.f1652j;
                if (hVar == null || panelFeatureState.f1660r) {
                    if (hVar == null) {
                        T0(panelFeatureState);
                        if (panelFeatureState.f1652j != null) {
                            if (z10 && (n0Var2 = this.E) != null) {
                                if (this.F == null) {
                                    this.F = new j();
                                }
                                n0Var2.h(panelFeatureState.f1652j, this.F);
                            }
                            panelFeatureState.f1652j.n0();
                            if (callback.onCreatePanelMenu(panelFeatureState.f1643a, panelFeatureState.f1652j)) {
                                panelFeatureState.f1660r = false;
                            } else {
                                panelFeatureState.g(null);
                                if (z10 && (n0Var = this.E) != null) {
                                    n0Var.h(null, this.F);
                                }
                            }
                        }
                    }
                }
                panelFeatureState.f1652j.n0();
                Bundle bundle = panelFeatureState.f1663u;
                if (bundle != null) {
                    panelFeatureState.f1652j.U(bundle);
                    panelFeatureState.f1663u = null;
                }
                if (!callback.onPreparePanel(0, panelFeatureState.f1651i, panelFeatureState.f1652j)) {
                    if (z10 && (n0Var3 = this.E) != null) {
                        n0Var3.h(null, this.F);
                    }
                    panelFeatureState.f1652j.m0();
                    return false;
                }
                boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
                panelFeatureState.f1658p = z11;
                panelFeatureState.f1652j.setQwertyMode(z11);
                panelFeatureState.f1652j.m0();
            }
            panelFeatureState.f1655m = true;
            panelFeatureState.f1656n = false;
            this.D2 = panelFeatureState;
            return true;
        }
        return false;
    }

    private void j1(boolean z10) {
        n0 n0Var = this.E;
        if (n0Var == null || !n0Var.a() || (ViewConfiguration.get(this.f1637x).hasPermanentMenuKey() && !this.E.m())) {
            PanelFeatureState panelFeatureStateM0 = M0(0, true);
            panelFeatureStateM0.f1659q = true;
            v0(panelFeatureStateM0, false);
            f1(panelFeatureStateM0, null);
            return;
        }
        Window.Callback callback = this.f1639y.getCallback();
        if (this.E.d() && z10) {
            this.E.g();
            if (this.H2) {
                return;
            }
            callback.onPanelClosed(108, M0(0, true).f1652j);
            return;
        }
        if (callback == null || this.H2) {
            return;
        }
        if (this.P2 && (this.Q2 & 1) != 0) {
            this.f1639y.getDecorView().removeCallbacks(this.R2);
            this.R2.run();
        }
        PanelFeatureState panelFeatureStateM02 = M0(0, true);
        androidx.appcompat.view.menu.h hVar = panelFeatureStateM02.f1652j;
        if (hVar == null || panelFeatureStateM02.f1660r || !callback.onPreparePanel(0, panelFeatureStateM02.f1651i, hVar)) {
            return;
        }
        callback.onMenuOpened(108, panelFeatureStateM02.f1652j);
        this.E.c();
    }

    private int k1(int i10) {
        if (i10 == 8) {
            return 108;
        }
        if (i10 == 9) {
            return 109;
        }
        return i10;
    }

    private boolean l0(boolean z10) {
        return m0(z10, true);
    }

    private boolean m0(boolean z10, boolean z11) {
        if (this.H2) {
            return false;
        }
        int iQ0 = q0();
        int iV0 = V0(this.f1637x, iQ0);
        androidx.core.os.p pVarP0 = Build.VERSION.SDK_INT < 33 ? p0(this.f1637x) : null;
        if (!z11 && pVarP0 != null) {
            pVarP0 = L0(this.f1637x.getResources().getConfiguration());
        }
        boolean zU1 = u1(iV0, pVarP0, z10);
        if (iQ0 == 0) {
            K0(this.f1637x).f();
        } else {
            r rVar = this.N2;
            if (rVar != null) {
                rVar.a();
            }
        }
        if (iQ0 == 3) {
            I0(this.f1637x).f();
            return zU1;
        }
        r rVar2 = this.O2;
        if (rVar2 != null) {
            rVar2.a();
        }
        return zU1;
    }

    private void n0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.Z.findViewById(R.id.content);
        View decorView = this.f1639y.getDecorView();
        contentFrameLayout.i(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1637x.obtainStyledAttributes(a.m.S0);
        typedArrayObtainStyledAttributes.getValue(a.m.f96223n3, contentFrameLayout.f());
        typedArrayObtainStyledAttributes.getValue(a.m.f96231o3, contentFrameLayout.g());
        if (typedArrayObtainStyledAttributes.hasValue(a.m.f96206l3)) {
            typedArrayObtainStyledAttributes.getValue(a.m.f96206l3, contentFrameLayout.d());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.m.f96215m3)) {
            typedArrayObtainStyledAttributes.getValue(a.m.f96215m3, contentFrameLayout.e());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.m.f96188j3)) {
            typedArrayObtainStyledAttributes.getValue(a.m.f96188j3, contentFrameLayout.b());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a.m.f96197k3)) {
            typedArrayObtainStyledAttributes.getValue(a.m.f96197k3, contentFrameLayout.c());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void o0(@o0 Window window) {
        if (this.f1639y != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof p) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        p pVar = new p(callback);
        this.f1641z = pVar;
        window.setCallback(pVar);
        w1 w1VarF = w1.F(this.f1637x, null, f1628b3);
        Drawable drawableI = w1VarF.i(0);
        if (drawableI != null) {
            window.setBackgroundDrawable(drawableI);
        }
        w1VarF.I();
        this.f1639y = window;
        if (Build.VERSION.SDK_INT < 33 || this.X2 != null) {
            return;
        }
        e0(null);
    }

    private boolean o1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f1639y.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int q0() {
        int i10 = this.J2;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.v();
    }

    private void r1() {
        if (this.Y) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @q0
    private AppCompatActivity s1() {
        for (Context baseContext = this.f1637x; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void t0() {
        r rVar = this.N2;
        if (rVar != null) {
            rVar.a();
        }
        r rVar2 = this.O2;
        if (rVar2 != null) {
            rVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t1(Configuration configuration) {
        Activity activity = (Activity) this.f1635w;
        if (activity instanceof androidx.lifecycle.o0) {
            if (((androidx.lifecycle.o0) activity).getLifecycle().d().c(d0.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.G2 || this.H2) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean u1(int i10, @q0 androidx.core.os.p pVar, boolean z10) {
        boolean z11;
        Configuration configurationW0 = w0(this.f1637x, i10, pVar, null, false);
        int iH0 = H0(this.f1637x);
        Configuration configuration = this.I2;
        if (configuration == null) {
            configuration = this.f1637x.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationW0.uiMode & 48;
        androidx.core.os.p pVarL0 = L0(configuration);
        androidx.core.os.p pVarL02 = pVar == null ? null : L0(configurationW0);
        int i13 = i11 != i12 ? 512 : 0;
        if (pVarL02 != null && !pVarL0.equals(pVarL02)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iH0) & i13) != 0 && z10 && this.F2 && (f1629c3 || this.G2)) {
            Object obj = this.f1635w;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.f1635w).getWindow().getDecorView().setLayoutDirection(configurationW0.getLayoutDirection());
                }
                androidx.core.app.b.i((Activity) this.f1635w);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            w1(i12, pVarL02, (i13 & iH0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f1635w;
            if (obj2 instanceof AppCompatActivity) {
                if ((i13 & 512) != 0) {
                    ((AppCompatActivity) obj2).onNightModeChanged(i10);
                }
                if ((i13 & 4) != 0) {
                    ((AppCompatActivity) this.f1635w).onLocalesChanged(pVar);
                }
            }
        }
        if (pVarL02 != null) {
            m1(L0(this.f1637x.getResources().getConfiguration()));
        }
        return z12;
    }

    @o0
    private Configuration w0(@o0 Context context, int i10, @q0 androidx.core.os.p pVar, @q0 Configuration configuration, boolean z10) {
        int i11 = i10 != 1 ? i10 != 2 ? z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (pVar != null) {
            l1(configuration2, pVar);
        }
        return configuration2;
    }

    private void w1(int i10, @q0 androidx.core.os.p pVar, boolean z10, @q0 Configuration configuration) {
        Resources resources = this.f1637x.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (pVar != null) {
            l1(configuration2, pVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.K2;
        if (i11 != 0) {
            this.f1637x.setTheme(i11);
            this.f1637x.getTheme().applyStyle(this.K2, true);
        }
        if (z10 && (this.f1635w instanceof Activity)) {
            t1(configuration2);
        }
    }

    private ViewGroup x0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1637x.obtainStyledAttributes(a.m.S0);
        if (!typedArrayObtainStyledAttributes.hasValue(a.m.f96161g3)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.m.f96239p3, false)) {
            T(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(a.m.f96161g3, false)) {
            T(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.m.f96170h3, false)) {
            T(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a.m.f96179i3, false)) {
            T(10);
        }
        this.f1642z2 = typedArrayObtainStyledAttributes.getBoolean(a.m.T0, false);
        typedArrayObtainStyledAttributes.recycle();
        D0();
        this.f1639y.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1637x);
        if (this.A2) {
            viewGroup = this.f1640y2 ? (ViewGroup) layoutInflaterFrom.inflate(a.j.f95891w, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(a.j.f95890v, (ViewGroup) null);
        } else if (this.f1642z2) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(a.j.f95881m, (ViewGroup) null);
            this.f1638x2 = false;
            this.f1636w2 = false;
        } else if (this.f1636w2) {
            TypedValue typedValue = new TypedValue();
            this.f1637x.getTheme().resolveAttribute(a.b.f95559j, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f1637x, typedValue.resourceId) : this.f1637x).inflate(a.j.f95892x, (ViewGroup) null);
            n0 n0Var = (n0) viewGroup.findViewById(a.g.f95852x);
            this.E = n0Var;
            n0Var.e(this.f1639y.getCallback());
            if (this.f1638x2) {
                this.E.t(109);
            }
            if (this.Q1) {
                this.E.t(2);
            }
            if (this.f1634p2) {
                this.E.t(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb2.append(this.f1636w2);
            sb2.append(", windowActionBarOverlay: ");
            sb2.append(this.f1638x2);
            sb2.append(", android:windowIsFloating: ");
            sb2.append(this.f1642z2);
            sb2.append(", windowActionModeOverlay: ");
            sb2.append(this.f1640y2);
            sb2.append(", windowNoTitle: ");
            throw new IllegalArgumentException(androidx.appcompat.app.h.a(sb2, this.A2, " }"));
        }
        y1.l2(viewGroup, new c());
        if (this.E == null) {
            this.f1632p0 = (TextView) viewGroup.findViewById(a.g.f95843s0);
        }
        k2.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(a.g.f95808b);
        ViewGroup viewGroup2 = (ViewGroup) this.f1639y.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f1639y.setContentView(viewGroup);
        contentFrameLayout.h(new e());
        return viewGroup;
    }

    private void y1(View view) {
        view.setBackgroundColor((y1.H0(view) & 8192) != 0 ? androidx.core.content.e.getColor(this.f1637x, a.d.f95662g) : androidx.core.content.e.getColor(this.f1637x, a.d.f95660f));
    }

    void A0(int i10) {
        PanelFeatureState panelFeatureStateM0 = M0(i10, true);
        if (panelFeatureStateM0.f1652j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM0.f1652j.W(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM0.f1663u = bundle;
            }
            panelFeatureStateM0.f1652j.n0();
            panelFeatureStateM0.f1652j.clear();
        }
        panelFeatureStateM0.f1660r = true;
        panelFeatureStateM0.f1659q = true;
        if ((i10 == 108 || i10 == 0) && this.E != null) {
            PanelFeatureState panelFeatureStateM02 = M0(0, false);
            panelFeatureStateM02.f1655m = false;
            i1(panelFeatureStateM02, null);
        }
    }

    void B0() {
        l2 l2Var = this.Q;
        if (l2Var != null) {
            l2Var.d();
        }
    }

    @Override // androidx.appcompat.app.f
    public ActionBar C() {
        Q0();
        return this.B;
    }

    @Override // androidx.appcompat.app.f
    public boolean D(int i10) {
        int iK1 = k1(i10);
        return (iK1 != 1 ? iK1 != 2 ? iK1 != 5 ? iK1 != 10 ? iK1 != 108 ? iK1 != 109 ? false : this.f1638x2 : this.f1636w2 : this.f1640y2 : this.f1634p2 : this.Q1 : this.A2) || this.f1639y.hasFeature(i10);
    }

    @Override // androidx.appcompat.app.f
    public void E() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1637x);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            boolean z10 = layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl;
        }
    }

    PanelFeatureState E0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.C2;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
            if (panelFeatureState != null && panelFeatureState.f1652j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public void F() {
        if (this.B == null || C().D()) {
            return;
        }
        U0(0);
    }

    final Context G0() {
        ActionBar actionBarC = C();
        Context contextA = actionBarC != null ? actionBarC.A() : null;
        return contextA == null ? this.f1637x : contextA;
    }

    @Override // androidx.appcompat.app.f
    public boolean I() {
        return this.X;
    }

    @Override // androidx.appcompat.app.f
    public void J(Configuration configuration) {
        ActionBar actionBarC;
        if (this.f1636w2 && this.Y && (actionBarC = C()) != null) {
            actionBarC.I(configuration);
        }
        androidx.appcompat.widget.s.b().g(this.f1637x);
        this.I2 = new Configuration(this.f1637x.getResources().getConfiguration());
        m0(false, false);
    }

    @c1({c1.a.LIBRARY})
    @o0
    @m1
    final r J0() {
        return K0(this.f1637x);
    }

    @Override // androidx.appcompat.app.f
    public void K(Bundle bundle) {
        String strD;
        this.F2 = true;
        m0(false, true);
        D0();
        Object obj = this.f1635w;
        if (obj instanceof Activity) {
            try {
                strD = androidx.core.app.t.d((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strD = null;
            }
            if (strD != null) {
                ActionBar actionBar = this.B;
                if (actionBar == null) {
                    this.S2 = true;
                } else {
                    actionBar.X(true);
                }
            }
            androidx.appcompat.app.f.e(this);
        }
        this.I2 = new Configuration(this.f1637x.getResources().getConfiguration());
        this.G2 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void L() {
        if (this.f1635w instanceof Activity) {
            androidx.appcompat.app.f.R(this);
        }
        if (this.P2) {
            this.f1639y.getDecorView().removeCallbacks(this.R2);
        }
        this.H2 = true;
        if (this.J2 != -100) {
            Object obj = this.f1635w;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                Z2.put(this.f1635w.getClass().getName(), Integer.valueOf(this.J2));
            } else {
                Z2.remove(this.f1635w.getClass().getName());
            }
        }
        ActionBar actionBar = this.B;
        if (actionBar != null) {
            actionBar.J();
        }
        t0();
    }

    androidx.core.os.p L0(Configuration configuration) {
        return m.b(configuration);
    }

    @Override // androidx.appcompat.app.f
    public void M(Bundle bundle) {
        C0();
    }

    protected PanelFeatureState M0(int i10, boolean z10) {
        PanelFeatureState[] panelFeatureStateArr = this.C2;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i10) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i10 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.C2 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i10);
        panelFeatureStateArr[i10] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.f
    public void N() {
        ActionBar actionBarC = C();
        if (actionBarC != null) {
            actionBarC.u0(true);
        }
    }

    ViewGroup N0() {
        return this.Z;
    }

    @Override // androidx.appcompat.app.f
    public void O(Bundle bundle) {
    }

    final CharSequence O0() {
        Object obj = this.f1635w;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.D;
    }

    @Override // androidx.appcompat.app.f
    public void P() {
        m0(true, false);
    }

    final Window.Callback P0() {
        return this.f1639y.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void Q() {
        ActionBar actionBarC = C();
        if (actionBarC != null) {
            actionBarC.u0(false);
        }
    }

    @Override // androidx.appcompat.app.f
    public boolean T(int i10) {
        int iK1 = k1(i10);
        if (this.A2 && iK1 == 108) {
            return false;
        }
        if (this.f1636w2 && iK1 == 1) {
            this.f1636w2 = false;
        }
        if (iK1 == 1) {
            r1();
            this.A2 = true;
            return true;
        }
        if (iK1 == 2) {
            r1();
            this.Q1 = true;
            return true;
        }
        if (iK1 == 5) {
            r1();
            this.f1634p2 = true;
            return true;
        }
        if (iK1 == 10) {
            r1();
            this.f1640y2 = true;
            return true;
        }
        if (iK1 == 108) {
            r1();
            this.f1636w2 = true;
            return true;
        }
        if (iK1 != 109) {
            return this.f1639y.requestFeature(iK1);
        }
        r1();
        this.f1638x2 = true;
        return true;
    }

    int V0(@o0 Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return K0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return I0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    boolean W0() {
        boolean z10 = this.E2;
        this.E2 = false;
        PanelFeatureState panelFeatureStateM0 = M0(0, false);
        if (!panelFeatureStateM0.f1657o) {
            androidx.appcompat.view.b bVar = this.H;
            if (bVar != null) {
                bVar.c();
                return true;
            }
            ActionBar actionBarC = C();
            if (actionBarC == null || !actionBarC.m()) {
                return false;
            }
        } else if (!z10) {
            v0(panelFeatureStateM0, true);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.app.f
    public void X(int i10) {
        C0();
        ViewGroup viewGroup = (ViewGroup) this.Z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1637x).inflate(i10, viewGroup);
        this.f1641z.c(this.f1639y.getCallback());
    }

    boolean X0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.E2 = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            Y0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void Y(View view) {
        C0();
        ViewGroup viewGroup = (ViewGroup) this.Z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f1641z.c(this.f1639y.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public void Z(View view, ViewGroup.LayoutParams layoutParams) {
        C0();
        ViewGroup viewGroup = (ViewGroup) this.Z.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f1641z.c(this.f1639y.getCallback());
    }

    boolean Z0(int i10, KeyEvent keyEvent) {
        ActionBar actionBarC = C();
        if (actionBarC == null || !actionBarC.K(i10, keyEvent)) {
            PanelFeatureState panelFeatureState = this.D2;
            if (panelFeatureState == null || !h1(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
                if (this.D2 == null) {
                    PanelFeatureState panelFeatureStateM0 = M0(0, true);
                    i1(panelFeatureStateM0, keyEvent);
                    boolean zH1 = h1(panelFeatureStateM0, keyEvent.getKeyCode(), keyEvent, 1);
                    panelFeatureStateM0.f1655m = false;
                    if (zH1) {
                    }
                }
                return false;
            }
            PanelFeatureState panelFeatureState2 = this.D2;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f1656n = true;
                return true;
            }
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.h.a
    public boolean a(@o0 androidx.appcompat.view.menu.h hVar, @o0 MenuItem menuItem) {
        PanelFeatureState panelFeatureStateE0;
        Window.Callback callback = this.f1639y.getCallback();
        if (callback == null || this.H2 || (panelFeatureStateE0 = E0(hVar.G())) == null) {
            return false;
        }
        return callback.onMenuItemSelected(panelFeatureStateE0.f1643a, menuItem);
    }

    boolean a1(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                b1(0, keyEvent);
                return true;
            }
        } else if (W0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.h.a
    public void b(@o0 androidx.appcompat.view.menu.h hVar) {
        j1(true);
    }

    @Override // androidx.appcompat.app.f
    public void b0(boolean z10) {
        this.X = z10;
    }

    void c1(int i10) {
        ActionBar actionBarC;
        if (i10 != 108 || (actionBarC = C()) == null) {
            return;
        }
        actionBarC.n(true);
    }

    @Override // androidx.appcompat.app.f
    public void d0(int i10) {
        if (this.J2 != i10) {
            this.J2 = i10;
            if (this.F2) {
                h();
            }
        }
    }

    void d1(int i10) {
        if (i10 == 108) {
            ActionBar actionBarC = C();
            if (actionBarC != null) {
                actionBarC.n(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            PanelFeatureState panelFeatureStateM0 = M0(i10, true);
            if (panelFeatureStateM0.f1657o) {
                v0(panelFeatureStateM0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @Override // androidx.appcompat.app.f
    @x0(33)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e0(@q0 OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.X2;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.Y2) != null) {
            o.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.Y2 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f1635w;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.X2 = onBackInvokedDispatcher;
            } else {
                this.X2 = o.a((Activity) this.f1635w);
            }
        }
        v1();
    }

    void e1(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.f
    public void f(View view, ViewGroup.LayoutParams layoutParams) {
        C0();
        ((ViewGroup) this.Z.findViewById(R.id.content)).addView(view, layoutParams);
        this.f1641z.c(this.f1639y.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public void f0(Toolbar toolbar) {
        if (this.f1635w instanceof Activity) {
            ActionBar actionBarC = C();
            if (actionBarC instanceof a0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.C = null;
            if (actionBarC != null) {
                actionBarC.J();
            }
            this.B = null;
            if (toolbar != null) {
                w wVar = new w(toolbar, O0(), this.f1641z);
                this.B = wVar;
                this.f1641z.e(wVar.f1809k);
                toolbar.s0(true);
            } else {
                this.f1641z.e(null);
            }
            F();
        }
    }

    @Override // androidx.appcompat.app.f
    boolean g() {
        if (androidx.appcompat.app.f.G(this.f1637x) && androidx.appcompat.app.f.A() != null && !androidx.appcompat.app.f.A().equals(androidx.appcompat.app.f.B())) {
            k(this.f1637x);
        }
        return m0(true, true);
    }

    @Override // androidx.appcompat.app.f
    public void g0(@h1 int i10) {
        this.K2 = i10;
    }

    final ActionBar g1() {
        return this.B;
    }

    @Override // androidx.appcompat.app.f
    public boolean h() {
        return m0(true, true);
    }

    @Override // androidx.appcompat.app.f
    public final void h0(CharSequence charSequence) {
        this.D = charSequence;
        n0 n0Var = this.E;
        if (n0Var != null) {
            n0Var.i(charSequence);
            return;
        }
        ActionBar actionBar = this.B;
        if (actionBar != null) {
            actionBar.B0(charSequence);
            return;
        }
        TextView textView = this.f1632p0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.view.b i0(@o0 b.a aVar) {
        androidx.appcompat.app.c cVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.H;
        if (bVar != null) {
            bVar.c();
        }
        k kVar = new k(aVar);
        ActionBar actionBarC = C();
        if (actionBarC != null) {
            androidx.appcompat.view.b bVarD0 = actionBarC.D0(kVar);
            this.H = bVarD0;
            if (bVarD0 != null && (cVar = this.A) != null) {
                cVar.onSupportActionModeStarted(bVarD0);
            }
        }
        if (this.H == null) {
            this.H = q1(kVar);
        }
        v1();
        return this.H;
    }

    void l1(Configuration configuration, @o0 androidx.core.os.p pVar) {
        m.d(configuration, pVar);
    }

    @Override // androidx.appcompat.app.f
    @androidx.annotation.i
    @o0
    public Context m(@o0 Context context) {
        Context context2;
        this.F2 = true;
        int iV0 = V0(context, q0());
        if (androidx.appcompat.app.f.G(context)) {
            androidx.appcompat.app.f.k0(context);
        }
        androidx.core.os.p pVarP0 = p0(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(w0(context2, iV0, pVarP0, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(w0(context2, iV0, pVarP0, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f1629c3) {
            return context2;
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationW0 = w0(context2, iV0, pVarP0, !configuration2.equals(configuration3) ? F0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, a.l.f95933b4);
        dVar.a(configurationW0);
        try {
            if (context2.getTheme() != null) {
                i.g.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return dVar;
    }

    void m1(androidx.core.os.p pVar) {
        m.c(pVar);
    }

    final boolean n1() {
        ViewGroup viewGroup;
        return this.Y && (viewGroup = this.Z) != null && viewGroup.isLaidOut();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return r(view, str, context, attributeSet);
    }

    @q0
    androidx.core.os.p p0(@o0 Context context) {
        androidx.core.os.p pVarA;
        if (Build.VERSION.SDK_INT >= 33 || (pVarA = androidx.appcompat.app.f.A()) == null) {
            return null;
        }
        androidx.core.os.p pVarL0 = L0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.p pVarC = androidx.appcompat.app.t.c(pVarA, pVarL0);
        return pVarC.j() ? pVarL0 : pVarC;
    }

    boolean p1() {
        return this.X2 != null && (M0(0, false).f1657o || this.H != null);
    }

    androidx.appcompat.view.b q1(@o0 b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.c cVar;
        B0();
        androidx.appcompat.view.b bVar = this.H;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof k)) {
            aVar = new k(aVar);
        }
        androidx.appcompat.app.c cVar2 = this.A;
        if (cVar2 == null || this.H2) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = cVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.H = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.I == null) {
                if (this.f1642z2) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1637x.getTheme();
                    theme.resolveAttribute(a.b.f95559j, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f1637x.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f1637x, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f1637x;
                    }
                    this.I = new ActionBarContextView(dVar, null);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, a.b.f95638y);
                    this.L = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    this.L.setContentView(this.I);
                    this.L.setWidth(-1);
                    dVar.getTheme().resolveAttribute(a.b.f95523d, typedValue, true);
                    this.I.p(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.L.setHeight(-2);
                    this.M = new f();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.Z.findViewById(a.g.f95828l);
                    if (viewStubCompat != null) {
                        viewStubCompat.f(LayoutInflater.from(G0()));
                        this.I = (ActionBarContextView) viewStubCompat.d();
                    }
                }
            }
            if (this.I != null) {
                B0();
                this.I.y();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.I.getContext(), this.I, aVar, this.L == null);
                if (aVar.a(eVar, eVar.e())) {
                    eVar.k();
                    this.I.v(eVar);
                    this.H = eVar;
                    if (n1()) {
                        this.I.setAlpha(0.0f);
                        l2 l2VarH = y1.h(this.I);
                        l2VarH.b(1.0f);
                        this.Q = l2VarH;
                        l2VarH.t(new g());
                    } else {
                        this.I.setAlpha(1.0f);
                        this.I.setVisibility(0);
                        if (this.I.getParent() instanceof View) {
                            y1.C1((View) this.I.getParent());
                        }
                    }
                    if (this.L != null) {
                        this.f1639y.getDecorView().post(this.M);
                    }
                } else {
                    this.H = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.H;
        if (bVar2 != null && (cVar = this.A) != null) {
            cVar.onSupportActionModeStarted(bVar2);
        }
        v1();
        return this.H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.f
    public View r(View view, String str, @o0 Context context, @o0 AttributeSet attributeSet) {
        boolean z10;
        if (this.V2 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f1637x.obtainStyledAttributes(a.m.S0);
            String string = typedArrayObtainStyledAttributes.getString(a.m.f96152f3);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.V2 = new androidx.appcompat.app.r();
            } else {
                try {
                    this.V2 = (androidx.appcompat.app.r) this.f1637x.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.V2 = new androidx.appcompat.app.r();
                }
            }
        }
        boolean z11 = f1627a3;
        boolean zO1 = false;
        if (z11) {
            if (this.W2 == null) {
                this.W2 = new androidx.appcompat.app.s();
            }
            if (this.W2.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zO1 = o1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zO1 = true;
                }
                z10 = zO1;
            }
        } else {
            z10 = zO1;
        }
        androidx.appcompat.app.r rVar = this.V2;
        j2.d();
        return rVar.r(view, str, context, attributeSet, z10, z11, true, false);
    }

    void r0(int i10, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i10 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.C2;
                if (i10 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i10];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f1652j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f1657o) && !this.H2) {
            this.f1641z.d(this.f1639y.getCallback(), i10, menu);
        }
    }

    @Override // androidx.appcompat.app.f
    @q0
    public <T extends View> T s(@androidx.annotation.d0 int i10) {
        C0();
        return (T) this.f1639y.findViewById(i10);
    }

    void s0(@o0 androidx.appcompat.view.menu.h hVar) {
        if (this.B2) {
            return;
        }
        this.B2 = true;
        this.E.v();
        Window.Callback callback = this.f1639y.getCallback();
        if (callback != null && !this.H2) {
            callback.onPanelClosed(108, hVar);
        }
        this.B2 = false;
    }

    @Override // androidx.appcompat.app.f
    public Context u() {
        return this.f1637x;
    }

    void u0(int i10) {
        v0(M0(i10, true), true);
    }

    void v0(PanelFeatureState panelFeatureState, boolean z10) {
        ViewGroup viewGroup;
        n0 n0Var;
        if (z10 && panelFeatureState.f1643a == 0 && (n0Var = this.E) != null && n0Var.d()) {
            s0(panelFeatureState.f1652j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1637x.getSystemService("window");
        if (windowManager != null && panelFeatureState.f1657o && (viewGroup = panelFeatureState.f1649g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                r0(panelFeatureState.f1643a, panelFeatureState, null);
            }
        }
        panelFeatureState.f1655m = false;
        panelFeatureState.f1656n = false;
        panelFeatureState.f1657o = false;
        panelFeatureState.f1650h = null;
        panelFeatureState.f1659q = true;
        if (this.D2 == panelFeatureState) {
            this.D2 = null;
        }
        if (panelFeatureState.f1643a == 0) {
            v1();
        }
    }

    void v1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zP1 = p1();
            if (zP1 && this.Y2 == null) {
                this.Y2 = o.b(this.X2, this);
            } else {
                if (zP1 || (onBackInvokedCallback = this.Y2) == null) {
                    return;
                }
                o.c(this.X2, onBackInvokedCallback);
                this.Y2 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public final a.b w() {
        return new h();
    }

    @Override // androidx.appcompat.app.f
    public int x() {
        return this.J2;
    }

    final int x1(@q0 androidx.core.view.o3 o3Var, @q0 Rect rect) {
        boolean z10;
        boolean z11;
        int iR = o3Var != null ? o3Var.r() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.I;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.I.getLayoutParams();
            if (this.I.isShown()) {
                if (this.T2 == null) {
                    this.T2 = new Rect();
                    this.U2 = new Rect();
                }
                Rect rect2 = this.T2;
                Rect rect3 = this.U2;
                if (o3Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(o3Var.p(), o3Var.r(), o3Var.q(), o3Var.o());
                }
                k2.a(this.Z, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                androidx.core.view.o3 o3VarT0 = y1.t0(this.Z);
                int iP = o3VarT0 == null ? 0 : o3VarT0.p();
                int iQ = o3VarT0 == null ? 0 : o3VarT0.q();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.f1633p1 != null) {
                    View view = this.f1633p1;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iP || marginLayoutParams2.rightMargin != iQ) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iP;
                            marginLayoutParams2.rightMargin = iQ;
                            this.f1633p1.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1637x);
                    this.f1633p1 = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iP;
                    layoutParams.rightMargin = iQ;
                    this.Z.addView(this.f1633p1, -1, layoutParams);
                }
                View view3 = this.f1633p1;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    y1(this.f1633p1);
                }
                if (!this.f1640y2 && z) {
                    iR = 0;
                }
                z10 = z;
                z = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z = false;
            }
            if (z) {
                this.I.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f1633p1;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iR;
    }

    void y0() {
        n0 n0Var = this.E;
        if (n0Var != null) {
            n0Var.v();
        }
        if (this.L != null) {
            this.f1639y.getDecorView().removeCallbacks(this.M);
            if (this.L.isShowing()) {
                try {
                    this.L.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.L = null;
        }
        B0();
        androidx.appcompat.view.menu.h hVar = M0(0, false).f1652j;
        if (hVar != null) {
            hVar.close();
        }
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater z() {
        if (this.C == null) {
            Q0();
            ActionBar actionBar = this.B;
            this.C = new androidx.appcompat.view.h(actionBar != null ? actionBar.A() : this.f1637x);
        }
        return this.C;
    }

    boolean z0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1635w;
        if (((obj instanceof i0.a) || (obj instanceof androidx.appcompat.app.p)) && (decorView = this.f1639y.getDecorView()) != null && i0.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f1641z.b(this.f1639y.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? X0(keyCode, keyEvent) : a1(keyCode, keyEvent);
    }

    AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.c cVar) {
        this(dialog.getContext(), dialog.getWindow(), cVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return r(null, str, context, attributeSet);
    }

    AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.c cVar) {
        this(context, window, cVar, context);
    }

    AppCompatDelegateImpl(Context context, Activity activity, androidx.appcompat.app.c cVar) {
        this(context, null, cVar, activity);
    }

    private AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.c cVar, Object obj) {
        o3<String, Integer> o3Var;
        Integer num;
        AppCompatActivity appCompatActivityS1;
        this.Q = null;
        this.X = true;
        this.J2 = -100;
        this.R2 = new b();
        this.f1637x = context;
        this.A = cVar;
        this.f1635w = obj;
        if ((obj instanceof Dialog) && (appCompatActivityS1 = s1()) != null) {
            this.J2 = appCompatActivityS1.getDelegate().x();
        }
        if (this.J2 == -100 && (num = (o3Var = Z2).get(obj.getClass().getName())) != null) {
            this.J2 = num.intValue();
            o3Var.remove(obj.getClass().getName());
        }
        if (window != null) {
            o0(window);
        }
        androidx.appcompat.widget.s.i();
    }
}