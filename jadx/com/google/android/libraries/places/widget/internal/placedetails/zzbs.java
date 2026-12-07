package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.annotation.v;
import com.google.android.libraries.places.R;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbs {
    private final int zza;
    private final boolean zzb;

    public zzbs(int i10, boolean z10) {
        this.zza = i10;
        this.zzb = z10;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbs)) {
            return false;
        }
        zzbs zzbsVar = (zzbs) obj;
        return this.zza == zzbsVar.zza && this.zzb == zzbsVar.zzb;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.zzb) + (Integer.hashCode(this.zza) * 31);
    }

    @l
    public final String toString() {
        int i10 = this.zza;
        int length = String.valueOf(i10).length();
        boolean z10 = this.zzb;
        StringBuilder sb2 = new StringBuilder(length + 40 + String.valueOf(z10).length() + 1);
        sb2.append("StarsModel(numWholeStars=");
        sb2.append(i10);
        sb2.append(", showHalfStar=");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }

    @v
    public final int zza(int i10) {
        int i11 = this.zza;
        return i10 < i11 ? R.drawable.ratings_full_star : i10 == i11 ? this.zzb ? R.drawable.ratings_half_star : R.drawable.ratings_empty_star : R.drawable.ratings_empty_star;
    }
}