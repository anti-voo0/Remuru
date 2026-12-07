package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.internal.zzkg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzks {
    zzks() {
    }

    public static final FindAutocompletePredictionsResponse zza(zzkr zzkrVar) throws ApiException {
        int iZza = zzlq.zza(zzkrVar.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new ApiException(new Status(iZza, zzlq.zzb(zzkrVar.status, zzkrVar.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzkg[] zzkgVarArr = zzkrVar.predictions;
        if (zzkgVarArr != null) {
            for (zzkg zzkgVar : zzkgVarArr) {
                if (zzkgVar == null || TextUtils.isEmpty(zzkgVar.zzc())) {
                    throw new ApiException(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
                }
                AutocompletePrediction.Builder builder = AutocompletePrediction.builder(zzkgVar.zzc());
                builder.setDistanceMeters(zzkgVar.zzb());
                builder.setTypes(zzlm.zze(zzlm.zzc(zzkgVar.zze())));
                String strZza = zzkgVar.zza();
                if (strZza == null) {
                    strZza = "";
                }
                builder.setFullText(strZza);
                builder.zzb(zzb(zzkgVar.zzf()));
                zzkg.zza zzaVarZzd = zzkgVar.zzd();
                if (zzaVarZzd != null) {
                    String strZza2 = zzaVarZzd.zza();
                    if (strZza2 == null) {
                        strZza2 = "";
                    }
                    builder.setPrimaryText(strZza2);
                    builder.zzc(zzb(zzaVarZzd.zzc()));
                    String strZzb = zzaVarZzd.zzb();
                    builder.setSecondaryText(strZzb != null ? strZzb : "");
                    builder.zzd(zzb(zzaVarZzd.zzd()));
                }
                arrayList.add(builder.build());
            }
        }
        return FindAutocompletePredictionsResponse.newInstance(arrayList);
    }

    private static List zzb(List list) throws ApiException {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzkg.zzb zzbVar = (zzkg.zzb) it.next();
            Status status = new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result");
            if (zzbVar == null) {
                throw new ApiException(status);
            }
            Integer num = zzbVar.offset;
            Integer num2 = zzbVar.length;
            if (num == null || num2 == null) {
                throw new ApiException(status);
            }
            com.google.android.libraries.places.api.model.zzfm zzfmVarZzc = com.google.android.libraries.places.api.model.zzfn.zzc();
            zzfmVarZzc.zza(num.intValue());
            zzfmVarZzc.zzb(num2.intValue());
            arrayList.add(zzfmVarZzc.zzc());
        }
        return arrayList;
    }
}