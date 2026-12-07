package androidx.core.splashscreen;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.window.SplashScreenView;
import androidx.annotation.x0;
import androidx.core.splashscreen.b;
import androidx.core.splashscreen.u;
import java.time.Duration;
import java.time.Instant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SplashScreenViewProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\r\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0011\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/core/splashscreen/o;", "", "Landroid/app/Activity;", "ctx", "<init>", "(Landroid/app/Activity;)V", "Landroid/window/SplashScreenView;", "platformView", "(Landroid/window/SplashScreenView;Landroid/app/Activity;)V", "", "e", "()V", "Landroidx/core/splashscreen/o$a;", "a", "Landroidx/core/splashscreen/o$a;", "impl", "Landroid/view/View;", "d", "()Landroid/view/View;", "view", "c", "iconView", "", "b", "()J", "iconAnimationStartMillis", "iconAnimationDurationMillis", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f43447a;

    /* JADX INFO: compiled from: SplashScreenViewProvider.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/core/splashscreen/o$a;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "a", "()V", "h", "Landroid/app/Activity;", "b", "()Landroid/app/Activity;", "Landroid/view/ViewGroup;", "Lkotlin/Lazy;", "g", "()Landroid/view/ViewGroup;", "_splashScreenView", "f", "splashScreenView", "Landroid/view/View;", "e", "()Landroid/view/View;", "iconView", "", "d", "()J", "iconAnimationStartMillis", "c", "iconAnimationDurationMillis", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Activity f43448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Lazy f43449b;

        /* JADX INFO: renamed from: androidx.core.splashscreen.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SplashScreenViewProvider.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/ViewGroup;", "d", "()Landroid/view/ViewGroup;"}, k = 3, mv = {1, 6, 0})
        static final class C0357a extends Lambda implements Function0<ViewGroup> {
            C0357a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @qd.l
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final ViewGroup invoke() {
                View viewInflate = View.inflate(a.this.b(), b.f.f43409a, null);
                if (viewInflate != null) {
                    return (ViewGroup) viewInflate;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
        }

        public a(@qd.l Activity activity) {
            Intrinsics.p(activity, "activity");
            this.f43448a = activity;
            this.f43449b = LazyKt.c(new C0357a());
        }

        private final ViewGroup g() {
            return (ViewGroup) this.f43449b.getValue();
        }

        public void a() {
            View rootView = ((ViewGroup) this.f43448a.findViewById(R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(g());
            }
        }

        @qd.l
        public final Activity b() {
            return this.f43448a;
        }

        public long c() {
            return 0L;
        }

        public long d() {
            return 0L;
        }

        @qd.l
        public View e() {
            View viewFindViewById = f().findViewById(b.d.f43407a);
            Intrinsics.o(viewFindViewById, "splashScreenView.findVie…d.splashscreen_icon_view)");
            return viewFindViewById;
        }

        @qd.l
        public ViewGroup f() {
            return g();
        }

        public void h() {
            ViewParent parent = f().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(f());
            }
        }
    }

    /* JADX INFO: compiled from: SplashScreenViewProvider.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001a¨\u0006\u001d"}, d2 = {"Landroidx/core/splashscreen/o$b;", "Landroidx/core/splashscreen/o$a;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "a", "()V", "h", "Landroid/window/SplashScreenView;", "c", "Landroid/window/SplashScreenView;", "i", "()Landroid/window/SplashScreenView;", "k", "(Landroid/window/SplashScreenView;)V", "platformView", "j", "splashScreenView", "Landroid/view/View;", "e", "()Landroid/view/View;", "iconView", "", "d", "()J", "iconAnimationStartMillis", "iconAnimationDurationMillis", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @x0(31)
    private static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SplashScreenView f43451c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l Activity activity) {
            super(activity);
            Intrinsics.p(activity, "activity");
        }

        @Override // androidx.core.splashscreen.o.a
        public void a() {
        }

        @Override // androidx.core.splashscreen.o.a
        public long c() {
            Duration iconAnimationDuration = i().getIconAnimationDuration();
            if (iconAnimationDuration != null) {
                return iconAnimationDuration.toMillis();
            }
            return 0L;
        }

        @Override // androidx.core.splashscreen.o.a
        public long d() {
            Instant iconAnimationStart = i().getIconAnimationStart();
            if (iconAnimationStart != null) {
                return iconAnimationStart.toEpochMilli();
            }
            return 0L;
        }

        @Override // androidx.core.splashscreen.o.a
        @qd.l
        public View e() {
            View iconView = i().getIconView();
            Intrinsics.m(iconView);
            return iconView;
        }

        @Override // androidx.core.splashscreen.o.a
        public ViewGroup f() {
            return i();
        }

        @Override // androidx.core.splashscreen.o.a
        public void h() {
            i().remove();
            Resources.Theme theme = b().getTheme();
            Intrinsics.o(theme, "activity.theme");
            View decorView = b().getWindow().getDecorView();
            Intrinsics.o(decorView, "activity.window.decorView");
            u.a.c(theme, decorView, null, 4, null);
        }

        @qd.l
        public final SplashScreenView i() {
            SplashScreenView splashScreenView = this.f43451c;
            if (splashScreenView != null) {
                return splashScreenView;
            }
            Intrinsics.S("platformView");
            throw null;
        }

        @qd.l
        public SplashScreenView j() {
            return i();
        }

        public final void k(@qd.l SplashScreenView splashScreenView) {
            Intrinsics.p(splashScreenView, "<set-?>");
            this.f43451c = splashScreenView;
        }
    }

    public o(@qd.l Activity ctx) {
        Intrinsics.p(ctx, "ctx");
        a bVar = Build.VERSION.SDK_INT >= 31 ? new b(ctx) : new a(ctx);
        bVar.a();
        this.f43447a = bVar;
    }

    public final long a() {
        return this.f43447a.c();
    }

    public final long b() {
        return this.f43447a.d();
    }

    @qd.l
    public final View c() {
        return this.f43447a.e();
    }

    @qd.l
    public final View d() {
        return this.f43447a.f();
    }

    public final void e() {
        this.f43447a.h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @x0(31)
    public o(@qd.l SplashScreenView platformView, @qd.l Activity ctx) {
        this(ctx);
        Intrinsics.p(platformView, "platformView");
        Intrinsics.p(ctx, "ctx");
        b bVar = (b) this.f43447a;
        bVar.getClass();
        bVar.f43451c = platformView;
    }
}