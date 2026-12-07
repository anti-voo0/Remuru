package com.google.android.libraries.places.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.q0;
import androidx.lifecycle.b1;
import androidx.lifecycle.g2;
import androidx.lifecycle.v0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoe extends g2 {
    private final zznt zza;
    private final zzoi zzb;
    private final zzpq zzc;
    private Runnable zze;
    private final Handler zzd = new Handler(Looper.getMainLooper());
    private final b1 zzf = new b1();

    /* synthetic */ zzoe(zznt zzntVar, zzoi zzoiVar, zzpq zzpqVar, byte[] bArr) {
        this.zza = zzntVar;
        this.zzb = zzoiVar;
        this.zzc = zzpqVar;
    }

    private final void zzp(zzno zznoVar) {
        b1 b1Var = this.zzf;
        if (zznoVar.equals(b1Var.f())) {
            return;
        }
        b1Var.r(zznoVar);
    }

    private static Status zzq(Exception exc) {
        return exc instanceof ApiException ? ((ApiException) exc).getStatus() : new Status(13, exc.getMessage());
    }

    private static boolean zzr(Status status) {
        return status.isCanceled() || status.getStatusCode() == 9012 || status.getStatusCode() == 9011;
    }

    @Override // androidx.lifecycle.g2
    protected final void onCleared() {
        try {
            this.zza.zzc();
            this.zzd.removeCallbacks(this.zze);
            zzoi zzoiVar = this.zzb;
            zzoiVar.zzw();
            this.zzc.zza(zzoiVar);
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    public final v0 zza() {
        return this.zzf;
    }

    public final void zzb(@q0 Bundle bundle) {
        if (bundle == null) {
            this.zzf.r(zzno.zzh());
        }
    }

    public final void zzc(final String str, final int i10) {
        this.zzb.zzC(str);
        Runnable runnable = this.zze;
        if (runnable != null) {
            this.zzd.removeCallbacks(runnable);
        }
        if (str.isEmpty()) {
            this.zza.zzc();
            zzp(zzno.zzi());
        } else {
            Runnable runnable2 = new Runnable() { // from class: com.google.android.libraries.places.internal.zzoc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzm(str, i10);
                }
            };
            this.zze = runnable2;
            this.zzd.postDelayed(runnable2, 100L);
            zzp(zzno.zzj());
        }
    }

    public final void zzd(final AutocompletePrediction autocompletePrediction, int i10) {
        zzoi zzoiVar = this.zzb;
        zzoiVar.zzu(i10);
        zznt zzntVar = this.zza;
        if (zzntVar.zzf() == zzmu.PLACES_UI_KIT) {
            Place.Builder builder = Place.builder();
            builder.setId(autocompletePrediction.getPlaceId());
            Place placeBuild = builder.build();
            zzoiVar.zzA();
            zzp(zzno.zzo(placeBuild));
            return;
        }
        if (zzntVar.zzf() == zzmu.ONE_PLATFORM_AUTOCOMPLETE_WIDGET) {
            zzoiVar.zzA();
            zzp(zzno.zzp(autocompletePrediction, zzoiVar.zzg()));
        } else {
            Task taskZzb = zzntVar.zzb(autocompletePrediction);
            if (!taskZzb.isComplete()) {
                zzp(zzno.zzj());
            }
            taskZzb.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzob
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    this.zza.zzo(autocompletePrediction, task);
                }
            });
        }
    }

    public final void zze() {
        this.zzb.zzE();
    }

    public final void zzf() {
        this.zzb.zzD();
        zzc("", 0);
    }

    public final void zzg(String str, int i10) {
        this.zza.zzc();
        zzc(str, i10);
        zzp(zzno.zzk());
    }

    public final void zzh() {
        this.zzb.zzF();
    }

    public final void zzi() {
        this.zzb.zzG();
    }

    public final void zzj() {
        this.zzb.zzv();
        zzp(zzno.zzr());
    }

    public final void zzk() {
        this.zza.zzd();
    }

    public final void zzl() {
        this.zza.zze();
    }

    final /* synthetic */ void zzm(final String str, int i10) {
        this.zza.zza(str, i10).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzoa
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                this.zza.zzn(str, task);
            }
        });
    }

    final /* synthetic */ void zzn(String str, Task task) {
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzx();
            List autocompletePredictions = ((FindAutocompletePredictionsResponse) task.getResult()).getAutocompletePredictions();
            if (autocompletePredictions.isEmpty()) {
                zzp(zzno.zzm(str));
                return;
            } else {
                zzp(zzno.zzl(autocompletePredictions));
                return;
            }
        }
        String message = exception.getMessage();
        if (message != null && message.contains("Too many concurrent requests")) {
            this.zzb.zzz();
            return;
        }
        this.zzb.zzy();
        Status statusZzq = zzq(exception);
        if (zzr(statusZzq)) {
            zzp(zzno.zzs(statusZzq));
        } else {
            zzp(zzno.zzn(str, statusZzq));
        }
    }

    final /* synthetic */ void zzo(AutocompletePrediction autocompletePrediction, Task task) {
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzA();
            zzp(zzno.zzo(((FetchPlaceResponse) task.getResult()).getPlace()));
            return;
        }
        this.zzb.zzB();
        Status statusZzq = zzq(exception);
        if (zzr(statusZzq)) {
            zzp(zzno.zzs(statusZzq));
        } else {
            zzp(zzno.zzq(autocompletePrediction, statusZzq));
        }
    }
}