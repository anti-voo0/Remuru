package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzdj extends zzac {
    public static final Parcelable.Creator<zzdj> CREATOR = new zzdi();

    zzdj(ContentBlock contentBlock, @q0 ContentBlock contentBlock2, @q0 ContentBlock contentBlock3, @q0 ContentBlock contentBlock4, @q0 Uri uri, @q0 String str, @q0 String str2) {
        super(contentBlock, contentBlock2, contentBlock3, contentBlock4, uri, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getOverview(), i10);
        parcel.writeParcelable(getCoffee(), i10);
        parcel.writeParcelable(getRestaurant(), i10);
        parcel.writeParcelable(getStore(), i10);
        parcel.writeParcelable(getFlagContentUri(), i10);
        if (getDisclosureText() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getDisclosureText());
        }
        if (getDisclosureTextLanguageCode() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(getDisclosureTextLanguageCode());
        }
    }
}