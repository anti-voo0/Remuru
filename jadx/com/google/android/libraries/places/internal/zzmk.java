package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzmk {
    void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Task task, long j10, long j11, zzmu zzmuVar);

    void zzb(Task task, long j10, long j11, zzmu zzmuVar);

    void zzc(FetchPhotoRequest fetchPhotoRequest, zzmu zzmuVar);

    void zzd(Task task, long j10, long j11, zzmu zzmuVar);

    void zze(SearchByTextRequest searchByTextRequest, zzmu zzmuVar);

    void zzf(SearchByTextRequest searchByTextRequest, Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzg(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, zzmu zzmuVar);

    void zzh(Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzi(SearchNearbyRequest searchNearbyRequest, zzmu zzmuVar);

    void zzj(SearchNearbyRequest searchNearbyRequest, Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzk(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i10, zzmu zzmuVar);

    void zzl(Task task, long j10, long j11, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzm(FetchPlaceRequest fetchPlaceRequest, int i10, zzmu zzmuVar);

    void zzn(Task task, long j10, long j11, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar);

    void zzo(FetchPlaceRequest fetchPlaceRequest, int i10, zzmu zzmuVar);
}