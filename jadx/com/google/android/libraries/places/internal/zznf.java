package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznf extends zznl {
    private zzos zza;
    private AutocompleteActivityMode zzb;
    private k6 zzc;
    private zzon zzd;
    private LatLng zze;
    private String zzf;
    private String zzg;
    private LocationBias zzh;
    private LocationRestriction zzi;
    private k6 zzj;
    private k6 zzk;
    private int zzl;
    private int zzm;
    private String zzn;
    private AutocompleteUiCustomization zzo;
    private boolean zzp;
    private AutocompleteSessionToken zzq;
    private byte zzr;

    zznf() {
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zza(zzos zzosVar) {
        if (zzosVar == null) {
            throw new NullPointerException("Null widgetBackend");
        }
        this.zza = zzosVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzb(AutocompleteActivityMode autocompleteActivityMode) {
        if (autocompleteActivityMode == null) {
            throw new NullPointerException("Null mode");
        }
        this.zzb = autocompleteActivityMode;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzc(List list) {
        this.zzc = k6.z(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzd(zzon zzonVar) {
        if (zzonVar == null) {
            throw new NullPointerException("Null activityOrigin");
        }
        this.zzd = zzonVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zze(@q0 LatLng latLng) {
        this.zze = latLng;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzf(@q0 String str) {
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzg(@q0 String str) {
        this.zzg = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzh(@q0 LocationBias locationBias) {
        this.zzh = locationBias;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzi(@q0 LocationRestriction locationRestriction) {
        this.zzi = locationRestriction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzj(List list) {
        this.zzj = k6.z(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzk(List list) {
        this.zzk = k6.z(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzl(int i10) {
        this.zzl = i10;
        this.zzr = (byte) (this.zzr | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzm(int i10) {
        this.zzm = i10;
        this.zzr = (byte) (this.zzr | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzn(@q0 String str) {
        this.zzn = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzo(@q0 AutocompleteUiCustomization autocompleteUiCustomization) {
        this.zzo = autocompleteUiCustomization;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzp(boolean z10) {
        this.zzp = z10;
        this.zzr = (byte) (this.zzr | 4);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznl zzq(@q0 AutocompleteSessionToken autocompleteSessionToken) {
        this.zzq = autocompleteSessionToken;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zznl
    public final zznm zzr() {
        zzos zzosVar;
        AutocompleteActivityMode autocompleteActivityMode;
        k6 k6Var;
        zzon zzonVar;
        k6 k6Var2;
        k6 k6Var3;
        if (this.zzr == 7 && (zzosVar = this.zza) != null && (autocompleteActivityMode = this.zzb) != null && (k6Var = this.zzc) != null && (zzonVar = this.zzd) != null && (k6Var2 = this.zzj) != null && (k6Var3 = this.zzk) != null) {
            return new zzni(zzosVar, autocompleteActivityMode, k6Var, zzonVar, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, k6Var2, k6Var3, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" widgetBackend");
        }
        if (this.zzb == null) {
            sb2.append(" mode");
        }
        if (this.zzc == null) {
            sb2.append(" placeFields");
        }
        if (this.zzd == null) {
            sb2.append(" activityOrigin");
        }
        if (this.zzj == null) {
            sb2.append(" countries");
        }
        if (this.zzk == null) {
            sb2.append(" typesFilter");
        }
        if ((this.zzr & 1) == 0) {
            sb2.append(" primaryColor");
        }
        if ((this.zzr & 2) == 0) {
            sb2.append(" primaryColorDark");
        }
        if ((this.zzr & 4) == 0) {
            sb2.append(" pureServiceAreaBusinessesIncluded");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    zznf(zznm zznmVar) {
        this.zza = zznmVar.zza();
        this.zzb = zznmVar.zzb();
        this.zzc = zznmVar.zzc();
        this.zzd = zznmVar.zzd();
        this.zze = zznmVar.zze();
        this.zzf = zznmVar.zzf();
        this.zzg = zznmVar.zzg();
        this.zzh = zznmVar.zzh();
        this.zzi = zznmVar.zzi();
        this.zzj = zznmVar.zzj();
        this.zzk = zznmVar.zzk();
        this.zzl = zznmVar.zzl();
        this.zzm = zznmVar.zzm();
        this.zzn = zznmVar.zzn();
        this.zzo = zznmVar.zzo();
        this.zzp = zznmVar.zzp();
        this.zzq = zznmVar.zzq();
        this.zzr = (byte) 7;
    }
}