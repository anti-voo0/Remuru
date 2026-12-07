package androidx.media3.exoplayer.offline;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: compiled from: Downloader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface u {

    /* JADX INFO: compiled from: Downloader.java */
    public interface a {
        void a(long j10, long j11, float f10);
    }

    void a(@q0 a aVar) throws InterruptedException, IOException;

    void cancel();

    void remove();
}