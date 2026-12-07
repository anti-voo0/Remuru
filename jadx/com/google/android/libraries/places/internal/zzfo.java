package com.google.android.libraries.places.internal;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import androidx.annotation.b1;
import androidx.annotation.q0;
import com.google.common.collect.k6;
import com.google.common.collect.z8;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfo {
    public static final /* synthetic */ int zza = 0;
    private static final long zzb = TimeUnit.MINUTES.toMicros(1);
    private final zzed zzc;
    private final Context zzd;

    zzfo(Context context, zzed zzedVar) {
        this.zzd = context;
        this.zzc = zzedVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k6 zza(@q0 String str) {
        boolean z10;
        WifiManager wifiManager = (WifiManager) this.zzd.getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return k6.I();
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null || scanResults.isEmpty()) {
            return k6.I();
        }
        k6 k6VarC = z8.v(zzfn.zza).C(scanResults);
        ArrayList arrayList = new ArrayList();
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        int size = k6VarC.size();
        for (int i10 = 0; i10 < size; i10++) {
            ScanResult scanResult = (ScanResult) k6VarC.get(i10);
            if (scanResult != null && !TextUtils.isEmpty(scanResult.SSID)) {
                long jZzb = (this.zzc.zzb() * 1000) - scanResult.timestamp;
                long j10 = zzb;
                String str2 = scanResult.SSID;
                if (str2 == null) {
                    throw new IllegalArgumentException("Null SSID.");
                }
                if (str2.indexOf(95) < 0) {
                    z10 = false;
                    if (jZzb > j10 && !z10) {
                        arrayList.add(new zzfm(connectionInfo, scanResult));
                    }
                } else {
                    String lowerCase = str2.toLowerCase(Locale.ENGLISH);
                    z10 = true;
                    if (!lowerCase.contains("_nomap") && !lowerCase.contains("_optout")) {
                    }
                    if (jZzb > j10) {
                    }
                }
            }
        }
        return k6.z(arrayList);
    }
}