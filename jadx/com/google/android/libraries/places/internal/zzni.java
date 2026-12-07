package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzni extends zzng {
    public static final Parcelable.Creator<zzni> CREATOR = new zznh();

    zzni(zzos zzosVar, AutocompleteActivityMode autocompleteActivityMode, k6 k6Var, zzon zzonVar, @q0 LatLng latLng, @q0 String str, @q0 String str2, @q0 LocationBias locationBias, @q0 LocationRestriction locationRestriction, k6 k6Var2, k6 k6Var3, int i10, int i11, @q0 String str3, @q0 AutocompleteUiCustomization autocompleteUiCustomization, boolean z10, @q0 AutocompleteSessionToken autocompleteSessionToken) {
        super(zzosVar, autocompleteActivityMode, k6Var, zzonVar, latLng, str, str2, locationBias, locationRestriction, k6Var2, k6Var3, i10, i11, str3, autocompleteUiCustomization, z10, autocompleteSessionToken);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(zza(), i10);
        parcel.writeParcelable(zzb(), i10);
        k6 k6VarZzc = zzc();
        k6VarZzc.getClass();
        parcel.writeList(k6VarZzc);
        parcel.writeParcelable(zzd(), i10);
        parcel.writeParcelable(zze(), i10);
        if (zzf() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzf());
        }
        if (zzg() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzg());
        }
        parcel.writeParcelable(zzh(), i10);
        parcel.writeParcelable(zzi(), i10);
        k6 k6VarZzj = zzj();
        k6VarZzj.getClass();
        parcel.writeList(k6VarZzj);
        k6 k6VarZzk = zzk();
        k6VarZzk.getClass();
        parcel.writeList(k6VarZzk);
        parcel.writeInt(zzl());
        parcel.writeInt(zzm());
        if (zzn() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzn());
        }
        parcel.writeParcelable(zzo(), i10);
        parcel.writeInt(zzp() ? 1 : 0);
        parcel.writeParcelable(zzq(), i10);
    }
}