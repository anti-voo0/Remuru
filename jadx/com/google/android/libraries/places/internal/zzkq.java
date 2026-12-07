package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkq extends zzkz {
    zzkq(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, Locale locale, String str, zznd zzndVar) {
        super(findAutocompletePredictionsRequest, locale, str, zzndVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    public final Map zze() {
        HashMap map = new HashMap();
        FindAutocompletePredictionsRequest findAutocompletePredictionsRequest = (FindAutocompletePredictionsRequest) zza();
        List typesFilter = findAutocompletePredictionsRequest.getTypesFilter();
        String query = findAutocompletePredictionsRequest.getQuery();
        zzkz.zzg(map, "input", query == null ? null : query.replaceFirst("^\\s+", "").replaceFirst("\\s+$", " "), null);
        if (!typesFilter.isEmpty()) {
            zzkz.zzg(map, "types", TextUtils.join("|", typesFilter), null);
        }
        zzkz.zzg(map, "sessiontoken", findAutocompletePredictionsRequest.getSessionToken(), null);
        zzkz.zzg(map, "origin", zzlr.zzc(findAutocompletePredictionsRequest.getOrigin()), null);
        zzkz.zzg(map, "locationbias", zzlr.zzd(findAutocompletePredictionsRequest.getLocationBias()), null);
        zzkz.zzg(map, "locationrestriction", zzlr.zze(findAutocompletePredictionsRequest.getLocationRestriction()), null);
        List<String> countries = findAutocompletePredictionsRequest.getCountries();
        StringBuilder sb2 = new StringBuilder();
        for (String str : countries) {
            String strConcat = TextUtils.isEmpty(str) ? null : "country:".concat(String.valueOf(str.toLowerCase(Locale.US)));
            if (strConcat != null) {
                if (sb2.length() != 0) {
                    sb2.append('|');
                }
                sb2.append(strConcat);
            }
        }
        zzkz.zzg(map, "components", sb2.length() == 0 ? null : sb2.toString(), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    protected final String zzf() {
        return "autocomplete/json";
    }
}