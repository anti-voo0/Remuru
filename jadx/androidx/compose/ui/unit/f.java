package androidx.compose.ui.unit;

import kotlin.Metadata;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/unit/f;", "Landroidx/compose/ui/unit/e;", "", "density", "fontScale", "<init>", "(FF)V", "i", "()F", "o", "w", "(FF)Landroidx/compose/ui/unit/f;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "b", "s0", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f37231b;

    public f(float f10, float f11) {
        this.f37230a = f10;
        this.f37231b = f11;
    }

    public static f z(f fVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fVar.f37230a;
        }
        if ((i10 & 2) != 0) {
            f11 = fVar.f37231b;
        }
        fVar.getClass();
        return new f(f10, f11);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f37230a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f37230a, fVar.f37230a) == 0 && Float.compare(this.f37231b, fVar.f37231b) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f37231b) + (Float.hashCode(this.f37230a) * 31);
    }

    public final float i() {
        return this.f37230a;
    }

    public final float o() {
        return this.f37231b;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f37231b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f37230a);
        sb2.append(", fontScale=");
        return androidx.compose.animation.e.a(sb2, this.f37231b, ')');
    }

    @qd.l
    public final f w(float f10, float f11) {
        return new f(f10, f11);
    }
}