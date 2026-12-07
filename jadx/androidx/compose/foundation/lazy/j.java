package androidx.compose.foundation.lazy;

import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJC\u0010\u0016\u001a\u00020\n*\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/j;", "Landroidx/compose/foundation/lazy/i;", "<init>", "()V", "", "width", "height", "", "j", "(II)V", "Landroidx/compose/ui/g0;", "", "fraction", "i", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "g", "f", "Landroidx/compose/animation/core/z0;", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/c5;", "Landroidx/compose/runtime/c5;", "maxWidthState", "b", "maxHeightState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class j implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11295c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private c5 f11296a = b8.b(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private c5 f11297b = b8.b(Integer.MAX_VALUE);

    @Override // androidx.compose.foundation.lazy.i
    @qd.l
    public androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        return (z0Var == null && z0Var2 == null && z0Var3 == null) ? g0Var : g0Var.w3(new androidx.compose.foundation.lazy.layout.s(z0Var, z0Var2, z0Var3));
    }

    @Override // androidx.compose.foundation.lazy.i
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new w1(f10, null, this.f11297b, "fillParentMaxHeight", 2, null));
    }

    @Override // androidx.compose.foundation.lazy.i
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new w1(f10, this.f11296a, null, "fillParentMaxWidth", 4, null));
    }

    @Override // androidx.compose.foundation.lazy.i
    @qd.l
    public androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return g0Var.w3(new w1(f10, this.f11296a, this.f11297b, "fillParentMaxSize"));
    }

    public final void j(int i10, int i11) {
        this.f11296a.o(i10);
        this.f11297b.o(i11);
    }
}