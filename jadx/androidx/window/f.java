package androidx.window;

import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SafeWindowExtensionsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/window/f;", "", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Ljava/lang/ClassLoader;)V", "", "f", "()Z", "i", "a", "Ljava/lang/ClassLoader;", "Ljava/lang/Class;", "e", "()Ljava/lang/Class;", "windowExtensionsProviderClass", "Landroidx/window/extensions/WindowExtensions;", "c", "()Landroidx/window/extensions/WindowExtensions;", "windowExtensions", "d", "windowExtensionsClass", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final ClassLoader f64708a;

    public f(@l ClassLoader loader) {
        Intrinsics.p(loader, "loader");
        this.f64708a = loader;
    }

    private final Class<?> e() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64708a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    private final boolean f() {
        return i4.b.f98540a.b(new Function0() { // from class: androidx.window.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return f.g(this.f64328a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class g(f fVar) throws ClassNotFoundException {
        Class<?> clsLoadClass = fVar.f64708a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(f fVar) throws NoSuchMethodException, ClassNotFoundException {
        Method declaredMethod = fVar.e().getDeclaredMethod("getWindowExtensions", null);
        Class<?> clsD = fVar.d();
        i4.b bVar = i4.b.f98540a;
        Intrinsics.m(declaredMethod);
        return bVar.c(declaredMethod, clsD) && bVar.g(declaredMethod);
    }

    @m
    public final WindowExtensions c() {
        try {
            if (f() && i()) {
                return WindowExtensionsProvider.getWindowExtensions();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @l
    public final Class<?> d() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f64708a.loadClass("androidx.window.extensions.WindowExtensions");
        Intrinsics.o(clsLoadClass, "loadClass(...)");
        return clsLoadClass;
    }

    public final boolean i() {
        return f() && i4.b.j("WindowExtensionsProvider#getWindowExtensions is not valid", new Function0() { // from class: androidx.window.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(f.h(this.f64329a));
            }
        });
    }
}