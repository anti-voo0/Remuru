package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new zzae();

    @q0
    @SafeParcelable.Field(id = 2)
    public String zza;

    @SafeParcelable.Field(id = 3)
    public String zzb;

    @SafeParcelable.Field(id = 4)
    public zzok zzc;

    @SafeParcelable.Field(id = 5)
    public long zzd;

    @SafeParcelable.Field(id = 6)
    public boolean zze;

    @q0
    @SafeParcelable.Field(id = 7)
    public String zzf;

    @q0
    @SafeParcelable.Field(id = 8)
    public zzbh zzg;

    @SafeParcelable.Field(id = 9)
    public long zzh;

    @q0
    @SafeParcelable.Field(id = 10)
    public zzbh zzi;

    @SafeParcelable.Field(id = 11)
    public long zzj;

    @q0
    @SafeParcelable.Field(id = 12)
    public zzbh zzk;

    zzaf(zzaf zzafVar) {
        Preconditions.checkNotNull(zzafVar);
        this.zza = zzafVar.zza;
        this.zzb = zzafVar.zzb;
        this.zzc = zzafVar.zzc;
        this.zzd = zzafVar.zzd;
        this.zze = zzafVar.zze;
        this.zzf = zzafVar.zzf;
        this.zzg = zzafVar.zzg;
        this.zzh = zzafVar.zzh;
        this.zzi = zzafVar.zzi;
        this.zzj = zzafVar.zzj;
        this.zzk = zzafVar.zzk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzc, i10, false);
        SafeParcelWriter.writeLong(parcel, 5, this.zzd);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zze);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzg, i10, false);
        SafeParcelWriter.writeLong(parcel, 9, this.zzh);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i10, false);
        SafeParcelWriter.writeLong(parcel, 11, this.zzj);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzk, i10, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    zzaf(@q0 @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) zzok zzokVar, @SafeParcelable.Param(id = 5) long j10, @SafeParcelable.Param(id = 6) boolean z10, @q0 @SafeParcelable.Param(id = 7) String str3, @q0 @SafeParcelable.Param(id = 8) zzbh zzbhVar, @SafeParcelable.Param(id = 9) long j11, @q0 @SafeParcelable.Param(id = 10) zzbh zzbhVar2, @SafeParcelable.Param(id = 11) long j12, @q0 @SafeParcelable.Param(id = 12) zzbh zzbhVar3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzokVar;
        this.zzd = j10;
        this.zze = z10;
        this.zzf = str3;
        this.zzg = zzbhVar;
        this.zzh = j11;
        this.zzi = zzbhVar2;
        this.zzj = j12;
        this.zzk = zzbhVar3;
    }
}