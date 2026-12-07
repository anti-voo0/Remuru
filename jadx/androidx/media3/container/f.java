package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;

/* JADX INFO: compiled from: Mp4OrientationData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49598a;

    public f(int i10) {
        j0.e(i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270, "Unsupported orientation");
        this.f49598a = i10;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f49598a == ((f) obj).f49598a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f49598a) + 527;
    }

    public String toString() {
        return "Orientation= " + this.f49598a;
    }
}