package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkh extends zzkz {
    zzkh(FetchPhotoRequest fetchPhotoRequest, String str, zznd zzndVar) {
        super(fetchPhotoRequest, null, str, zzndVar);
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    public final Map zze() {
        FetchPhotoRequest fetchPhotoRequest = (FetchPhotoRequest) zza();
        PhotoMetadata photoMetadata = fetchPhotoRequest.getPhotoMetadata();
        HashMap map = new HashMap();
        zzkz.zzg(map, "maxheight", fetchPhotoRequest.getMaxHeight(), null);
        zzkz.zzg(map, "maxwidth", fetchPhotoRequest.getMaxWidth(), null);
        map.put("photoreference", photoMetadata.zza());
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzkz
    protected final String zzf() {
        return "photo";
    }
}