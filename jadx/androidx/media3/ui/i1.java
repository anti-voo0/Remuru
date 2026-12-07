package androidx.media3.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.PowerManager;
import androidx.media3.common.m1;
import androidx.media3.common.util.r1;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WearUnsuitableOutputPlaybackSuppressionResolverListener.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class i1 implements m1.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f58215k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.k f58220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final PowerManager.WakeLock f58221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f58222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f58210f = "com.android.settings.panel.action.MEDIA_OUTPUT";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f58211g = "com.android.settings.panel.extra.PACKAGE_NAME";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f58212h = "EXTRA_CLOSE_ON_CONNECT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f58213i = "EXTRA_CONNECTION_ONLY";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f58214j = "android.bluetooth.devicepicker.extra.FILTER_TYPE";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f58216l = "WearUnsuitableOutputPlaybackSuppressionResolverListener:WakeLock";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f58217m = TimeUnit.MINUTES.toMillis(5);

    public i1(Context context) {
        this(context, f58217m);
    }

    @androidx.annotation.q0
    private static ComponentName v(Context context, Intent intent) {
        ApplicationInfo applicationInfo;
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                return new ComponentName(activityInfo.packageName, activityInfo.name);
            }
        }
        return null;
    }

    private static void y(Context context) {
        Intent intentPutExtra = new Intent("com.android.settings.panel.action.MEDIA_OUTPUT").addFlags(268435456).putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName());
        ComponentName componentNameV = v(context, intentPutExtra);
        if (componentNameV != null) {
            intentPutExtra.setComponent(componentNameV);
            context.startActivity(intentPutExtra);
            return;
        }
        Intent intentPutExtra2 = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CLOSE_ON_CONNECT", true).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
        ComponentName componentNameV2 = v(context, intentPutExtra2);
        if (componentNameV2 != null) {
            intentPutExtra2.setComponent(componentNameV2);
            context.startActivity(intentPutExtra2);
        }
    }

    @Override // androidx.media3.common.m1.g
    public void M(m1 m1Var, m1.f fVar) {
        if (r1.z1(this.f58218a)) {
            if ((fVar.a(6) || fVar.a(5)) && m1Var.p0() && m1Var.M1() == 3) {
                m1Var.pause();
                this.f58222e = this.f58220c.elapsedRealtime();
                PowerManager.WakeLock wakeLock = this.f58221d;
                if (wakeLock != null && !wakeLock.isHeld()) {
                    this.f58221d.acquire(this.f58219b);
                }
                if (fVar.a(5)) {
                    y(this.f58218a);
                    return;
                }
                return;
            }
            if (!fVar.a(6) || m1Var.M1() != 0 || this.f58222e == -9223372036854775807L || this.f58220c.elapsedRealtime() - this.f58222e >= this.f58219b) {
                return;
            }
            this.f58222e = -9223372036854775807L;
            m1Var.play();
            PowerManager.WakeLock wakeLock2 = this.f58221d;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
        }
    }

    public i1(Context context, @androidx.annotation.g0(from = 0) long j10) {
        this(context, j10, androidx.media3.common.util.k.f48919a);
    }

    @androidx.annotation.m1
    i1(Context context, @androidx.annotation.g0(from = 0) long j10, androidx.media3.common.util.k kVar) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        com.google.common.base.j0.d(j10 >= 0);
        Context applicationContext = context.getApplicationContext();
        this.f58218a = applicationContext;
        this.f58219b = j10;
        this.f58220c = kVar;
        this.f58222e = -9223372036854775807L;
        PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
        if (powerManager != null) {
            wakeLockNewWakeLock = powerManager.newWakeLock(1, "WearUnsuitableOutputPlaybackSuppressionResolverListener:WakeLock");
            wakeLockNewWakeLock.setReferenceCounted(false);
        } else {
            wakeLockNewWakeLock = null;
        }
        this.f58221d = wakeLockNewWakeLock;
    }
}