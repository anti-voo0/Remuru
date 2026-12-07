package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlaybackException extends PlaybackException {

    @androidx.media3.common.util.h1
    public static final int W2 = 0;

    @androidx.media3.common.util.h1
    public static final int X2 = 1;

    @androidx.media3.common.util.h1
    public static final int Y2 = 2;

    @androidx.media3.common.util.h1
    public static final int Z2 = 3;

    @androidx.media3.common.util.h1
    public final int P2;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public final String Q2;

    @androidx.media3.common.util.h1
    public final int R2;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public final androidx.media3.common.m0 S2;

    @androidx.media3.common.util.h1
    public final int T2;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public final s0.b U2;
    final boolean V2;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private ExoPlaybackException(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, null, false);
    }

    @androidx.media3.common.util.h1
    public static ExoPlaybackException l(String str) {
        return new ExoPlaybackException(3, null, str, 1001, null, -1, null, 4, null, false);
    }

    @androidx.media3.common.util.h1
    public static ExoPlaybackException m(Throwable th, String str, int i10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i11, @androidx.annotation.q0 s0.b bVar, boolean z10, int i12) {
        if (m0Var == null) {
            i11 = 4;
        }
        return new ExoPlaybackException(1, th, null, i12, str, i10, m0Var, i11, bVar, z10);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public static ExoPlaybackException n(Throwable th, String str, int i10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i11, boolean z10, int i12) {
        return m(th, str, i10, m0Var, i11, null, z10, i12);
    }

    @androidx.media3.common.util.h1
    public static ExoPlaybackException o(IOException iOException, int i10) {
        return new ExoPlaybackException(0, iOException, i10);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public static ExoPlaybackException p(RuntimeException runtimeException) {
        return q(runtimeException, 1000);
    }

    @androidx.media3.common.util.h1
    public static ExoPlaybackException q(RuntimeException runtimeException, int i10) {
        return new ExoPlaybackException(2, runtimeException, i10);
    }

    private static String r(int i10, @androidx.annotation.q0 String str, @androidx.annotation.q0 String str2, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + m0Var + ", format_supported=" + androidx.media3.common.util.r1.A0(i12);
        }
        return !TextUtils.isEmpty(str) ? androidx.camera.core.impl.utils.i.a(str3, ": ", str) : str3;
    }

    @Override // androidx.media3.common.PlaybackException
    public boolean d(@androidx.annotation.q0 PlaybackException playbackException) {
        if (!super.d(playbackException)) {
            return false;
        }
        androidx.media3.common.util.r1.o(playbackException);
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.P2 == exoPlaybackException.P2 && Objects.equals(this.Q2, exoPlaybackException.Q2) && this.R2 == exoPlaybackException.R2 && Objects.equals(this.S2, exoPlaybackException.S2) && this.T2 == exoPlaybackException.T2 && Objects.equals(this.U2, exoPlaybackException.U2) && this.V2 == exoPlaybackException.V2;
    }

    @androidx.annotation.j
    ExoPlaybackException k(@androidx.annotation.q0 s0.b bVar) {
        String message = getMessage();
        androidx.media3.common.util.r1.o(message);
        return new ExoPlaybackException(message, getCause(), this.f47555a, this.P2, this.Q2, this.R2, this.S2, this.T2, bVar, this.f47556b, this.V2);
    }

    @androidx.media3.common.util.h1
    public Exception s() {
        com.google.common.base.j0.g0(this.P2 == 1);
        Throwable cause = getCause();
        cause.getClass();
        return (Exception) cause;
    }

    @androidx.media3.common.util.h1
    public IOException t() {
        com.google.common.base.j0.g0(this.P2 == 0);
        Throwable cause = getCause();
        cause.getClass();
        return (IOException) cause;
    }

    @androidx.media3.common.util.h1
    public RuntimeException u() {
        com.google.common.base.j0.g0(this.P2 == 2);
        Throwable cause = getCause();
        cause.getClass();
        return (RuntimeException) cause;
    }

    private ExoPlaybackException(int i10, @androidx.annotation.q0 Throwable th, @androidx.annotation.q0 String str, int i11, @androidx.annotation.q0 String str2, int i12, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i13, @androidx.annotation.q0 s0.b bVar, boolean z10) {
        this(r(i10, str, str2, i12, m0Var, i13), th, i11, i10, str2, i12, m0Var, i13, bVar, SystemClock.elapsedRealtime(), z10);
    }

    private ExoPlaybackException(String str, @androidx.annotation.q0 Throwable th, int i10, int i11, @androidx.annotation.q0 String str2, int i12, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i13, @androidx.annotation.q0 s0.b bVar, long j10, boolean z10) {
        super(str, th, i10, Bundle.EMPTY, j10);
        com.google.common.base.j0.d(!z10 || i11 == 1);
        com.google.common.base.j0.d(th != null || i11 == 3);
        this.P2 = i11;
        this.Q2 = str2;
        this.R2 = i12;
        this.S2 = m0Var;
        this.T2 = i13;
        this.U2 = bVar;
        this.V2 = z10;
    }
}