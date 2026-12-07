package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/material/hb;", "Landroidx/compose/material/lq;", "Landroidx/compose/ui/unit/i;", "offset", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "()F", "Landroidx/compose/ui/unit/e;", "", "fromValue", "toValue", "a", "(Landroidx/compose/ui/unit/e;FF)F", "c", "(F)Landroidx/compose/material/hb;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@ga
public final class hb implements lq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17432b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17433a;

    public /* synthetic */ hb(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    private final float b() {
        return this.f17433a;
    }

    public static hb d(hb hbVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hbVar.f17433a;
        }
        hbVar.getClass();
        return new hb(f10);
    }

    @Override // androidx.compose.material.lq
    public float a(@qd.l androidx.compose.ui.unit.e eVar, float f10, float f11) {
        return (Math.signum(f11 - f10) * eVar.va(this.f17433a)) + f10;
    }

    @qd.l
    public final hb c(float f10) {
        return new hb(f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hb) && androidx.compose.ui.unit.i.l(this.f17433a, ((hb) obj).f17433a);
    }

    public int hashCode() {
        return Float.hashCode(this.f17433a);
    }

    @qd.l
    public String toString() {
        return "FixedThreshold(offset=" + ((Object) androidx.compose.ui.unit.i.s(this.f17433a)) + ')';
    }

    private hb(float f10) {
        this.f17433a = f10;
    }
}