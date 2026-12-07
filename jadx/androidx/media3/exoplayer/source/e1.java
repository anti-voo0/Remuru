package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.exoplayer.analytics.j4;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface e1 {

    /* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
    public interface a {
        e1 a(j4 j4Var);
    }

    void a(long j10, long j11);

    void b(androidx.media3.common.b0 b0Var, Uri uri, Map<String, List<String>> map, long j10, long j11, androidx.media3.extractor.u uVar) throws IOException;

    long c();

    @androidx.annotation.q0
    default String d() {
        return null;
    }

    void e();

    int f(androidx.media3.extractor.q0 q0Var) throws IOException;

    void release();
}