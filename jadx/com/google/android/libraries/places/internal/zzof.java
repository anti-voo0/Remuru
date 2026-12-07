package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzof implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        boolean z13;
        Intrinsics.p(parcel, "parcel");
        int i13 = parcel.readInt();
        int i14 = parcel.readInt();
        int i15 = parcel.readInt();
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        boolean z14 = false;
        if (i13 != 0) {
            i10 = i14;
            z10 = true;
        } else {
            i10 = i14;
            z10 = false;
        }
        if (i10 != 0) {
            i11 = i15;
            z11 = true;
        } else {
            i11 = i15;
            z11 = false;
        }
        if (i11 != 0) {
            i12 = i16;
            z12 = true;
        } else {
            i12 = i16;
            z12 = false;
        }
        if (i12 != 0) {
            z13 = false;
            z14 = true;
        } else {
            z13 = false;
        }
        return new zzog(z10, z11, z12, z14, i17 == 0 ? z13 : true);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzog[i10];
    }
}