package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcx extends zzr {
    public static final Parcelable.Creator<zzcx> CREATOR = new zzcw();

    zzcx(@q0 String str, @q0 ConsumerAlertDetails consumerAlertDetails, @q0 String str2) {
        super(str, consumerAlertDetails, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (getOverview() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getOverview());
        }
        parcel.writeParcelable(getDetails(), i10);
        if (getLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getLanguageCode());
        }
    }
}