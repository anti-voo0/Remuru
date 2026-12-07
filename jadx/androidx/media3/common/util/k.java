package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Clock.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f48919a = new z0();

    long a();

    void b();

    x c(Looper looper, @androidx.annotation.q0 Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();
}