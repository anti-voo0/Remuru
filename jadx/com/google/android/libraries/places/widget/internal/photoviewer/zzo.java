package com.google.android.libraries.places.widget.internal.photoviewer;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzo implements Parcelable {

    @l
    public static final Parcelable.Creator<zzo> CREATOR = new zzn();

    @l
    private final List zza;

    public zzo(@l List photoPageData) {
        Intrinsics.p(photoPageData, "photoPageData");
        this.zza = photoPageData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzo) && Intrinsics.g(this.zza, ((zzo) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @l
    public final String toString() {
        List list = this.zza;
        StringBuilder sb2 = new StringBuilder(list.toString().length() + 43);
        sb2.append("ParcelablePhotoPageDataList(photoPageData=");
        sb2.append(list);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@l Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        List list = this.zza;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzd) it.next()).writeToParcel(dest, i10);
        }
    }

    @l
    public final List zza() {
        return this.zza;
    }
}