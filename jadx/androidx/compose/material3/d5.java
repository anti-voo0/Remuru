package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the chipBorder functions instead")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/d5;", "", "Landroidx/compose/ui/graphics/h2;", "borderColor", "disabledBorderColor", "Landroidx/compose/ui/unit/i;", "borderWidth", "<init>", "(JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/l1;", "a", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "b", "c", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21368d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21371c;

    public /* synthetic */ d5(long j10, long j11, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.foundation.l1> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1899621712, i10, -1, "androidx.compose.material3.ChipBorder.borderStroke (Chip.kt:2915)");
        }
        androidx.compose.runtime.d9<androidx.compose.foundation.l1> d9VarW = androidx.compose.runtime.t8.w(androidx.compose.foundation.m1.a(this.f21371c, z10 ? this.f21369a : this.f21370b), h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21369a, d5Var.f21369a) && ULong.o(this.f21370b, d5Var.f21370b) && androidx.compose.ui.unit.i.l(this.f21371c, d5Var.f21371c);
    }

    public int hashCode() {
        return Float.hashCode(this.f21371c) + androidx.compose.animation.d1.a(this.f21370b, androidx.compose.ui.graphics.h2.K(this.f21369a) * 31, 31);
    }

    private d5(long j10, long j11, float f10) {
        this.f21369a = j10;
        this.f21370b = j11;
        this.f21371c = f10;
    }
}