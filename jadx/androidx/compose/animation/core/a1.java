package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: FloatAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\b\b\u0000\u0010\u0010*\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/a1;", "Landroidx/compose/animation/core/n;", "", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "g", "(JFFF)F", "b", "f", "(FFF)F", "c", "(FFF)J", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/b5;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/b5;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a1 extends n<Float> {

    /* JADX INFO: compiled from: FloatAnimationSpec.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static float a(@qd.l a1 a1Var, float f10, float f11, float f12) {
            return a1.super.f(f10, f11, f12);
        }

        @qd.l
        @Deprecated
        public static <V extends v> b5<V> b(@qd.l a1 a1Var, @qd.l b4<Float, V> b4Var) {
            return a1.d(a1Var, b4Var);
        }
    }

    static b5 d(a1 a1Var, b4 b4Var) {
        a1Var.getClass();
        return new b5(a1Var);
    }

    float b(long j10, float f10, float f11, float f12);

    long c(float f10, float f11, float f12);

    default float f(float f10, float f11, float f12) {
        return b(c(f10, f11, f12), f10, f11, f12);
    }

    float g(long j10, float f10, float f11, float f12);

    @Override // androidx.compose.animation.core.n
    @qd.l
    default <V extends v> b5<V> a(@qd.l b4<Float, V> b4Var) {
        return new b5<>(this);
    }
}