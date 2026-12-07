package com.google.android.libraries.places.widget.internal.placedetails;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbd {
    private final boolean zza;

    @l
    private final List zzb;
    private final int zzc;
    private final int zzd;

    public zzbd(boolean z10, @l List fieldsToLoad, int i10, int i11) {
        Intrinsics.p(fieldsToLoad, "fieldsToLoad");
        this.zza = z10;
        this.zzb = fieldsToLoad;
        this.zzc = i10;
        this.zzd = i11;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbd)) {
            return false;
        }
        zzbd zzbdVar = (zzbd) obj;
        return this.zza == zzbdVar.zza && Intrinsics.g(this.zzb, zzbdVar.zzb) && this.zzc == zzbdVar.zzc && this.zzd == zzbdVar.zzd;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() + (Boolean.hashCode(this.zza) * 31);
        int iHashCode2 = Integer.hashCode(this.zzc) + (iHashCode * 31);
        return Integer.hashCode(this.zzd) + (iHashCode2 * 31);
    }

    @l
    public final String toString() {
        boolean z10 = this.zza;
        int length = String.valueOf(z10).length();
        List list = this.zzb;
        int length2 = String.valueOf(list).length();
        int i10 = this.zzc;
        int length3 = String.valueOf(i10).length();
        int i11 = this.zzd;
        StringBuilder sb2 = new StringBuilder(length + 51 + length2 + 29 + length3 + 29 + String.valueOf(i11).length() + 1);
        sb2.append("RequestConfiguration(mediaRequested=");
        sb2.append(z10);
        sb2.append(", fieldsToLoad=");
        sb2.append(list);
        sb2.append(", thumbSizeDimensionInPixels=");
        sb2.append(i10);
        sb2.append(", screenMaxDimensionInPixels=");
        sb2.append(i11);
        sb2.append(")");
        return sb2.toString();
    }

    public final boolean zza() {
        return this.zza;
    }

    @l
    public final List zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzd;
    }
}