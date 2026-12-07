package com.google.android.libraries.places.internal;

import androidx.annotation.m1;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import com.google.android.libraries.places.api.model.RouteModifiers;
import com.google.android.libraries.places.api.model.RoutingParameters;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.android.libraries.places.api.net.SearchNearbyRequest;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfq implements zzmk {
    private final zznb zza;
    private final zzmv zzb;
    private final zzml zzc;

    zzfq(zznb zznbVar, zzmv zzmvVar, zzml zzmlVar) {
        this.zza = zznbVar;
        this.zzb = zzmvVar;
        this.zzc = zzmlVar;
    }

    @m1
    static final int zzp(Task task) {
        if (task.isSuccessful()) {
            return 2;
        }
        Exception exception = task.getException();
        exception.getClass();
        int statusCode = (exception instanceof ApiException ? (ApiException) exception : new ApiException(new Status(13, exception.getMessage()))).getStatusCode();
        if (statusCode != 7) {
            return statusCode != 15 ? 1 : 3;
        }
        return 4;
    }

    private final zzapp zzq() {
        Locale localeZzg = this.zzc.zzg();
        Locale locale = Locale.getDefault();
        zzapp zzappVarZza = zzapr.zza();
        zzappVarZza.zza(localeZzg.toLanguageTag());
        if (!localeZzg.equals(locale)) {
            zzappVarZza.zzb(locale.toLanguageTag());
        }
        return zzappVarZza;
    }

    private final void zzr(zzalv zzalvVar, zzmu zzmuVar) {
        zzt(zzalvVar, 2, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
    }

    private static final zzaqq zzs(RoutingParameters routingParameters) {
        zzaqp zzaqpVarZza = zzaqq.zza();
        RoutingParameters.TravelMode travelMode = routingParameters.getTravelMode();
        int i10 = 4;
        if (travelMode != null) {
            EVConnectorType eVConnectorType = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
            int iOrdinal = travelMode.ordinal();
            zzaqpVarZza.zzb(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 1 : 5 : 4 : 3 : 2);
        }
        RouteModifiers routeModifiers = routingParameters.getRouteModifiers();
        if (routeModifiers != null) {
            zzaqn zzaqnVarZza = zzaqo.zza();
            zzaqnVarZza.zza(routeModifiers.isTollAvoided());
            zzaqnVarZza.zzb(routeModifiers.isHighwayAvoided());
            zzaqnVarZza.zzc(routeModifiers.isFerryAvoided());
            zzaqnVarZza.zzd(routeModifiers.isIndoorAvoided());
            zzaqpVarZza.zza((zzaqo) zzaqnVarZza.zzG());
        }
        RoutingParameters.RoutingPreference routingPreference2 = routingParameters.getRoutingPreference();
        if (routingPreference2 != null) {
            EVConnectorType eVConnectorType2 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
            RoutingParameters.TravelMode travelMode2 = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
            int iOrdinal2 = routingPreference2.ordinal();
            if (iOrdinal2 == 1) {
                i10 = 2;
            } else if (iOrdinal2 == 2) {
                i10 = 3;
            } else if (iOrdinal2 != 3) {
                i10 = 1;
            }
            zzaqpVarZza.zzc(i10);
        }
        return (zzaqq) zzaqpVarZza.zzG();
    }

    private final void zzt(zzalv zzalvVar, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzany zzanyVarZzb = zznc.zzb(this.zzb, i10, zzmuVar, zzbVar);
        zzanyVarZzb.zzp(16);
        zzanyVarZzb.zzf(zzalvVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Task task, long j10, long j11, zzmu zzmuVar) {
        int i10 = true == task.isSuccessful() ? 2 : 1;
        zzaoq zzaoqVarZza = zzaos.zza();
        zzapk zzapkVarZza = zzapl.zza();
        zzapkVarZza.zza(zzls.zza(findCurrentPlaceRequest.getPlaceFields()));
        zzaoqVarZza.zzb((zzapl) zzapkVarZza.zzG());
        zzaoqVarZza.zza((int) (j11 - j10));
        zzaoqVarZza.zzc(i10);
        zzaos zzaosVar = (zzaos) zzaoqVarZza.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, 2, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(6);
        zzanyVarZzb.zzd(zzaosVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzb(Task task, long j10, long j11, zzmu zzmuVar) {
        int size = task.isSuccessful() ? ((FindCurrentPlaceResponse) task.getResult()).getPlaceLikelihoods().size() : 0;
        zzakx zzakxVarZza = zzaky.zza();
        zzakxVarZza.zza(size);
        zzaky zzakyVar = (zzaky) zzakxVarZza.zzG();
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(4);
        zzalqVarZza.zzc(zzakyVar);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzr((zzalv) zzalqVarZza.zzG(), zzmuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzc(FetchPhotoRequest fetchPhotoRequest, zzmu zzmuVar) {
        zzaph zzaphVarZza = zzapj.zza();
        zzaphVarZza.zza(2);
        zzapj zzapjVar = (zzapj) zzaphVarZza.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, 2, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(5);
        zzanyVarZzb.zzc(zzapjVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzd(Task task, long j10, long j11, zzmu zzmuVar) {
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(15);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzr((zzalv) zzalqVarZza.zzG(), zzmuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zze(SearchByTextRequest searchByTextRequest, zzmu zzmuVar) {
        zzakw zzakwVar;
        zzapy zzapyVarZza = zzaqc.zza();
        zzapyVarZza.zzb(searchByTextRequest.isOpenNow());
        zzapk zzapkVarZza = zzapl.zza();
        zzapkVarZza.zza(zzjh.zza(searchByTextRequest.getPlaceFields()));
        zzapyVarZza.zzg((zzapl) zzapkVarZza.zzG());
        SearchByTextRequest.RankPreference rankPreference = searchByTextRequest.getRankPreference();
        zzapyVarZza.zzk(rankPreference == null ? 1 : true != rankPreference.equals(SearchByTextRequest.RankPreference.DISTANCE) ? 3 : 2);
        zzapyVarZza.zzf(searchByTextRequest.isStrictTypeFiltering());
        zzapyVarZza.zzj(searchByTextRequest.isRoutingSummariesIncluded());
        String includedType = searchByTextRequest.getIncludedType();
        if (includedType != null) {
            zzapyVarZza.zza(includedType);
        }
        Double minRating = searchByTextRequest.getMinRating();
        if (minRating != null) {
            zzapyVarZza.zzc(minRating.doubleValue());
        }
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzapyVarZza.zzd(maxResultCount.intValue());
        }
        EVSearchOptions evSearchOptions = searchByTextRequest.getEvSearchOptions();
        if (evSearchOptions != null) {
            zzapz zzapzVarZza = zzaqa.zza();
            Double minimumChargingRateKw = evSearchOptions.getMinimumChargingRateKw();
            if (minimumChargingRateKw != null) {
                zzapzVarZza.zza(minimumChargingRateKw.doubleValue());
            }
            List<EVConnectorType> connectorTypes = evSearchOptions.getConnectorTypes();
            if (connectorTypes != null) {
                ArrayList arrayList = new ArrayList();
                for (EVConnectorType eVConnectorType : connectorTypes) {
                    EVConnectorType eVConnectorType2 = EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    RoutingParameters.TravelMode travelMode = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
                    RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
                    int iOrdinal = eVConnectorType.ordinal();
                    if (iOrdinal != 0) {
                        switch (iOrdinal) {
                            case 2:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_J1772;
                                break;
                            case 3:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_TYPE_2;
                                break;
                            case 4:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CHADEMO;
                                break;
                            case 5:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                                break;
                            case 6:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                                break;
                            case 7:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_TESLA;
                                break;
                            case 8:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                                break;
                            case 9:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                                break;
                            default:
                                zzakwVar = zzakw.EV_CONNECTOR_TYPE_OTHER;
                                break;
                        }
                    } else {
                        zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED;
                    }
                    arrayList.add(zzakwVar);
                }
                zzapzVarZza.zzb(arrayList);
            }
            zzapyVarZza.zzh((zzaqa) zzapzVarZza.zzG());
        }
        RoutingParameters routingParameters = searchByTextRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzapyVarZza.zzi(zzs(routingParameters));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : searchByTextRequest.getPriceLevels()) {
            if (num != null) {
                arrayList2.add(num);
            }
        }
        zzapyVarZza.zze(arrayList2);
        zzapp zzappVarZzq = zzq();
        zzappVarZzq.zzh(2);
        zzappVarZzq.zze((zzaqc) zzapyVarZza.zzG());
        zzapr zzaprVar = (zzapr) zzappVarZzq.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, 3, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(1);
        zzanyVarZzb.zzb(zzaprVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzf(SearchByTextRequest searchByTextRequest, Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        List routingSummaries;
        int size = task.isSuccessful() ? ((SearchByTextResponse) task.getResult()).getPlaces().size() : 0;
        int size2 = (searchByTextRequest.isRoutingSummariesIncluded() && task.isSuccessful() && (routingSummaries = ((SearchByTextResponse) task.getResult()).getRoutingSummaries()) != null) ? routingSummaries.size() : 0;
        Integer maxResultCount = searchByTextRequest.getMaxResultCount();
        zzarc zzarcVarZza = zzard.zza();
        zzarcVarZza.zza(maxResultCount != null ? maxResultCount.intValue() : 0);
        zzarcVarZza.zzb(size);
        zzarcVarZza.zzc(size2);
        zzard zzardVar = (zzard) zzarcVarZza.zzG();
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(10);
        zzalqVarZza.zze(zzardVar);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzt((zzalv) zzalqVarZza.zzG(), 3, zzmuVar, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzg(FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequest, zzmu zzmuVar) {
        zzaph zzaphVarZza = zzapj.zza();
        zzaphVarZza.zza(2);
        zzapj zzapjVar = (zzapj) zzaphVarZza.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, 3, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(5);
        zzanyVarZzb.zzc(zzapjVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzh(Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(15);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzt((zzalv) zzalqVarZza.zzG(), 3, zzmuVar, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzi(SearchNearbyRequest searchNearbyRequest, zzmu zzmuVar) {
        zzaqd zzaqdVarZza = zzaqf.zza();
        zzapk zzapkVarZza = zzapl.zza();
        zzapkVarZza.zza(zzjh.zza(searchNearbyRequest.getPlaceFields()));
        zzaqdVarZza.zzf((zzapl) zzapkVarZza.zzG());
        SearchNearbyRequest.RankPreference rankPreference = searchNearbyRequest.getRankPreference();
        zzaqdVarZza.zzi(rankPreference == null ? 1 : true != rankPreference.equals(SearchNearbyRequest.RankPreference.DISTANCE) ? 3 : 2);
        zzaqdVarZza.zzh(searchNearbyRequest.isRoutingSummariesIncluded());
        List includedTypes = searchNearbyRequest.getIncludedTypes();
        if (includedTypes != null) {
            zzaqdVarZza.zza(includedTypes);
        }
        List excludedTypes = searchNearbyRequest.getExcludedTypes();
        if (excludedTypes != null) {
            zzaqdVarZza.zzb(excludedTypes);
        }
        List includedPrimaryTypes = searchNearbyRequest.getIncludedPrimaryTypes();
        if (includedPrimaryTypes != null) {
            zzaqdVarZza.zzc(includedPrimaryTypes);
        }
        List excludedPrimaryTypes = searchNearbyRequest.getExcludedPrimaryTypes();
        if (excludedPrimaryTypes != null) {
            zzaqdVarZza.zzd(excludedPrimaryTypes);
        }
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        if (maxResultCount != null) {
            zzaqdVarZza.zze(maxResultCount.intValue());
        }
        RoutingParameters routingParameters = searchNearbyRequest.getRoutingParameters();
        if (routingParameters != null) {
            zzaqdVarZza.zzg(zzs(routingParameters));
        }
        zzapp zzappVarZzq = zzq();
        zzappVarZzq.zzh(2);
        zzappVarZzq.zzf((zzaqf) zzaqdVarZza.zzG());
        zzapr zzaprVar = (zzapr) zzappVarZzq.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, 3, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(1);
        zzanyVarZzb.zzb(zzaprVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzj(SearchNearbyRequest searchNearbyRequest, Task task, long j10, long j11, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        List routingSummaries;
        int size = task.isSuccessful() ? ((SearchNearbyResponse) task.getResult()).getPlaces().size() : 0;
        int size2 = (searchNearbyRequest.isRoutingSummariesIncluded() && task.isSuccessful() && (routingSummaries = ((SearchNearbyResponse) task.getResult()).getRoutingSummaries()) != null) ? routingSummaries.size() : 0;
        Integer maxResultCount = searchNearbyRequest.getMaxResultCount();
        zzarc zzarcVarZza = zzard.zza();
        zzarcVarZza.zza(maxResultCount != null ? maxResultCount.intValue() : 0);
        zzarcVarZza.zzb(size);
        zzarcVarZza.zzc(size2);
        zzard zzardVar = (zzard) zzarcVarZza.zzG();
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(10);
        zzalqVarZza.zze(zzardVar);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzt((zzalv) zzalqVarZza.zzG(), 3, zzmuVar, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzk(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, int i10, zzmu zzmuVar) {
        zzamj zzamjVarZza = zzamk.zza();
        List typesFilter = findAutocompletePredictionsRequest.getTypesFilter();
        Integer inputOffset = findAutocompletePredictionsRequest.getInputOffset();
        if (!typesFilter.isEmpty()) {
            Iterator it = typesFilter.iterator();
            while (it.hasNext()) {
                zzamjVarZza.zza((String) it.next());
            }
        }
        if (inputOffset != null) {
            zzamjVarZza.zzb(inputOffset.intValue());
        }
        zzamk zzamkVar = (zzamk) zzamjVarZza.zzG();
        zzani zzaniVarZza = zzanj.zza();
        if (zzamkVar != null) {
            zzaniVarZza.zza(zzamkVar);
        }
        zzanj zzanjVar = (zzanj) zzaniVarZza.zzG();
        zzapp zzappVarZzq = zzq();
        zzappVarZzq.zzh(6);
        zzappVarZzq.zzd(zzanjVar);
        zzapr zzaprVar = (zzapr) zzappVarZzq.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, i10, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(1);
        zzanyVarZzb.zzb(zzaprVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        AutocompleteSessionToken sessionToken = findAutocompletePredictionsRequest.getSessionToken();
        if (sessionToken != null) {
            zzanyVarZzb.zzh(sessionToken.toString());
        }
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzl(Task task, long j10, long j11, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        int size = task.isSuccessful() ? ((FindAutocompletePredictionsResponse) task.getResult()).getAutocompletePredictions().size() : 0;
        zzald zzaldVarZza = zzale.zza();
        zzaldVarZza.zza(size);
        zzale zzaleVar = (zzale) zzaldVarZza.zzG();
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(6);
        zzalqVarZza.zzd(zzaleVar);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzt((zzalv) zzalqVarZza.zzG(), i10, zzmuVar, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzm(FetchPlaceRequest fetchPlaceRequest, int i10, zzmu zzmuVar) {
        zzaok zzaokVarZza = zzaol.zza();
        zzaokVarZza.zza(1);
        zzapk zzapkVarZza = zzapl.zza();
        zzapkVarZza.zza(zzjh.zza(fetchPlaceRequest.getPlaceFields()));
        zzaokVarZza.zzb((zzapl) zzapkVarZza.zzG());
        zzaol zzaolVar = (zzaol) zzaokVarZza.zzG();
        zzapp zzappVarZzq = zzq();
        zzappVarZzq.zzh(5);
        zzappVarZzq.zzc(zzaolVar);
        zzapr zzaprVar = (zzapr) zzappVarZzq.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, i10, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(1);
        zzanyVarZzb.zzb(zzaprVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        AutocompleteSessionToken sessionToken = fetchPlaceRequest.getSessionToken();
        if (sessionToken != null) {
            zzanyVarZzb.zzh(sessionToken.toString());
        }
        this.zza.zzb(zzanyVarZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzn(Task task, long j10, long j11, int i10, zzmu zzmuVar, com.google.android.libraries.places.api.auth.zzb zzbVar) {
        boolean zIsSuccessful = task.isSuccessful();
        zzali zzaliVarZza = zzalj.zza();
        zzaliVarZza.zza(1);
        zzaliVarZza.zzb(zIsSuccessful ? 1 : 0);
        zzalj zzaljVar = (zzalj) zzaliVarZza.zzG();
        zzalq zzalqVarZza = zzalv.zza();
        zzalqVarZza.zzf(8);
        zzalqVarZza.zzb(zzaljVar);
        zzalqVarZza.zzg(zzp(task));
        zzalqVarZza.zza((int) (j11 - j10));
        zzt((zzalv) zzalqVarZza.zzG(), i10, zzmuVar, zzbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzmk
    public final void zzo(FetchPlaceRequest fetchPlaceRequest, int i10, zzmu zzmuVar) {
        zzaok zzaokVarZza = zzaol.zza();
        zzaokVarZza.zza(1);
        zzapk zzapkVarZza = zzapl.zza();
        zzapkVarZza.zza(zzjh.zza(fetchPlaceRequest.getPlaceFields()));
        zzaokVarZza.zzb((zzapl) zzapkVarZza.zzG());
        zzaol zzaolVar = (zzaol) zzaokVarZza.zzG();
        zzapp zzappVarZzq = zzq();
        zzappVarZzq.zzh(5);
        zzappVarZzq.zzg(zzaolVar);
        zzapr zzaprVar = (zzapr) zzappVarZzq.zzG();
        zzany zzanyVarZzb = zznc.zzb(this.zzb, i10, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        zzanyVarZzb.zzp(1);
        zzanyVarZzb.zzb(zzaprVar);
        zzanyVarZzb.zzj(this.zzc.zzf());
        this.zza.zzb(zzanyVarZzb);
    }
}