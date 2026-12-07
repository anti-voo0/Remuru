package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzer extends zzbi {
    public static final Parcelable.Creator<zzer> CREATOR = new zzeq();

    zzer(@q0 Money money, @q0 Money money2) {
        super(money, money2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(zza(), i10);
        parcel.writeParcelable(zzb(), i10);
    }
}