package com.google.android.libraries.places.api.model;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzgd implements Parcelable.Creator {
    zzgd() {
    }

    @Override // android.os.Parcelable.Creator
    @SuppressLint({"AmbiguousGranuleClass"})
    public final Object createFromParcel(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        return RoutingParameters.TravelMode.valueOf(string);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new RoutingParameters.TravelMode[i10];
    }
}