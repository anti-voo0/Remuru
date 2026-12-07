package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/android/h1;", "Landroidx/compose/ui/text/android/i1;", "<init>", "()V", "Landroidx/compose/ui/text/android/k1;", "params", "Landroid/text/StaticLayout;", "a", "(Landroidx/compose/ui/text/android/k1;)Landroid/text/StaticLayout;", "layout", "", "useFallbackLineSpacing", "b", "(Landroid/text/StaticLayout;Z)Z", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h1 implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f36190a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f36191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private static Constructor<StaticLayout> f36192c;

    /* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/android/h1$a;", "", "<init>", "()V", "Ljava/lang/reflect/Constructor;", "Landroid/text/StaticLayout;", "b", "()Ljava/lang/reflect/Constructor;", "", "isInitialized", "Z", "staticLayoutConstructor", "Ljava/lang/reflect/Constructor;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Constructor<StaticLayout> b() {
            if (h1.f36191b) {
                return h1.f36192c;
            }
            h1.f36191b = true;
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                h1.f36192c = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            } catch (NoSuchMethodException unused) {
                h1.f36192c = null;
            }
            return h1.f36192c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Override // androidx.compose.ui.text.android.i1
    @qd.l
    public StaticLayout a(@qd.l k1 k1Var) {
        Constructor constructorB = f36190a.b();
        StaticLayout staticLayout = null;
        if (constructorB != null) {
            try {
                staticLayout = (StaticLayout) constructorB.newInstance(k1Var.r(), Integer.valueOf(k1Var.q()), Integer.valueOf(k1Var.e()), k1Var.o(), Integer.valueOf(k1Var.u()), k1Var.a(), k1Var.s(), Float.valueOf(k1Var.m()), Float.valueOf(k1Var.l()), Boolean.valueOf(k1Var.g()), k1Var.c(), Integer.valueOf(k1Var.d()), Integer.valueOf(k1Var.n()));
            } catch (IllegalAccessException unused) {
                f36192c = null;
            } catch (InstantiationException unused2) {
                f36192c = null;
            } catch (InvocationTargetException unused3) {
                f36192c = null;
            }
        }
        return staticLayout != null ? staticLayout : new StaticLayout(k1Var.r(), k1Var.q(), k1Var.e(), k1Var.o(), k1Var.u(), k1Var.a(), k1Var.m(), k1Var.l(), k1Var.g(), k1Var.c(), k1Var.d());
    }

    @Override // androidx.compose.ui.text.android.i1
    public boolean b(@qd.l StaticLayout staticLayout, boolean z10) {
        return false;
    }
}