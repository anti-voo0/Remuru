package com.google.android.libraries.places.api.net;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzk extends FindAutocompletePredictionsRequest {

    @q0
    private final String zza;

    @q0
    private final LocationBias zzb;

    @q0
    private final LocationRestriction zzc;

    @q0
    private final LatLng zzd;
    private final List zze;

    @q0
    private final AutocompleteSessionToken zzf;
    private final List zzg;

    @q0
    private final Integer zzh;

    @q0
    private final String zzi;
    private final boolean zzj;

    @q0
    private final CancellationToken zzk;

    /* synthetic */ zzk(String str, LocationBias locationBias, LocationRestriction locationRestriction, LatLng latLng, List list, AutocompleteSessionToken autocompleteSessionToken, List list2, Integer num, String str2, boolean z10, CancellationToken cancellationToken, byte[] bArr) {
        this.zza = str;
        this.zzb = locationBias;
        this.zzc = locationRestriction;
        this.zzd = latLng;
        this.zze = list;
        this.zzf = autocompleteSessionToken;
        this.zzg = list2;
        this.zzh = num;
        this.zzi = str2;
        this.zzj = z10;
        this.zzk = cancellationToken;
    }

    public final boolean equals(Object obj) {
        AutocompleteSessionToken autocompleteSessionToken;
        Integer num;
        String str;
        CancellationToken cancellationToken;
        if (obj == this) {
            return true;
        }
        if (obj instanceof FindAutocompletePredictionsRequest) {
            FindAutocompletePredictionsRequest findAutocompletePredictionsRequest = (FindAutocompletePredictionsRequest) obj;
            String str2 = this.zza;
            if (str2 != null ? str2.equals(findAutocompletePredictionsRequest.getQuery()) : findAutocompletePredictionsRequest.getQuery() == null) {
                LocationBias locationBias = this.zzb;
                if (locationBias != null ? locationBias.equals(findAutocompletePredictionsRequest.getLocationBias()) : findAutocompletePredictionsRequest.getLocationBias() == null) {
                    LocationRestriction locationRestriction = this.zzc;
                    if (locationRestriction != null ? locationRestriction.equals(findAutocompletePredictionsRequest.getLocationRestriction()) : findAutocompletePredictionsRequest.getLocationRestriction() == null) {
                        LatLng latLng = this.zzd;
                        if (latLng != null ? latLng.equals(findAutocompletePredictionsRequest.getOrigin()) : findAutocompletePredictionsRequest.getOrigin() == null) {
                            if (this.zze.equals(findAutocompletePredictionsRequest.getCountries()) && ((autocompleteSessionToken = this.zzf) != null ? autocompleteSessionToken.equals(findAutocompletePredictionsRequest.getSessionToken()) : findAutocompletePredictionsRequest.getSessionToken() == null) && this.zzg.equals(findAutocompletePredictionsRequest.getTypesFilter()) && ((num = this.zzh) != null ? num.equals(findAutocompletePredictionsRequest.getInputOffset()) : findAutocompletePredictionsRequest.getInputOffset() == null) && ((str = this.zzi) != null ? str.equals(findAutocompletePredictionsRequest.getRegionCode()) : findAutocompletePredictionsRequest.getRegionCode() == null) && this.zzj == findAutocompletePredictionsRequest.isPureServiceAreaBusinessesIncluded() && ((cancellationToken = this.zzk) != null ? cancellationToken.equals(findAutocompletePredictionsRequest.getCancellationToken()) : findAutocompletePredictionsRequest.getCancellationToken() == null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest, com.google.android.libraries.places.internal.zzmm
    @q0
    public CancellationToken getCancellationToken() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    public List<String> getCountries() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public Integer getInputOffset() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public LocationBias getLocationBias() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public LocationRestriction getLocationRestriction() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public LatLng getOrigin() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public String getQuery() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public String getRegionCode() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @q0
    public AutocompleteSessionToken getSessionToken() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    public List<String> getTypesFilter() {
        return this.zzg;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        LocationBias locationBias = this.zzb;
        int iHashCode2 = locationBias == null ? 0 : locationBias.hashCode();
        int i10 = iHashCode ^ 1000003;
        LocationRestriction locationRestriction = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003;
        LatLng latLng = this.zzd;
        int iHashCode4 = (((iHashCode3 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003) ^ this.zze.hashCode()) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.zzf;
        int iHashCode5 = (((iHashCode4 ^ (autocompleteSessionToken == null ? 0 : autocompleteSessionToken.hashCode())) * 1000003) ^ this.zzg.hashCode()) * 1000003;
        Integer num = this.zzh;
        int iHashCode6 = (iHashCode5 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str2 = this.zzi;
        int iHashCode7 = (((iHashCode6 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003) ^ (true != this.zzj ? 1237 : 1231)) * 1000003;
        CancellationToken cancellationToken = this.zzk;
        return iHashCode7 ^ (cancellationToken != null ? cancellationToken.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    public boolean isPureServiceAreaBusinessesIncluded() {
        return this.zzj;
    }

    public final String toString() {
        CancellationToken cancellationToken = this.zzk;
        List list = this.zzg;
        AutocompleteSessionToken autocompleteSessionToken = this.zzf;
        List list2 = this.zze;
        LatLng latLng = this.zzd;
        LocationRestriction locationRestriction = this.zzc;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(locationRestriction);
        String strValueOf3 = String.valueOf(latLng);
        String string = list2.toString();
        String strValueOf4 = String.valueOf(autocompleteSessionToken);
        String string2 = list.toString();
        String strValueOf5 = String.valueOf(cancellationToken);
        String str = this.zza;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = string.length();
        int length6 = strValueOf4.length();
        int length7 = string2.length();
        Integer num = this.zzh;
        int length8 = String.valueOf(num).length();
        String str2 = this.zzi;
        int length9 = String.valueOf(str2).length();
        boolean z10 = this.zzj;
        StringBuilder sb2 = new StringBuilder(length + 56 + length2 + 22 + length3 + 9 + length4 + 12 + length5 + 15 + length6 + 14 + length7 + 14 + length8 + 13 + length9 + 36 + String.valueOf(z10).length() + 20 + strValueOf5.length() + 1);
        p.a(sb2, "FindAutocompletePredictionsRequest{query=", str, ", locationBias=", strValueOf);
        p.a(sb2, ", locationRestriction=", strValueOf2, ", origin=", strValueOf3);
        p.a(sb2, ", countries=", string, ", sessionToken=", strValueOf4);
        sb2.append(", typesFilter=");
        sb2.append(string2);
        sb2.append(", inputOffset=");
        sb2.append(num);
        sb2.append(", regionCode=");
        sb2.append(str2);
        sb2.append(", pureServiceAreaBusinessesIncluded=");
        sb2.append(z10);
        return v0.a(sb2, ", cancellationToken=", strValueOf5, "}");
    }
}