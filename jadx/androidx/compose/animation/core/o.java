package androidx.compose.animation.core;

import androidx.compose.animation.core.s1;
import androidx.compose.animation.core.u1;
import androidx.compose.runtime.a9;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u00002\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a8\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0000\u0010\u00002\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b \u0010!\u001aB\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0000\u0010\u00002\b\b\u0001\u0010\"\u001a\u00020\u000f2\u001d\u0010\u001a\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b#\u0010$\u001aE\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,\"\u0004\b\u0000\u0010\u00002\u0006\u0010%\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.\u001a;\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000,\"\u0004\b\u0000\u0010\u00002\u0006\u0010%\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b/\u00100\u001a=\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b2\u00103\u001a3\u00104\u001a\b\u0012\u0004\u0012\u00028\u000001\"\u0004\b\u0000\u0010\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\b\b\u0002\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b4\u00105\u001a%\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b7\u00108\u001a1\u0010=\u001a\b\u0012\u0004\u0012\u00028\u000009\"\u0004\b\u0000\u0010\u00002\f\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010<\u001a\u00020;H\u0001¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "data", "b", "(Landroidx/compose/animation/core/b4;Ljava/lang/Object;)Landroidx/compose/animation/core/v;", "", "durationMillis", "delayMillis", "Landroidx/compose/animation/core/l0;", "easing", "Landroidx/compose/animation/core/a4;", "s", "(IILandroidx/compose/animation/core/l0;)Landroidx/compose/animation/core/a4;", "", "dampingRatio", "stiffness", "visibilityThreshold", "Landroidx/compose/animation/core/s2;", "q", "(FFLjava/lang/Object;)Landroidx/compose/animation/core/s2;", "Lkotlin/Function1;", "Landroidx/compose/animation/core/s1$b;", "", "Lkotlin/ExtensionFunctionType;", "init", "Landroidx/compose/animation/core/s1;", "h", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/s1;", "Landroidx/compose/animation/core/u1$a;", "Landroidx/compose/animation/core/u1;", "j", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/u1;", "periodicBias", "i", "(FLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/core/u1;", "iterations", "Landroidx/compose/animation/core/k0;", "animation", "Landroidx/compose/animation/core/g2;", "repeatMode", "Landroidx/compose/animation/core/v2;", "initialStartOffset", "Landroidx/compose/animation/core/h2;", "m", "(ILandroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;J)Landroidx/compose/animation/core/h2;", "k", "(ILandroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;)Landroidx/compose/animation/core/h2;", "Landroidx/compose/animation/core/h1;", "f", "(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;J)Landroidx/compose/animation/core/h1;", "d", "(Landroidx/compose/animation/core/k0;Landroidx/compose/animation/core/g2;)Landroidx/compose/animation/core/h1;", "Landroidx/compose/animation/core/m2;", "o", "(I)Landroidx/compose/animation/core/m2;", "Landroidx/compose/animation/core/n;", "animationSpec", "", "startDelayNanos", "c", "(Landroidx/compose/animation/core/n;J)Landroidx/compose/animation/core/n;", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends v> V b(b4<T, V> b4Var, T t10) {
        if (t10 == null) {
            return null;
        }
        return b4Var.a().invoke(t10);
    }

    @a9
    @qd.l
    public static final <T> n<T> c(@qd.l n<T> nVar, long j10) {
        return new t2(nVar, j10);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the infinite repeatable function that accepts start offset.")
    @a9
    public static final /* synthetic */ h1 d(k0 k0Var, g2 g2Var) {
        return new h1(k0Var, g2Var, v2.d(0, 0, 2, null), (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ h1 e(k0 k0Var, g2 g2Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g2Var = g2.Restart;
        }
        return d(k0Var, g2Var);
    }

    @a9
    @qd.l
    public static final <T> h1<T> f(@qd.l k0<T> k0Var, @qd.l g2 g2Var, long j10) {
        return new h1<>(k0Var, g2Var, j10, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ h1 g(k0 k0Var, g2 g2Var, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g2Var = g2.Restart;
        }
        if ((i10 & 4) != 0) {
            j10 = v2.d(0, 0, 2, null);
        }
        return f(k0Var, g2Var, j10);
    }

    @a9
    @qd.l
    public static final <T> s1<T> h(@qd.l Function1<? super s1.b<T>, Unit> function1) {
        s1.b bVar = new s1.b();
        function1.invoke(bVar);
        return new s1<>(bVar);
    }

    @qd.l
    public static final <T> u1<T> i(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l Function1<? super u1.a<T>, Unit> function1) {
        u1.a aVar = new u1.a(null);
        function1.invoke(aVar);
        return new u1<>(aVar, f10);
    }

    @qd.l
    public static final <T> u1<T> j(@qd.l Function1<? super u1.a<T>, Unit> function1) {
        u1.a aVar = new u1.a(null);
        function1.invoke(aVar);
        return new u1<>(aVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the repeatable function that accepts start offset.")
    @a9
    public static final /* synthetic */ h2 k(int i10, k0 k0Var, g2 g2Var) {
        return new h2(i10, k0Var, g2Var, v2.d(0, 0, 2, null), (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ h2 l(int i10, k0 k0Var, g2 g2Var, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            g2Var = g2.Restart;
        }
        return k(i10, k0Var, g2Var);
    }

    @a9
    @qd.l
    public static final <T> h2<T> m(int i10, @qd.l k0<T> k0Var, @qd.l g2 g2Var, long j10) {
        return new h2<>(i10, k0Var, g2Var, j10, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ h2 n(int i10, k0 k0Var, g2 g2Var, long j10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            g2Var = g2.Restart;
        }
        if ((i11 & 8) != 0) {
            j10 = v2.d(0, 0, 2, null);
        }
        return m(i10, k0Var, g2Var, j10);
    }

    @a9
    @qd.l
    public static final <T> m2<T> o(int i10) {
        return new m2<>(i10);
    }

    public static m2 p(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return new m2(i10);
    }

    @a9
    @qd.l
    public static final <T> s2<T> q(float f10, float f11, @qd.m T t10) {
        return new s2<>(f10, f11, t10);
    }

    public static s2 r(float f10, float f11, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return new s2(f10, f11, obj);
    }

    @a9
    @qd.l
    public static final <T> a4<T> s(int i10, int i11, @qd.l l0 l0Var) {
        return new a4<>(i10, i11, l0Var);
    }

    public static a4 t(int i10, int i11, l0 l0Var, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 300;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            l0Var = v0.d();
        }
        return new a4(i10, i11, l0Var);
    }
}