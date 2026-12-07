package androidx.media3.common;

import androidx.compose.material3.ob;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class VideoFrameProcessingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47567a;

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, long j10) {
        StringBuilder sbA = ob.a(str);
        sbA.append(c(j10));
        super(sbA.toString());
        this.f47567a = j10;
    }

    public static VideoFrameProcessingException a(Exception exc) {
        return b(exc, z.f49203b);
    }

    public static VideoFrameProcessingException b(Exception exc, long j10) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j10);
    }

    private static String c(long j10) {
        return j10 == z.f49203b ? " @UNSET" : androidx.camera.camera2.internal.u.a(" @", j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoFrameProcessingException(String str, Throwable th, long j10) {
        StringBuilder sbA = ob.a(str);
        sbA.append(c(j10));
        super(sbA.toString(), th);
        this.f47567a = j10;
    }

    public VideoFrameProcessingException(String str) {
        this(str, z.f49203b);
    }

    public VideoFrameProcessingException(String str, Throwable th) {
        this(str, th, z.f49203b);
    }

    public VideoFrameProcessingException(Throwable th) {
        this(th, z.f49203b);
    }

    public VideoFrameProcessingException(Throwable th, long j10) {
        super(c(j10), th);
        this.f47567a = j10;
    }
}