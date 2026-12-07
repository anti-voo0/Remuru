package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public interface o extends androidx.media3.common.b0 {

    /* JADX INFO: compiled from: DataSource.java */
    public interface a {
        @androidx.media3.common.util.h1
        o a();
    }

    @androidx.media3.common.util.h1
    long a(v vVar) throws IOException;

    @androidx.media3.common.util.h1
    default Map<String, List<String>> b() {
        return Collections.EMPTY_MAP;
    }

    @androidx.media3.common.util.h1
    void close() throws IOException;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    Uri getUri();

    @androidx.media3.common.util.h1
    void k(m1 m1Var);
}