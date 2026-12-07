package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.util.h1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class MediaDrmCallbackException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.datasource.v f51683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f51684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f51685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51686d;

    public MediaDrmCallbackException(androidx.media3.datasource.v vVar, Uri uri, Map<String, List<String>> map, long j10, Throwable th) {
        super(th);
        this.f51683a = vVar;
        this.f51684b = uri;
        this.f51685c = map;
        this.f51686d = j10;
    }
}