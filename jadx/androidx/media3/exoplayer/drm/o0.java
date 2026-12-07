package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.drm.p0;
import androidx.media3.exoplayer.drm.x;
import java.util.UUID;

/* JADX INFO: compiled from: LocalMediaDrmCallback.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0.b f51740a;

    public o0(byte[] bArr) {
        bArr.getClass();
        this.f51740a = new p0.b(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.p0
    public p0.b a(UUID uuid, x.b bVar) {
        return this.f51740a;
    }

    @Override // androidx.media3.exoplayer.drm.p0
    public p0.b b(UUID uuid, x.h hVar) {
        throw new UnsupportedOperationException();
    }
}