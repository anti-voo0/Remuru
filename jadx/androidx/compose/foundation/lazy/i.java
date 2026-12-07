package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.l5;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyItemScope.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0006JI\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/i;", "", "Landroidx/compose/ui/g0;", "", "fraction", "i", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "g", "f", "Landroidx/compose/animation/core/z0;", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@v1
public interface i {

    /* JADX INFO: compiled from: LazyItemScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 a(@qd.l i iVar, @qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
            iVar.getClass();
            return g0Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.g0 b(i iVar, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            z0Var2 = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 4) != 0) {
            z0Var3 = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        return iVar.a(g0Var, z0Var, z0Var2, z0Var3);
    }

    static /* synthetic */ androidx.compose.ui.g0 c(i iVar, androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return iVar.f(g0Var, f10);
    }

    static /* synthetic */ androidx.compose.ui.g0 d(i iVar, androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return iVar.g(g0Var, f10);
    }

    static /* synthetic */ androidx.compose.ui.g0 e(i iVar, androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return iVar.i(g0Var, f10);
    }

    static androidx.compose.ui.g0 h(i iVar, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3) {
        iVar.getClass();
        return g0Var;
    }

    @qd.l
    default androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        return g0Var;
    }

    @qd.l
    androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    @qd.l
    androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    @qd.l
    androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);
}