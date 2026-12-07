package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: compiled from: SynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes3.dex */
class t0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f52329a;

    public t0(MediaCodec mediaCodec) {
        this.f52329a = mediaCodec;
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12) {
        this.f52329a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void b() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void c() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void flush() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.f52329a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void setParameters(Bundle bundle) {
        this.f52329a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void shutdown() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.v
    public void start() {
    }
}