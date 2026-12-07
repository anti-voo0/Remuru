package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import com.google.android.gms.tasks.CancellationTokenSource;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznr extends zznw {
    private final CancellationTokenSource zza;
    private final String zzb;

    zznr(CancellationTokenSource cancellationTokenSource, String str) {
        this.zza = cancellationTokenSource;
        if (str == null) {
            throw new NullPointerException("Null query");
        }
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zznw) {
            zznw zznwVar = (zznw) obj;
            if (this.zza.equals(zznwVar.zza()) && this.zzb.equals(zznwVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String str = this.zzb;
        StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(str, length + 35, 1));
        p.a(sb2, "AutocompleteRequest{source=", string, ", query=", str);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzny
    public final CancellationTokenSource zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zznw
    public final String zzb() {
        return this.zzb;
    }
}