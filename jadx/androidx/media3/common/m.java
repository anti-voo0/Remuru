package androidx.media3.common;

/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48284c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f48286b;

    public m(int i10, float f10) {
        this.f48285a = i10;
        this.f48286b = f10;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.f48285a == mVar.f48285a && Float.compare(mVar.f48286b, this.f48286b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f48286b) + ((527 + this.f48285a) * 31);
    }
}