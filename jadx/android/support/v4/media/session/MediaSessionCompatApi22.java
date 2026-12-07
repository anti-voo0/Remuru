package android.support.v4.media.session;

import android.media.session.MediaSession;
import androidx.annotation.x0;

/* JADX INFO: loaded from: classes.dex */
@x0(22)
class MediaSessionCompatApi22 {
    private MediaSessionCompatApi22() {
    }

    public static void setRatingType(Object obj, int i10) {
        ((MediaSession) obj).setRatingType(i10);
    }
}