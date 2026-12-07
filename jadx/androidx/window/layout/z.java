package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowMetrics;
import androidx.annotation.c1;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowMetricsCalculator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/window/layout/z;", "", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/w;", "d", "(Landroid/app/Activity;)Landroidx/window/layout/w;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Landroidx/window/layout/w;", "e", "f", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64861a = a.f64862a;

    /* JADX INFO: compiled from: WindowMetricsCalculator.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/window/layout/z$a;", "", "<init>", "()V", "Landroidx/window/layout/z;", "e", "()Landroidx/window/layout/z;", "Landroidx/window/layout/b0;", "overridingDecorator", "", "f", "(Landroidx/window/layout/b0;)V", "g", "Landroid/view/WindowMetrics;", "windowMetrics", "", "density", "Landroidx/window/layout/w;", "i", "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;", "Landroid/util/DisplayMetrics;", "displayMetrics", "d", "(Landroid/util/DisplayMetrics;)Landroidx/window/layout/w;", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "decorator", "Landroidx/window/layout/a0;", "c", "Landroidx/window/layout/a0;", "windowMetricsCalculatorCompat", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f64862a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static Function1<? super z, ? extends z> f64863b = new y();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final a0 f64864c = new a0(null, 1, 0 == true ? 1 : 0);

        /* JADX INFO: renamed from: androidx.window.layout.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowMetricsCalculator.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0639a extends FunctionReferenceImpl implements Function1<z, z> {
            C0639a(Object obj) {
                super(1, obj, b0.class, "decorate", "decorate(Landroidx/window/layout/WindowMetricsCalculator;)Landroidx/window/layout/WindowMetricsCalculator;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final z invoke(z p02) {
                Intrinsics.p(p02, "p0");
                return ((b0) this.receiver).a(p02);
            }
        }

        private a() {
        }

        public static z a(z it) {
            Intrinsics.p(it, "it");
            return it;
        }

        public static z b(z it) {
            Intrinsics.p(it, "it");
            return it;
        }

        private static final z c(z it) {
            Intrinsics.p(it, "it");
            return it;
        }

        private static final z h(z it) {
            Intrinsics.p(it, "it");
            return it;
        }

        @qd.l
        public final w d(@qd.l DisplayMetrics displayMetrics) {
            Intrinsics.p(displayMetrics, "displayMetrics");
            return new w(new androidx.window.core.c(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels), displayMetrics.density);
        }

        @JvmStatic
        @qd.l
        public final z e() {
            return f64863b.invoke(f64864c);
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void f(@qd.l b0 overridingDecorator) {
            Intrinsics.p(overridingDecorator, "overridingDecorator");
            f64863b = new C0639a(overridingDecorator);
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public final void g() {
            f64863b = new x();
        }

        @qd.l
        @x0(30)
        public final w i(@qd.l WindowMetrics windowMetrics, float f10) {
            Intrinsics.p(windowMetrics, "windowMetrics");
            return androidx.window.layout.util.u.f64853a.a().a(windowMetrics, f10);
        }
    }

    @JvmStatic
    @qd.l
    static z a() {
        return f64861a.e();
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    static void b(@qd.l b0 b0Var) {
        f64861a.f(b0Var);
    }

    @JvmStatic
    @c1({c1.a.LIBRARY_GROUP})
    static void reset() {
        f64861a.g();
    }

    @qd.l
    default w c(@qd.l Context context) {
        Intrinsics.p(context, "context");
        throw new NotImplementedError("Must override computeCurrentWindowMetrics(context) and provide an implementation.");
    }

    @qd.l
    w d(@qd.l Activity activity);

    @qd.l
    w e(@qd.l Activity activity);

    @qd.l
    default w f(@qd.l Context context) {
        Intrinsics.p(context, "context");
        throw new NotImplementedError("Must override computeMaximumWindowMetrics(context) and provide an implementation.");
    }
}