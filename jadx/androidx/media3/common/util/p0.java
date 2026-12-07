package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: NotificationUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@SuppressLint({"InlinedApi"})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f48966a = -1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f48967b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48968c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48969d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48970e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48971f = 4;

    /* JADX INFO: compiled from: NotificationUtil.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private p0() {
    }

    public static void a(Context context, String str, @androidx.annotation.g1 int i10, @androidx.annotation.g1 int i11, int i12) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(i10), i12);
        if (i11 != 0) {
            notificationChannel.setDescription(context.getString(i11));
        }
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static void b(Context context, int i10, @androidx.annotation.q0 Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        if (notification != null) {
            notificationManager.notify(i10, notification);
        } else {
            notificationManager.cancel(i10);
        }
    }
}