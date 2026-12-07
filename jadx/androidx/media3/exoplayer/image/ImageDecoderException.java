package androidx.media3.exoplayer.image;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class ImageDecoderException extends DecoderException {
    public ImageDecoderException(String str) {
        super(str);
    }

    public ImageDecoderException(@q0 Throwable th) {
        super(th);
    }

    public ImageDecoderException(String str, @q0 Throwable th) {
        super(str, th);
    }
}