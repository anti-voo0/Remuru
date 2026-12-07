package com.google.android.libraries.places.widget.internal.photoviewer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.dsl.p;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzd implements Parcelable {

    @l
    public static final Parcelable.Creator<zzd> CREATOR = new zzc();

    @l
    private final String zza;

    @m
    private final String zzb;

    @m
    private final String zzc;

    @m
    private final String zzd;

    @m
    private final String zze;

    @m
    private final String zzf;

    public zzd(@l String photoUri, @m String str, @m String str2, @m String str3, @m String str4, @m String str5) {
        Intrinsics.p(photoUri, "photoUri");
        this.zza = photoUri;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzd)) {
            return false;
        }
        zzd zzdVar = (zzd) obj;
        return Intrinsics.g(this.zza, zzdVar.zza) && Intrinsics.g(this.zzb, zzdVar.zzb) && Intrinsics.g(this.zzc, zzdVar.zzc) && Intrinsics.g(this.zzd, zzdVar.zzd) && Intrinsics.g(this.zze, zzdVar.zze) && Intrinsics.g(this.zzf, zzdVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        String str = this.zzb;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzd;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zze;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.zzf;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @l
    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        int length3 = String.valueOf(str3).length();
        String str4 = this.zzd;
        int length4 = String.valueOf(str4).length();
        String str5 = this.zze;
        int length5 = String.valueOf(str5).length();
        String str6 = this.zzf;
        StringBuilder sb2 = new StringBuilder(length + 43 + length2 + 17 + length3 + 18 + length4 + 15 + length5 + 17 + String.valueOf(str6).length() + 1);
        p.a(sb2, "PhotoPageData(photoUri=", str, ", photoThumbnailUri=", str2);
        p.a(sb2, ", reportPhotoUri=", str3, ", userDisplayName=", str4);
        p.a(sb2, ", userImageUri=", str5, ", userProfileUri=", str6);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@l Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        dest.writeString(this.zza);
        dest.writeString(this.zzb);
        dest.writeString(this.zzc);
        dest.writeString(this.zzd);
        dest.writeString(this.zze);
        dest.writeString(this.zzf);
    }

    @l
    public final String zza() {
        return this.zza;
    }

    @m
    public final String zzb() {
        return this.zzb;
    }

    @m
    public final String zzc() {
        return this.zzc;
    }

    @m
    public final String zzd() {
        return this.zzd;
    }

    @m
    public final String zze() {
        return this.zze;
    }

    @m
    public final String zzf() {
        return this.zzf;
    }
}