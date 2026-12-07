package androidx.core.splashscreen;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import androidx.activity.o0;
import androidx.activity.p0;
import androidx.annotation.l0;
import androidx.annotation.x0;
import androidx.core.splashscreen.b;
import androidx.core.splashscreen.c;
import androidx.core.splashscreen.u;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplashScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0005\u0012\u0007\u0015\u000b\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/core/splashscreen/c;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "b", "()V", "Landroidx/core/splashscreen/c$d;", "condition", "d", "(Landroidx/core/splashscreen/c$d;)V", "Landroidx/core/splashscreen/c$e;", "listener", "e", "(Landroidx/core/splashscreen/c$e;)V", "Landroidx/core/splashscreen/c$b;", "a", "Landroidx/core/splashscreen/c$b;", "impl", "c", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f43420b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f43421c = 0.6666667f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b f43422a;

    /* JADX INFO: compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/core/splashscreen/c$a;", "", "<init>", "()V", "Landroid/app/Activity;", "Landroidx/core/splashscreen/c;", "a", "(Landroid/app/Activity;)Landroidx/core/splashscreen/c;", "", "MASK_FACTOR", "F", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final c a(@qd.l Activity activity) {
            Intrinsics.p(activity, "<this>");
            c cVar = new c(activity, null);
            cVar.b();
            return cVar;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\n2\n\u0010\u0011\u001a\u00060\u000fR\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00108\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010J\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u0019R\u0018\u0010L\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010M¨\u0006O"}, d2 = {"Landroidx/core/splashscreen/c$b;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Landroid/view/View;", "splashScreenView", "Landroid/graphics/drawable/Drawable;", "icon", "", "g", "(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V", "o", "()V", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "currentTheme", "Landroid/util/TypedValue;", "typedValue", "w", "(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V", "Landroidx/core/splashscreen/c$d;", "keepOnScreenCondition", "u", "(Landroidx/core/splashscreen/c$d;)V", "Landroidx/core/splashscreen/c$e;", "exitAnimationListener", "v", "(Landroidx/core/splashscreen/c$e;)V", "Landroidx/core/splashscreen/o;", "splashScreenViewProvider", "e", "(Landroidx/core/splashscreen/o;)V", "a", "Landroid/app/Activity;", "h", "()Landroid/app/Activity;", "", "b", "I", "k", "()I", "r", "(I)V", "finalThemeId", "c", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "q", "(Ljava/lang/Integer;)V", "backgroundResId", "d", "i", "p", "backgroundColor", "Landroid/graphics/drawable/Drawable;", "m", "()Landroid/graphics/drawable/Drawable;", "t", "(Landroid/graphics/drawable/Drawable;)V", "", "f", "Z", "l", "()Z", "s", "(Z)V", "hasBackground", "Landroidx/core/splashscreen/c$d;", "n", "()Landroidx/core/splashscreen/c$d;", "x", "splashScreenWaitPredicate", "Landroidx/core/splashscreen/c$e;", "animationListener", "Landroidx/core/splashscreen/o;", "mSplashScreenViewProvider", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Activity f43423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private Integer f43425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private Integer f43426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private Drawable f43427e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f43428f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private d f43429g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private e f43430h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private o f43431i;

        /* JADX INFO: compiled from: SplashScreen.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/core/splashscreen/c$b$a", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f43433b;

            a(View view) {
                this.f43433b = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (b.this.n().a()) {
                    return false;
                }
                this.f43433b.getViewTreeObserver().removeOnPreDrawListener(this);
                o oVar = b.this.f43431i;
                if (oVar == null) {
                    return true;
                }
                b.this.e(oVar);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.core.splashscreen.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/core/splashscreen/c$b$b", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class ViewOnLayoutChangeListenerC0355b implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o f43435b;

            ViewOnLayoutChangeListenerC0355b(o oVar) {
                this.f43435b = oVar;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(@qd.l View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Intrinsics.p(view, "view");
                if (view.isAttachedToWindow()) {
                    view.removeOnLayoutChangeListener(this);
                    if (!b.this.n().a()) {
                        b.this.e(this.f43435b);
                    } else {
                        b.this.f43431i = this.f43435b;
                    }
                }
            }
        }

        public b(@qd.l Activity activity) {
            Intrinsics.p(activity, "activity");
            this.f43423a = activity;
            this.f43429g = new androidx.core.splashscreen.d();
        }

        public static /* synthetic */ boolean a() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(o splashScreenViewProvider, e finalListener) {
            Intrinsics.p(splashScreenViewProvider, "$splashScreenViewProvider");
            Intrinsics.p(finalListener, "$finalListener");
            splashScreenViewProvider.d().bringToFront();
            finalListener.a(splashScreenViewProvider);
        }

        private final void g(View view, Drawable drawable) {
            float dimension;
            ImageView imageView = (ImageView) view.findViewById(b.d.f43407a);
            if (this.f43428f) {
                Drawable drawable2 = imageView.getContext().getDrawable(b.c.f43406c);
                dimension = imageView.getResources().getDimension(b.C0354b.f43403g) * c.f43421c;
                if (drawable2 != null) {
                    imageView.setBackground(new androidx.core.splashscreen.a(drawable2, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(b.C0354b.f43402f) * c.f43421c;
            }
            imageView.setImageDrawable(new androidx.core.splashscreen.a(drawable, dimension));
        }

        private static final boolean y() {
            return false;
        }

        public final void e(@qd.l final o splashScreenViewProvider) {
            Intrinsics.p(splashScreenViewProvider, "splashScreenViewProvider");
            final e eVar = this.f43430h;
            if (eVar == null) {
                return;
            }
            this.f43430h = null;
            splashScreenViewProvider.d().postOnAnimation(new Runnable() { // from class: androidx.core.splashscreen.e
                @Override // java.lang.Runnable
                public final void run() {
                    c.b.f(splashScreenViewProvider, eVar);
                }
            });
        }

        @qd.l
        public final Activity h() {
            return this.f43423a;
        }

        @qd.m
        public final Integer i() {
            return this.f43426d;
        }

        @qd.m
        public final Integer j() {
            return this.f43425c;
        }

        public final int k() {
            return this.f43424b;
        }

        public final boolean l() {
            return this.f43428f;
        }

        @qd.m
        public final Drawable m() {
            return this.f43427e;
        }

        @qd.l
        public final d n() {
            return this.f43429g;
        }

        public void o() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f43423a.getTheme();
            if (theme.resolveAttribute(b.a.f43395e, typedValue, true)) {
                this.f43425c = Integer.valueOf(typedValue.resourceId);
                this.f43426d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(b.a.f43393c, typedValue, true)) {
                this.f43427e = theme.getDrawable(typedValue.resourceId);
            }
            if (theme.resolveAttribute(b.a.f43392b, typedValue, true)) {
                this.f43428f = typedValue.resourceId == b.C0354b.f43403g;
            }
            w(theme, typedValue);
        }

        public final void p(@qd.m Integer num) {
            this.f43426d = num;
        }

        public final void q(@qd.m Integer num) {
            this.f43425c = num;
        }

        public final void r(int i10) {
            this.f43424b = i10;
        }

        public final void s(boolean z10) {
            this.f43428f = z10;
        }

        public final void t(@qd.m Drawable drawable) {
            this.f43427e = drawable;
        }

        public void u(@qd.l d keepOnScreenCondition) {
            Intrinsics.p(keepOnScreenCondition, "keepOnScreenCondition");
            this.f43429g = keepOnScreenCondition;
            View viewFindViewById = this.f43423a.findViewById(R.id.content);
            viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(viewFindViewById));
        }

        public void v(@qd.l e exitAnimationListener) {
            Intrinsics.p(exitAnimationListener, "exitAnimationListener");
            this.f43430h = exitAnimationListener;
            o oVar = new o(this.f43423a);
            Integer num = this.f43425c;
            Integer num2 = this.f43426d;
            View viewD = oVar.d();
            if (num != null && num.intValue() != 0) {
                viewD.setBackgroundResource(num.intValue());
            } else if (num2 != null) {
                viewD.setBackgroundColor(num2.intValue());
            } else {
                viewD.setBackground(this.f43423a.getWindow().getDecorView().getBackground());
            }
            Drawable drawable = this.f43427e;
            if (drawable != null) {
                g(viewD, drawable);
            }
            viewD.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0355b(oVar));
        }

        protected final void w(@qd.l Resources.Theme currentTheme, @qd.l TypedValue typedValue) {
            Intrinsics.p(currentTheme, "currentTheme");
            Intrinsics.p(typedValue, "typedValue");
            if (currentTheme.resolveAttribute(b.a.f43391a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f43424b = i10;
                if (i10 != 0) {
                    this.f43423a.setTheme(i10);
                }
            }
        }

        public final void x(@qd.l d dVar) {
            Intrinsics.p(dVar, "<set-?>");
            this.f43429g = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.core.splashscreen.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/core/splashscreen/c$c;", "Landroidx/core/splashscreen/c$b;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "A", "()V", "Landroid/window/SplashScreenView;", "child", "", "B", "(Landroid/window/SplashScreenView;)Z", "o", "Landroidx/core/splashscreen/c$d;", "keepOnScreenCondition", "u", "(Landroidx/core/splashscreen/c$d;)V", "Landroidx/core/splashscreen/c$e;", "exitAnimationListener", "v", "(Landroidx/core/splashscreen/c$e;)V", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "j", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "E", "()Landroid/view/ViewTreeObserver$OnPreDrawListener;", "H", "(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "preDrawListener", "k", "Z", "D", "()Z", "F", "(Z)V", "mDecorFitWindowInsets", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "l", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "C", "()Landroid/view/ViewGroup$OnHierarchyChangeListener;", "hierarchyListener", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @x0(31)
    static final class C0356c extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private ViewTreeObserver.OnPreDrawListener f43436j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f43437k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final ViewGroup.OnHierarchyChangeListener f43438l;

        /* JADX INFO: renamed from: androidx.core.splashscreen.c$c$a */
        /* JADX INFO: compiled from: SplashScreen.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"androidx/core/splashscreen/c$c$a", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "Landroid/view/View;", "parent", "child", "", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", "onChildViewRemoved", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Activity f43440b;

            a(Activity activity) {
                this.f43440b = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(@qd.m View view, @qd.m View view2) {
                if (m.a(view2)) {
                    C0356c c0356c = C0356c.this;
                    c0356c.F(c0356c.B(n.a(view2)));
                    ((ViewGroup) this.f43440b.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(@qd.m View view, @qd.m View view2) {
            }
        }

        /* JADX INFO: renamed from: androidx.core.splashscreen.c$c$b */
        /* JADX INFO: compiled from: SplashScreen.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/core/splashscreen/c$c$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class b implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f43442b;

            b(View view) {
                this.f43442b = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (C0356c.this.n().a()) {
                    return false;
                }
                this.f43442b.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0356c(@qd.l Activity activity) {
            super(activity);
            Intrinsics.p(activity, "activity");
            this.f43437k = true;
            this.f43438l = new a(activity);
        }

        private final void A() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = h().getTheme();
            Window window = h().getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    window.clearFlags(Integer.MIN_VALUE);
                }
            }
            if (theme.resolveAttribute(R.attr.enforceNavigationBarContrast, typedValue, true)) {
                p0.a(window, typedValue.data != 0);
            }
            if (theme.resolveAttribute(R.attr.enforceStatusBarContrast, typedValue, true)) {
                o0.a(window, typedValue.data != 0);
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            u.a.b(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(this.f43437k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void G(C0356c this$0, e exitAnimationListener, SplashScreenView splashScreenView) {
            Intrinsics.p(this$0, "this$0");
            Intrinsics.p(exitAnimationListener, "$exitAnimationListener");
            Intrinsics.p(splashScreenView, "splashScreenView");
            this$0.A();
            exitAnimationListener.a(new o(splashScreenView, this$0.h()));
        }

        public final boolean B(@qd.l SplashScreenView child) {
            Intrinsics.p(child, "child");
            WindowInsets windowInsetsBuild = k.a().build();
            Intrinsics.o(windowInsetsBuild, "Builder().build()");
            Rect rect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
            return (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        @qd.l
        public final ViewGroup.OnHierarchyChangeListener C() {
            return this.f43438l;
        }

        public final boolean D() {
            return this.f43437k;
        }

        @qd.m
        public final ViewTreeObserver.OnPreDrawListener E() {
            return this.f43436j;
        }

        public final void F(boolean z10) {
            this.f43437k = z10;
        }

        public final void H(@qd.m ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f43436j = onPreDrawListener;
        }

        @Override // androidx.core.splashscreen.c.b
        public void o() {
            Resources.Theme theme = h().getTheme();
            Intrinsics.o(theme, "activity.theme");
            w(theme, new TypedValue());
            ((ViewGroup) h().getWindow().getDecorView()).setOnHierarchyChangeListener(this.f43438l);
        }

        @Override // androidx.core.splashscreen.c.b
        public void u(@qd.l d keepOnScreenCondition) {
            Intrinsics.p(keepOnScreenCondition, "keepOnScreenCondition");
            x(keepOnScreenCondition);
            View viewFindViewById = h().findViewById(R.id.content);
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (this.f43436j != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f43436j);
            }
            b bVar = new b(viewFindViewById);
            this.f43436j = bVar;
            viewTreeObserver.addOnPreDrawListener(bVar);
        }

        @Override // androidx.core.splashscreen.c.b
        public void v(@qd.l final e exitAnimationListener) {
            Intrinsics.p(exitAnimationListener, "exitAnimationListener");
            h().getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: androidx.core.splashscreen.l
                @Override // android.window.SplashScreen.OnExitAnimationListener
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    c.C0356c.G(this.f43445a, exitAnimationListener, splashScreenView);
                }
            });
        }
    }

    /* JADX INFO: compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/core/splashscreen/c$d;", "", "", "a", "()Z", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface d {
        @l0
        boolean a();
    }

    /* JADX INFO: compiled from: SplashScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/core/splashscreen/c$e;", "", "Landroidx/core/splashscreen/o;", "splashScreenViewProvider", "", "a", "(Landroidx/core/splashscreen/o;)V", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface e {
        @l0
        void a(@qd.l o oVar);
    }

    public /* synthetic */ c(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f43422a.o();
    }

    @JvmStatic
    @qd.l
    public static final c c(@qd.l Activity activity) {
        return f43420b.a(activity);
    }

    public final void d(@qd.l d condition) {
        Intrinsics.p(condition, "condition");
        this.f43422a.u(condition);
    }

    public final void e(@qd.l e listener) {
        Intrinsics.p(listener, "listener");
        this.f43422a.v(listener);
    }

    private c(Activity activity) {
        this.f43422a = Build.VERSION.SDK_INT >= 31 ? new C0356c(activity) : new b(activity);
    }
}