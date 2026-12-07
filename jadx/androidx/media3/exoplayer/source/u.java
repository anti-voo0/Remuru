package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.s3;

/* JADX INFO: compiled from: EmptySampleStream.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class u implements q1 {
    @Override // androidx.media3.exoplayer.source.q1
    public void b() {
    }

    @Override // androidx.media3.exoplayer.source.q1
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        decoderInputBuffer.o(4);
        return -4;
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int r(long j10) {
        return 0;
    }
}