package com.google.android.libraries.places.internal;

import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@r5.c
public abstract class zznm implements Parcelable {
    public static zznl zzs(AutocompleteActivityMode autocompleteActivityMode, List list, zzon zzonVar) {
        zznf zznfVar = new zznf();
        zznfVar.zzj(new ArrayList());
        zznfVar.zzk(new ArrayList());
        zznfVar.zzb(autocompleteActivityMode);
        zznfVar.zzc(list);
        zznfVar.zzd(zzonVar);
        zznfVar.zzl(0);
        zznfVar.zzm(0);
        zznfVar.zzp(false);
        zznfVar.zza(zzos.PABLO);
        return zznfVar;
    }

    public static zznl zzt(zzos zzosVar) {
        zznf zznfVar = new zznf();
        zznfVar.zzj(new ArrayList());
        zznfVar.zzk(new ArrayList());
        zznfVar.zzc(new ArrayList());
        zznfVar.zzl(0);
        zznfVar.zzm(0);
        zznfVar.zzb(AutocompleteActivityMode.FULLSCREEN);
        zznfVar.zzd(zzon.INTENT);
        zznfVar.zza(zzosVar);
        zznfVar.zzp(false);
        return zznfVar;
    }

    public abstract zzos zza();

    public abstract AutocompleteActivityMode zzb();

    public abstract k6 zzc();

    public abstract zzon zzd();

    @q0
    public abstract LatLng zze();

    @q0
    public abstract String zzf();

    @q0
    public abstract String zzg();

    @q0
    public abstract LocationBias zzh();

    @q0
    public abstract LocationRestriction zzi();

    public abstract k6 zzj();

    public abstract k6 zzk();

    public abstract int zzl();

    public abstract int zzm();

    @q0
    public abstract String zzn();

    @q0
    public abstract AutocompleteUiCustomization zzo();

    public abstract boolean zzp();

    @q0
    public abstract AutocompleteSessionToken zzq();

    public abstract zznl zzr();
}