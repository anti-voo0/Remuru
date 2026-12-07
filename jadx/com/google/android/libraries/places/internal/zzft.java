package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzft {
    Task zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, zzmu zzmuVar);

    Task zzb(FetchPhotoRequest fetchPhotoRequest, zzmu zzmuVar);

    Task zzc(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar);

    Task zzd(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, k6 k6Var, zzmu zzmuVar);
}