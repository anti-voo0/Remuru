package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@r5.c
public abstract class zzno {
    public static zzno zzh() {
        return zzt(1).zzg();
    }

    public static zzno zzi() {
        return zzt(2).zzg();
    }

    public static zzno zzj() {
        return zzt(3).zzg();
    }

    public static zzno zzk() {
        return zzt(4).zzg();
    }

    public static zzno zzl(List list) {
        list.getClass();
        zznn zznnVarZzt = zzt(5);
        zznnVarZzt.zzb(list);
        return zznnVarZzt.zzg();
    }

    public static zzno zzm(String str) {
        str.getClass();
        zznn zznnVarZzt = zzt(6);
        zznnVarZzt.zza(str);
        return zznnVarZzt.zzg();
    }

    public static zzno zzn(String str, Status status) {
        str.getClass();
        status.getClass();
        zznn zznnVarZzt = zzt(7);
        zznnVarZzt.zza(str);
        zznnVarZzt.zzf(status);
        return zznnVarZzt.zzg();
    }

    public static zzno zzo(Place place) {
        place.getClass();
        zznn zznnVarZzt = zzt(8);
        zznnVarZzt.zzc(place);
        return zznnVarZzt.zzg();
    }

    public static zzno zzp(AutocompletePrediction autocompletePrediction, AutocompleteSessionToken autocompleteSessionToken) {
        autocompletePrediction.getClass();
        autocompleteSessionToken.getClass();
        zznn zznnVarZzt = zzt(8);
        zznnVarZzt.zzd(autocompletePrediction);
        zznnVarZzt.zze(autocompleteSessionToken);
        return zznnVarZzt.zzg();
    }

    public static zzno zzq(AutocompletePrediction autocompletePrediction, Status status) {
        autocompletePrediction.getClass();
        status.getClass();
        zznn zznnVarZzt = zzt(9);
        zznnVarZzt.zzd(autocompletePrediction);
        zznnVarZzt.zzf(status);
        return zznnVarZzt.zzg();
    }

    public static zzno zzr() {
        zznn zznnVarZzt = zzt(10);
        zznnVarZzt.zzf(new Status(16));
        return zznnVarZzt.zzg();
    }

    public static zzno zzs(Status status) {
        status.getClass();
        zznn zznnVarZzt = zzt(10);
        zznnVarZzt.zzf(status);
        return zznnVarZzt.zzg();
    }

    private static zznn zzt(int i10) {
        zznj zznjVar = new zznj();
        zznjVar.zzh(i10);
        return zznjVar;
    }

    @q0
    public abstract String zza();

    @q0
    public abstract k6 zzb();

    @q0
    public abstract Place zzc();

    @q0
    public abstract AutocompletePrediction zzd();

    @q0
    public abstract AutocompleteSessionToken zze();

    @q0
    public abstract Status zzf();

    public abstract int zzg();
}