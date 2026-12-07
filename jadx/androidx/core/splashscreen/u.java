package androidx.core.splashscreen;

import android.R;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.annotation.x0;
import androidx.compose.foundation.layout.bb;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThemeUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/core/splashscreen/u;", "", "<init>", "()V", "a", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@x0(31)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u f43452a = new u();

    /* JADX INFO: compiled from: ThemeUtils.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0004R\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/core/splashscreen/u$a;", "", "<init>", "()V", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "Landroid/view/View;", "decor", "Landroid/util/TypedValue;", "tv", "", "b", "(Landroid/content/res/Resources$Theme;Landroid/view/View;Landroid/util/TypedValue;)V", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f43453a = new a();

        private a() {
        }

        @JvmStatic
        @androidx.annotation.u
        @JvmOverloads
        public static final void a(@qd.l Resources.Theme theme, @qd.l View decor) {
            Intrinsics.p(theme, "theme");
            Intrinsics.p(decor, "decor");
            c(theme, decor, null, 4, null);
        }

        @JvmStatic
        @androidx.annotation.u
        @JvmOverloads
        public static final void b(@qd.l Resources.Theme theme, @qd.l View decor, @qd.l TypedValue tv) {
            Intrinsics.p(theme, "theme");
            Intrinsics.p(decor, "decor");
            Intrinsics.p(tv, "tv");
            int i10 = (!theme.resolveAttribute(R.attr.windowLightStatusBar, tv, true) || tv.data == 0) ? 0 : 8;
            if (theme.resolveAttribute(R.attr.windowLightNavigationBar, tv, true) && tv.data != 0) {
                i10 |= 16;
            }
            WindowInsetsController windowInsetsControllerA = bb.a(decor);
            Intrinsics.m(windowInsetsControllerA);
            windowInsetsControllerA.setSystemBarsAppearance(i10, 24);
        }

        public static /* synthetic */ void c(Resources.Theme theme, View view, TypedValue typedValue, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                typedValue = new TypedValue();
            }
            b(theme, view, typedValue);
        }
    }

    private u() {
    }
}