package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzj extends AutocompletePrediction {
    private final String zza;

    @q0
    private final Integer zzb;
    private final List zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final List zzg;
    private final List zzh;
    private final List zzi;

    zzj(String str, @q0 Integer num, List list, String str2, String str3, String str4, List list2, List list3, List list4) {
        if (str == null) {
            throw new NullPointerException("Null placeId");
        }
        this.zza = str;
        this.zzb = num;
        if (list == null) {
            throw new NullPointerException("Null types");
        }
        this.zzc = list;
        if (str2 == null) {
            throw new NullPointerException("Null fullText");
        }
        this.zzd = str2;
        if (str3 == null) {
            throw new NullPointerException("Null primaryText");
        }
        this.zze = str3;
        if (str4 == null) {
            throw new NullPointerException("Null secondaryText");
        }
        this.zzf = str4;
        if (list2 == null) {
            throw new NullPointerException("Null fullTextMatchedSubstrings");
        }
        this.zzg = list2;
        if (list3 == null) {
            throw new NullPointerException("Null primaryTextMatchedSubstrings");
        }
        this.zzh = list3;
        if (list4 == null) {
            throw new NullPointerException("Null secondaryTextMatchedSubstrings");
        }
        this.zzi = list4;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AutocompletePrediction) {
            AutocompletePrediction autocompletePrediction = (AutocompletePrediction) obj;
            if (this.zza.equals(autocompletePrediction.getPlaceId()) && ((num = this.zzb) != null ? num.equals(autocompletePrediction.getDistanceMeters()) : autocompletePrediction.getDistanceMeters() == null) && this.zzc.equals(autocompletePrediction.getTypes()) && this.zzd.equals(autocompletePrediction.zza()) && this.zze.equals(autocompletePrediction.zzb()) && this.zzf.equals(autocompletePrediction.zzc()) && this.zzg.equals(autocompletePrediction.zzd()) && this.zzh.equals(autocompletePrediction.zze()) && this.zzi.equals(autocompletePrediction.zzf())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    @q0
    public Integer getDistanceMeters() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public String getPlaceId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public List<String> getTypes() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        Integer num = this.zzb;
        return (((((((((((((((iHashCode * 1000003) ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003) ^ this.zzg.hashCode()) * 1000003) ^ this.zzh.hashCode()) * 1000003) ^ this.zzi.hashCode();
    }

    public final String toString() {
        List list = this.zzi;
        List list2 = this.zzh;
        List list3 = this.zzg;
        String string = this.zzc.toString();
        String string2 = list3.toString();
        String string3 = list2.toString();
        String string4 = list.toString();
        Integer num = this.zzb;
        int length = String.valueOf(num).length();
        int length2 = string.length();
        int length3 = string2.length();
        int length4 = string3.length();
        int length5 = string4.length();
        String str = this.zza;
        int length6 = str.length() + 48 + length + 8 + length2;
        String str2 = this.zzd;
        int length7 = str2.length() + length6 + 11;
        String str3 = this.zze;
        int length8 = str3.length() + length7 + 14;
        String str4 = this.zzf;
        StringBuilder sb2 = new StringBuilder(str4.length() + length8 + 16 + 28 + length3 + 31 + length4 + 33 + length5 + 1);
        sb2.append("AutocompletePrediction{placeId=");
        sb2.append(str);
        sb2.append(", distanceMeters=");
        sb2.append(num);
        p.a(sb2, ", types=", string, ", fullText=", str2);
        p.a(sb2, ", primaryText=", str3, ", secondaryText=", str4);
        p.a(sb2, ", fullTextMatchedSubstrings=", string2, ", primaryTextMatchedSubstrings=", string3);
        return v0.a(sb2, ", secondaryTextMatchedSubstrings=", string4, "}");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zzb() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zzc() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final List zzd() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final List zze() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final List zzf() {
        return this.zzi;
    }
}