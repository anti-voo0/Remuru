package com.google.android.libraries.places.internal;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.PlaceLikelihood;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.common.collect.k6;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlj implements zzft {
    private final zznd zza;
    private final zzfy zzb;
    private final zzge zzc;
    private final zzmk zzd;
    private final zzed zze;
    private final zzko zzf;
    private final zzkw zzg;
    private final zzml zzh;

    zzlj(zzml zzmlVar, zznd zzndVar, zzfy zzfyVar, zzge zzgeVar, zzmk zzmkVar, zzed zzedVar, zzkk zzkkVar, zzko zzkoVar, zzks zzksVar, zzkw zzkwVar) {
        this.zzh = zzmlVar;
        this.zza = zzndVar;
        this.zzb = zzfyVar;
        this.zzc = zzgeVar;
        this.zzd = zzmkVar;
        this.zze = zzedVar;
        this.zzf = zzkoVar;
        this.zzg = zzkwVar;
    }

    static final /* synthetic */ FetchPlaceResponse zzi(Task task) throws ApiException {
        zzkn zzknVar = (zzkn) task.getResult();
        int iZza = zzlq.zza(zzknVar.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new ApiException(new Status(iZza, zzlq.zzb(zzknVar.status, zzknVar.errorMessage)));
        }
        zzlp zzlpVar = zzknVar.result;
        String[] strArr = zzknVar.htmlAttributions;
        return FetchPlaceResponse.newInstance(zzlm.zzf(zzlpVar, strArr != null ? k6.E(strArr) : null));
    }

    static final /* synthetic */ FindCurrentPlaceResponse zzj(Task task) throws ApiException {
        zzkv zzkvVar = (zzkv) task.getResult();
        int iZza = zzlq.zza(zzkvVar.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new ApiException(new Status(iZza, zzlq.zzb(zzkvVar.status, zzkvVar.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzlo[] zzloVarArr = zzkvVar.predictions;
        if (zzloVarArr != null) {
            for (zzlo zzloVar : zzloVarArr) {
                if (zzloVar.zzb() == null) {
                    throw new ApiException(new Status(8, "Unexpected server error: PlaceLikelihood returned without a Place value"));
                }
                Double dZza = zzloVar.zza();
                if (dZza == null) {
                    throw new ApiException(new Status(8, "Unexpected server error: PlaceLikelihood returned without a likelihood value"));
                }
                zzlp zzlpVarZzb = zzloVar.zzb();
                String[] strArr = zzkvVar.htmlAttributions;
                arrayList.add(PlaceLikelihood.newInstance(zzlm.zzf(zzlpVarZzb, strArr != null ? k6.E(strArr) : null), dZza.doubleValue()));
            }
        }
        return FindCurrentPlaceResponse.newInstance(arrayList);
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final Task zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, final zzmu zzmuVar) {
        String query = findAutocompletePredictionsRequest.getQuery();
        if (query == null || TextUtils.isEmpty(query.trim())) {
            return Tasks.forResult(FindAutocompletePredictionsResponse.newInstance(k6.I()));
        }
        zzml zzmlVar = this.zzh;
        zzkq zzkqVar = new zzkq(findAutocompletePredictionsRequest, zzmlVar.zzg(), zzmlVar.zzf(), this.zza);
        zzed zzedVar = this.zze;
        zzfy zzfyVar = this.zzb;
        final long jZzb = zzedVar.zzb();
        return zzfyVar.zza(zzkqVar, zzkr.class).continueWith(new Continuation(this) { // from class: com.google.android.libraries.places.internal.zzli
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return zzks.zza((zzkr) task.getResult());
            }
        }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlb
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return this.zza.zze(jZzb, zzmuVar, task);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final Task zzb(FetchPhotoRequest fetchPhotoRequest, final zzmu zzmuVar) {
        Integer maxWidth = fetchPhotoRequest.getMaxWidth();
        Integer maxHeight = fetchPhotoRequest.getMaxHeight();
        if (maxWidth == null && maxHeight == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Must include max width or max height in request.")));
        }
        if (maxWidth != null && maxWidth.intValue() <= 0) {
            return Tasks.forException(new ApiException(new Status(9012, String.format("Max Width must not be < 1, but was: %d.", maxWidth))));
        }
        if (maxHeight != null && maxHeight.intValue() <= 0) {
            return Tasks.forException(new ApiException(new Status(9012, String.format("Max Height must not be < 1, but was: %d.", maxHeight))));
        }
        zzml zzmlVar = this.zzh;
        zzkh zzkhVar = new zzkh(fetchPhotoRequest, zzmlVar.zzf(), this.zza);
        zzed zzedVar = this.zze;
        zzge zzgeVar = this.zzc;
        final long jZzb = zzedVar.zzb();
        return zzgeVar.zzb(zzkhVar, new zzki()).continueWith(new Continuation(this) { // from class: com.google.android.libraries.places.internal.zzlc
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return FetchPhotoResponse.newInstance(((zzkj) task.getResult()).zza);
            }
        }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzld
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return this.zza.zzf(jZzb, zzmuVar, task);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final Task zzc(FetchPlaceRequest fetchPlaceRequest, final zzmu zzmuVar) {
        if (TextUtils.isEmpty(fetchPlaceRequest.getPlaceId())) {
            return Tasks.forException(new ApiException(new Status(9012, "Place ID must not be empty.")));
        }
        if (fetchPlaceRequest.getPlaceFields().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place Fields must not be empty.")));
        }
        zzml zzmlVar = this.zzh;
        zzkm zzkmVar = new zzkm(fetchPlaceRequest, zzmlVar.zzg(), zzmlVar.zzf(), this.zza);
        zzed zzedVar = this.zze;
        zzfy zzfyVar = this.zzb;
        final long jZzb = zzedVar.zzb();
        return zzfyVar.zza(zzkmVar, zzkn.class).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzle
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return zzlj.zzi(task);
            }
        }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlf
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return this.zza.zzg(jZzb, zzmuVar, task);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final Task zzd(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, k6 k6Var, final zzmu zzmuVar) {
        if (findCurrentPlaceRequest.getPlaceFields().isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place Fields must not be empty.")));
        }
        zzml zzmlVar = this.zzh;
        zzku zzkuVar = new zzku(findCurrentPlaceRequest, location, k6Var, zzmlVar.zzg(), zzmlVar.zzf(), this.zza);
        zzed zzedVar = this.zze;
        zzfy zzfyVar = this.zzb;
        final long jZzb = zzedVar.zzb();
        return zzfyVar.zza(zzkuVar, zzkv.class).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlg
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return zzlj.zzj(task);
            }
        }).continueWith(new Continuation() { // from class: com.google.android.libraries.places.internal.zzlh
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return this.zza.zzh(jZzb, zzmuVar, task);
            }
        });
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zze(long j10, zzmu zzmuVar, Task task) {
        this.zzd.zzl(task, j10, this.zze.zzb(), 2, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        return (FindAutocompletePredictionsResponse) task.getResult();
    }

    final /* synthetic */ FetchPhotoResponse zzf(long j10, zzmu zzmuVar, Task task) {
        this.zzd.zzd(task, j10, this.zze.zzb(), zzmuVar);
        return (FetchPhotoResponse) task.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzg(long j10, zzmu zzmuVar, Task task) {
        this.zzd.zzn(task, j10, this.zze.zzb(), 2, zzmuVar, com.google.android.libraries.places.api.auth.zzb.zza);
        return (FetchPlaceResponse) task.getResult();
    }

    final /* synthetic */ FindCurrentPlaceResponse zzh(long j10, zzmu zzmuVar, Task task) {
        this.zzd.zzb(task, j10, this.zze.zzb(), zzmuVar);
        return (FindCurrentPlaceResponse) task.getResult();
    }
}