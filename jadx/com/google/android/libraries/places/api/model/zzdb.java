package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzdb extends zzv {
    public static final Parcelable.Creator<zzdb> CREATOR = new zzda();

    zzdb(@q0 String str, @q0 String str2, @q0 List list, @q0 List list2) {
        super(str, str2, list, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (getContent() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getContent());
        }
        if (getContentLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getContentLanguageCode());
        }
        parcel.writeList(getReferencedPlaceResourceNames());
        parcel.writeList(getReferencedPlaceIds());
    }
}