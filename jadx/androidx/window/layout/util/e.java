package androidx.window.layout.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.annotation.x0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoundsHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/layout/util/e;", "Landroidx/window/layout/util/b;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/graphics/Rect;", "a", "(Landroid/app/Activity;)Landroid/graphics/Rect;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(28)
final class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final e f64843b = new e();

    private e() {
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    public Rect a(@qd.l Activity activity) throws Exception {
        DisplayCutout displayCutoutD;
        Intrinsics.p(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            a.f64837a.getClass();
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.n(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.n(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof NoSuchFieldException) && !(e10 instanceof NoSuchMethodException) && !(e10 instanceof IllegalAccessException) && !(e10 instanceof InvocationTargetException)) {
                throw e10;
            }
            b.f64838a.b();
            j.f(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        a aVar = a.f64837a;
        aVar.getClass();
        if (!activity.isInMultiWindowMode()) {
            int iE = j.e(activity);
            int i10 = rect.bottom;
            if (i10 + iE == point.y) {
                rect.bottom = i10 + iE;
            } else {
                int i11 = rect.right;
                if (i11 + iE == point.x) {
                    rect.right = i11 + iE;
                } else if (rect.left == iE) {
                    rect.left = 0;
                }
            }
        }
        if (rect.width() < point.x || rect.height() < point.y) {
            aVar.getClass();
            if (!activity.isInMultiWindowMode() && (displayCutoutD = j.d(defaultDisplay)) != null) {
                int i12 = rect.left;
                s sVar = s.f64851a;
                sVar.getClass();
                if (i12 == displayCutoutD.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                int i13 = point.x - rect.right;
                sVar.getClass();
                if (i13 == displayCutoutD.getSafeInsetRight()) {
                    int i14 = rect.right;
                    sVar.getClass();
                    rect.right = displayCutoutD.getSafeInsetRight() + i14;
                }
                int i15 = rect.top;
                sVar.getClass();
                if (i15 == displayCutoutD.getSafeInsetTop()) {
                    rect.top = 0;
                }
                int i16 = point.y - rect.bottom;
                sVar.getClass();
                if (i16 == displayCutoutD.getSafeInsetBottom()) {
                    int i17 = rect.bottom;
                    sVar.getClass();
                    rect.bottom = displayCutoutD.getSafeInsetBottom() + i17;
                }
            }
        }
        return rect;
    }

    @Override // androidx.window.layout.util.b
    @qd.l
    public Rect b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return d.f64842b.b(context);
    }
}