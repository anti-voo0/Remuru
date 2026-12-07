package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.m1;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SafeWindowLayoutComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0018\u0010'\u001a\u0006\u0012\u0002\b\u00030\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0013\u0010+\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/window/layout/l;", "", "Ljava/lang/ClassLoader;", "loader", "Landroidx/window/core/e;", "consumerAdapter", "<init>", "(Ljava/lang/ClassLoader;Landroidx/window/core/e;)V", "", "h", "()Z", "D", "s", "w", "y", "q", "A", "u", "C", "n", "o", "p", "a", "Ljava/lang/ClassLoader;", "b", "Landroidx/window/core/e;", "Landroidx/window/f;", "c", "Landroidx/window/f;", "safeWindowExtensionsProvider", "Ljava/lang/Class;", "i", "()Ljava/lang/Class;", "displayFoldFeatureClass", "k", "supportedWindowFeaturesClass", "j", "foldingFeatureClass", "m", "windowLayoutComponentClass", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "l", "()Landroidx/window/extensions/layout/WindowLayoutComponent;", "windowLayoutComponent", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClassLoader f64808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.e f64809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.window.f f64810c;

    public l(@qd.l ClassLoader loader, @qd.l androidx.window.core.e consumerAdapter) {
        Intrinsics.p(loader, "loader");
        Intrinsics.p(consumerAdapter, "consumerAdapter");
        this.f64808a = loader;
        this.f64809b = consumerAdapter;
        this.f64810c = new androidx.window.f(loader);
    }

    private final boolean A() {
        return i4.b.j("SupportedWindowFeatures is not valid", new Function0() { // from class: androidx.window.layout.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.B(this.f64803a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(l lVar) throws NoSuchMethodException {
        Method method = lVar.k().getMethod("getDisplayFoldFeatures", null);
        Type genericReturnType = method.getGenericReturnType();
        Intrinsics.n(genericReturnType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
        Intrinsics.n(type, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) type;
        i4.b bVar = i4.b.f98540a;
        return bVar.g(method) && bVar.c(method, List.class) && cls.equals(lVar.i());
    }

    private final boolean D() {
        return i4.b.j("WindowExtensions#getWindowLayoutComponent is not valid", new Function0() { // from class: androidx.window.layout.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.E(this.f64801a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(l lVar) throws NoSuchMethodException, ClassNotFoundException {
        Method method = lVar.f64810c.d().getMethod("getWindowLayoutComponent", null);
        Class<?> clsM = lVar.m();
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, clsM);
    }

    private final boolean h() {
        int iA;
        if (C() && (iA = androidx.window.core.h.f64296a.a()) >= 1) {
            return iA == 1 ? w() : iA < 5 ? o() : p();
        }
        return false;
    }

    private final Class<?> i() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64808a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final Class<?> j() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64808a.loadClass("androidx.window.extensions.layout.FoldingFeature");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final Class<?> k() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64808a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final Class<?> m() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64808a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final boolean q() {
        return i4.b.j("DisplayFoldFeature is not valid", new Function0() { // from class: androidx.window.layout.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.r(this.f64804a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(l lVar) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsI = lVar.i();
        Method method = clsI.getMethod("getType", null);
        Class<?> cls = Integer.TYPE;
        Method method2 = clsI.getMethod("hasProperty", cls);
        Method method3 = clsI.getMethod("hasProperties", int[].class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method) || !bVar.c(method, cls)) {
            return false;
        }
        Intrinsics.m(method2);
        if (!bVar.g(method2)) {
            return false;
        }
        Class<?> cls2 = Boolean.TYPE;
        if (!bVar.c(method2, cls2)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.g(method3) && bVar.c(method3, cls2);
    }

    private final boolean s() {
        return i4.b.j("FoldingFeature class is not valid", new Function0() { // from class: androidx.window.layout.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.t(this.f64802a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(l lVar) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsJ = lVar.j();
        Method method = clsJ.getMethod("getBounds", null);
        Method method2 = clsJ.getMethod("getType", null);
        Method method3 = clsJ.getMethod("getState", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.d(method, Reflection.d(Rect.class)) || !bVar.g(method)) {
            return false;
        }
        Intrinsics.m(method2);
        Class cls = Integer.TYPE;
        if (!bVar.d(method2, Reflection.d(cls)) || !bVar.g(method2)) {
            return false;
        }
        Intrinsics.m(method3);
        return bVar.d(method3, Reflection.d(cls)) && bVar.g(method3);
    }

    private final boolean u() {
        return i4.b.j("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new Function0() { // from class: androidx.window.layout.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.v(this.f64805a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(l lVar) throws NoSuchMethodException {
        Method method = lVar.m().getMethod("getSupportedWindowFeatures", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, lVar.k());
    }

    private final boolean w() {
        return i4.b.j("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new Function0() { // from class: androidx.window.layout.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.x(this.f64806a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(l lVar) throws NoSuchMethodException, ClassNotFoundException {
        Class clsC = lVar.f64809b.c();
        if (clsC == null) {
            return false;
        }
        Class<?> clsM = lVar.m();
        Method method = clsM.getMethod("addWindowLayoutInfoListener", Activity.class, clsC);
        Method method2 = clsM.getMethod("removeWindowLayoutInfoListener", clsC);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (bVar.g(method)) {
            Intrinsics.m(method2);
            if (bVar.g(method2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean y() {
        return i4.b.j("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new Function0() { // from class: androidx.window.layout.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(l.z(this.f64807a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(l lVar) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsM = lVar.m();
        Method method = clsM.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
        Method method2 = clsM.getMethod("removeWindowLayoutInfoListener", Consumer.class);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        if (!bVar.g(method)) {
            return false;
        }
        Intrinsics.m(method2);
        return bVar.g(method2);
    }

    @m1
    public final boolean C() {
        return this.f64810c.i() && D() && s();
    }

    @qd.m
    public final WindowLayoutComponent l() {
        if (!h()) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @m1
    public final boolean n() {
        return w();
    }

    @m1
    public final boolean o() {
        return w() && y();
    }

    @m1
    public final boolean p() {
        return o() && q() && A() && u();
    }
}