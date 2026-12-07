package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzdy implements Parcelable.Creator {
    zzdy() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new zzdz((ContentBlock) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader()), (ContentBlock) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader()), (Uri) parcel.readParcelable(NeighborhoodSummary.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzdz[i10];
    }
}