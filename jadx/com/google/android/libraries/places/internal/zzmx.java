package com.google.android.libraries.places.internal;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.util.Log;
import androidx.annotation.b0;
import androidx.annotation.q0;
import com.google.common.base.o0;
import java.util.LinkedHashMap;
import java.util.List;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmx {

    @q0
    @b0("CrashReporter.class")
    private static DropBoxManager zza;

    @b0("CrashReporter.class")
    private static final LinkedHashMap zzb = new zzmw(16, 0.75f, true);

    @q0
    @b0("CrashReporter.class")
    private static String zzc;

    public static synchronized void zza(Context context) {
        if (zza == null) {
            zza = (DropBoxManager) context.getApplicationContext().getSystemService("dropbox");
            zzc = "com.google.android.libraries.places";
        }
    }

    public static synchronized void zzb(Throwable th) {
        try {
            long id2 = Thread.currentThread().getId();
            int iHashCode = th.hashCode();
            Integer num = (Integer) zzb.get(Long.valueOf(id2));
            if (num == null || num.intValue() != iHashCode) {
                DropBoxManager dropBoxManager = zza;
                if (dropBoxManager != null && dropBoxManager.isTagEnabled("system_app_crash")) {
                    DropBoxManager dropBoxManager2 = zza;
                    StringBuilder sb2 = new StringBuilder();
                    String str = zzc;
                    List<String> listO = o0.h(j.f116242a).o("5.0.0");
                    long j10 = -1;
                    if (listO.size() == 3) {
                        long j11 = 0;
                        for (int i10 = 0; i10 < listO.size(); i10++) {
                            try {
                                j11 = (j11 * 100) + ((long) Integer.parseInt(listO.get(i10)));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        j10 = j11;
                    }
                    sb2.append(String.format("Package: %s v%d (%s)\n", str, Long.valueOf(j10), "5.0.0"));
                    sb2.append(String.format("Build: %s\n", Build.FINGERPRINT));
                    sb2.append("\n");
                    sb2.append(Log.getStackTraceString(th));
                    dropBoxManager2.addText("system_app_crash", sb2.toString());
                    zzb.put(Long.valueOf(id2), Integer.valueOf(iHashCode));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}