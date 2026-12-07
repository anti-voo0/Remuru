package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.q;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: ErrorStateDrmSession.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w implements DrmSession {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final DrmSession.DrmSessionException f51781f;

    public w(DrmSession.DrmSessionException drmSessionException) {
        drmSessionException.getClass();
        this.f51781f = drmSessionException;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean a() {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public androidx.media3.decoder.b c() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public Map<String, String> d() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void e(@androidx.annotation.q0 q.a aVar) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID f() {
        return androidx.media3.common.z.f49291s2;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public byte[] g() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public DrmSession.DrmSessionException getError() {
        return this.f51781f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void h(@androidx.annotation.q0 q.a aVar) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean i(String str) {
        return false;
    }
}