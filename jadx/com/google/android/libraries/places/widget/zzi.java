package com.google.android.libraries.places.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.m1;
import com.google.android.libraries.places.widget.PlaceDetailsCompactFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@m1
public final class zzi implements Parcelable {

    @l
    public static final Parcelable.Creator<zzi> CREATOR = new zzh();

    @l
    private final List zza;

    public zzi(@l List content) {
        Intrinsics.p(content, "content");
        this.zza = content;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzi) && Intrinsics.g(this.zza, ((zzi) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @l
    public final String toString() {
        List list = this.zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(list).length() + 31);
        sb2.append("ParcelableContentList(content=");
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
            dest.writeString(((PlaceDetailsCompactFragment.Content) it.next()).name());
        }
    }

    @l
    public final List zza() {
        return this.zza;
    }
}