package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoundsHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/layout/util/c;", "Landroidx/window/layout/util/b;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "a", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final c f64841b = new c();

    private c() {
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    public Rect a(@qd.l Activity activity) {
        int i10;
        Intrinsics.p(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        t tVar = t.f64852a;
        Intrinsics.m(defaultDisplay);
        Point pointA = tVar.a(defaultDisplay);
        Rect rect = new Rect();
        int i11 = pointA.x;
        if (i11 == 0 || (i10 = pointA.y) == 0) {
            defaultDisplay.getRectSize(rect);
            return rect;
        }
        rect.right = i11;
        rect.bottom = i10;
        return rect;
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    public Rect b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        t tVar = t.f64852a;
        Intrinsics.m(defaultDisplay);
        Point pointA = tVar.a(defaultDisplay);
        return new Rect(0, 0, pointA.x, pointA.y);
    }
}