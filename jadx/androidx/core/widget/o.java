package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.w0;
import androidx.annotation.x0;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: PopupWindowCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44449a = "PopupWindowCompatApi21";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f44450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f44451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f44452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f44453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Field f44454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f44455g;

    /* JADX INFO: compiled from: PopupWindowCompat.java */
    @x0(23)
    static class a {
        private a() {
        }

        static boolean a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        static int b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        static void c(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }

        static void d(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }
    }

    private o() {
    }

    public static boolean a(PopupWindow popupWindow) {
        return popupWindow.getOverlapAnchor();
    }

    public static int b(PopupWindow popupWindow) {
        return popupWindow.getWindowLayoutType();
    }

    public static void c(PopupWindow popupWindow, boolean z10) {
        popupWindow.setOverlapAnchor(z10);
    }

    public static void d(PopupWindow popupWindow, int i10) {
        popupWindow.setWindowLayoutType(i10);
    }

    @w0(expression = "popup.showAsDropDown(anchor, xoff, yoff, gravity)")
    @Deprecated
    public static void e(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
        popupWindow.showAsDropDown(view, i10, i11, i12);
    }
}