package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.h1;
import com.google.android.libraries.places.internal.zzalz;
import com.google.android.libraries.places.internal.zzamc;
import com.google.android.libraries.places.internal.zzamf;
import com.google.android.libraries.places.internal.zzamh;
import com.google.android.libraries.places.internal.zzami;
import com.google.android.libraries.places.internal.zzbdm;
import com.google.android.libraries.places.internal.zzot;
import com.google.android.libraries.places.internal.zzpq;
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
    private final zzamh zza;

    @l
    private final zzamf zzb;

    @l
    private final List zzc;
    private final int zzd;

    @m
    private zzpq zze;

    public zzo(@l zzamh variant, @l zzamf orientation, @l List content, @h1 int i10) {
        Intrinsics.p(variant, "variant");
        Intrinsics.p(orientation, "orientation");
        Intrinsics.p(content, "content");
        this.zza = variant;
        this.zzb = orientation;
        this.zzc = content;
        this.zzd = i10;
    }

    private final void zzl(Context context, int i10) {
        zzalz zzalzVarZza = zzami.zza();
        zzalzVarZza.zzf(i10);
        zzalzVarZza.zza(this.zza);
        zzalzVarZza.zzb(this.zzb);
        zzalzVarZza.zzc(this.zzc);
        zzalzVarZza.zze(zzot.zza(context, this.zzd));
        zzbdm zzbdmVarZzG = zzalzVarZza.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        zzami zzamiVar = (zzami) zzbdmVarZzG;
        zzpq zzpqVar = this.zze;
        if (zzpqVar != null) {
            zzpqVar.zzb(zzamiVar);
        }
    }

    private final void zzm(Context context, int i10) {
        zzalz zzalzVarZza = zzami.zza();
        zzalzVarZza.zzg(i10);
        zzalzVarZza.zza(this.zza);
        zzalzVarZza.zzb(this.zzb);
        zzalzVarZza.zzc(this.zzc);
        zzalzVarZza.zze(zzot.zza(context, this.zzd));
        zzbdm zzbdmVarZzG = zzalzVarZza.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        zzami zzamiVar = (zzami) zzbdmVarZzG;
        zzpq zzpqVar = this.zze;
        if (zzpqVar != null) {
            zzpqVar.zzb(zzamiVar);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@l Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        dest.writeString(this.zza.name());
        dest.writeString(this.zzb.name());
        List list = this.zzc;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dest.writeString(((zzamc) it.next()).name());
        }
        dest.writeInt(this.zzd);
    }

    public final void zza(@m zzpq zzpqVar) {
        this.zze = zzpqVar;
    }

    public final void zzb(@l Context context) {
        Intrinsics.p(context, "context");
        zzl(context, 2);
    }

    public final void zzc(@l Context context) {
        Intrinsics.p(context, "context");
        zzl(context, 3);
    }

    public final void zzd(@l Context context) {
        Intrinsics.p(context, "context");
        zzl(context, 4);
    }

    public final void zze(@l Context context) {
        Intrinsics.p(context, "context");
        zzl(context, 5);
    }

    public final void zzf(@l Context context) {
        Intrinsics.p(context, "context");
        zzl(context, 7);
    }

    public final void zzg(@l Context context) {
        Intrinsics.p(context, "context");
        zzm(context, 2);
    }

    public final void zzh(@l Context context) {
        Intrinsics.p(context, "context");
        zzm(context, 3);
    }

    public final void zzi(@l Context context) {
        Intrinsics.p(context, "context");
        zzm(context, 4);
    }

    public final void zzj(@l Context context, int i10) {
        Intrinsics.p(context, "context");
        zzalz zzalzVarZza = zzami.zza();
        zzalzVarZza.zzg(5);
        zzalzVarZza.zzd(i10);
        zzalzVarZza.zza(this.zza);
        zzalzVarZza.zzb(this.zzb);
        zzalzVarZza.zzc(this.zzc);
        zzalzVarZza.zze(zzot.zza(context, this.zzd));
        zzbdm zzbdmVarZzG = zzalzVarZza.zzG();
        Intrinsics.o(zzbdmVarZzG, "build(...)");
        zzami zzamiVar = (zzami) zzbdmVarZzG;
        zzpq zzpqVar = this.zze;
        if (zzpqVar != null) {
            zzpqVar.zzb(zzamiVar);
        }
    }

    public final void zzk(@l Context context) {
        Intrinsics.p(context, "context");
        zzm(context, 6);
    }
}