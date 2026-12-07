package com.google.android.libraries.places.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.widget.PlaceSearchFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzal implements Parcelable {

    @l
    public static final Parcelable.Creator<zzal> CREATOR = new zzak();

    @l
    private final List zza;

    public zzal(@l List content) {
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
        return (obj instanceof zzal) && Intrinsics.g(this.zza, ((zzal) obj).zza);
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
            dest.writeString(((PlaceSearchFragment.Content) it.next()).name());
        }
    }

    @l
    public final List zza() {
        return this.zza;
    }
}