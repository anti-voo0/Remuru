package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bj\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/places/widget/model/AttributionPosition;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "TOP", "BOTTOM", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "java.com.google.android.libraries.places.widget.model_attribution_position_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttributionPosition implements Parcelable {

    @RecentlyNonNull
    public static final AttributionPosition BOTTOM;

    @l
    public static final Parcelable.Creator<AttributionPosition> CREATOR;

    @RecentlyNonNull
    public static final AttributionPosition TOP;
    private static final /* synthetic */ AttributionPosition[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        AttributionPosition attributionPosition = new AttributionPosition("TOP", 0);
        TOP = attributionPosition;
        AttributionPosition attributionPosition2 = new AttributionPosition("BOTTOM", 1);
        BOTTOM = attributionPosition2;
        AttributionPosition[] attributionPositionArr = {attributionPosition, attributionPosition2};
        zza = attributionPositionArr;
        zzb = EnumEntriesKt.c(attributionPositionArr);
        CREATOR = new Parcelable.Creator() { // from class: com.google.android.libraries.places.widget.model.zza
            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
                Intrinsics.p(parcel, "parcel");
                return AttributionPosition.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object[] newArray(int i10) {
                return new AttributionPosition[i10];
            }
        };
    }

    private AttributionPosition(String str, int i10) {
    }

    @l
    public static EnumEntries<AttributionPosition> getEntries() {
        return zzb;
    }

    @RecentlyNonNull
    public static AttributionPosition valueOf(@RecentlyNonNull String str) {
        return (AttributionPosition) Enum.valueOf(AttributionPosition.class, str);
    }

    @RecentlyNonNull
    public static AttributionPosition[] values() {
        return (AttributionPosition[]) zza.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        dest.writeString(name());
    }
}