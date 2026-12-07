package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfl extends zzca {
    public static final Parcelable.Creator<zzfl> CREATOR = new zzfk();

    zzfl(@q0 LocalDate localDate, DayOfWeek dayOfWeek, LocalTime localTime, boolean z10) {
        super(localDate, dayOfWeek, localTime, z10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getDate(), i10);
        parcel.writeParcelable(getDay(), i10);
        parcel.writeParcelable(getTime(), i10);
        parcel.writeInt(isTruncated() ? 1 : 0);
    }
}