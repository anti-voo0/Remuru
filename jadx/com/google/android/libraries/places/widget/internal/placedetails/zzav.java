package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.lifecycle.b1;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzav {

    @l
    private final PhotoMetadata zza;
    private final int zzb;

    @l
    private final b1 zzc;

    public zzav(@l PhotoMetadata metadata, int i10, @l b1 destination) {
        Intrinsics.p(metadata, "metadata");
        Intrinsics.p(destination, "destination");
        this.zza = metadata;
        this.zzb = i10;
        this.zzc = destination;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzav)) {
            return false;
        }
        zzav zzavVar = (zzav) obj;
        return Intrinsics.g(this.zza, zzavVar.zza) && this.zzb == zzavVar.zzb && Intrinsics.g(this.zzc, zzavVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.zzb) + (this.zza.hashCode() * 31);
        return this.zzc.hashCode() + (iHashCode * 31);
    }

    @l
    public final String toString() {
        PhotoMetadata photoMetadata = this.zza;
        int length = String.valueOf(photoMetadata).length();
        int i10 = this.zzb;
        int length2 = String.valueOf(i10).length();
        b1 b1Var = this.zzc;
        StringBuilder sb2 = new StringBuilder(length + 40 + length2 + 14 + String.valueOf(b1Var).length() + 1);
        sb2.append("PhotoUriRequest(metadata=");
        sb2.append(photoMetadata);
        sb2.append(", maxDimension=");
        sb2.append(i10);
        sb2.append(", destination=");
        sb2.append(b1Var);
        sb2.append(")");
        return sb2.toString();
    }

    @l
    public final PhotoMetadata zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    @l
    public final b1 zzc() {
        return this.zzc;
    }
}