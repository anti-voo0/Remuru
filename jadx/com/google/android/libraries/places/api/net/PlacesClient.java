package com.google.android.libraries.places.api.net;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.b1;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.internal.zzmu;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface PlacesClient {
    @RecentlyNonNull
    @Deprecated
    Task<FetchPhotoResponse> fetchPhoto(@RecentlyNonNull FetchPhotoRequest fetchPhotoRequest);

    @RecentlyNonNull
    Task<FetchPlaceResponse> fetchPlace(@RecentlyNonNull FetchPlaceRequest fetchPlaceRequest);

    @RecentlyNonNull
    Task<FetchResolvedPhotoUriResponse> fetchResolvedPhotoUri(@RecentlyNonNull FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest);

    @RecentlyNonNull
    Task<FindAutocompletePredictionsResponse> findAutocompletePredictions(@RecentlyNonNull FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    @RecentlyNonNull
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @Deprecated
    Task<FindCurrentPlaceResponse> findCurrentPlace(@RecentlyNonNull FindCurrentPlaceRequest findCurrentPlaceRequest);

    @RecentlyNonNull
    Task<IsOpenResponse> isOpen(@RecentlyNonNull IsOpenRequest isOpenRequest);

    @RecentlyNonNull
    Task<SearchByTextResponse> searchByText(@RecentlyNonNull SearchByTextRequest searchByTextRequest);

    @RecentlyNonNull
    Task<SearchNearbyResponse> searchNearby(@RecentlyNonNull SearchNearbyRequest searchNearbyRequest);

    Task zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, zzmu zzmuVar);

    @Deprecated
    Task zzb(FetchPhotoRequest fetchPhotoRequest, zzmu zzmuVar);

    Task zzc(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, zzmu zzmuVar);

    Task zzd(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar);

    @RecentlyNonNull
    Task zze(@RecentlyNonNull LatLng latLng);

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @Deprecated
    Task zzf(FindCurrentPlaceRequest findCurrentPlaceRequest, zzmu zzmuVar);

    Task zzh(IsOpenRequest isOpenRequest, zzmu zzmuVar);

    Task zzi(SearchByTextRequest searchByTextRequest, zzmu zzmuVar);

    Task zzj(SearchNearbyRequest searchNearbyRequest, zzmu zzmuVar);

    void zzk();

    void zzl();

    void zzm();
}