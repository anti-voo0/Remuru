package androidx.media3.common.util;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BackgroundExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private static Executor f48844a;

    private c() {
    }

    public static synchronized Executor a() {
        try {
            if (f48844a == null) {
                f48844a = r1.O1("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f48844a;
    }

    public static synchronized void b(Executor executor) {
        f48844a = executor;
    }
}