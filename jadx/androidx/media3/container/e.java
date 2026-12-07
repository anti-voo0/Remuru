package androidx.media3.container;

import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;

/* JADX INFO: compiled from: Mp4LocationData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f49596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f49597b;

    public e(@x(from = -90.0d, to = 90.0d) float f10, @x(from = -180.0d, to = 180.0d) float f11) {
        j0.e(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f49596a = f10;
        this.f49597b = f11;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f49596a == eVar.f49596a && this.f49597b == eVar.f49597b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.primitives.g.j(this.f49597b) + ((com.google.common.primitives.g.j(this.f49596a) + 527) * 31);
    }

    public String toString() {
        return "xyz: latitude=" + this.f49596a + ", longitude=" + this.f49597b;
    }
}