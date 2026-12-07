package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.common.collect.k6;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzku extends zzkz {
    private final Location zza;
    private final k6 zzb;

    zzku(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, k6 k6Var, Locale locale, String str, zznd zzndVar) {
        super(findCurrentPlaceRequest, locale, str, zzndVar);
        this.zza = location;
        this.zzb = k6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0026  */
    @Override // com.google.android.libraries.places.internal.zzkz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map zze() {
        Integer numValueOf;
        FindCurrentPlaceRequest findCurrentPlaceRequest = (FindCurrentPlaceRequest) zza();
        HashMap map = new HashMap();
        Location location = this.zza;
        zzkz.zzg(map, "location", zzlr.zzb(location), null);
        zzkz.zzg(map, "wifiaccesspoints", zzlr.zza(this.zzb, 4000), null);
        if (location == null) {
            numValueOf = null;
        } else {
            float accuracy = location.getAccuracy();
            if (location.hasAccuracy() && accuracy > 0.0f) {
                numValueOf = Integer.valueOf(Math.round(accuracy * 100.0f));
            }
        }
        zzkz.zzg(map, "precision", numValueOf, null);
        zzkz.zzg(map, "timestamp", Long.valueOf(location.getTime()), null);
        zzkz.zzg(map, "fields", zzls.zzb(findCurrentPlaceRequest.getPlaceFields()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    protected final String zzf() {
        return "findplacefromuserlocation/json";
    }
}