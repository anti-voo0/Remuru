package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: PlayerId.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class j4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j4 f50578c = new j4("");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j4 f50579d = new j4("preload");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final a f50581b;

    /* JADX INFO: compiled from: PlayerId.java */
    @androidx.annotation.x0(31)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LogSessionId f50582a = LogSessionId.LOG_SESSION_ID_NONE;

        public void a(LogSessionId logSessionId) {
            com.google.common.base.j0.g0(this.f50582a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.f50582a = logSessionId;
        }
    }

    public j4(String str) {
        this.f50580a = str;
        this.f50581b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
    }

    @androidx.annotation.x0(31)
    public synchronized LogSessionId a() {
        a aVar;
        aVar = this.f50581b;
        aVar.getClass();
        return aVar.f50582a;
    }

    @androidx.annotation.x0(31)
    public synchronized void b(LogSessionId logSessionId) {
        a aVar = this.f50581b;
        aVar.getClass();
        aVar.a(logSessionId);
    }
}