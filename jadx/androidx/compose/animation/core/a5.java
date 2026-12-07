package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/a5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/w4;", "", "b", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a5<V extends v> extends w4<V> {

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @Deprecated
        public static <V extends v> V a(@qd.l a5<V> a5Var, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
            return (V) a5.super.e(v10, v11, v12);
        }

        @Deprecated
        public static <V extends v> boolean b(@qd.l a5<V> a5Var) {
            a5Var.getClass();
            return false;
        }
    }

    static /* synthetic */ boolean f(a5 a5Var) {
        a5Var.getClass();
        return false;
    }

    @Override // androidx.compose.animation.core.w4
    default boolean b() {
        return false;
    }
}