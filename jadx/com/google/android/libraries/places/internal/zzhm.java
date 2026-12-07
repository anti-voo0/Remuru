package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.RectangularBounds;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzhm {
    zzhm() {
    }

    static final zzbhp zza(LatLng latLng) {
        zzbho zzbhoVarZzf = zzbhp.zzf();
        zzbhoVarZzf.zza(latLng.latitude);
        zzbhoVarZzf.zzb(latLng.longitude);
        return (zzbhp) zzbhoVarZzf.zzG();
    }

    static final zzawy zzb(CircularBounds circularBounds) {
        LatLng center = circularBounds.getCenter();
        zzawx zzawxVarZza = zzawy.zza();
        zzbho zzbhoVarZzf = zzbhp.zzf();
        zzbhoVarZzf.zza(center.latitude);
        zzbhoVarZzf.zzb(center.longitude);
        zzawxVarZza.zza(zzbhoVarZzf);
        zzawxVarZza.zzb(circularBounds.getRadius());
        return (zzawy) zzawxVarZza.zzG();
    }

    static final zzatw zzc(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        LatLng northeast = rectangularBounds.getNortheast();
        zzatv zzatvVarZzd = zzatw.zzd();
        zzbho zzbhoVarZzf = zzbhp.zzf();
        zzbhoVarZzf.zza(southwest.latitude);
        zzbhoVarZzf.zzb(southwest.longitude);
        zzatvVarZzd.zza((zzbhp) zzbhoVarZzf.zzG());
        zzbho zzbhoVarZzf2 = zzbhp.zzf();
        zzbhoVarZzf2.zza(northeast.latitude);
        zzbhoVarZzf2.zzb(northeast.longitude);
        zzatvVarZzd.zzb((zzbhp) zzbhoVarZzf2.zzG());
        return (zzatw) zzatvVarZzd.zzG();
    }
}