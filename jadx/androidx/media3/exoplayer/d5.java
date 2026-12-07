package androidx.media3.exoplayer;

import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.c1;

/* JADX INFO: compiled from: PlaybackLooperProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f51321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private Looper f51322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private HandlerThread f51323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private int f51324d;

    public d5() {
        this(null);
    }

    public Looper a() {
        Looper looper;
        synchronized (this.f51321a) {
            try {
                if (this.f51322b == null) {
                    com.google.common.base.j0.g0(this.f51324d == 0 && this.f51323c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f51323c = handlerThread;
                    handlerThread.start();
                    this.f51322b = this.f51323c.getLooper();
                }
                this.f51324d++;
                looper = this.f51322b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public void b() {
        HandlerThread handlerThread;
        synchronized (this.f51321a) {
            try {
                com.google.common.base.j0.g0(this.f51324d > 0);
                int i10 = this.f51324d - 1;
                this.f51324d = i10;
                if (i10 == 0 && (handlerThread = this.f51323c) != null) {
                    handlerThread.quit();
                    this.f51323c = null;
                    this.f51322b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d5(@androidx.annotation.q0 Looper looper) {
        this.f51321a = new Object();
        this.f51322b = looper;
        this.f51323c = null;
        this.f51324d = 0;
    }
}