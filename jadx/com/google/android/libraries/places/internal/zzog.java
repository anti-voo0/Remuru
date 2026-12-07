package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzog implements Parcelable {

    @l
    public static final Parcelable.Creator<zzog> CREATOR = new zzof();
    private final boolean zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;

    public zzog(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.zza = z10;
        this.zzb = z11;
        this.zzc = z12;
        this.zzd = z13;
        this.zze = z14;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzog)) {
            return false;
        }
        zzog zzogVar = (zzog) obj;
        return this.zza == zzogVar.zza && this.zzb == zzogVar.zzb && this.zzc == zzogVar.zzc && this.zzd == zzogVar.zzd && this.zze == zzogVar.zze;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.zzb) + (Boolean.hashCode(this.zza) * 31);
        int iHashCode2 = Boolean.hashCode(this.zzc) + (iHashCode * 31);
        int iHashCode3 = Boolean.hashCode(this.zzd) + (iHashCode2 * 31);
        return Boolean.hashCode(this.zze) + (iHashCode3 * 31);
    }

    @l
    public final String toString() {
        boolean z10 = this.zza;
        int length = String.valueOf(z10).length();
        boolean z11 = this.zzb;
        int length2 = String.valueOf(z11).length();
        boolean z12 = this.zzc;
        int length3 = String.valueOf(z12).length();
        boolean z13 = this.zzd;
        int length4 = String.valueOf(z13).length();
        boolean z14 = this.zze;
        StringBuilder sb2 = new StringBuilder(length + 80 + length2 + 29 + length3 + 23 + length4 + 29 + String.valueOf(z14).length() + 1);
        sb2.append("AutocompleteThemeCustomization(isCustomColorApplied=");
        sb2.append(z10);
        sb2.append(", isCustomTypographyApplied=");
        sb2.append(z11);
        sb2.append(", isCustomMeasurementApplied=");
        sb2.append(z12);
        sb2.append(", isCustomShapeApplied=");
        sb2.append(z13);
        sb2.append(", isCustomAttributionApplied=");
        sb2.append(z14);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@l Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        dest.writeInt(this.zza ? 1 : 0);
        dest.writeInt(this.zzb ? 1 : 0);
        dest.writeInt(this.zzc ? 1 : 0);
        dest.writeInt(this.zzd ? 1 : 0);
        dest.writeInt(this.zze ? 1 : 0);
    }

    public final boolean zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final boolean zze() {
        return this.zze;
    }

    public zzog() {
        this(false, false, false, false, false);
    }
}