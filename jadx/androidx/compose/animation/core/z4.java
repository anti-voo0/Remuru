package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/z4;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/a5;", "initialValue", "targetValue", "initialVelocity", "", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "", "a", "()I", "durationMillis", "k", "delayMillis", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface z4<V extends v> extends a5<V> {

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static <V extends v> long a(@qd.l z4<V> z4Var, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
            return z4.super.c(v10, v11, v12);
        }

        @qd.l
        @Deprecated
        public static <V extends v> V b(@qd.l z4<V> z4Var, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
            return (V) z4.super.e(v10, v11, v12);
        }

        @Deprecated
        public static <V extends v> boolean c(@qd.l z4<V> z4Var) {
            z4Var.getClass();
            return false;
        }
    }

    static /* synthetic */ boolean m(z4 z4Var) {
        z4Var.getClass();
        return false;
    }

    int a();

    @Override // androidx.compose.animation.core.w4
    default long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return ((long) (a() + k())) * 1000000;
    }

    int k();
}