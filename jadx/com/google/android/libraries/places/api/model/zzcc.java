package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcc implements Parcelable.Creator {
    zzcc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new zzcd((Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzcd[i10];
    }
}