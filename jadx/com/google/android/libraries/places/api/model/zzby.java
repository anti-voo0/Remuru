package com.google.android.libraries.places.api.model;

import androidx.constraintlayout.core.dsl.p;
import androidx.media3.ui.a;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzby extends SubDestination {
    private final String zza;
    private final String zzb;

    zzby(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.zza = str;
        if (str2 == null) {
            throw new NullPointerException("Null name");
        }
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SubDestination) {
            SubDestination subDestination = (SubDestination) obj;
            if (this.zza.equals(subDestination.getId()) && this.zzb.equals(subDestination.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.SubDestination
    public final String getId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.SubDestination
    public final String getName() {
        return this.zzb;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = str.length();
        String str2 = this.zzb;
        StringBuilder sb2 = new StringBuilder(a.a(str2, length + 25, 1));
        p.a(sb2, "SubDestination{id=", str, ", name=", str2);
        sb2.append("}");
        return sb2.toString();
    }
}