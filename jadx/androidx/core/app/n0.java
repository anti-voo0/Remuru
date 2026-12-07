package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ServiceCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f42285a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f42286b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f42287c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f42288d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f42289e = 1073745919;

    /* JADX INFO: compiled from: ServiceCompat.java */
    @x0(24)
    static class a {
        private a() {
        }

        static void a(Service service, int i10) {
            service.stopForeground(i10);
        }
    }

    /* JADX INFO: compiled from: ServiceCompat.java */
    @x0(29)
    static class b {
        private b() {
        }

        static void a(Service service, int i10, Notification notification, int i11) {
            if (i11 == 0 || i11 == -1) {
                service.startForeground(i10, notification, i11);
            } else {
                service.startForeground(i10, notification, i11 & 255);
            }
        }
    }

    /* JADX INFO: compiled from: ServiceCompat.java */
    @x0(34)
    static class c {
        private c() {
        }

        static void a(Service service, int i10, Notification notification, int i11) {
            if (i11 == 0 || i11 == -1) {
                service.startForeground(i10, notification, i11);
            } else {
                service.startForeground(i10, notification, i11 & n0.f42289e);
            }
        }
    }

    /* JADX INFO: compiled from: ServiceCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private n0() {
    }

    public static void a(Service service, int i10, Notification notification, int i11) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 34) {
            c.a(service, i10, notification, i11);
        } else if (i12 >= 29) {
            b.a(service, i10, notification, i11);
        } else {
            service.startForeground(i10, notification);
        }
    }

    public static void b(Service service, int i10) {
        service.stopForeground(i10);
    }
}