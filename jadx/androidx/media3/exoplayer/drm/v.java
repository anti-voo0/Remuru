package androidx.media3.exoplayer.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.drm.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DummyExoMediaDrm.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v implements x {
    public static v w() {
        return new v();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void a() {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public Map<String, String> b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public x.h c() {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public byte[] e() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void f(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void g(String str, String str2) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    @androidx.annotation.q0
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void i(String str, byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public String j(String str) {
        return "";
    }

    @Override // androidx.media3.exoplayer.drm.x
    @androidx.annotation.q0
    public byte[] k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void m(@androidx.annotation.q0 x.e eVar) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void n(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public int o() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.x
    public androidx.media3.decoder.b p(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void q(@androidx.annotation.q0 x.f fVar) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public boolean r(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void release() {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void s(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public byte[] t(String str) {
        return r1.f48988f;
    }

    @Override // androidx.media3.exoplayer.drm.x
    public void u(@androidx.annotation.q0 x.d dVar) {
    }

    @Override // androidx.media3.exoplayer.drm.x
    public x.b v(byte[] bArr, @androidx.annotation.q0 List<DrmInitData.SchemeData> list, int i10, @androidx.annotation.q0 HashMap<String, String> map) {
        throw new IllegalStateException();
    }
}