package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznk extends zzno {

    @q0
    private final String zza;

    @q0
    private final k6 zzb;

    @q0
    private final Place zzc;

    @q0
    private final AutocompletePrediction zzd;

    @q0
    private final AutocompleteSessionToken zze;

    @q0
    private final Status zzf;
    private final int zzg;

    /* synthetic */ zznk(int i10, String str, k6 k6Var, Place place, AutocompletePrediction autocompletePrediction, AutocompleteSessionToken autocompleteSessionToken, Status status, byte[] bArr) {
        this.zzg = i10;
        this.zza = str;
        this.zzb = k6Var;
        this.zzc = place;
        this.zzd = autocompletePrediction;
        this.zze = autocompleteSessionToken;
        this.zzf = status;
    }

    public final boolean equals(Object obj) {
        String str;
        k6 k6Var;
        Place place;
        AutocompletePrediction autocompletePrediction;
        AutocompleteSessionToken autocompleteSessionToken;
        Status status;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzno) {
            zzno zznoVar = (zzno) obj;
            if (this.zzg == zznoVar.zzg() && ((str = this.zza) != null ? str.equals(zznoVar.zza()) : zznoVar.zza() == null) && ((k6Var = this.zzb) != null ? k6Var.equals(zznoVar.zzb()) : zznoVar.zzb() == null) && ((place = this.zzc) != null ? place.equals(zznoVar.zzc()) : zznoVar.zzc() == null) && ((autocompletePrediction = this.zzd) != null ? autocompletePrediction.equals(zznoVar.zzd()) : zznoVar.zzd() == null) && ((autocompleteSessionToken = this.zze) != null ? autocompleteSessionToken.equals(zznoVar.zze()) : zznoVar.zze() == null) && ((status = this.zzf) != null ? status.equals(zznoVar.zzf()) : zznoVar.zzf() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i10 = this.zzg;
        k6 k6Var = this.zzb;
        int iHashCode2 = k6Var == null ? 0 : k6Var.hashCode();
        int i11 = iHashCode ^ ((i10 ^ 1000003) * 1000003);
        Place place = this.zzc;
        int iHashCode3 = ((((i11 * 1000003) ^ iHashCode2) * 1000003) ^ (place == null ? 0 : place.hashCode())) * 1000003;
        AutocompletePrediction autocompletePrediction = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (autocompletePrediction == null ? 0 : autocompletePrediction.hashCode())) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.zze;
        int iHashCode5 = (iHashCode4 ^ (autocompleteSessionToken == null ? 0 : autocompleteSessionToken.hashCode())) * 1000003;
        Status status = this.zzf;
        return iHashCode5 ^ (status != null ? status.hashCode() : 0);
    }

    public final String toString() {
        String str;
        switch (this.zzg) {
            case 1:
                str = "START";
                break;
            case 2:
                str = "RESET";
                break;
            case 3:
                str = "LOADING";
                break;
            case 4:
                str = "TRY_AGAIN_PROGRESS_LOADING";
                break;
            case 5:
                str = "SUCCESS_PREDICTIONS";
                break;
            case 6:
                str = "FAILURE_NO_PREDICTIONS";
                break;
            case 7:
                str = "FAILURE_PREDICTIONS";
                break;
            case 8:
                str = "SUCCESS_SELECTION";
                break;
            case 9:
                str = "FAILURE_SELECTION";
                break;
            default:
                str = "FAILURE_UNRESOLVABLE";
                break;
        }
        String str2 = this.zza;
        k6 k6Var = this.zzb;
        Place place = this.zzc;
        AutocompletePrediction autocompletePrediction = this.zzd;
        AutocompleteSessionToken autocompleteSessionToken = this.zze;
        Status status = this.zzf;
        int length = str.length();
        String strValueOf = String.valueOf(k6Var);
        String strValueOf2 = String.valueOf(place);
        String strValueOf3 = String.valueOf(autocompletePrediction);
        String strValueOf4 = String.valueOf(autocompleteSessionToken);
        String strValueOf5 = String.valueOf(status);
        StringBuilder sb2 = new StringBuilder(strValueOf5.length() + androidx.media3.ui.a.a(strValueOf4, androidx.media3.ui.a.a(strValueOf3, androidx.media3.ui.a.a(strValueOf2, androidx.media3.ui.a.a(strValueOf, androidx.media3.ui.a.a(String.valueOf(str2), length + 31, 14), 8), 13), 15), 9) + 1);
        p.a(sb2, "AutocompleteState{type=", str, ", query=", str2);
        p.a(sb2, ", predictions=", strValueOf, ", place=", strValueOf2);
        p.a(sb2, ", prediction=", strValueOf3, ", sessionToken=", strValueOf4);
        return v0.a(sb2, ", status=", strValueOf5, "}");
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final k6 zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final Place zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final AutocompletePrediction zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final AutocompleteSessionToken zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    @q0
    public final Status zzf() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzno
    public final int zzg() {
        return this.zzg;
    }
}