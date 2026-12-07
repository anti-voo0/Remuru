package androidx.media3.exoplayer.source;

import androidx.media3.common.o4;
import androidx.media3.common.z0;

/* JADX INFO: compiled from: TimelineWithUpdatedMediaItem.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class b2 extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.common.z0 f53010f;

    private b2(o4 o4Var, androidx.media3.common.z0 z0Var) {
        super(o4Var);
        this.f53010f = z0Var;
    }

    public static b2 D(o4 o4Var, androidx.media3.common.z0 z0Var) {
        return o4Var instanceof b2 ? new b2(((b2) o4Var).f52912e, z0Var) : new b2(o4Var, z0Var);
    }

    @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
    public o4.d x(int i10, o4.d dVar, long j10) {
        super.x(i10, dVar, j10);
        androidx.media3.common.z0 z0Var = this.f53010f;
        dVar.f48522c = z0Var;
        z0.h hVar = z0Var.f49337b;
        dVar.f48521b = hVar != null ? hVar.f49446i : null;
        return dVar;
    }
}