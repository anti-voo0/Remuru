package com.google.android.libraries.places.widget.internal.placedetails;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzamc;
import com.google.android.libraries.places.internal.zzamf;
import com.google.android.libraries.places.internal.zzamh;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzn implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Intrinsics.p(parcel, "parcel");
        zzamh zzamhVar = (zzamh) Enum.valueOf(zzamh.class, parcel.readString());
        zzamf zzamfVar = (zzamf) Enum.valueOf(zzamf.class, parcel.readString());
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 != i10; i11++) {
            arrayList.add((zzamc) Enum.valueOf(zzamc.class, parcel.readString()));
        }
        return new zzo(zzamhVar, zzamfVar, arrayList, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzo[i10];
    }
}