package androidx.compose.ui.unit;

import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidDensity.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/unit/y;", "Lg1/a;", "", "fontScale", "<init>", "(F)V", "c", "()F", "sp", "b", "(F)F", "dp", "a", "d", "(F)Landroidx/compose/ui/unit/y;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37269a;

    public y(float f10) {
        this.f37269a = f10;
    }

    private final float c() {
        return this.f37269a;
    }

    public static y e(y yVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = yVar.f37269a;
        }
        yVar.getClass();
        return new y(f10);
    }

    @Override // g1.a
    public float a(float f10) {
        return f10 / this.f37269a;
    }

    @Override // g1.a
    public float b(float f10) {
        return f10 * this.f37269a;
    }

    @qd.l
    public final y d(float f10) {
        return new y(f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && Float.compare(this.f37269a, ((y) obj).f37269a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f37269a);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f37269a, ')');
    }
}