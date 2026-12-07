package androidx.constraintlayout.compose.carousel;

import androidx.compose.runtime.z2;
import androidx.compose.ui.unit.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002HÂ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\f\u0010\u001b\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/constraintlayout/compose/carousel/c;", "Landroidx/constraintlayout/compose/carousel/h;", "Landroidx/compose/ui/unit/i;", "offset", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "()F", "Landroidx/compose/ui/unit/e;", "", "fromValue", "toValue", "a", "(Landroidx/compose/ui/unit/e;FF)F", "c", "(F)Landroidx/constraintlayout/compose/carousel/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f37796b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37797a;

    public /* synthetic */ c(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    private final float b() {
        return this.f37797a;
    }

    public static c d(c cVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = cVar.f37797a;
        }
        cVar.getClass();
        return new c(f10);
    }

    @Override // androidx.constraintlayout.compose.carousel.h
    public float a(@l androidx.compose.ui.unit.e eVar, float f10, float f11) {
        return (Math.signum(f11 - f10) * eVar.va(this.f37797a)) + f10;
    }

    @l
    public final c c(float f10) {
        return new c(f10);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && i.l(this.f37797a, ((c) obj).f37797a);
    }

    public int hashCode() {
        return Float.hashCode(this.f37797a);
    }

    @l
    public String toString() {
        return "FixedThreshold(offset=" + ((Object) i.s(this.f37797a)) + ')';
    }

    private c(float f10) {
        this.f37797a = f10;
    }
}