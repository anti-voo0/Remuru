package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzej extends zzbb {
    public static final Parcelable.Creator<zzej> CREATOR = new zzei();

    zzej(String str, int i10, int i11, String str2, @q0 String str3, @q0 AuthorAttributions authorAttributions, @q0 Uri uri) {
        super(str, i10, i11, str2, str3, authorAttributions, uri);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(getAttributions());
        parcel.writeInt(getHeight());
        parcel.writeInt(getWidth());
        parcel.writeString(zza());
        if (zzb() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzb());
        }
        parcel.writeParcelable(getAuthorAttributions(), i10);
        parcel.writeParcelable(zzc(), i10);
    }
}