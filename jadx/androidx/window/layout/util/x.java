package androidx.window.layout.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/window/layout/util/x;", "Landroidx/window/layout/util/u;", "<init>", "()V", "Landroid/view/WindowMetrics;", "windowMetrics", "", "density", "Landroidx/window/layout/w;", "a", "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;", "Landroid/content/Context;", "context", "Landroidx/window/layout/util/l;", "densityCompatHelper", "b", "(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;", "Landroid/app/Activity;", "activity", "c", "(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;", "d", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final x f64857b = new x();

    private x() {
    }

    @Override // androidx.window.layout.util.u
    @qd.l
    public androidx.window.layout.w a(@qd.l WindowMetrics windowMetrics, float f10) {
        Intrinsics.p(windowMetrics, "windowMetrics");
        throw new UnsupportedOperationException("translateWindowMetrics not available before API30");
    }

    @Override // androidx.window.layout.util.u
    @qd.l
    public androidx.window.layout.w b(@qd.l Context context, @qd.l l densityCompatHelper) {
        Intrinsics.p(context, "context");
        Intrinsics.p(densityCompatHelper, "densityCompatHelper");
        Context contextA = k.f64846a.a(context);
        if (contextA instanceof Activity) {
            return c((Activity) contextA, densityCompatHelper);
        }
        if (!(contextA instanceof InputMethodService) && !(contextA instanceof Application)) {
            throw new IllegalArgumentException("Must provide a UiContext or Application Context");
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        t tVar = t.f64852a;
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Intrinsics.o(defaultDisplay, "getDefaultDisplay(...)");
        Point pointA = tVar.a(defaultDisplay);
        return new androidx.window.layout.w(new Rect(0, 0, pointA.x, pointA.y), densityCompatHelper.a(context));
    }

    @Override // androidx.window.layout.util.u
    @qd.l
    public androidx.window.layout.w c(@qd.l Activity activity, @qd.l l densityCompatHelper) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(densityCompatHelper, "densityCompatHelper");
        return new androidx.window.layout.w(new androidx.window.core.c(b.f64838a.a().a(activity)), densityCompatHelper.a(activity));
    }

    @Override // androidx.window.layout.util.u
    @qd.l
    public androidx.window.layout.w d(@qd.l Context context, @qd.l l densityCompatHelper) {
        Intrinsics.p(context, "context");
        Intrinsics.p(densityCompatHelper, "densityCompatHelper");
        return new androidx.window.layout.w(new androidx.window.core.c(b.f64838a.a().b(context)), densityCompatHelper.a(context));
    }
}