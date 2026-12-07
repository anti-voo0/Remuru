package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.c1;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInfoTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8WX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/window/layout/o;", "", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/i;", "Landroidx/window/layout/v;", "g", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;", "Landroid/app/Activity;", "activity", "f", "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "", "Landroidx/window/layout/m;", "c", "()Ljava/util/List;", "a", "()V", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInfoTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInfoTracker.kt\nandroidx/window/layout/WindowInfoTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64814a = a.f64815a;

    /* JADX INFO: compiled from: WindowInfoTracker.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R#\u0010\u001b\u001a\u0004\u0018\u00010\u00178@X\u0080\u0084\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0014\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/window/layout/o$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/layout/o;", "e", "(Landroid/content/Context;)Landroidx/window/layout/o;", "Landroidx/window/layout/p;", "overridingDecorator", "", "f", "(Landroidx/window/layout/p;)V", "g", "", "b", "Z", "DEBUG", "", "c", "Ljava/lang/String;", "TAG", "Lh4/a;", "d", "Lkotlin/Lazy;", "()Lh4/a;", "extensionBackend", "Landroidx/window/layout/p;", "decorator", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final boolean f64816b = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f64815a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private static final String f64817c = ((ClassReference) Reflection.d(o.class)).V();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final Lazy<h4.a> f64818d = LazyKt.c(new n());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static p f64819e = b.f64780a;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h4.a b() {
            WindowLayoutComponent windowLayoutComponentL;
            try {
                ClassLoader classLoader = o.class.getClassLoader();
                l lVar = classLoader != null ? new l(classLoader, new androidx.window.core.e(classLoader)) : null;
                if (lVar == null || (windowLayoutComponentL = lVar.l()) == null) {
                    return null;
                }
                return androidx.window.layout.adapter.extensions.a.f64726b.a(windowLayoutComponentL, new androidx.window.core.e(classLoader));
            } catch (Throwable unused) {
                return null;
            }
        }

        public static /* synthetic */ void d() {
        }

        @qd.m
        public final h4.a c() {
            return f64818d.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @qd.l
        @JvmName(name = "getOrCreate")
        public final o e(@qd.l Context context) {
            Intrinsics.p(context, "context");
            h4.a aVarC = c();
            if (aVarC == null) {
                aVarC = androidx.window.layout.adapter.sidecar.h.f64766c.a(context);
            }
            return f64819e.a(new s(new a0(null, 1, 0 == true ? 1 : 0), aVarC, androidx.window.h.f64717b.a()));
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void f(@qd.l p overridingDecorator) {
            Intrinsics.p(overridingDecorator, "overridingDecorator");
            f64819e = overridingDecorator;
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void g() {
            f64819e = b.f64780a;
        }
    }

    @androidx.window.c(version = 6)
    static /* synthetic */ void a() {
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    static void d(@qd.l p pVar) {
        f64814a.f(pVar);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "getOrCreate")
    static o e(@qd.l Context context) {
        return f64814a.e(context);
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    static void reset() {
        f64814a.g();
    }

    @androidx.window.c(version = 9)
    @qd.l
    default v b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        throw new NotImplementedError("Method was not implemented.");
    }

    @androidx.window.c(version = 6)
    @qd.l
    default List<m> c() {
        throw new NotImplementedError("Method was not implemented.");
    }

    @qd.l
    kotlinx.coroutines.flow.i<v> f(@qd.l Activity activity);

    @qd.l
    default kotlinx.coroutines.flow.i<v> g(@qd.l Context context) {
        Intrinsics.p(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        kotlinx.coroutines.flow.i<v> iVarF = activity != null ? f(activity) : null;
        if (iVarF != null) {
            return iVarF;
        }
        throw new NotImplementedError("Must override windowLayoutInfo(context) and provide an implementation.");
    }
}