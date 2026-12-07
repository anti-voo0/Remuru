package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkm extends zzkz {
    zzkm(FetchPlaceRequest fetchPlaceRequest, Locale locale, String str, zznd zzndVar) {
        super(fetchPlaceRequest, locale, str, zzndVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    public final Map zze() {
        FetchPlaceRequest fetchPlaceRequest = (FetchPlaceRequest) zza();
        HashMap map = new HashMap();
        zzkz.zzg(map, "placeid", fetchPlaceRequest.getPlaceId(), null);
        zzkz.zzg(map, "sessiontoken", fetchPlaceRequest.getSessionToken(), null);
        zzkz.zzg(map, "fields", zzls.zzb(fetchPlaceRequest.getPlaceFields()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    protected final String zzf() {
        return "details/json";
    }
}