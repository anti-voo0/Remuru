package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\u0002*\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/material/ub;", "Landroidx/compose/material/lq;", "", "fraction", "<init>", "(F)V", "b", "()F", "Landroidx/compose/ui/unit/e;", "fromValue", "toValue", "a", "(Landroidx/compose/ui/unit/e;FF)F", "c", "(F)Landroidx/compose/material/ub;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@ga
public final class ub implements lq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f19467b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19468a;

    public ub(float f10) {
        this.f19468a = f10;
    }

    private final float b() {
        return this.f19468a;
    }

    public static ub d(ub ubVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = ubVar.f19468a;
        }
        ubVar.getClass();
        return new ub(f10);
    }

    @Override // androidx.compose.material.lq
    public float a(@qd.l androidx.compose.ui.unit.e eVar, float f10, float f11) {
        return androidx.compose.ui.util.f.r(f10, f11, this.f19468a);
    }

    @qd.l
    public final ub c(float f10) {
        return new ub(f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ub) && Float.compare(this.f19468a, ((ub) obj).f19468a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f19468a);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("FractionalThreshold(fraction="), this.f19468a, ')');
    }
}