package androidx.window.area;

import android.app.Activity;
import android.os.Binder;
import android.os.Build;
import androidx.annotation.c1;
import androidx.window.extensions.area.WindowAreaComponent;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WindowAreaController.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/window/area/i;", "", "<init>", "()V", "Landroid/os/Binder;", "token", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/window/area/x;", "windowAreaSessionCallback", "", "j", "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/x;)V", "Landroidx/window/area/v;", "windowAreaPresentationSessionCallback", "h", "(Landroid/os/Binder;Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/window/area/v;)V", "Lkotlinx/coroutines/flow/i;", "", "Landroidx/window/area/u;", "f", "()Lkotlinx/coroutines/flow/i;", "windowAreaInfos", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64155a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static final String f64156b = ((ClassReference) Reflection.d(i.class)).V();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static j f64157c = androidx.window.area.a.f64132a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Lazy<i> f64158d = LazyKt.c(new h());

    /* JADX INFO: compiled from: WindowAreaController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u0003R\u001b\u0010\u0010\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0006R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/window/area/i$a;", "", "<init>", "()V", "Landroidx/window/area/i;", "a", "()Landroidx/window/area/i;", "Landroidx/window/area/j;", "overridingDecorator", "", "c", "(Landroidx/window/area/j;)V", "d", "windowAreaController$delegate", "Lkotlin/Lazy;", "b", "windowAreaController", "", "TAG", "Ljava/lang/String;", "decorator", "Landroidx/window/area/j;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        private final i b() {
            return (i) i.f64158d.getValue();
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "getOrCreate")
        public final i a() {
            return i.f64157c.a(b());
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void c(@qd.l j overridingDecorator) {
            Intrinsics.p(overridingDecorator, "overridingDecorator");
            i.f64157c = overridingDecorator;
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void d() {
            i.f64157c = androidx.window.area.a.f64132a;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public i() {
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "getOrCreate")
    public static final i e() {
        return f64155a.a();
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    public static final void g(@qd.l j jVar) {
        f64155a.c(jVar);
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    public static final void i() {
        f64155a.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k() {
        WindowAreaComponent windowAreaComponentD = null;
        try {
            ClassLoader classLoader = f64155a.getClass().getClassLoader();
            if (classLoader != null) {
                windowAreaComponentD = new f(classLoader).d();
            }
        } catch (Throwable unused) {
            androidx.window.core.d.f64282a.a();
            androidx.window.core.o oVar = androidx.window.core.o.LOG;
        }
        if (Build.VERSION.SDK_INT <= 29 || windowAreaComponentD == null || androidx.window.core.h.f64296a.a() < 3) {
            return new b();
        }
        Intrinsics.m(windowAreaComponentD);
        return new n(windowAreaComponentD);
    }

    @qd.l
    public abstract kotlinx.coroutines.flow.i<List<u>> f();

    public abstract void h(@qd.l Binder binder, @qd.l Activity activity, @qd.l Executor executor, @qd.l v vVar);

    public abstract void j(@qd.l Binder binder, @qd.l Activity activity, @qd.l Executor executor, @qd.l x xVar);
}