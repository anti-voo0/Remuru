package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class DecoderException extends Exception {
    public DecoderException(String str) {
        super(str);
    }

    public DecoderException(@q0 Throwable th) {
        super(th);
    }

    public DecoderException(String str, @q0 Throwable th) {
        super(str, th);
    }
}