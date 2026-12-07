package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: compiled from: Decoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface d<I, O, E extends DecoderException> {
    @q0
    O a() throws DecoderException;

    void b(I i10) throws DecoderException;

    void c(long j10);

    @q0
    I d() throws DecoderException;

    void flush();

    String getName();

    void release();
}