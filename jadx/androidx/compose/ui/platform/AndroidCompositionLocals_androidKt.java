package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.runtime.g6;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\r\u0010\n\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u0010\u0010\n\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0013\u0010\n\" \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\n\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u001a\u0010\n\" \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001d\u0010\n\" \u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b!\u0010\n¨\u0006$"}, d2 = {"", "name", "", "j", "(Ljava/lang/String;)Ljava/lang/Void;", "Landroidx/compose/runtime/g6;", "Landroid/content/res/Configuration;", "a", "Landroidx/compose/runtime/g6;", "b", "()Landroidx/compose/runtime/g6;", "LocalConfiguration", "Landroid/content/Context;", "c", "LocalContext", "Landroid/content/res/Resources;", "g", "LocalResources", "Lw0/d;", "d", "LocalImageVectorCache", "Lw0/g;", "e", "f", "LocalResourceIdCache", "Landroid/view/View;", "i", "LocalView", "Landroidx/lifecycle/o0;", "getLocalLifecycleOwner", "()V", "LocalLifecycleOwner", "Landroidx/savedstate/m;", "getLocalSavedStateRegistryOwner", "h", "LocalSavedStateRegistryOwner", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<Configuration> f35060a = androidx.compose.runtime.y0.l(null, a.f35066b, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<Context> f35061b = androidx.compose.runtime.y0.p(b.f35067b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final g6<Resources> f35062c = new androidx.compose.runtime.h1(e.f35070b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final g6<w0.d> f35063d = androidx.compose.runtime.y0.p(c.f35068b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final g6<w0.g> f35064e = androidx.compose.runtime.y0.p(d.f35069b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final g6<View> f35065f = androidx.compose.runtime.y0.p(f.f35071b);

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/res/Configuration;", "d", "()Landroid/content/res/Configuration;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Configuration> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35066b = new a(0);

        a() {
            super(0);
        }

        public final Configuration d() {
            AndroidCompositionLocals_androidKt.a("LocalConfiguration");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Configuration invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/Context;", "d", "()Landroid/content/Context;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Context> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35067b = new b(0);

        b() {
            super(0);
        }

        public final Context d() {
            AndroidCompositionLocals_androidKt.a("LocalContext");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Context invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw0/d;", "d", "()Lw0/d;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<w0.d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f35068b = new c(0);

        c() {
            super(0);
        }

        public final w0.d d() {
            AndroidCompositionLocals_androidKt.a("LocalImageVectorCache");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ w0.d invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw0/g;", "d", "()Lw0/g;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<w0.g> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f35069b = new d(0);

        d() {
            super(0);
        }

        public final w0.g d() {
            AndroidCompositionLocals_androidKt.a("LocalResourceIdCache");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ w0.g invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s0;", "Landroid/content/res/Resources;", "d", "(Landroidx/compose/runtime/s0;)Landroid/content/res/Resources;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<androidx.compose.runtime.s0, Resources> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f35070b = new e(1);

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Resources invoke(androidx.compose.runtime.s0 s0Var) {
            s0Var.T(AndroidCompositionLocals_androidKt.b());
            return ((Context) s0Var.T(AndroidCompositionLocals_androidKt.c())).getResources();
        }
    }

    /* JADX INFO: compiled from: AndroidCompositionLocals.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/View;", "d", "()Landroid/view/View;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function0<View> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f35071b = new f(0);

        f() {
            super(0);
        }

        public final View d() {
            AndroidCompositionLocals_androidKt.a("LocalView");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ View invoke() {
            d();
            throw null;
        }
    }

    public static final /* synthetic */ Void a(String str) {
        j(str);
        throw null;
    }

    @qd.l
    public static final g6<Configuration> b() {
        return f35060a;
    }

    @qd.l
    public static final g6<Context> c() {
        return f35061b;
    }

    @qd.l
    public static final g6<w0.d> d() {
        return f35063d;
    }

    @Deprecated(message = "Moved to lifecycle-runtime-compose library in androidx.lifecycle.compose package.", replaceWith = @ReplaceWith(expression = "androidx.lifecycle.compose.LocalLifecycleOwner", imports = {}))
    public static /* synthetic */ void e() {
    }

    @qd.l
    public static final g6<w0.g> f() {
        return f35064e;
    }

    @qd.l
    public static final g6<Resources> g() {
        return f35062c;
    }

    @qd.l
    public static final g6<androidx.lifecycle.o0> getLocalLifecycleOwner() {
        return androidx.lifecycle.compose.d0.c();
    }

    @qd.l
    public static final g6<androidx.savedstate.m> getLocalSavedStateRegistryOwner() {
        return q3.b.c();
    }

    @Deprecated(message = "Moved to savedstate-compose library in androidx.savedstate.compose package.", replaceWith = @ReplaceWith(expression = "androidx.savedstate.compose.LocalSavedStateRegistryOwner", imports = {}))
    public static /* synthetic */ void h() {
    }

    @qd.l
    public static final g6<View> i() {
        return f35065f;
    }

    private static final Void j(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}