package androidx.compose.foundation.shape;

import androidx.compose.ui.platform.k2;
import kotlin.Metadata;

/* JADX INFO: compiled from: CornerSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/shape/m;", "Landroidx/compose/foundation/shape/f;", "Landroidx/compose/ui/platform/k2;", "", "size", "<init>", "(F)V", "b", "()F", "Lo0/n;", "shapeSize", "Landroidx/compose/ui/unit/e;", "density", "a", "(JLandroidx/compose/ui/unit/e;)F", "", "toString", "()Ljava/lang/String;", "c", "(F)Landroidx/compose/foundation/shape/m;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "valueOverride", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m implements f, k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12862a;

    public m(float f10) {
        this.f12862a = f10;
    }

    private final float b() {
        return this.f12862a;
    }

    public static m d(m mVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = mVar.f12862a;
        }
        mVar.getClass();
        return new m(f10);
    }

    @Override // androidx.compose.foundation.shape.f
    public float a(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        return this.f12862a;
    }

    @qd.l
    public final m c(float f10) {
        return new m(f10);
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String o() {
        return this.f12862a + "px";
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f12862a, ((m) obj).f12862a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f12862a);
    }

    @qd.l
    public String toString() {
        return "CornerSize(size = " + this.f12862a + ".px)";
    }
}