package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfh extends zzbw {
    public static final Parcelable.Creator<zzfh> CREATOR = new zzfg();

    zzfh(LocalDate localDate, boolean z10) {
        super(localDate, z10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getDate(), i10);
        parcel.writeInt(isExceptional() ? 1 : 0);
    }
}