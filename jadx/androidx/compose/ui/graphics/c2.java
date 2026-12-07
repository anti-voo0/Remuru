package androidx.compose.ui.graphics;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CanvasUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/c2;", "", "<init>", "()V", "Landroid/graphics/Canvas;", "canvas", "", "enable", "", "a", "(Landroid/graphics/Canvas;Z)V", "Ljava/lang/reflect/Method;", "b", "Ljava/lang/reflect/Method;", "reorderBarrierMethod", "c", "inorderBarrierMethod", "d", "Z", "orderMethodsFetched", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c2 f32218a = new c2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static Method f32219b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private static Method f32220c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f32221d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32222e = 8;

    private c2() {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public final void a(@qd.l Canvas canvas, boolean z10) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f2.f32473a.a(canvas, z10);
            return;
        }
        if (!f32221d) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f32219b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f32220c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f32219b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f32220c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f32219b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f32220c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f32221d = true;
        }
        if (z10) {
            try {
                Method method4 = f32219b;
                if (method4 != null) {
                    Intrinsics.m(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = f32220c) == null) {
            return;
        }
        Intrinsics.m(method);
        method.invoke(canvas, null);
    }
}