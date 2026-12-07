package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import androidx.annotation.q0;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfm {

    @q0
    private final String zza;
    private final int zzb;
    private final zzfl zzc;
    private final boolean zzd;
    private final int zze;

    public zzfm(@q0 WifiInfo wifiInfo, ScanResult scanResult) {
        zzfl zzflVar;
        String str = scanResult.BSSID;
        String str2 = scanResult.capabilities;
        int i10 = scanResult.level;
        int i11 = scanResult.frequency;
        if (TextUtils.isEmpty(str2)) {
            zzflVar = zzfl.OTHER;
        } else {
            String upperCase = str2.toUpperCase(Locale.getDefault());
            zzflVar = (upperCase.equals("[ESS]") || upperCase.equals("[IBSS]")) ? zzfl.NONE : upperCase.matches(".*WPA[0-9]*-PSK.*") ? zzfl.PSK : upperCase.matches(".*WPA[0-9]*-EAP.*") ? zzfl.EAP : zzfl.OTHER;
        }
        boolean z10 = false;
        if (wifiInfo != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(wifiInfo.getBSSID())) {
            z10 = true;
        }
        this.zza = str;
        this.zzb = i10;
        this.zzc = zzflVar;
        this.zzd = z10;
        this.zze = i11;
    }

    @q0
    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzfl zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zze;
    }
}