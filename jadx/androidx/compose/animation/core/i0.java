package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: DecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\b\b\u0003\u0010\r\u001a\u00020\n2\b\b\u0003\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/g0;", "Landroidx/compose/animation/core/b4;", "typeConverter", "initialValue", "initialVelocity", "b", "(Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/animation/core/g0;FF)F", "frictionMultiplier", "absVelocityThreshold", "c", "(FF)Landroidx/compose/animation/core/g0;", "Landroidx/compose/animation/core/b1;", "e", "(Landroidx/compose/animation/core/b1;)Landroidx/compose/animation/core/g0;", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i0 {
    public static final float a(@qd.l g0<Float> g0Var, float f10, float f11) {
        return ((r) ((c5) g0Var.a(v4.P(FloatCompanionObject.f108300a))).d(new r(f10), new r(f11))).f();
    }

    public static final <T, V extends v> T b(@qd.l g0<T> g0Var, @qd.l b4<T, V> b4Var, T t10, T t11) {
        return (T) b4Var.b().invoke(((c5) g0Var.a(b4Var)).d((v) b4Var.a().invoke(t10), (v) b4Var.a().invoke(t11)));
    }

    @qd.l
    public static final <T> g0<T> c(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f11) {
        return new h0(new d1(f10, f11));
    }

    public static /* synthetic */ g0 d(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.1f;
        }
        return c(f10, f11);
    }

    @qd.l
    public static final <T> g0<T> e(@qd.l b1 b1Var) {
        return new h0(b1Var);
    }
}