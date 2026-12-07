package androidx.core.graphics;

import android.graphics.PointF;

/* JADX INFO: compiled from: PathSegment.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f43032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f43033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f43034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f43035d;

    public s(PointF pointF, float f10, PointF pointF2, float f11) {
        androidx.core.util.t.m(pointF, "start == null");
        this.f43032a = pointF;
        this.f43033b = f10;
        androidx.core.util.t.m(pointF2, "end == null");
        this.f43034c = pointF2;
        this.f43035d = f11;
    }

    public PointF a() {
        return this.f43034c;
    }

    public float b() {
        return this.f43035d;
    }

    public PointF c() {
        return this.f43032a;
    }

    public float d() {
        return this.f43033b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f43033b, sVar.f43033b) == 0 && Float.compare(this.f43035d, sVar.f43035d) == 0 && this.f43032a.equals(sVar.f43032a) && this.f43034c.equals(sVar.f43034c);
    }

    public int hashCode() {
        int iHashCode = this.f43032a.hashCode() * 31;
        float f10 = this.f43033b;
        int iHashCode2 = (this.f43034c.hashCode() + ((iHashCode + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31)) * 31;
        float f11 = this.f43035d;
        return iHashCode2 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PathSegment{start=");
        sb2.append(this.f43032a);
        sb2.append(", startFraction=");
        sb2.append(this.f43033b);
        sb2.append(", end=");
        sb2.append(this.f43034c);
        sb2.append(", endFraction=");
        return androidx.compose.animation.e.a(sb2, this.f43035d, '}');
    }
}