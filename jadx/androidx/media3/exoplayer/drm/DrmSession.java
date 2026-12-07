package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.drm.q;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@h1
public interface DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f51677a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f51678b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f51679c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f51680d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51681e = 4;

    public static class DrmSessionException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51682a;

        public DrmSessionException(Throwable th, int i10) {
            super(th);
            this.f51682a = i10;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    static void b(@androidx.annotation.q0 DrmSession drmSession, @androidx.annotation.q0 DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.h(null);
        }
        if (drmSession != null) {
            drmSession.e(null);
        }
    }

    default boolean a() {
        return false;
    }

    @androidx.annotation.q0
    androidx.media3.decoder.b c();

    @androidx.annotation.q0
    Map<String, String> d();

    void e(@androidx.annotation.q0 q.a aVar);

    UUID f();

    @androidx.annotation.q0
    byte[] g();

    @androidx.annotation.q0
    DrmSessionException getError();

    int getState();

    void h(@androidx.annotation.q0 q.a aVar);

    boolean i(String str);
}