package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class DownloadException extends IOException {
    public DownloadException(String str) {
        super(str);
    }

    public DownloadException(Throwable th) {
        super(th);
    }
}