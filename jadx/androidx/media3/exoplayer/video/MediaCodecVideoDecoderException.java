package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54598e;

    public MediaCodecVideoDecoderException(Throwable th, @androidx.annotation.q0 androidx.media3.exoplayer.mediacodec.w wVar, @androidx.annotation.q0 Surface surface) {
        super(th, wVar);
        this.f54597d = System.identityHashCode(surface);
        this.f54598e = surface == null || surface.isValid();
    }
}