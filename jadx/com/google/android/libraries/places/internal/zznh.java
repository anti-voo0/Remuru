package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznh implements Parcelable.Creator {
    zznh() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        zzos zzosVar = (zzos) parcel.readParcelable(zznm.class.getClassLoader());
        AutocompleteActivityMode autocompleteActivityMode = (AutocompleteActivityMode) parcel.readParcelable(zznm.class.getClassLoader());
        k6 k6VarZ = k6.z(parcel.readArrayList(Place.Field.class.getClassLoader()));
        zzon zzonVar = (zzon) parcel.readParcelable(zznm.class.getClassLoader());
        LatLng latLng = (LatLng) parcel.readParcelable(zznm.class.getClassLoader());
        String string = parcel.readInt() == 0 ? parcel.readString() : null;
        String string2 = parcel.readInt() == 0 ? parcel.readString() : null;
        LocationBias locationBias = (LocationBias) parcel.readParcelable(zznm.class.getClassLoader());
        LocationRestriction locationRestriction = (LocationRestriction) parcel.readParcelable(zznm.class.getClassLoader());
        k6 k6VarZ2 = k6.z(parcel.readArrayList(String.class.getClassLoader()));
        k6 k6VarZ3 = k6.z(parcel.readArrayList(String.class.getClassLoader()));
        String string3 = null;
        int i10 = parcel.readInt();
        String str = string;
        int i11 = parcel.readInt();
        if (parcel.readInt() == 0) {
            string3 = parcel.readString();
        }
        return new zzni(zzosVar, autocompleteActivityMode, k6VarZ, zzonVar, latLng, str, string2, locationBias, locationRestriction, k6VarZ2, k6VarZ3, i10, i11, string3, (AutocompleteUiCustomization) parcel.readParcelable(zznm.class.getClassLoader()), parcel.readInt() == 1, (AutocompleteSessionToken) parcel.readParcelable(zznm.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzni[i10];
    }
}