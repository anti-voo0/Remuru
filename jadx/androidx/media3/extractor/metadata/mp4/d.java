package androidx.media3.extractor.metadata.mp4;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.primitives.g;

/* JADX INFO: compiled from: SmtaMetadataEntry.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f55705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55706b;

    public d(float f10, int i10) {
        this.f55705a = f10;
        this.f55706b = i10;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f55705a == dVar.f55705a && this.f55706b == dVar.f55706b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((g.j(this.f55705a) + 527) * 31) + this.f55706b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f55705a + ", svcTemporalLayerCount=" + this.f55706b;
    }
}