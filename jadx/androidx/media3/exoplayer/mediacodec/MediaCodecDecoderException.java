package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class MediaCodecDecoderException extends DecoderException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    public final w f52168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f52169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52170c;

    public MediaCodecDecoderException(Throwable th, @androidx.annotation.q0 w wVar) {
        StringBuilder sb2 = new StringBuilder("Decoder failed: ");
        sb2.append(wVar == null ? null : wVar.f52339a);
        super(sb2.toString(), th);
        this.f52168a = wVar;
        this.f52169b = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.f52170c = a(th);
    }

    private static int a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}