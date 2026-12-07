package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoundsHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/layout/util/d;", "Landroidx/window/layout/util/b;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "a", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(24)
final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final d f64842b = new d();

    private d() {
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    public Rect a(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        a.f64837a.getClass();
        if (!activity.isInMultiWindowMode()) {
            Point pointA = t.f64852a.a(defaultDisplay);
            int iE = j.e(activity);
            int i10 = rect.bottom;
            if (i10 + iE == pointA.y) {
                rect.bottom = i10 + iE;
                return rect;
            }
            int i11 = rect.right;
            if (i11 + iE == pointA.x) {
                rect.right = i11 + iE;
            }
        }
        return rect;
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    public Rect b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return c.f64841b.b(context);
    }
}