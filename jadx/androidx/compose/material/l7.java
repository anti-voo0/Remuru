package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/l7;", "Landroidx/compose/material/zg;", "Landroidx/compose/ui/graphics/h2;", "selectedColor", "unselectedColor", "disabledColor", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "selected", "Landroidx/compose/runtime/d9;", "a", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "b", "c", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l7 implements zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18037c;

    public /* synthetic */ l7(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    @Override // androidx.compose.material.zg
    @androidx.compose.runtime.internal.k0(endOffset = 7671, key = 1243421834, startOffset = 7104)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        h0Var.N(1243421834);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1243421834, i10, -1, "androidx.compose.material.DefaultRadioButtonColors.radioColor (RadioButton.kt:176)");
        }
        long j10 = !z10 ? this.f18037c : !z11 ? this.f18036b : this.f18035a;
        if (z10) {
            h0Var.N(-1312667467);
            h0Var2 = h0Var;
            d9VarW = androidx.compose.animation.i2.c(j10, androidx.compose.animation.core.o.t(100, 0, null, 6, null), null, null, h0Var2, 48, 12);
            h0Var2.J();
        } else {
            h0Var2 = h0Var;
            h0Var2.N(-1312564764);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j10), h0Var2, 0);
            h0Var2.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var2.J();
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l7.class != obj.getClass()) {
            return false;
        }
        l7 l7Var = (l7) obj;
        return androidx.compose.ui.graphics.h2.y(this.f18035a, l7Var.f18035a) && ULong.o(this.f18036b, l7Var.f18036b) && ULong.o(this.f18037c, l7Var.f18037c);
    }

    public int hashCode() {
        return ULong.u(this.f18037c) + androidx.compose.animation.d1.a(this.f18036b, androidx.compose.ui.graphics.h2.K(this.f18035a) * 31, 31);
    }

    private l7(long j10, long j11, long j12) {
        this.f18035a = j10;
        this.f18036b = j11;
        this.f18037c = j12;
    }
}