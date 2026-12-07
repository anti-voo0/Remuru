package androidx.constraintlayout.compose.carousel;

import androidx.compose.runtime.z2;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\u0002*\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/constraintlayout/compose/carousel/d;", "Landroidx/constraintlayout/compose/carousel/h;", "", "fraction", "<init>", "(F)V", "b", "()F", "Landroidx/compose/ui/unit/e;", "fromValue", "toValue", "a", "(Landroidx/compose/ui/unit/e;FF)F", "c", "(F)Landroidx/constraintlayout/compose/carousel/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f37798b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37799a;

    public d(float f10) {
        this.f37799a = f10;
    }

    private final float b() {
        return this.f37799a;
    }

    public static d d(d dVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = dVar.f37799a;
        }
        dVar.getClass();
        return new d(f10);
    }

    @Override // androidx.constraintlayout.compose.carousel.h
    public float a(@l androidx.compose.ui.unit.e eVar, float f10, float f11) {
        return androidx.compose.ui.util.f.r(f10, f11, this.f37799a);
    }

    @l
    public final d c(float f10) {
        return new d(f10);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f37799a, ((d) obj).f37799a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f37799a);
    }

    @l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("FractionalThreshold(fraction="), this.f37799a, ')');
    }
}