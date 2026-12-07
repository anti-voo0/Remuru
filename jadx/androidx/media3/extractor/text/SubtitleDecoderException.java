package androidx.media3.extractor.text;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class SubtitleDecoderException extends DecoderException {
    public SubtitleDecoderException(String str) {
        super(str);
    }

    public SubtitleDecoderException(@q0 Throwable th) {
        super(th);
    }

    public SubtitleDecoderException(String str, @q0 Throwable th) {
        super(str, th);
    }
}