package androidx.media3.exoplayer;

import android.os.Handler;

/* JADX INFO: compiled from: RenderersFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface m5 {
    @androidx.annotation.q0
    default h5 a(h5 h5Var, Handler handler, androidx.media3.exoplayer.video.r0 r0Var, androidx.media3.exoplayer.audio.f0 f0Var, androidx.media3.exoplayer.text.h hVar, androidx.media3.exoplayer.metadata.b bVar) {
        return null;
    }

    h5[] b(Handler handler, androidx.media3.exoplayer.video.r0 r0Var, androidx.media3.exoplayer.audio.f0 f0Var, androidx.media3.exoplayer.text.h hVar, androidx.media3.exoplayer.metadata.b bVar);
}