package androidx.compose.ui.graphics.layer;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LayerSnapshot.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/layer/u0;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", "d", "()Ljava/lang/reflect/Method;", "Landroid/view/Surface;", "surface", "Landroid/graphics/Canvas;", "c", "(Landroid/view/Surface;)Landroid/graphics/Canvas;", "b", "", "a", "()Z", "Ljava/lang/reflect/Method;", "lockHardwareCanvasMethod", "Z", "hasRetrievedMethod", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u0 f32736a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static Method f32737b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f32738c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32739d = 8;

    private u0() {
    }

    @SuppressLint({"BanUncheckedReflection"})
    private final Canvas c(Surface surface) throws IllegalAccessException, InvocationTargetException {
        Method methodD = d();
        if (methodD == null) {
            return surface.lockCanvas(null);
        }
        Object objInvoke = methodD.invoke(surface, null);
        Intrinsics.n(objInvoke, "null cannot be cast to non-null type android.graphics.Canvas");
        return (Canvas) objInvoke;
    }

    @SuppressLint({"BanUncheckedReflection"})
    private final Method d() {
        Method method;
        synchronized (this) {
            method = null;
            try {
                Method method2 = f32737b;
                if (f32738c) {
                    method = method2;
                } else {
                    f32738c = true;
                    Method declaredMethod = Surface.class.getDeclaredMethod("lockHardwareCanvas", null);
                    declaredMethod.setAccessible(true);
                    f32737b = declaredMethod;
                    method = declaredMethod;
                }
            } catch (Throwable unused) {
                f32737b = null;
            }
        }
        return method;
    }

    public final boolean a() {
        return true;
    }

    @qd.l
    @androidx.annotation.x0(22)
    public final Canvas b(@qd.l Surface surface) {
        v0.f32740a.getClass();
        return surface.lockHardwareCanvas();
    }
}