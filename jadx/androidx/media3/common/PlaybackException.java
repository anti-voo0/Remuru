package androidx.media3.common;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class PlaybackException extends Exception {
    public static final int A = 2004;
    public static final int A2 = 6004;
    public static final int B = 2005;
    public static final int B2 = 6005;
    public static final int C = 2006;
    public static final int C2 = 6006;
    public static final int D = 2007;
    public static final int D2 = 6007;
    public static final int E = 2008;
    public static final int E2 = 6008;
    public static final int F = 3001;

    @androidx.media3.common.util.h1
    public static final int F2 = 7000;
    public static final int G = 3002;

    @androidx.media3.common.util.h1
    public static final int G2 = 7001;
    public static final int H = 3003;
    public static final int H2 = 1000000;
    public static final int I = 3004;
    public static final int L = 4001;
    public static final int M = 4002;

    @androidx.media3.common.util.h1
    protected static final int O2 = 1000;
    public static final int Q = 4003;
    public static final int Q1 = 5003;
    public static final int X = 4004;
    public static final int Y = 4005;
    public static final int Z = 4006;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47525d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47526e = -3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47527f = -4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f47528g = -6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f47529h = -100;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f47530i = -102;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f47531j = -103;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f47532k = -104;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f47533l = -105;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f47534m = -106;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f47535n = -107;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f47536o = -108;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f47537p = -109;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f47538p0 = 5001;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f47539p1 = 5002;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f47540p2 = 5004;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f47541q = -110;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f47542r = 1000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f47543s = 1001;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f47544t = 1002;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f47545u = 1003;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f47546v = 1004;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f47547w = 2000;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f47548w2 = 6000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f47549x = 2001;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f47550x2 = 6001;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f47551y = 2002;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f47552y2 = 6002;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f47553z = 2003;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f47554z2 = 6003;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final Bundle f47557c;
    private static final String I2 = androidx.media3.common.util.r1.k1(0);
    private static final String J2 = Integer.toString(1, 36);
    private static final String K2 = Integer.toString(2, 36);
    private static final String L2 = Integer.toString(3, 36);
    private static final String M2 = Integer.toString(4, 36);
    private static final String N2 = Integer.toString(5, 36);

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @androidx.media3.common.util.h1
    public PlaybackException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10) {
        this(str, th, i10, Bundle.EMPTY, androidx.media3.common.util.k.f48919a.elapsedRealtime());
    }

    @androidx.media3.common.util.h1
    public static boolean a(@androidx.annotation.q0 PlaybackException playbackException, @androidx.annotation.q0 PlaybackException playbackException2) {
        return playbackException != null ? playbackException.d(playbackException2) : playbackException2 == null;
    }

    private static RemoteException b(@androidx.annotation.q0 String str) {
        return new RemoteException(str);
    }

    private static Throwable c(Class<?> cls, @androidx.annotation.q0 String str) throws Exception {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    @androidx.media3.common.util.h1
    public static PlaybackException e(Bundle bundle) {
        return new PlaybackException(bundle);
    }

    @androidx.annotation.q0
    private static Throwable f(Bundle bundle) {
        String string = bundle.getString(L2);
        String string2 = bundle.getString(M2);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, PlaybackException.class.getClassLoader());
            Throwable thC = Throwable.class.isAssignableFrom(cls) ? c(cls, string2) : null;
            return thC == null ? new RemoteException(string2) : thC;
        } catch (Throwable unused) {
            return new RemoteException(string2);
        }
    }

    public static String h(int i10) {
        if (i10 == -100) {
            return "ERROR_CODE_DISCONNECTED";
        }
        if (i10 == -6) {
            return "ERROR_CODE_NOT_SUPPORTED";
        }
        if (i10 == -4) {
            return "ERROR_CODE_PERMISSION_DENIED";
        }
        if (i10 == -3) {
            return "ERROR_CODE_BAD_VALUE";
        }
        if (i10 == -2) {
            return "ERROR_CODE_INVALID_STATE";
        }
        if (i10 == 7000) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
        }
        if (i10 == 7001) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
        }
        switch (i10) {
            case f47541q /* -110 */:
                return "ERROR_CODE_CONTENT_ALREADY_PLAYING";
            case f47537p /* -109 */:
                return "ERROR_CODE_END_OF_PLAYLIST";
            case f47536o /* -108 */:
                return "ERROR_CODE_SETUP_REQUIRED";
            case f47535n /* -107 */:
                return "ERROR_CODE_SKIP_LIMIT_REACHED";
            case f47534m /* -106 */:
                return "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
            case f47533l /* -105 */:
                return "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
            case f47532k /* -104 */:
                return "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
            case -103:
                return "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
            case -102:
                return "ERROR_CODE_AUTHENTICATION_EXPIRED";
            default:
                switch (i10) {
                    case 1000:
                        return "ERROR_CODE_UNSPECIFIED";
                    case 1001:
                        return "ERROR_CODE_REMOTE_ERROR";
                    case 1002:
                        return "ERROR_CODE_BEHIND_LIVE_WINDOW";
                    case 1003:
                        return "ERROR_CODE_TIMEOUT";
                    case 1004:
                        return "ERROR_CODE_FAILED_RUNTIME_CHECK";
                    default:
                        switch (i10) {
                            case 2000:
                                return "ERROR_CODE_IO_UNSPECIFIED";
                            case 2001:
                                return "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                            case 2002:
                                return "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                            case 2003:
                                return "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                            case A /* 2004 */:
                                return "ERROR_CODE_IO_BAD_HTTP_STATUS";
                            case B /* 2005 */:
                                return "ERROR_CODE_IO_FILE_NOT_FOUND";
                            case C /* 2006 */:
                                return "ERROR_CODE_IO_NO_PERMISSION";
                            case D /* 2007 */:
                                return "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                            case 2008:
                                return "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                            default:
                                switch (i10) {
                                    case 3001:
                                        return "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                    case 3002:
                                        return "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                    case 3003:
                                        return "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                    case I /* 3004 */:
                                        return "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                    default:
                                        switch (i10) {
                                            case 4001:
                                                return "ERROR_CODE_DECODER_INIT_FAILED";
                                            case 4002:
                                                return "ERROR_CODE_DECODER_QUERY_FAILED";
                                            case Q /* 4003 */:
                                                return "ERROR_CODE_DECODING_FAILED";
                                            case X /* 4004 */:
                                                return "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                            case Y /* 4005 */:
                                                return "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                            case Z /* 4006 */:
                                                return "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                            default:
                                                switch (i10) {
                                                    case f47538p0 /* 5001 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                    case f47539p1 /* 5002 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                    case Q1 /* 5003 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                    case f47540p2 /* 5004 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                    default:
                                                        switch (i10) {
                                                            case 6000:
                                                                return "ERROR_CODE_DRM_UNSPECIFIED";
                                                            case f47550x2 /* 6001 */:
                                                                return "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                            case f47552y2 /* 6002 */:
                                                                return "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                            case f47554z2 /* 6003 */:
                                                                return "ERROR_CODE_DRM_CONTENT_ERROR";
                                                            case A2 /* 6004 */:
                                                                return "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                            case B2 /* 6005 */:
                                                                return "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                            case C2 /* 6006 */:
                                                                return "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                            case D2 /* 6007 */:
                                                                return "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                            case E2 /* 6008 */:
                                                                return "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                            default:
                                                                return i10 >= 1000000 ? "custom error code" : "invalid error code";
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    private static Bundle i(Bundle bundle) {
        Bundle bundleD = androidx.media3.common.util.r1.D(bundle.getBundle(N2));
        return bundleD != null ? bundleD : Bundle.EMPTY;
    }

    @androidx.annotation.i
    public boolean d(@androidx.annotation.q0 PlaybackException playbackException) {
        if (this == playbackException) {
            return true;
        }
        if (playbackException != null && getClass() == playbackException.getClass()) {
            Throwable cause = getCause();
            Throwable cause2 = playbackException.getCause();
            if (cause == null || cause2 == null) {
                if (cause == null && cause2 == null) {
                }
            } else if (!Objects.equals(cause.getMessage(), cause2.getMessage()) || !cause.getClass().equals(cause2.getClass())) {
                return false;
            }
            if (this.f47555a == playbackException.f47555a && Objects.equals(getMessage(), playbackException.getMessage()) && this.f47556b == playbackException.f47556b) {
                return true;
            }
        }
        return false;
    }

    public final String g() {
        return h(this.f47555a);
    }

    @androidx.annotation.i
    @androidx.media3.common.util.h1
    public Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putInt(I2, this.f47555a);
        bundle.putLong(J2, this.f47556b);
        bundle.putString(K2, getMessage());
        bundle.putBundle(N2, this.f47557c);
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(L2, cause.getClass().getName());
            bundle.putString(M2, cause.getMessage());
        }
        return bundle;
    }

    @androidx.media3.common.util.h1
    public PlaybackException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10, Bundle bundle) {
        this(str, th, i10, bundle, androidx.media3.common.util.k.f48919a.elapsedRealtime());
    }

    @androidx.media3.common.util.h1
    protected PlaybackException(Bundle bundle) {
        this(bundle.getString(K2), f(bundle), bundle.getInt(I2, 1000), i(bundle), bundle.getLong(J2, SystemClock.elapsedRealtime()));
    }

    @androidx.media3.common.util.h1
    protected PlaybackException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10, Bundle bundle, long j10) {
        super(str, th);
        this.f47555a = i10;
        this.f47557c = bundle;
        this.f47556b = j10;
    }
}