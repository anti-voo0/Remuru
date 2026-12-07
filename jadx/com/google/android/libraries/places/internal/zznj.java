package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznj extends zznn {
    private String zza;
    private k6 zzb;
    private Place zzc;
    private AutocompletePrediction zzd;
    private AutocompleteSessionToken zze;
    private Status zzf;
    private int zzg;

    zznj() {
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zzb(List list) {
        this.zzb = list == null ? null : k6.z(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zzc(Place place) {
        this.zzc = place;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zzd(AutocompletePrediction autocompletePrediction) {
        this.zzd = autocompletePrediction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zze(AutocompleteSessionToken autocompleteSessionToken) {
        this.zze = autocompleteSessionToken;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zznn zzf(Status status) {
        this.zzf = status;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznn
    public final zzno zzg() {
        int i10 = this.zzg;
        if (i10 != 0) {
            return new zznk(i10, this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
        }
        throw new IllegalStateException("Missing required properties: type");
    }

    public final zznn zzh(int i10) {
        this.zzg = i10;
        return this;
    }
}