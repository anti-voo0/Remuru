package androidx.window.area;

import android.os.Build;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.area.WindowAreaComponent;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeWindowAreaComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0011R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/window/area/f;", "", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Ljava/lang/ClassLoader;)V", "windowExtensions", "", "f", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/ClassLoader;", "Landroidx/window/extensions/WindowExtensions;", "b", "Landroidx/window/extensions/WindowExtensions;", "Ljava/lang/Class;", "e", "()Ljava/lang/Class;", "windowAreaComponentClass", "c", "extensionWindowAreaStatusClass", "extensionWindowAreaPresentationClass", "Landroidx/window/extensions/area/WindowAreaComponent;", "d", "()Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ClassLoader f64140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final WindowExtensions f64141b;

    public f(@qd.l ClassLoader loader) {
        Intrinsics.p(loader, "loader");
        this.f64140a = loader;
        this.f64141b = new androidx.window.f(loader).c();
    }

    private final Class<?> b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64140a.loadClass("androidx.window.extensions.area.ExtensionWindowAreaPresentation");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final Class<?> c() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64140a.loadClass("androidx.window.extensions.area.ExtensionWindowAreaStatus");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final Class<?> e() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64140a.loadClass("androidx.window.extensions.area.WindowAreaComponent");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final boolean f(final Object obj) {
        return i4.b.j("WindowExtensions#getWindowAreaComponent is not valid", new Function0() { // from class: androidx.window.area.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(f.g(obj, this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(Object obj, f fVar) throws NoSuchMethodException {
        Method method = obj.getClass().getMethod("getWindowAreaComponent", null);
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(method);
        return bVar.g(method) && bVar.c(method, fVar.e());
    }

    @qd.m
    public final WindowAreaComponent d() {
        try {
            WindowExtensions windowExtensions = this.f64141b;
            if (windowExtensions == null || !f(windowExtensions) || Build.VERSION.SDK_INT < 29) {
                return null;
            }
            e4.a aVar = e4.a.f96542a;
            Class<?> clsE = e();
            androidx.window.core.h hVar = androidx.window.core.h.f64296a;
            if (aVar.c(clsE, hVar.a()) && aVar.b(c(), hVar.a()) && aVar.a(b(), hVar.a())) {
                return this.f64141b.getWindowAreaComponent();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}