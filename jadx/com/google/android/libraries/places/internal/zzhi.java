package com.google.android.libraries.places.internal;

import android.location.Location;
import androidx.annotation.b1;
import androidx.annotation.q0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.IsOpenRequest;
import com.google.android.libraries.places.api.net.IsOpenResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhi implements PlacesClient {
    private final zzft zza;
    private final zzfj zzb;
    private final zzfo zzc;
    private final zzmk zzd;
    private final zzed zze;
    private final zziw zzf;
    private final zzey zzg;
    private final zzml zzh;

    zzhi(zzml zzmlVar, zzft zzftVar, zzfj zzfjVar, zzfo zzfoVar, zzmk zzmkVar, zzed zzedVar, zziw zziwVar, zzey zzeyVar) {
        this.zzh = zzmlVar;
        this.zza = zzftVar;
        this.zzb = zzfjVar;
        this.zzc = zzfoVar;
        this.zzd = zzmkVar;
        this.zze = zzedVar;
        this.zzf = zziwVar;
        this.zzg = zzeyVar;
        zzeyVar.zza();
    }

    private static void zzK(zzfg zzfgVar, @q0 zzfh zzfhVar) {
        zzfg.zzb(zzfgVar, zzfg.zza("Duration"));
        zzei.zza();
        zzei.zza();
        zzfg.zzb(zzfgVar, zzfg.zza("Battery"));
        zzei.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task zzL(Task task) {
        Exception exception = task.getException();
        if (exception != null) {
            return Tasks.forException(exception instanceof ApiException ? (ApiException) exception : exception instanceof zzbnj ? zzfs.zzb((zzbnj) exception) : ((exception instanceof ExecutionException) && (exception.getCause() instanceof zzbnj)) ? zzfs.zzb((zzbnj) exception.getCause()) : new ApiException(new Status(13, exception.toString())));
        }
        return task;
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPhotoResponse> fetchPhoto(FetchPhotoRequest fetchPhotoRequest) {
        return zzb(fetchPhotoRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPlaceResponse> fetchPlace(FetchPlaceRequest fetchPlaceRequest) {
        return zzd(fetchPlaceRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchResolvedPhotoUriResponse> fetchResolvedPhotoUri(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest) {
        return zzc(fetchResolvedPhotoUriRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FindAutocompletePredictionsResponse> findAutocompletePredictions(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        return zza(findAutocompletePredictionsRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final Task<FindCurrentPlaceResponse> findCurrentPlace(FindCurrentPlaceRequest findCurrentPlaceRequest) {
        return zzg(findCurrentPlaceRequest, null, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<IsOpenResponse> isOpen(IsOpenRequest isOpenRequest) {
        return zzh(isOpenRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<SearchByTextResponse> searchByText(SearchByTextRequest searchByTextRequest) {
        return zzi(searchByTextRequest, zzmu.PROGRAMMATIC_API);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<SearchNearbyResponse> searchNearby(SearchNearbyRequest searchNearbyRequest) {
        return zzj(searchNearbyRequest, zzmu.PROGRAMMATIC_API);
    }

    final /* synthetic */ FindCurrentPlaceResponse zzA(FindCurrentPlaceRequest findCurrentPlaceRequest, long j10, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zza(findCurrentPlaceRequest, task, j10, this.zze.zzb(), zzmuVar);
        zzK(zzfg.zza("FindCurrentPlace"), zzfhVar);
        return (FindCurrentPlaceResponse) task.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzC(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzo(fetchPlaceRequest, 2, zzmuVar);
        zzK(zzfg.zza("IsOpenFetchPlace"), zzfhVar);
        return (FetchPlaceResponse) task.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzE(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzo(fetchPlaceRequest, 3, zzmuVar);
        zzK(zzfg.zza("IsOpenGetPlace"), zzfhVar);
        return (FetchPlaceResponse) task.getResult();
    }

    final /* synthetic */ SearchByTextResponse zzG(SearchByTextRequest searchByTextRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zze(searchByTextRequest, zzmuVar);
        zzK(zzfg.zza("SearchByText"), zzfhVar);
        return (SearchByTextResponse) task.getResult();
    }

    final /* synthetic */ SearchNearbyResponse zzI(SearchNearbyRequest searchNearbyRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzi(searchNearbyRequest, zzmuVar);
        zzK(zzfg.zza("SearchNearby"), zzfhVar);
        return (SearchNearbyResponse) task.getResult();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zza(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, final zzmu zzmuVar) throws Throwable {
        try {
            j0.F(findAutocompletePredictionsRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            if (!zzmuVar.equals(zzmu.PLACES_UI_KIT) && !zzmuVar.equals(zzmu.ONE_PLATFORM_AUTOCOMPLETE_WIDGET) && (!this.zzh.zzh() || zzmuVar.equals(zzmu.AUTOCOMPLETE_WIDGET))) {
                return this.zza.zza(findAutocompletePredictionsRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhh
                    @Override // com.google.android.gms.tasks.Continuation
                    public final /* synthetic */ Object then(Task task) {
                        return this.zza.zzn(findAutocompletePredictionsRequest, zzmuVar, zzfhVarZza, task);
                    }
                }).continueWithTask(zzgj.zza);
            }
            return this.zzf.zzb(findAutocompletePredictionsRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgu
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzp(findAutocompletePredictionsRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzgz.zza);
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzb(final FetchPhotoRequest fetchPhotoRequest, final zzmu zzmuVar) {
        try {
            j0.F(fetchPhotoRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return this.zza.zzb(fetchPhotoRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzha
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzr(fetchPhotoRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzhb.zza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzc(final FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, final zzmu zzmuVar) {
        try {
            j0.F(fetchResolvedPhotoUriRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return this.zzf.zzd(fetchResolvedPhotoUriRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhc
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzt(fetchResolvedPhotoUriRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzhd.zza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzd(final FetchPlaceRequest fetchPlaceRequest, final zzmu zzmuVar) throws Throwable {
        try {
            j0.F(fetchPlaceRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return (!this.zzh.zzh() || zzmuVar.equals(zzmu.AUTOCOMPLETE_WIDGET)) ? this.zza.zzc(fetchPlaceRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhe
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzv(fetchPlaceRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzhf.zza) : this.zzf.zzc(fetchPlaceRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzhg
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzx(fetchPlaceRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzgk.zza);
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zze(LatLng latLng) {
        return this.zzf.zze(latLng);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final Task zzf(FindCurrentPlaceRequest findCurrentPlaceRequest, zzmu zzmuVar) {
        return zzg(findCurrentPlaceRequest, null, zzmuVar);
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final Task zzg(final FindCurrentPlaceRequest findCurrentPlaceRequest, @q0 String str, final zzmu zzmuVar) {
        try {
            j0.F(findCurrentPlaceRequest, "Request must not be null.");
            final long jZzb = this.zze.zzb();
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            final String str2 = null;
            return this.zzb.zza(findCurrentPlaceRequest.getCancellationToken()).onSuccessTask(new SuccessContinuation(findCurrentPlaceRequest, str2, zzmuVar) { // from class: com.google.android.libraries.places.internal.zzgl
                private final /* synthetic */ FindCurrentPlaceRequest zzb;
                private final /* synthetic */ zzmu zzc;

                {
                    this.zzc = zzmuVar;
                }

                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    return this.zza.zzz(this.zzb, null, this.zzc, (Location) obj);
                }
            }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgm
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzA(findCurrentPlaceRequest, jZzb, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzgn.zza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    @Override // com.google.android.libraries.places.api.net.PlacesClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Task zzh(IsOpenRequest isOpenRequest, final zzmu zzmuVar) throws Throwable {
        List listAsList;
        try {
            j0.F(isOpenRequest, "Request must not be null.");
            final Place place = isOpenRequest.getPlace();
            String placeId = isOpenRequest.getPlaceId();
            final long utcTimeMillis = isOpenRequest.getUtcTimeMillis();
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            if (place == null) {
                int i10 = com.google.android.libraries.places.api.model.zzfv.zza;
                listAsList = Arrays.asList(Place.Field.BUSINESS_STATUS, Place.Field.CURRENT_OPENING_HOURS, Place.Field.OPENING_HOURS, Place.Field.UTC_OFFSET);
            } else {
                int i11 = com.google.android.libraries.places.api.model.zzfv.zza;
                ArrayList arrayList = new ArrayList();
                Place.BusinessStatus businessStatus = place.getBusinessStatus();
                if (businessStatus != null) {
                    listAsList = arrayList;
                    if (businessStatus == Place.BusinessStatus.OPERATIONAL) {
                        if (businessStatus == null) {
                            arrayList.add(Place.Field.BUSINESS_STATUS);
                        }
                        if (place.getCurrentOpeningHours() == null) {
                            arrayList.add(Place.Field.CURRENT_OPENING_HOURS);
                        }
                        if (place.getOpeningHours() == null) {
                            arrayList.add(Place.Field.OPENING_HOURS);
                        }
                        listAsList = arrayList;
                        if (place.getUtcOffsetMinutes() == null) {
                            arrayList.add(Place.Field.UTC_OFFSET);
                            listAsList = arrayList;
                        }
                    }
                }
            }
            if (listAsList.isEmpty()) {
                place.getClass();
                taskCompletionSource.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzfv.zza(place, utcTimeMillis)));
                return taskCompletionSource.getTask();
            }
            if (place != null) {
                placeId = place.getId();
            }
            placeId.getClass();
            FetchPlaceRequest.Builder builder = FetchPlaceRequest.builder(placeId, listAsList);
            builder.setCancellationToken(isOpenRequest.getCancellationToken());
            final FetchPlaceRequest fetchPlaceRequestBuild = builder.build();
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return this.zzh.zzh() ? this.zzf.zzc(fetchPlaceRequestBuild, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgr
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzE(fetchPlaceRequestBuild, zzmuVar, zzfhVarZza, task);
                }
            }).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzgs
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    Place place2 = ((FetchPlaceResponse) obj).getPlace();
                    Place.BusinessStatus businessStatus2 = place2.getBusinessStatus();
                    OpeningHours currentOpeningHours = place2.getCurrentOpeningHours();
                    OpeningHours openingHours = place2.getOpeningHours();
                    Integer utcOffsetMinutes = place2.getUtcOffsetMinutes();
                    Place place3 = place;
                    if (place3 != null) {
                        if (utcOffsetMinutes == null) {
                            utcOffsetMinutes = place3.getUtcOffsetMinutes();
                        }
                        if (businessStatus2 == null) {
                            businessStatus2 = place3.getBusinessStatus();
                        }
                        if (currentOpeningHours == null) {
                            currentOpeningHours = place3.getCurrentOpeningHours();
                        }
                        if (openingHours == null) {
                            openingHours = place3.getOpeningHours();
                        }
                    }
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    long j10 = utcTimeMillis;
                    Place.Builder builder2 = Place.builder();
                    builder2.setBusinessStatus(businessStatus2);
                    builder2.setCurrentOpeningHours(currentOpeningHours);
                    builder2.setOpeningHours(openingHours);
                    builder2.setUtcOffsetMinutes(utcOffsetMinutes);
                    taskCompletionSource2.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzfv.zza(builder2.build(), j10)));
                    return taskCompletionSource2.getTask();
                }
            }).continueWithTask(zzgt.zza) : this.zza.zzc(fetchPlaceRequestBuild, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgo
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzC(fetchPlaceRequestBuild, zzmuVar, zzfhVarZza, task);
                }
            }).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzgp
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final /* synthetic */ Task then(Object obj) {
                    Place place2 = ((FetchPlaceResponse) obj).getPlace();
                    Place.BusinessStatus businessStatus2 = place2.getBusinessStatus();
                    OpeningHours currentOpeningHours = place2.getCurrentOpeningHours();
                    OpeningHours openingHours = place2.getOpeningHours();
                    Integer utcOffsetMinutes = place2.getUtcOffsetMinutes();
                    Place place3 = place;
                    if (place3 != null) {
                        if (utcOffsetMinutes == null) {
                            utcOffsetMinutes = place3.getUtcOffsetMinutes();
                        }
                        if (businessStatus2 == null) {
                            businessStatus2 = place3.getBusinessStatus();
                        }
                        if (currentOpeningHours == null) {
                            currentOpeningHours = place3.getCurrentOpeningHours();
                        }
                        if (openingHours == null) {
                            openingHours = place3.getOpeningHours();
                        }
                    }
                    TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                    long j10 = utcTimeMillis;
                    Place.Builder builder2 = Place.builder();
                    builder2.setBusinessStatus(businessStatus2);
                    builder2.setCurrentOpeningHours(currentOpeningHours);
                    builder2.setOpeningHours(openingHours);
                    builder2.setUtcOffsetMinutes(utcOffsetMinutes);
                    taskCompletionSource2.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzfv.zza(builder2.build(), j10)));
                    return taskCompletionSource2.getTask();
                }
            }).continueWithTask(zzgq.zza);
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzi(final SearchByTextRequest searchByTextRequest, final zzmu zzmuVar) {
        try {
            j0.F(searchByTextRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return this.zzf.zza(searchByTextRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgv
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzG(searchByTextRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzgw.zza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task zzj(final SearchNearbyRequest searchNearbyRequest, final zzmu zzmuVar) {
        try {
            j0.F(searchNearbyRequest, "Request must not be null.");
            zzei.zza();
            final zzfh zzfhVarZza = zzfh.zza();
            return this.zzf.zzf(searchNearbyRequest, zzmuVar).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzgx
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return this.zza.zzI(searchNearbyRequest, zzmuVar, zzfhVarZza, task);
                }
            }).continueWithTask(zzgy.zza);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final void zzk() {
        this.zzf.zzg();
        this.zzg.zzb();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final void zzl() {
        this.zzf.zzh();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final void zzm() {
        this.zzf.zzi();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zzn(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzk(findAutocompletePredictionsRequest, 2, zzmuVar);
        zzK(zzfg.zza("FindAutocompletePredictions"), zzfhVar);
        return (FindAutocompletePredictionsResponse) task.getResult();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zzp(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzk(findAutocompletePredictionsRequest, 3, zzmuVar);
        zzK(zzfg.zza("FindAutocompletePredictionsOnePlatform"), zzfhVar);
        return (FindAutocompletePredictionsResponse) task.getResult();
    }

    final /* synthetic */ FetchPhotoResponse zzr(FetchPhotoRequest fetchPhotoRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzc(fetchPhotoRequest, zzmuVar);
        zzK(zzfg.zza("FetchPhoto"), zzfhVar);
        return (FetchPhotoResponse) task.getResult();
    }

    final /* synthetic */ FetchResolvedPhotoUriResponse zzt(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzg(fetchResolvedPhotoUriRequest, zzmuVar);
        zzK(zzfg.zza("GetPhotoMedia"), zzfhVar);
        return (FetchResolvedPhotoUriResponse) task.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzv(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzm(fetchPlaceRequest, 2, zzmuVar);
        zzK(zzfg.zza("FetchPlace"), zzfhVar);
        return (FetchPlaceResponse) task.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzx(FetchPlaceRequest fetchPlaceRequest, zzmu zzmuVar, zzfh zzfhVar, Task task) {
        this.zzd.zzm(fetchPlaceRequest, 3, zzmuVar);
        zzK(zzfg.zza("GetPlace"), zzfhVar);
        return (FetchPlaceResponse) task.getResult();
    }

    final /* synthetic */ Task zzz(FindCurrentPlaceRequest findCurrentPlaceRequest, String str, zzmu zzmuVar, Location location) {
        j0.F(location, "Location must not be null.");
        return this.zza.zzd(findCurrentPlaceRequest, location, this.zzc.zza(null), zzmuVar);
    }
}