package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzpm implements zzpp {
    final zzbid zza = zzbih.zza(zzef.zza());
    final zzbid zzb;
    final zzbid zzc;
    private final Context zzd;
    private final zzmu zze;

    zzpm(Context context, zzmu zzmuVar) {
        this.zzd = context;
        this.zze = zzmuVar;
        zzbia zzbiaVarZza = zzbib.zza(context);
        this.zzb = zzbiaVarZza;
        this.zzc = zzbhz.zza(zzmq.zza(zzbiaVarZza, zzeo.zza()));
    }

    final zzmv zza() {
        zzmt zzmtVarZzd = zzmv.zzd(zzmo.zzd(this.zzd));
        zzmtVarZzd.zzc(this.zze);
        return zzmtVarZzd.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzpp
    public final zzed zzb() {
        return (zzed) this.zza.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzpp
    public final PlacesClient zzc() {
        return Places.zzb(zzmo.zzd(this.zzd), zza());
    }

    @Override // com.google.android.libraries.places.internal.zzpp
    public final zzpq zzd() {
        return new zzpr(new zzna(zzmp.zza(this.zzd), (zzev) this.zzc.zzb()), zza());
    }

    @Override // com.google.android.libraries.places.internal.zzpp
    public final zzpi zze() {
        return new zzpi(zzmo.zzd(this.zzd));
    }
}