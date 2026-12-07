package androidx.media3.exoplayer.mediacodec;

import android.os.Bundle;

/* JADX INFO: compiled from: MediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: classes3.dex */
interface v {
    void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12);

    void b();

    void c() throws InterruptedException;

    void flush();

    void queueInputBuffer(int i10, int i11, int i12, long j10, int i13);

    void setParameters(Bundle bundle);

    void shutdown();

    void start();
}