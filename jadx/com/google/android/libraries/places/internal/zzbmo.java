package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmo {
    private final zzbni zza;
    private final zzbik zzb;

    @h
    private final zzbmk zzc;

    zzbmo(zzbni zzbniVar, zzbik zzbikVar, zzbmk zzbmkVar) {
        this.zza = zzbniVar;
        j0.F(zzbikVar, "attributes");
        this.zzb = zzbikVar;
        this.zzc = zzbmkVar;
    }

    public static zzbmn zza() {
        return new zzbmn();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbmo)) {
            return false;
        }
        zzbmo zzbmoVar = (zzbmo) obj;
        return d0.a(this.zza, zzbmoVar.zza) && d0.a(this.zzb, zzbmoVar.zzb) && d0.a(this.zzc, zzbmoVar.zzc);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("addressesOrError", this.zza.toString());
        bVarC.f("attributes", this.zzb);
        bVarC.f("serviceConfigOrError", this.zzc);
        return bVarC.toString();
    }

    public final zzbni zzb() {
        return this.zza;
    }

    public final zzbik zzc() {
        return this.zzb;
    }

    @h
    public final zzbmk zzd() {
        return this.zzc;
    }
}