package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbkh {
    public final String zza;
    public final zzbkg zzb;
    public final long zzc;

    @h
    public final zzbkv zzd;

    @h
    public final zzbkv zze;

    /* synthetic */ zzbkh(String str, zzbkg zzbkgVar, long j10, zzbkv zzbkvVar, zzbkv zzbkvVar2, byte[] bArr) {
        this.zza = str;
        j0.F(zzbkgVar, "severity");
        this.zzb = zzbkgVar;
        this.zzc = j10;
        this.zzd = null;
        this.zze = zzbkvVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbkh) {
            zzbkh zzbkhVar = (zzbkh) obj;
            if (d0.a(this.zza, zzbkhVar.zza) && d0.a(this.zzb, zzbkhVar.zzb) && this.zzc == zzbkhVar.zzc && d0.a(null, null) && d0.a(this.zze, zzbkhVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, Long.valueOf(this.zzc), null, this.zze});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("description", this.zza);
        bVarC.f("severity", this.zzb);
        bVarC.e("timestampNanos", this.zzc);
        bVarC.f("channelRef", null);
        bVarC.f("subchannelRef", this.zze);
        return bVarC.toString();
    }
}