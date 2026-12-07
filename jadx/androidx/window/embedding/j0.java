package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.window.embedding.c4;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmbeddingBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 L2\u00020\u0001:\u0001LJ\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&¢\u0006\u0004\b\r\u0010\fJ3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H'¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&H'¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H'¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020.H'¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00107\u001a\u000206H'¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020\u00052\f\u0010:\u001a\b\u0012\u0004\u0012\u00020.0\u0002H'¢\u0006\u0004\b;\u0010\u0007J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<H'¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H'¢\u0006\u0004\b@\u0010-J\u001f\u0010C\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020(H'¢\u0006\u0004\bC\u0010DJ#\u0010G\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020F0&H'¢\u0006\u0004\bG\u0010+J\u000f\u0010H\u001a\u00020\u0005H'¢\u0006\u0004\bH\u0010-J\u001f\u0010L\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020FH'¢\u0006\u0004\bL\u0010MJ-\u0010P\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u0012H'¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\u00020\u00052\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u0012H'¢\u0006\u0004\bR\u0010\u001aJ%\u0010T\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020S0\u0012H'¢\u0006\u0004\bT\u0010UJ\u001d\u0010V\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020S0\u0012H'¢\u0006\u0004\bV\u0010\u001aR\u0014\u0010Z\u001a\u00020W8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Yø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006[À\u0006\u0001"}, d2 = {"Landroidx/window/embedding/j0;", "", "", "Landroidx/window/embedding/t0;", "rules", "", "h", "(Ljava/util/Set;)V", "B", "()Ljava/util/Set;", "rule", "u", "(Landroidx/window/embedding/t0;)V", "w", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/core/util/e;", "", "Landroidx/window/embedding/f4;", "callback", "A", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "consumer", "v", "(Landroidx/core/util/e;)V", "", "m", "(Landroid/app/Activity;)Z", "", "taskId", "Landroidx/window/embedding/i4;", "splitPinRule", "q", "(ILandroidx/window/embedding/i4;)Z", "c", "(I)V", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "Landroidx/window/embedding/z3;", "calculator", "f", "(Lkotlin/jvm/functions/Function1;)V", "p", "()V", "Landroidx/window/embedding/h;", "z", "(Landroid/app/Activity;)Landroidx/window/embedding/h;", "Landroid/os/Bundle;", "options", "activityStack", "j", "(Landroid/os/Bundle;Landroidx/window/embedding/h;)Landroid/os/Bundle;", "Landroidx/window/embedding/i1;", "overlayCreateParams", "n", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)Landroid/os/Bundle;", "activityStacks", "d", "Landroidx/window/embedding/r0;", "embeddingConfig", "l", "(Landroidx/window/embedding/r0;)V", "g", "splitInfo", "splitAttributes", "i", "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V", "Landroidx/window/embedding/z0;", "Landroidx/window/embedding/y0;", "b", "o", "", "overlayTag", "overlayAttributes", "a", "(Ljava/lang/String;Landroidx/window/embedding/y0;)V", "Landroidx/window/embedding/j1;", "overlayInfoCallback", "k", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V", "e", "Landroidx/window/embedding/m;", "s", "(Landroid/app/Activity;Landroidx/core/util/e;)V", "r", "Landroidx/window/embedding/c4$b;", "y", "()Landroidx/window/embedding/c4$b;", "splitSupportStatus", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64477a = a.f64478a;

    /* JADX INFO: compiled from: EmbeddingBackend.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u0003R\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/window/embedding/j0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/j0;", "d", "(Landroid/content/Context;)Landroidx/window/embedding/j0;", "Landroidx/window/embedding/k0;", "overridingDecorator", "", "e", "(Landroidx/window/embedding/k0;)V", "f", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "decorator", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f64478a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static Function1<? super j0, ? extends j0> f64479b = new i0();

        /* JADX INFO: renamed from: androidx.window.embedding.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmbeddingBackend.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0630a extends FunctionReferenceImpl implements Function1<j0, j0> {
            C0630a(Object obj) {
                super(1, obj, k0.class, "decorate", "decorate(Landroidx/window/embedding/EmbeddingBackend;)Landroidx/window/embedding/EmbeddingBackend;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final j0 invoke(j0 p02) {
                Intrinsics.p(p02, "p0");
                return ((k0) this.receiver).a(p02);
            }
        }

        private a() {
        }

        public static j0 a(j0 it) {
            Intrinsics.p(it, "it");
            return it;
        }

        public static j0 b(j0 it) {
            Intrinsics.p(it, "it");
            return it;
        }

        private static final j0 c(j0 it) {
            Intrinsics.p(it, "it");
            return it;
        }

        private static final j0 g(j0 it) {
            Intrinsics.p(it, "it");
            return it;
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY})
        public final j0 d(@qd.l Context context) {
            Intrinsics.p(context, "context");
            return f64479b.invoke(v0.f64630h.a(context));
        }

        @JvmStatic
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final void e(@qd.l k0 overridingDecorator) {
            Intrinsics.p(overridingDecorator, "overridingDecorator");
            f64479b = new C0630a(overridingDecorator);
        }

        @JvmStatic
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final void f() {
            f64479b = new h0();
        }
    }

    @JvmStatic
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    static void reset() {
        f64477a.f();
    }

    @JvmStatic
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    static void t(@qd.l k0 k0Var) {
        f64477a.e(k0Var);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    static j0 x(@qd.l Context context) {
        return f64477a.d(context);
    }

    void A(@qd.l Activity activity, @qd.l Executor executor, @qd.l androidx.core.util.e<List<f4>> eVar);

    @qd.l
    Set<t0> B();

    @androidx.window.c(version = 8)
    void a(@qd.l String str, @qd.l y0 y0Var);

    @androidx.window.c(version = 8)
    void b(@qd.l Function1<? super z0, y0> function1);

    @androidx.window.c(version = 5)
    void c(int i10);

    @androidx.window.c(version = 5)
    void d(@qd.l Set<h> set);

    @androidx.window.c(version = 8)
    void e(@qd.l androidx.core.util.e<j1> eVar);

    @androidx.window.c(version = 2)
    void f(@qd.l Function1<? super b4, z3> function1);

    @androidx.window.c(version = 3)
    void g();

    void h(@qd.l Set<? extends t0> set);

    @androidx.window.c(version = 3)
    void i(@qd.l f4 f4Var, @qd.l z3 z3Var);

    @androidx.window.c(version = 5)
    @qd.l
    Bundle j(@qd.l Bundle bundle, @qd.l h hVar);

    @androidx.window.c(version = 8)
    void k(@qd.l String str, @qd.l Executor executor, @qd.l androidx.core.util.e<j1> eVar);

    @androidx.window.c(version = 5)
    void l(@qd.l r0 r0Var);

    boolean m(@qd.l Activity activity);

    @androidx.window.c(version = 5)
    @qd.l
    Bundle n(@qd.l Bundle bundle, @qd.l i1 i1Var);

    @androidx.window.c(version = 8)
    void o();

    @androidx.window.c(version = 2)
    void p();

    @androidx.window.c(version = 5)
    boolean q(int i10, @qd.l i4 i4Var);

    @androidx.window.c(version = 6)
    void r(@qd.l androidx.core.util.e<m> eVar);

    @androidx.window.c(version = 6)
    void s(@qd.l Activity activity, @qd.l androidx.core.util.e<m> eVar);

    void u(@qd.l t0 t0Var);

    void v(@qd.l androidx.core.util.e<List<f4>> eVar);

    void w(@qd.l t0 t0Var);

    @qd.l
    c4.b y();

    @qd.m
    h z(@qd.l Activity activity);
}