package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.q0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import com.google.android.libraries.places.api.model.EncodedPolyline;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.google.android.libraries.places.api.model.RoutingParameters;
import com.google.android.libraries.places.api.model.SearchAlongRouteParameters;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.m2;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.x;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zziw {
    private final zzbag zza;
    private final zzblq zzb;
    private final zziy zzc;
    private final zzmk zzd;
    private final zzed zze;
    private final zzjz zzf;
    private final zzkb zzg;
    private final zzje zzh;
    private final zzjl zzi;
    private final zzjs zzj;
    private final zzbiu zzk;
    private final zzhs zzl;
    private final zzml zzm;

    zziw(zzml zzmlVar, zzblq zzblqVar, zzmk zzmkVar, zzed zzedVar, zzkb zzkbVar, zzjz zzjzVar, zzhx zzhxVar, zzhu zzhuVar, zzhk zzhkVar, zzje zzjeVar, zzjw zzjwVar, zzkd zzkdVar, zziy zziyVar, zzjl zzjlVar, zzjs zzjsVar, zzbiu zzbiuVar, zzhs zzhsVar) {
        this.zzm = zzmlVar;
        this.zzb = zzblqVar;
        this.zza = zzbah.zzf(zzblqVar);
        this.zzc = zziyVar;
        this.zzd = zzmkVar;
        this.zze = zzedVar;
        this.zzg = zzkbVar;
        this.zzf = zzjzVar;
        this.zzh = zzjeVar;
        this.zzi = zzjlVar;
        this.zzj = zzjsVar;
        this.zzk = zzbiuVar;
        this.zzl = zzhsVar;
    }

    private final t1 zzx() {
        PlacesAppCheckTokenProvider placesAppCheckTokenProviderZzi = this.zzm.zzi();
        if (placesAppCheckTokenProviderZzi == null) {
            return h1.o(com.google.android.libraries.places.api.auth.zzb.zza);
        }
        m2 m2VarA = m2.a();
        h1.c(placesAppCheckTokenProviderZzi.fetchAppCheckToken(), new zzia(this, m2VarA), a2.c());
        return m2VarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final zzbag zzy(zzmu zzmuVar, String str, com.google.android.libraries.places.api.auth.zzb zzbVar, @q0 zzbgo zzbgoVar) throws ExecutionException, InterruptedException {
        zzbma zzbmaVarZza;
        if (zzmuVar == zzmu.PLACES_UI_KIT) {
            zziy zziyVar = this.zzc;
            zzbgoVar.getClass();
            zzbmaVarZza = zziyVar.zzb(zzz(zzbgoVar), str);
        } else {
            zzbmaVarZza = this.zzc.zza(this.zzm.zzf(), str);
        }
        zzbiu zzbiuVarZza = zzcdx.zza(zzbmaVarZza);
        zzbiu zzbiuVarZza2 = zzew.zza(zzbVar.zzb());
        k6 clientTypes = k6.J(zzep.zza);
        Intrinsics.p(clientTypes, "clientTypes");
        zzauw builder = zzavh.zzc();
        Intrinsics.p(builder, "builder");
        int size = clientTypes.size();
        int i10 = 0;
        while (i10 < size) {
            E e10 = clientTypes.get(i10);
            i10++;
            if (((zzep) e10).ordinal() != 0) {
                throw new NoWhenBranchMatchedException();
            }
            List listZza = builder.zza();
            Intrinsics.o(listZza, "getSolutionIdList(...)");
            new zzbgi(listZza);
            Set setZzb = zzem.zzb();
            Intrinsics.o(setZzb, "getInternalUsageAttributionIds(...)");
            builder.zzb(setZzb);
        }
        zzbag zzbagVar = this.zza;
        zzbdm zzbdmVarZzG = builder.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        zzbma zzbmaVar = new zzbma();
        zzbmaVar.zzc(zzblw.zzc("x-goog-gmp-client-signals", zzbma.zza), Base64.getEncoder().encodeToString(((zzavh) zzbdmVarZzG).zzbj()));
        return (zzbag) zzbagVar.zze(zzbiuVarZza, zzbiuVarZza2, zzcdx.zza(zzbmaVar), this.zzk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String zzz(zzbgo zzbgoVar) throws ExecutionException, InterruptedException {
        return zzbgoVar == zzbgo.PLACE_AUTOCOMPLETE ? (String) this.zzj.zzb(zzbgoVar).get() : (String) this.zzj.zza(zzbgoVar).get();
    }

    public final Task zza(final SearchByTextRequest searchByTextRequest, final zzmu zzmuVar) {
        List placeFields = searchByTextRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.")));
        }
        if (searchByTextRequest.getTextQuery().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Text query must not be an empty string.")));
        }
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null && includedType.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Included type must not be an empty string.")));
        }
        String regionCode = searchByTextRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Region code must not be an empty string.")));
        }
        final long jZzb = this.zze.zzb();
        ArrayList arrayList = new ArrayList();
        if (searchByTextRequest.isRoutingSummariesIncluded()) {
            arrayList.add(zzhp.ROUTING_SUMMARIES);
        }
        final String strZza = zzhq.zza(zzjh.zza(placeFields), arrayList);
        final t1 t1VarZzx = zzx();
        final t1 t1VarA = h1.A(t1VarZzx, new x() { // from class: com.google.android.libraries.places.internal.zziv
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzj(zzmuVar, strZza, searchByTextRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c());
        CancellationToken cancellationToken = searchByTextRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzin
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    t1VarA.cancel(true);
                }
            });
        }
        return zzel.zza(t1VarA).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzib
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzk(searchByTextRequest, (zzbbs) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzim
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzl(searchByTextRequest, jZzb, zzmuVar, t1VarZzx, task);
                return task;
            }
        });
    }

    public final Task zzb(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, final zzmu zzmuVar) {
        String regionCode = findAutocompletePredictionsRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Region code must not be an empty string.")));
        }
        String query = findAutocompletePredictionsRequest.getQuery();
        if (query == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Query must not be null.")));
        }
        if (TextUtils.isEmpty(query.trim())) {
            return Tasks.forResult(FindAutocompletePredictionsResponse.newInstance(k6.I()));
        }
        final long jZzb = this.zze.zzb();
        final t1 t1VarZzx = zzx();
        final t1 t1VarA = h1.A(t1VarZzx, new x() { // from class: com.google.android.libraries.places.internal.zzio
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzm(zzmuVar, findAutocompletePredictionsRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c());
        CancellationToken cancellationToken = findAutocompletePredictionsRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzir
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    t1VarA.cancel(true);
                }
            });
        }
        return zzel.zza(t1VarA).onSuccessTask(new SuccessContinuation(this) { // from class: com.google.android.libraries.places.internal.zzip
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ArrayList arrayList = new ArrayList();
                for (zzawv zzawvVar : ((zzaww) obj).zza()) {
                    zzawo zzawoVarZzc = zzawvVar.zzc();
                    if (!zzawvVar.zza()) {
                        throw new IllegalArgumentException("Suggestion does not contain a PlacePrediction.");
                    }
                    AutocompletePrediction.Builder builder = AutocompletePrediction.builder(zzawoVarZzc.zza());
                    builder.setDistanceMeters(zzawoVarZzc.zzf() == 0 ? null : Integer.valueOf(zzawoVarZzc.zzf()));
                    builder.setTypes(k6.z(zzawoVarZzc.zze()));
                    builder.setFullText(zzawoVarZzc.zzc().zza());
                    builder.zzb(zzkd.zza(zzawoVarZzc.zzc().zzc()));
                    builder.setPrimaryText(zzawoVarZzc.zzd().zza().zza());
                    builder.zzc(zzkd.zza(zzawoVarZzc.zzd().zza().zzc()));
                    builder.setSecondaryText(zzawoVarZzc.zzd().zzc().zza());
                    builder.zzd(zzkd.zza(zzawoVarZzc.zzd().zzc().zzc()));
                    arrayList.add(builder.build());
                }
                taskCompletionSource.setResult(FindAutocompletePredictionsResponse.newInstance(arrayList));
                return taskCompletionSource.getTask();
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zziq
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzn(jZzb, zzmuVar, t1VarZzx, task);
                return task;
            }
        });
    }

    public final Task zzc(final FetchPlaceRequest fetchPlaceRequest, final zzmu zzmuVar) {
        if (fetchPlaceRequest.getPlaceId().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place id must not be an empty string.")));
        }
        List placeFields = fetchPlaceRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.")));
        }
        String regionCode = fetchPlaceRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Region code must not be an empty string.")));
        }
        final long jZzb = this.zze.zzb();
        final String strZzb = zzhq.zzb(zzjh.zza(placeFields));
        final t1 t1VarZzx = zzx();
        final t1 t1VarA = h1.A(t1VarZzx, new x() { // from class: com.google.android.libraries.places.internal.zzis
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzo(zzmuVar, strZzb, fetchPlaceRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c());
        CancellationToken cancellationToken = fetchPlaceRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzic
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    t1VarA.cancel(true);
                }
            });
        }
        return zzel.zza(t1VarA).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzit
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzp((zzbae) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zziu
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzq(jZzb, zzmuVar, t1VarZzx, task);
                return task;
            }
        });
    }

    public final Task zzd(final FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, final zzmu zzmuVar) {
        if (zzmuVar == zzmu.PLACES_UI_KIT && this.zzj.zzc == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Get Photo Media for Places UI Kit but widget type is null")));
        }
        final long jZzb = this.zze.zzb();
        final t1 t1VarZzx = zzx();
        final t1 t1VarA = h1.A(t1VarZzx, new x() { // from class: com.google.android.libraries.places.internal.zzid
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzr(zzmuVar, fetchResolvedPhotoUriRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c());
        CancellationToken cancellationToken = fetchResolvedPhotoUriRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzig
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    t1VarA.cancel(true);
                }
            });
        }
        return zzel.zza(t1VarA).onSuccessTask(zzie.zza).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzif
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzs(jZzb, zzmuVar, t1VarZzx, task);
                return task;
            }
        });
    }

    public final Task zze(final LatLng latLng) {
        return zzel.zza(h1.A(zzx(), new x() { // from class: com.google.android.libraries.places.internal.zzih
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzt(latLng, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c()));
    }

    public final Task zzf(final SearchNearbyRequest searchNearbyRequest, final zzmu zzmuVar) {
        List placeFields = searchNearbyRequest.getPlaceFields();
        if (placeFields.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.")));
        }
        String regionCode = searchNearbyRequest.getRegionCode();
        if (regionCode != null && regionCode.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Region code must not be an empty string.")));
        }
        final long jZzb = this.zze.zzb();
        ArrayList arrayList = new ArrayList();
        if (searchNearbyRequest.isRoutingSummariesIncluded()) {
            arrayList.add(zzhp.ROUTING_SUMMARIES);
        }
        final String strZza = zzhq.zza(zzjh.zza(placeFields), arrayList);
        final t1 t1VarZzx = zzx();
        final t1 t1VarA = h1.A(t1VarZzx, new x() { // from class: com.google.android.libraries.places.internal.zzii
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzu(zzmuVar, strZza, searchNearbyRequest, (com.google.android.libraries.places.api.auth.zzb) obj);
            }
        }, a2.c());
        CancellationToken cancellationToken = searchNearbyRequest.getCancellationToken();
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new OnTokenCanceledListener() { // from class: com.google.android.libraries.places.internal.zzil
                @Override // com.google.android.gms.tasks.OnTokenCanceledListener
                public final /* synthetic */ void onCanceled() {
                    t1VarA.cancel(true);
                }
            });
        }
        return zzel.zza(t1VarA).onSuccessTask(new SuccessContinuation() { // from class: com.google.android.libraries.places.internal.zzij
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final /* synthetic */ Task then(Object obj) {
                return this.zza.zzv(searchNearbyRequest, (zzbbg) obj);
            }
        }).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zzik
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                this.zza.zzw(searchNearbyRequest, jZzb, zzmuVar, t1VarZzx, task);
                return task;
            }
        });
    }

    public final void zzg() {
        this.zzb.zzd();
        zzjl zzjlVar = this.zzi;
        zzjlVar.zzb.shutdownNow();
        zzjlVar.zza.zzd();
        this.zzj.zzc();
    }

    public final void zzh() {
        this.zzi.zzb();
    }

    public final void zzi() {
        this.zzj.zzc();
    }

    final /* synthetic */ t1 zzj(zzmu zzmuVar, String str, SearchByTextRequest searchByTextRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        int i10;
        zzaxv zzaxvVar;
        zzbag zzbagVarZzy = zzy(zzmuVar, str, zzbVar, zzbgo.PLACE_LIST);
        Locale localeZzg = this.zzm.zzg();
        zzbbh zzbbhVarZza = zzbbq.zza();
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null) {
            zzbbhVarZza.zzd(includedType);
        }
        LocationBias locationBias = searchByTextRequest.getLocationBias();
        if (locationBias != null) {
            boolean z10 = locationBias instanceof RectangularBounds;
            j0.e(z10 || (locationBias instanceof CircularBounds), "LocationBias must be of type RectangularBounds or CircularBounds.");
            zzbbk zzbbkVarZza = zzbbl.zza();
            if (z10) {
                zzbbkVarZza.zza(zzhm.zzc((RectangularBounds) locationBias));
            } else {
                zzbbkVarZza.zzb(zzhm.zzb((CircularBounds) locationBias));
            }
            zzbbhVarZza.zzj((zzbbl) zzbbkVarZza.zzG());
        }
        LocationRestriction locationRestriction = searchByTextRequest.getLocationRestriction();
        if (locationRestriction != null) {
            j0.e(locationRestriction instanceof RectangularBounds, "LocationRestriction must be of type RectangularBounds.");
            zzbbm zzbbmVarZza = zzbbn.zza();
            zzbbmVarZza.zza(zzhm.zzc((RectangularBounds) locationRestriction));
            zzbbhVarZza.zzk((zzbbn) zzbbmVarZza.zzG());
        }
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzbbhVarZza.zzg(maxResultCount.intValue());
        }
        Double minRating = searchByTextRequest.getMinRating();
        if (minRating != null) {
            zzbbhVarZza.zzf(minRating.doubleValue());
        }
        zzbbhVarZza.zze(searchByTextRequest.isOpenNow());
        List priceLevels = searchByTextRequest.getPriceLevels();
        ArrayList arrayList = new ArrayList();
        Iterator it = priceLevels.iterator();
        while (true) {
            i10 = 4;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue == 0) {
                arrayList.add(zzbak.PRICE_LEVEL_FREE);
            } else if (iIntValue == 1) {
                arrayList.add(zzbak.PRICE_LEVEL_INEXPENSIVE);
            } else if (iIntValue == 2) {
                arrayList.add(zzbak.PRICE_LEVEL_MODERATE);
            } else if (iIntValue == 3) {
                arrayList.add(zzbak.PRICE_LEVEL_EXPENSIVE);
            } else if (iIntValue == 4) {
                arrayList.add(zzbak.PRICE_LEVEL_VERY_EXPENSIVE);
            }
        }
        zzbbhVarZza.zzh(arrayList);
        SearchByTextRequest.RankPreference rankPreference = searchByTextRequest.getRankPreference();
        if (rankPreference == null) {
            i10 = 2;
        } else {
            EVConnectorType eVConnectorType = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            if (rankPreference.ordinal() == 0) {
                i10 = 3;
            }
        }
        zzbbhVarZza.zzp(i10);
        String regionCode = searchByTextRequest.getRegionCode();
        if (regionCode != null) {
            zzbbhVarZza.zzc(regionCode);
        }
        zzbbhVarZza.zzi(searchByTextRequest.isStrictTypeFiltering());
        zzbbhVarZza.zza(searchByTextRequest.getTextQuery());
        zzbbhVarZza.zzb(localeZzg.toLanguageTag());
        EVSearchOptions evSearchOptions = searchByTextRequest.getEvSearchOptions();
        if (evSearchOptions != null) {
            zzbbi zzbbiVarZza = zzbbj.zza();
            Double minimumChargingRateKw = evSearchOptions.getMinimumChargingRateKw();
            if (minimumChargingRateKw != null) {
                zzbbiVarZza.zza(minimumChargingRateKw.doubleValue());
            }
            List<EVConnectorType> connectorTypes = evSearchOptions.getConnectorTypes();
            if (connectorTypes != null) {
                ArrayList arrayList2 = new ArrayList();
                for (EVConnectorType eVConnectorType2 : connectorTypes) {
                    EVConnectorType eVConnectorType3 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    SearchByTextRequest.RankPreference rankPreference2 = SearchByTextRequest.RankPreference.DISTANCE;
                    switch (eVConnectorType2.ordinal()) {
                        case 1:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_OTHER;
                            break;
                        case 2:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_J1772;
                            break;
                        case 3:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_TYPE_2;
                            break;
                        case 4:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CHADEMO;
                            break;
                        case 5:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                            break;
                        case 6:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                            break;
                        case 7:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_TESLA;
                            break;
                        case 8:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                            break;
                        case 9:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                            break;
                        default:
                            zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED;
                            break;
                    }
                    arrayList2.add(zzaxvVar);
                }
                zzbbiVarZza.zzb(arrayList2);
            }
            zzbbhVarZza.zzl((zzbbj) zzbbiVarZza.zzG());
        }
        SearchAlongRouteParameters searchAlongRouteParameters = searchByTextRequest.getSearchAlongRouteParameters();
        if (searchAlongRouteParameters != null) {
            zzbbo zzbboVarZza = zzbbp.zza();
            EncodedPolyline encodedPolyline = (EncodedPolyline) searchAlongRouteParameters.getPolyline();
            zzbai zzbaiVarZza = zzbaj.zza();
            zzbaiVarZza.zza(encodedPolyline.getEncodedPolyline());
            zzbboVarZza.zza((zzbaj) zzbaiVarZza.zzG());
            zzbbhVarZza.zzn((zzbbp) zzbboVarZza.zzG());
        }
        RoutingParameters routingParameters = searchByTextRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzbbhVarZza.zzm(zzju.zza(routingParameters));
        }
        if (searchByTextRequest.isPureServiceAreaBusinessesIncluded()) {
            zzbbhVarZza.zzo(true);
        }
        return zzcdu.zzb(zzbagVarZzy.zzc().zza(zzbah.zzb(), zzbagVarZzy.zzd()), (zzbbq) zzbbhVarZza.zzG());
    }

    final /* synthetic */ Task zzk(SearchByTextRequest searchByTextRequest, zzbbs zzbbsVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        List listZza = zzbbsVar.zza();
        List listZzc = zzbbsVar.zzc();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zzh.zza((zzbae) it.next()));
        }
        Iterator it2 = listZzc.iterator();
        while (it2.hasNext()) {
            arrayList2.add(zzjw.zza((zzbay) it2.next()));
        }
        SearchByTextResponse.Builder builder = SearchByTextResponse.builder(arrayList);
        if (true != searchByTextRequest.isRoutingSummariesIncluded()) {
            arrayList2 = null;
        }
        builder.setRoutingSummaries(arrayList2);
        taskCompletionSource.setResult(builder.build());
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ Task zzl(SearchByTextRequest searchByTextRequest, long j10, zzmu zzmuVar, t1 t1Var, Task task) {
        if (!task.isCanceled()) {
            this.zzd.zzf(searchByTextRequest, task, j10, this.zze.zzb(), zzmuVar, (com.google.android.libraries.places.api.auth.zzb) t1Var.get());
        }
        return task;
    }

    final t1 zzm(zzmu zzmuVar, FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        zzbag zzbagVarZzy = zzy(zzmuVar, "", zzbVar, zzbgo.PLACE_AUTOCOMPLETE);
        Locale localeZzg = this.zzm.zzg();
        zzawd zzawdVarZza = zzawi.zza();
        String query = findAutocompletePredictionsRequest.getQuery();
        query.getClass();
        zzawdVarZza.zza(query);
        zzawdVarZza.zzf(localeZzg.toLanguageTag());
        Integer inputOffset = findAutocompletePredictionsRequest.getInputOffset();
        if (inputOffset != null) {
            zzawdVarZza.zzi(inputOffset.intValue());
        }
        String regionCode = findAutocompletePredictionsRequest.getRegionCode();
        if (regionCode != null) {
            zzawdVarZza.zzg(regionCode);
        }
        LocationBias locationBias = findAutocompletePredictionsRequest.getLocationBias();
        if (locationBias != null) {
            boolean z10 = locationBias instanceof CircularBounds;
            j0.d(z10 || (locationBias instanceof RectangularBounds));
            zzawe zzaweVarZza = zzawf.zza();
            if (z10) {
                zzaweVarZza.zzb(zzhm.zzb((CircularBounds) locationBias));
            }
            if (locationBias instanceof RectangularBounds) {
                zzaweVarZza.zza(zzhm.zzc((RectangularBounds) locationBias));
            }
            zzawdVarZza.zzb((zzawf) zzaweVarZza.zzG());
        }
        LocationRestriction locationRestriction = findAutocompletePredictionsRequest.getLocationRestriction();
        if (locationRestriction != null) {
            boolean z11 = locationRestriction instanceof CircularBounds;
            j0.d(z11 || (locationRestriction instanceof RectangularBounds));
            zzawg zzawgVarZza = zzawh.zza();
            if (z11) {
                zzawgVarZza.zzb(zzhm.zzb((CircularBounds) locationRestriction));
            }
            if (locationRestriction instanceof RectangularBounds) {
                zzawgVarZza.zza(zzhm.zzc((RectangularBounds) locationRestriction));
            }
            zzawdVarZza.zzc((zzawh) zzawgVarZza.zzG());
        }
        LatLng origin = findAutocompletePredictionsRequest.getOrigin();
        if (origin != null) {
            zzawdVarZza.zzh(zzhm.zza(origin));
        }
        Iterator it = findAutocompletePredictionsRequest.getCountries().iterator();
        while (it.hasNext()) {
            zzawdVarZza.zze((String) it.next());
        }
        AutocompleteSessionToken sessionToken = findAutocompletePredictionsRequest.getSessionToken();
        if (sessionToken != null) {
            zzawdVarZza.zzj(sessionToken.toString());
        }
        Iterator it2 = findAutocompletePredictionsRequest.getTypesFilter().iterator();
        while (it2.hasNext()) {
            zzawdVarZza.zzd((String) it2.next());
        }
        if (findAutocompletePredictionsRequest.isPureServiceAreaBusinessesIncluded()) {
            zzawdVarZza.zzk(true);
        }
        return zzcdu.zzb(zzbagVarZzy.zzc().zza(zzbah.zze(), zzbagVarZzy.zzd()), (zzawi) zzawdVarZza.zzG());
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ Task zzn(long j10, zzmu zzmuVar, t1 t1Var, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzl(task, j10, this.zze.zzb(), 3, zzmuVar, (com.google.android.libraries.places.api.auth.zzb) t1Var.get());
        return task;
    }

    final /* synthetic */ t1 zzo(zzmu zzmuVar, String str, FetchPlaceRequest fetchPlaceRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        zzbag zzbagVarZzy = zzy(zzmuVar, str, zzbVar, zzbgo.PLACE_DETAILS);
        Locale localeZzg = this.zzm.zzg();
        zzayd zzaydVarZza = zzaye.zza();
        zzaydVarZza.zza("places/".concat(String.valueOf(fetchPlaceRequest.getPlaceId())));
        String regionCode = fetchPlaceRequest.getRegionCode();
        if (regionCode != null) {
            zzaydVarZza.zzc(regionCode);
        }
        AutocompleteSessionToken sessionToken = fetchPlaceRequest.getSessionToken();
        if (sessionToken != null) {
            zzaydVarZza.zzd(sessionToken.toString());
        }
        zzaydVarZza.zzb(localeZzg.toLanguageTag());
        return zzcdu.zzb(zzbagVarZzy.zzc().zza(zzbah.zzd(), zzbagVarZzy.zzd()), (zzaye) zzaydVarZza.zzG());
    }

    final /* synthetic */ Task zzp(zzbae zzbaeVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(FetchPlaceResponse.newInstance(this.zzh.zza(zzbaeVar)));
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ Task zzq(long j10, zzmu zzmuVar, t1 t1Var, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzn(task, j10, this.zze.zzb(), 3, zzmuVar, (com.google.android.libraries.places.api.auth.zzb) t1Var.get());
        return task;
    }

    final t1 zzr(zzmu zzmuVar, FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        zzbag zzbagVarZzy = zzy(zzmuVar, "", zzbVar, this.zzj.zzc);
        zzayb zzaybVarZza = zzayc.zza();
        String strZzb = fetchResolvedPhotoUriRequest.getPhotoMetadata().zzb();
        strZzb.getClass();
        zzaybVarZza.zza(strZzb.concat("/media"));
        Integer maxHeight = fetchResolvedPhotoUriRequest.getMaxHeight();
        if (maxHeight != null) {
            zzaybVarZza.zzc(maxHeight.intValue());
        }
        Integer maxWidth = fetchResolvedPhotoUriRequest.getMaxWidth();
        if (maxWidth != null) {
            zzaybVarZza.zzb(maxWidth.intValue());
        }
        zzaybVarZza.zzd(true);
        return zzcdu.zzb(zzbagVarZzy.zzc().zza(zzbah.zzc(), zzbagVarZzy.zzd()), (zzayc) zzaybVarZza.zzG());
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ Task zzs(long j10, zzmu zzmuVar, t1 t1Var, Task task) {
        if (task.isCanceled()) {
            return task;
        }
        this.zzd.zzh(task, j10, this.zze.zzb(), zzmuVar, (com.google.android.libraries.places.api.auth.zzb) t1Var.get());
        return task;
    }

    final /* synthetic */ t1 zzt(LatLng latLng, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        return this.zzl.zza(latLng, zzbVar, zzz(zzbgo.PLACE_DETAILS));
    }

    final /* synthetic */ t1 zzu(zzmu zzmuVar, String str, SearchNearbyRequest searchNearbyRequest, com.google.android.libraries.places.api.auth.zzb zzbVar) throws ExecutionException, InterruptedException {
        zzbag zzbagVarZzy = zzy(zzmuVar, str, zzbVar, zzbgo.PLACE_LIST);
        Locale localeZzg = this.zzm.zzg();
        zzbaz zzbazVarZza = zzbbe.zza();
        zzbazVarZza.zza(localeZzg.toLanguageTag());
        String regionCode = searchNearbyRequest.getRegionCode();
        if (regionCode != null) {
            zzbazVarZza.zzb(regionCode);
        }
        List includedTypes = searchNearbyRequest.getIncludedTypes();
        if (includedTypes != null) {
            zzbazVarZza.zzc(includedTypes);
        }
        List excludedTypes = searchNearbyRequest.getExcludedTypes();
        if (excludedTypes != null) {
            zzbazVarZza.zzd(excludedTypes);
        }
        List includedPrimaryTypes = searchNearbyRequest.getIncludedPrimaryTypes();
        if (includedPrimaryTypes != null) {
            zzbazVarZza.zze(includedPrimaryTypes);
        }
        List excludedPrimaryTypes = searchNearbyRequest.getExcludedPrimaryTypes();
        if (excludedPrimaryTypes != null) {
            zzbazVarZza.zzf(excludedPrimaryTypes);
        }
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzbazVarZza.zzg(maxResultCount.intValue());
        }
        RoutingParameters routingParameters = searchNearbyRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzbazVarZza.zzi(zzju.zza(routingParameters));
        }
        zzbbc zzbbcVarZza = zzbbd.zza();
        zzbbcVarZza.zza(zzhm.zzb((CircularBounds) searchNearbyRequest.getLocationRestriction()));
        zzbazVarZza.zzh((zzbbd) zzbbcVarZza.zzG());
        SearchNearbyRequest.RankPreference rankPreference = searchNearbyRequest.getRankPreference();
        zzbazVarZza.zzj(rankPreference == null ? 2 : rankPreference.ordinal() != 0 ? 4 : 3);
        return zzcdu.zzb(zzbagVarZzy.zzc().zza(zzbah.zza(), zzbagVarZzy.zzd()), (zzbbe) zzbazVarZza.zzG());
    }

    final /* synthetic */ Task zzv(SearchNearbyRequest searchNearbyRequest, zzbbg zzbbgVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        List listZza = zzbbgVar.zza();
        List listZzc = zzbbgVar.zzc();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listZza.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zzh.zza((zzbae) it.next()));
        }
        Iterator it2 = listZzc.iterator();
        while (it2.hasNext()) {
            arrayList2.add(zzjw.zza((zzbay) it2.next()));
        }
        SearchNearbyResponse.Builder builder = SearchNearbyResponse.builder(arrayList);
        if (true != searchNearbyRequest.isRoutingSummariesIncluded()) {
            arrayList2 = null;
        }
        builder.setRoutingSummaries(arrayList2);
        taskCompletionSource.setResult(builder.build());
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ Task zzw(SearchNearbyRequest searchNearbyRequest, long j10, zzmu zzmuVar, t1 t1Var, Task task) {
        if (!task.isCanceled()) {
            this.zzd.zzj(searchNearbyRequest, task, j10, this.zze.zzb(), zzmuVar, (com.google.android.libraries.places.api.auth.zzb) t1Var.get());
        }
        return task;
    }
}