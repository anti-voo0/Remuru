package androidx.media3.exoplayer.offline;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.annotation.g1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.g5;
import java.util.List;

/* JADX INFO: compiled from: DownloadNotificationHelper.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g1
    private static final int f52673b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Notification.Builder f52674a;

    public q(Context context, String str) {
        this.f52674a = new Notification.Builder(context.getApplicationContext(), str);
    }

    private Notification c(Context context, @androidx.annotation.v int i10, @q0 PendingIntent pendingIntent, @q0 String str, @g1 int i11) {
        return d(context, i10, pendingIntent, str, i11, 0, 0, false, false, true);
    }

    private Notification d(Context context, @androidx.annotation.v int i10, @q0 PendingIntent pendingIntent, @q0 String str, @g1 int i11, int i12, int i13, boolean z10, boolean z11, boolean z12) {
        this.f52674a.setSmallIcon(i10);
        this.f52674a.setContentTitle(i11 == 0 ? null : context.getResources().getString(i11));
        this.f52674a.setContentIntent(pendingIntent);
        this.f52674a.setStyle(str != null ? new Notification.BigTextStyle().bigText(str) : null);
        this.f52674a.setProgress(i12, i13, z10);
        this.f52674a.setOngoing(z11);
        this.f52674a.setShowWhen(z12);
        if (Build.VERSION.SDK_INT >= 31) {
            p.a(this.f52674a, 1);
        }
        return this.f52674a.build();
    }

    public Notification a(Context context, @androidx.annotation.v int i10, @q0 PendingIntent pendingIntent, @q0 String str) {
        return c(context, i10, pendingIntent, str, g5.a.f51964a);
    }

    public Notification b(Context context, @androidx.annotation.v int i10, @q0 PendingIntent pendingIntent, @q0 String str) {
        return c(context, i10, pendingIntent, str, g5.a.f51967d);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification e(Context context, @androidx.annotation.v int i10, @q0 PendingIntent pendingIntent, @q0 String str, List<c> list, int i11) {
        int i12;
        int i13;
        boolean z10;
        int i14;
        int i15;
        boolean z11;
        float f10 = 0.0f;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        int i16 = 0;
        boolean z17 = true;
        for (int i17 = 0; i17 < list.size(); i17++) {
            c cVar = list.get(i17);
            int i18 = cVar.f52603b;
            if (i18 == 0) {
                z14 = true;
            } else if (i18 == 2) {
                float f11 = cVar.f52609h.f52676b;
                if (f11 != -1.0f) {
                    f10 += f11;
                    z17 = false;
                }
                z15 |= cVar.f52609h.f52675a > 0;
                i16++;
                z13 = true;
            } else if (i18 == 5) {
                z16 = true;
            } else if (i18 != 7) {
            }
        }
        if (z13) {
            i13 = g5.a.f51966c;
        } else {
            if (z14 && i11 != 0) {
                i12 = (i11 & 2) != 0 ? g5.a.f51971h : (i11 & 1) != 0 ? g5.a.f51970g : g5.a.f51969f;
                z10 = false;
                if (z10) {
                }
                return d(context, i10, pendingIntent, str, i12, i14, i15, z11, true, false);
            }
            if (!z16) {
                i12 = 0;
                z10 = true;
                if (z10) {
                    if (z13) {
                        int i19 = (int) (f10 / i16);
                        if (z17 && z15) {
                            z12 = true;
                        }
                        i15 = i19;
                        z11 = z12;
                    } else {
                        i15 = 0;
                        z11 = true;
                    }
                    i14 = 100;
                } else {
                    i14 = 0;
                    i15 = 0;
                    z11 = false;
                }
                return d(context, i10, pendingIntent, str, i12, i14, i15, z11, true, false);
            }
            i13 = g5.a.f51972i;
        }
        i12 = i13;
        z10 = true;
        if (z10) {
        }
        return d(context, i10, pendingIntent, str, i12, i14, i15, z11, true, false);
    }
}