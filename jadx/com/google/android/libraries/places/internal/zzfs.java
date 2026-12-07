package com.google.android.libraries.places.internal;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.ParseError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.l;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfs {
    static ApiException zza(VolleyError volleyError) {
        int i10 = volleyError instanceof NetworkError ? 7 : volleyError instanceof TimeoutError ? 15 : ((volleyError instanceof ServerError) || (volleyError instanceof ParseError)) ? 8 : volleyError instanceof AuthFailureError ? 9011 : 13;
        l lVar = volleyError.f72485a;
        return new ApiException(new Status(i10, String.format("Unexpected server error (HTTP Code: %s. Message: %s.)", lVar == null ? "N/A" : String.valueOf(lVar.f72573a), volleyError)));
    }

    static ApiException zzb(zzbnj zzbnjVar) {
        zzbng zzbngVarZzb = zzbng.zzb(zzbnjVar);
        zzbnd zzbndVar = zzbnd.OK;
        int iOrdinal = zzbngVarZzb.zzg().ordinal();
        return iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 7 ? iOrdinal != 13 ? iOrdinal != 14 ? new ApiException(new Status(13, zzbngVarZzb.zzh())) : new ApiException(new Status(7, zzbngVarZzb.zzh())) : new ApiException(new Status(8, zzbngVarZzb.zzh())) : new ApiException(new Status(9011, zzbngVarZzb.zzh())) : new ApiException(new Status(9013, zzbngVarZzb.zzh())) : new ApiException(new Status(15, zzbngVarZzb.zzh())) : new ApiException(new Status(9012, zzbngVarZzb.zzh()));
    }
}