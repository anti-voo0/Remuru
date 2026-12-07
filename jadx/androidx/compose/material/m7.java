package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@ga
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0015\u0010\u0013J\u001a\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001e¨\u0006$"}, d2 = {"Landroidx/compose/material/m7;", "Landroidx/compose/material/ki;", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "leadingIconColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "<init>", "(JJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "selected", "Landroidx/compose/runtime/d9;", "d", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "c", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "e", "f", "g", "h", "i", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m7 implements ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f18172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f18173i;

    public /* synthetic */ m7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18);
    }

    @Override // androidx.compose.material.ki
    @androidx.compose.runtime.internal.k0(endOffset = 30251, key = 189838188, startOffset = 29926)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(189838188);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(189838188, i10, -1, "androidx.compose.material.DefaultSelectableChipColors.leadingIconColor (Chip.kt:658)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18170f : !z11 ? this.f18167c : this.f18173i), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.ki
    @androidx.compose.runtime.internal.k0(endOffset = 29895, key = 2025240134, startOffset = 29586)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(2025240134);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2025240134, i10, -1, "androidx.compose.material.DefaultSelectableChipColors.contentColor (Chip.kt:647)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18169e : !z11 ? this.f18166b : this.f18172h), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    @Override // androidx.compose.material.ki
    @androidx.compose.runtime.internal.k0(endOffset = 29555, key = -403836585, startOffset = 29234)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-403836585);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-403836585, i10, -1, "androidx.compose.material.DefaultSelectableChipColors.backgroundColor (Chip.kt:636)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(!z10 ? this.f18168d : !z11 ? this.f18165a : this.f18171g), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m7.class != obj.getClass()) {
            return false;
        }
        m7 m7Var = (m7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18165a, m7Var.f18165a) && ULong.o(this.f18166b, m7Var.f18166b) && ULong.o(this.f18167c, m7Var.f18167c) && ULong.o(this.f18168d, m7Var.f18168d) && ULong.o(this.f18169e, m7Var.f18169e) && ULong.o(this.f18170f, m7Var.f18170f) && ULong.o(this.f18171g, m7Var.f18171g) && ULong.o(this.f18172h, m7Var.f18172h) && ULong.o(this.f18173i, m7Var.f18173i);
    }

    public int hashCode() {
        return ULong.u(this.f18173i) + androidx.compose.animation.d1.a(this.f18172h, androidx.compose.animation.d1.a(this.f18171g, androidx.compose.animation.d1.a(this.f18170f, androidx.compose.animation.d1.a(this.f18169e, androidx.compose.animation.d1.a(this.f18168d, androidx.compose.animation.d1.a(this.f18167c, androidx.compose.animation.d1.a(this.f18166b, androidx.compose.ui.graphics.h2.K(this.f18165a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    private m7(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.f18165a = j10;
        this.f18166b = j11;
        this.f18167c = j12;
        this.f18168d = j13;
        this.f18169e = j14;
        this.f18170f = j15;
        this.f18171g = j16;
        this.f18172h = j17;
        this.f18173i = j18;
    }
}