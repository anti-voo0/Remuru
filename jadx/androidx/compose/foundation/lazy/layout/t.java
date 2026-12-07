package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\f*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/animation/core/z0;", "", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "<init>", "(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "p", "Landroidx/compose/animation/core/z0;", "gc", "()Landroidx/compose/animation/core/z0;", "jc", "(Landroidx/compose/animation/core/z0;)V", "q", "ic", "lc", "r", "hc", "kc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class t extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f11643s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<Float> f11644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f11645q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<Float> f11646r;

    public t(@qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        this.f11644p = z0Var;
        this.f11645q = z0Var2;
        this.f11646r = z0Var3;
    }

    @Override // androidx.compose.ui.node.c2
    @qd.l
    public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        return this;
    }

    @qd.m
    public final androidx.compose.animation.core.z0<Float> gc() {
        return this.f11644p;
    }

    @qd.m
    public final androidx.compose.animation.core.z0<Float> hc() {
        return this.f11646r;
    }

    @qd.m
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> ic() {
        return this.f11645q;
    }

    public final void jc(@qd.m androidx.compose.animation.core.z0<Float> z0Var) {
        this.f11644p = z0Var;
    }

    public final void kc(@qd.m androidx.compose.animation.core.z0<Float> z0Var) {
        this.f11646r = z0Var;
    }

    public final void lc(@qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var) {
        this.f11645q = z0Var;
    }
}