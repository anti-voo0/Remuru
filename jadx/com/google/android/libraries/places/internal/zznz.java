package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.q0;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.common.base.j0;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznz implements zznt {
    public static final /* synthetic */ int zza = 0;
    private static final k6 zzb = k6.M(Place.Field.ID, Place.Field.TYPES);
    private final PlacesClient zzc;
    private final zznm zzd;
    private final AutocompleteSessionToken zze;
    private final zzmu zzf;

    @q0
    private zznw zzg;

    @q0
    private zznx zzh;

    public zznz(PlacesClient placesClient, zznm zznmVar, AutocompleteSessionToken autocompleteSessionToken, zzmu zzmuVar) {
        this.zzc = placesClient;
        this.zzd = zznmVar;
        this.zze = autocompleteSessionToken;
        this.zzf = zzmuVar;
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final Task zza(String str, int i10) {
        j0.d(!TextUtils.isEmpty(str));
        zznw zznwVar = this.zzg;
        if (zznwVar != null) {
            if (zznwVar.zzb().equals(str)) {
                Task taskZzc = zznwVar.zzc();
                taskZzc.getClass();
                return taskZzc;
            }
            zznwVar.zza().cancel();
        }
        final zznr zznrVar = new zznr(new CancellationTokenSource(), str);
        this.zzg = zznrVar;
        PlacesClient placesClient = this.zzc;
        FindAutocompletePredictionsRequest.Builder builder = FindAutocompletePredictionsRequest.builder();
        builder.setQuery(str);
        zznm zznmVar = this.zzd;
        builder.setLocationBias(zznmVar.zzh());
        builder.setLocationRestriction(zznmVar.zzi());
        builder.setCountries(zznmVar.zzj());
        builder.setRegionCode(zznmVar.zzn());
        builder.setInputOffset(Integer.valueOf(i10));
        builder.setTypesFilter(zznmVar.zzk());
        builder.setSessionToken(this.zze);
        builder.setCancellationToken(zznrVar.zza().getToken());
        builder.setOrigin(zznmVar.zze());
        builder.setPureServiceAreaBusinessesIncluded(zznmVar.zzp());
        Task taskContinueWithTask = placesClient.zza(builder.build(), this.zzf).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zznv
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                int i11 = zznz.zza;
                return zznrVar.zza().getToken().isCancellationRequested() ? Tasks.forCanceled() : task;
            }
        });
        zznrVar.zzd(taskContinueWithTask);
        return taskContinueWithTask;
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final Task zzb(AutocompletePrediction autocompletePrediction) {
        k6 k6Var = zzb;
        zznm zznmVar = this.zzd;
        if (k6Var.containsAll(zznmVar.zzc())) {
            Place.Builder builder = Place.builder();
            builder.setId(autocompletePrediction.getPlaceId());
            builder.setPlaceTypes(autocompletePrediction.getTypes().isEmpty() ? null : autocompletePrediction.getTypes());
            return Tasks.forResult(FetchPlaceResponse.newInstance(builder.build()));
        }
        zznx zznxVar = this.zzh;
        if (zznxVar != null) {
            if (zznxVar.zzb().equals(autocompletePrediction.getPlaceId())) {
                Task taskZzc = zznxVar.zzc();
                taskZzc.getClass();
                return taskZzc;
            }
            zznxVar.zza().cancel();
        }
        final zzns zznsVar = new zzns(new CancellationTokenSource(), autocompletePrediction.getPlaceId());
        this.zzh = zznsVar;
        PlacesClient placesClient = this.zzc;
        FetchPlaceRequest.Builder builder2 = FetchPlaceRequest.builder(autocompletePrediction.getPlaceId(), zznmVar.zzc());
        builder2.setSessionToken(this.zze);
        builder2.setCancellationToken(zznsVar.zza().getToken());
        Task taskContinueWithTask = placesClient.zzd(builder2.build(), zzmu.AUTOCOMPLETE_WIDGET).continueWithTask(new Continuation() { // from class: com.google.android.libraries.places.internal.zznu
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                int i10 = zznz.zza;
                return zznsVar.zza().getToken().isCancellationRequested() ? Tasks.forCanceled() : task;
            }
        });
        zznsVar.zzd(taskContinueWithTask);
        return taskContinueWithTask;
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final void zzc() {
        zznw zznwVar = this.zzg;
        if (zznwVar != null) {
            zznwVar.zza().cancel();
        }
        zznx zznxVar = this.zzh;
        if (zznxVar != null) {
            zznxVar.zza().cancel();
        }
        this.zzg = null;
        this.zzh = null;
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final void zzd() {
        this.zzc.zzk();
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final void zze() {
        this.zzc.zzl();
    }

    @Override // com.google.android.libraries.places.internal.zznt
    public final zzmu zzf() {
        return this.zzf;
    }
}