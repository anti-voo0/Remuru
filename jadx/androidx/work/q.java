package androidx.work;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f65956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f65958c;

    public q(int notificationId, @androidx.annotation.o0 Notification notification) {
        this(notificationId, notification, 0);
    }

    public int a() {
        return this.f65957b;
    }

    @androidx.annotation.o0
    public Notification b() {
        return this.f65958c;
    }

    public int c() {
        return this.f65956a;
    }

    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (o10 == null || q.class != o10.getClass()) {
            return false;
        }
        q qVar = (q) o10;
        if (this.f65956a == qVar.f65956a && this.f65957b == qVar.f65957b) {
            return this.f65958c.equals(qVar.f65958c);
        }
        return false;
    }

    public int hashCode() {
        return this.f65958c.hashCode() + (((this.f65956a * 31) + this.f65957b) * 31);
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f65956a + ", mForegroundServiceType=" + this.f65957b + ", mNotification=" + this.f65958c + '}';
    }

    public q(int notificationId, @androidx.annotation.o0 Notification notification, int foregroundServiceType) {
        this.f65956a = notificationId;
        this.f65958c = notification;
        this.f65957b = foregroundServiceType;
    }
}