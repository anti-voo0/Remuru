package androidx.media3.exoplayer.source.preload;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class PreloadException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.z0 f53483a;

    public PreloadException(androidx.media3.common.z0 z0Var, @androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        super(str, th);
        this.f53483a = z0Var;
    }

    public boolean a(@androidx.annotation.q0 PreloadException preloadException) {
        if (this == preloadException) {
            return true;
        }
        if (preloadException != null) {
            Throwable cause = getCause();
            Throwable cause2 = preloadException.getCause();
            if (cause == null || cause2 == null) {
                if (cause == null && cause2 == null) {
                }
            } else if (!Objects.equals(cause.getMessage(), cause2.getMessage()) || !cause.getClass().equals(cause2.getClass())) {
                return false;
            }
            if (Objects.equals(this.f53483a, preloadException.f53483a) && Objects.equals(getMessage(), preloadException.getMessage())) {
                return true;
            }
        }
        return false;
    }
}