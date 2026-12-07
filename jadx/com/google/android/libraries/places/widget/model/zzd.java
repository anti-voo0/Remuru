package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Intrinsics.p(parcel, "parcel");
        return new AutocompleteUiCustomization((AutocompleteListDensity) (parcel.readInt() == 0 ? null : AutocompleteListDensity.CREATOR.createFromParcel(parcel)), parcel.readString(), (AutocompleteUiIcon) (parcel.readInt() == 0 ? null : AutocompleteUiIcon.CREATOR.createFromParcel(parcel)), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AutocompleteUiCustomization[i10];
    }
}