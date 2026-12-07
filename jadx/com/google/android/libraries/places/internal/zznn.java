package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c.a
public abstract class zznn {
    public abstract zznn zza(String str);

    public abstract zznn zzb(List list);

    public abstract zznn zzc(Place place);

    public abstract zznn zzd(AutocompletePrediction autocompletePrediction);

    public abstract zznn zze(AutocompleteSessionToken autocompleteSessionToken);

    public abstract zznn zzf(Status status);

    public abstract zzno zzg();
}