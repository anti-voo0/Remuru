package com.google.android.libraries.places.internal;

import androidx.compose.foundation.text.modifiers.k0;
import com.google.common.annotations.GoogleInternal;
import java.io.File;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzth extends zzti {
    private final int zzd;
    private int zzf = 0;
    private final String zzb = "com/google/android/libraries/mapsplatform/common/api/configs/AuxLibConfigs";
    private final String zzc = "addInternalUsageAttributionId";
    private final String zze = "AuxLibConfigs.java";

    public final boolean equals(Object obj) {
        if (obj instanceof zzth) {
            zzth zzthVar = (zzth) obj;
            if (this.zzc.equals(zzthVar.zzc) && this.zzd == zzthVar.zzd) {
                String str = this.zzb;
                String str2 = zzthVar.zzb;
                if (str != str2) {
                    if (str.length() == str2.length()) {
                        for (int i10 = 0; i10 < str.length(); i10++) {
                            char cCharAt = str.charAt(i10);
                            char cCharAt2 = str2.charAt(i10);
                            if (cCharAt == cCharAt2 || ((cCharAt & (-2)) == 46 && (cCharAt ^ cCharAt2) == 1)) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzf;
        if (i10 != 0) {
            return i10;
        }
        int iA = k0.a(this.zzc, 4867, 31) + this.zzd;
        this.zzf = iA;
        return iA;
    }

    @Override // com.google.android.libraries.places.internal.zzti
    public final String zza() {
        return this.zzb.replace('/', j.f116242a);
    }

    @Override // com.google.android.libraries.places.internal.zzti
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzti
    public final int zzc() {
        return (char) this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzti
    public final String zzd() {
        String str = this.zze;
        return str.substring(str.lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.libraries.places.internal.zzti
    @GoogleInternal
    public final String zze() {
        return this.zze;
    }
}