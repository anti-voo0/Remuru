package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzng extends zznm {
    private final zzos zza;
    private final AutocompleteActivityMode zzb;
    private final k6 zzc;
    private final zzon zzd;

    @q0
    private final LatLng zze;

    @q0
    private final String zzf;

    @q0
    private final String zzg;

    @q0
    private final LocationBias zzh;

    @q0
    private final LocationRestriction zzi;
    private final k6 zzj;
    private final k6 zzk;
    private final int zzl;
    private final int zzm;

    @q0
    private final String zzn;

    @q0
    private final AutocompleteUiCustomization zzo;
    private final boolean zzp;

    @q0
    private final AutocompleteSessionToken zzq;

    zzng(zzos zzosVar, AutocompleteActivityMode autocompleteActivityMode, k6 k6Var, zzon zzonVar, @q0 LatLng latLng, @q0 String str, @q0 String str2, @q0 LocationBias locationBias, @q0 LocationRestriction locationRestriction, k6 k6Var2, k6 k6Var3, int i10, int i11, @q0 String str3, @q0 AutocompleteUiCustomization autocompleteUiCustomization, boolean z10, @q0 AutocompleteSessionToken autocompleteSessionToken) {
        if (zzosVar == null) {
            throw new NullPointerException("Null widgetBackend");
        }
        this.zza = zzosVar;
        if (autocompleteActivityMode == null) {
            throw new NullPointerException("Null mode");
        }
        this.zzb = autocompleteActivityMode;
        if (k6Var == null) {
            throw new NullPointerException("Null placeFields");
        }
        this.zzc = k6Var;
        if (zzonVar == null) {
            throw new NullPointerException("Null activityOrigin");
        }
        this.zzd = zzonVar;
        this.zze = latLng;
        this.zzf = str;
        this.zzg = str2;
        this.zzh = locationBias;
        this.zzi = locationRestriction;
        if (k6Var2 == null) {
            throw new NullPointerException("Null countries");
        }
        this.zzj = k6Var2;
        if (k6Var3 == null) {
            throw new NullPointerException("Null typesFilter");
        }
        this.zzk = k6Var3;
        this.zzl = i10;
        this.zzm = i11;
        this.zzn = str3;
        this.zzo = autocompleteUiCustomization;
        this.zzp = z10;
        this.zzq = autocompleteSessionToken;
    }

    public final boolean equals(Object obj) {
        LatLng latLng;
        String str;
        String str2;
        LocationBias locationBias;
        LocationRestriction locationRestriction;
        String str3;
        AutocompleteUiCustomization autocompleteUiCustomization;
        AutocompleteSessionToken autocompleteSessionToken;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zznm) {
            zznm zznmVar = (zznm) obj;
            if (this.zza.equals(zznmVar.zza()) && this.zzb.equals(zznmVar.zzb()) && this.zzc.equals(zznmVar.zzc()) && this.zzd.equals(zznmVar.zzd()) && ((latLng = this.zze) != null ? latLng.equals(zznmVar.zze()) : zznmVar.zze() == null) && ((str = this.zzf) != null ? str.equals(zznmVar.zzf()) : zznmVar.zzf() == null) && ((str2 = this.zzg) != null ? str2.equals(zznmVar.zzg()) : zznmVar.zzg() == null) && ((locationBias = this.zzh) != null ? locationBias.equals(zznmVar.zzh()) : zznmVar.zzh() == null) && ((locationRestriction = this.zzi) != null ? locationRestriction.equals(zznmVar.zzi()) : zznmVar.zzi() == null) && this.zzj.equals(zznmVar.zzj()) && this.zzk.equals(zznmVar.zzk()) && this.zzl == zznmVar.zzl() && this.zzm == zznmVar.zzm() && ((str3 = this.zzn) != null ? str3.equals(zznmVar.zzn()) : zznmVar.zzn() == null) && ((autocompleteUiCustomization = this.zzo) != null ? autocompleteUiCustomization.equals(zznmVar.zzo()) : zznmVar.zzo() == null) && this.zzp == zznmVar.zzp() && ((autocompleteSessionToken = this.zzq) != null ? autocompleteSessionToken.equals(zznmVar.zzq()) : zznmVar.zzq() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode();
        LatLng latLng = this.zze;
        int iHashCode2 = ((iHashCode * 1000003) ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        String str = this.zzf;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zzg;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        LocationBias locationBias = this.zzh;
        int iHashCode5 = (iHashCode4 ^ (locationBias == null ? 0 : locationBias.hashCode())) * 1000003;
        LocationRestriction locationRestriction = this.zzi;
        int iHashCode6 = (((((((((iHashCode5 ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk.hashCode()) * 1000003) ^ this.zzl) * 1000003) ^ this.zzm) * 1000003;
        String str3 = this.zzn;
        int iHashCode7 = (iHashCode6 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AutocompleteUiCustomization autocompleteUiCustomization = this.zzo;
        int iHashCode8 = (((iHashCode7 ^ (autocompleteUiCustomization == null ? 0 : autocompleteUiCustomization.hashCode())) * 1000003) ^ (true != this.zzp ? 1237 : 1231)) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.zzq;
        return iHashCode8 ^ (autocompleteSessionToken != null ? autocompleteSessionToken.hashCode() : 0);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        int length2 = string2.length();
        String string3 = this.zzc.toString();
        int length3 = string3.length();
        String string4 = this.zzd.toString();
        int length4 = string4.length();
        AutocompleteSessionToken autocompleteSessionToken = this.zzq;
        AutocompleteUiCustomization autocompleteUiCustomization = this.zzo;
        k6 k6Var = this.zzk;
        k6 k6Var2 = this.zzj;
        LocationRestriction locationRestriction = this.zzi;
        LocationBias locationBias = this.zzh;
        String strValueOf = String.valueOf(this.zze);
        String strValueOf2 = String.valueOf(locationBias);
        String strValueOf3 = String.valueOf(locationRestriction);
        String string5 = k6Var2.toString();
        String string6 = k6Var.toString();
        String strValueOf4 = String.valueOf(autocompleteUiCustomization);
        String strValueOf5 = String.valueOf(autocompleteSessionToken);
        int length5 = strValueOf.length();
        String str = this.zzf;
        int length6 = String.valueOf(str).length();
        String str2 = this.zzg;
        int length7 = String.valueOf(str2).length();
        int length8 = strValueOf2.length();
        int length9 = strValueOf3.length();
        int length10 = string5.length();
        int length11 = string6.length();
        int i10 = this.zzl;
        int length12 = String.valueOf(i10).length();
        int i11 = this.zzm;
        int length13 = String.valueOf(i11).length();
        String str3 = this.zzn;
        int length14 = String.valueOf(str3).length();
        int length15 = strValueOf4.length();
        boolean z10 = this.zzp;
        StringBuilder sb2 = new StringBuilder(length + 41 + length2 + 14 + length3 + 17 + length4 + 9 + length5 + 15 + length6 + 7 + length7 + 15 + length8 + 22 + length9 + 12 + length10 + 14 + length11 + 15 + length12 + 19 + length13 + 13 + length14 + 30 + length15 + 36 + String.valueOf(z10).length() + 27 + strValueOf5.length() + 1);
        p.a(sb2, "AutocompleteOptions{widgetBackend=", string, ", mode=", string2);
        p.a(sb2, ", placeFields=", string3, ", activityOrigin=", string4);
        p.a(sb2, ", origin=", strValueOf, ", initialQuery=", str);
        p.a(sb2, ", hint=", str2, ", locationBias=", strValueOf2);
        p.a(sb2, ", locationRestriction=", strValueOf3, ", countries=", string5);
        sb2.append(", typesFilter=");
        sb2.append(string6);
        sb2.append(", primaryColor=");
        sb2.append(i10);
        sb2.append(", primaryColorDark=");
        sb2.append(i11);
        sb2.append(", regionCode=");
        sb2.append(str3);
        sb2.append(", autocompleteUiCustomization=");
        sb2.append(strValueOf4);
        sb2.append(", pureServiceAreaBusinessesIncluded=");
        sb2.append(z10);
        return v0.a(sb2, ", autocompleteSessionToken=", strValueOf5, "}");
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final zzos zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final AutocompleteActivityMode zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final k6 zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final zzon zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final LatLng zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final String zzf() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final String zzg() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final LocationBias zzh() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final LocationRestriction zzi() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final k6 zzj() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final k6 zzk() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final int zzl() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final int zzm() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final String zzn() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final AutocompleteUiCustomization zzo() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final boolean zzp() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    @q0
    public final AutocompleteSessionToken zzq() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.internal.zznm
    public final zznl zzr() {
        return new zznf(this);
    }
}